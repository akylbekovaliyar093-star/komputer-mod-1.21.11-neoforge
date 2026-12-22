package ru.plank.komputer;

import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.Filterable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;

public final class KomputerBooks {
    private static final String BOOK_TITLE = "Komputer recipes 0.2.1 Alpha Continuation";
    private KomputerBooks() {}

    public static void onPlayerLogin(PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        var inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            WrittenBookContent content = inventory.getItem(slot).get(DataComponents.WRITTEN_BOOK_CONTENT);
            if (content != null && BOOK_TITLE.equals(content.title().raw())) return;
        }

        List<Filterable<Component>> pages = List.of(
            page("KOMPUTER\nALPHA CONTINUATION 0.2.1\n\nПолный справочник рецептов деталей.\n\nСетка верстака показана сверху вниз. Пробел — пустая ячейка."),
            page("ВИДЕОКАРТА 2 GB\nABA / BCB / ABA\nA — железный слиток\nB — редстоун\nC — лазурит\n\nВИДЕОКАРТА 4 GB\nABA / BCB / ABA\nA — железо, B — редстоун, C — алмаз."),
            page("ВИДЕОКАРТА 8 GB\nABA / BCB / ABA\nA — золото\nB — редстоун\nC — алмаз\n\nВИДЕОКАРТА 16 GB\nABA / BCB / ABA\nA — золото, B — алмаз, C — изумруд."),
            page("RAM 4 GB\nAAA / BCB / AAA\nA — железо\nB — редстоун\nC — кварц\n\nRAM 8 GB\nAAA / BCB / AAA\nA — железо, B — золото, C — кварц."),
            page("RAM 16 GB\nAAA / BCB / AAA\nA — золото\nB — редстоун\nC — алмаз\n\nRAM 32 GB\nAAA / BCB / AAA\nA — золото, B — алмаз, C — изумруд."),
            page("БАЗОВАЯ RAM (2 ШТ.)\\nIRI / IRI\\nI — железный самородок\\nR — редстоун."),
            page("SSD 128 GB\nABA / CDC / ABA\nA — железо\nB — редстоун\nC — кварц\nD — редстоун\n\nSSD 256 GB\nA — железо, B — золото, C — кварц, D — редстоун."),
            page("SSD 512 GB\nABA / CDC / ABA\nA — золото\nB — алмаз\nC — редстоун\nD — редстоун\n\nSSD 1 TB\nA — золото, B — алмаз, C — изумруд, D — редстоун."),
            page("ПРОЦЕССОР\nIRI / RDR / IRI\nI — железный слиток\nR — редстоун\nD — алмаз\n\nМАТЕРИНСКАЯ ПЛАТА\nТот же рецепт: IRI / RDR / IRI."),
            page("БАЗОВАЯ ВИДЕОКАРТА\nIRI / RDR / IRI\nI — железный слиток\nR — редстоун\nD — алмаз\n\nБАЗОВЫЙ SSD\nIII / RDR / III\nI — железо, R — редстоун, D — алмаз."),
            page("КОРПУС ПК\nIII / I·I / III\nI — железный слиток\n\nМОНИТОР\nGGG / IRI / III\nG — стеклянная панель\nI — железный слиток\nR — редстоун."),
            page("БЛОК ПИТАНИЯ\nIII / RCR / III\nI — железный слиток\nR — редстоун\nC — медный слиток\n\nВЕНТИЛЯТОР\n·I· / ICI / ·I·\nI — железо, C — медь."),
            page("КАБЕЛЬ (4 ШТ.)\n·C· / IRI / ·C·\nC — медный слиток\nI — железный самородок\nR — редстоун\n\nРЕДСТОУН-СХЕМА\nIRI / RCR / IRI\nI — железный самородок, R — редстоун, C — медный слиток."),
            page("ТЕРМОПАСТА\nБесформенный рецепт:\nслизневый шарик + редстоун + кварц.\n\nВ этой книге перечислены все рецепты из набора данных Komputer 0.2.1 Alpha Continuation.")
        );
        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        book.set(DataComponents.WRITTEN_BOOK_CONTENT,
            new WrittenBookContent(Filterable.passThrough(BOOK_TITLE), "gpt aliyar", 0, pages, true));
        if (!inventory.add(book)) player.drop(book, false);
    }

    private static Filterable<Component> page(String text) {
        return Filterable.passThrough(Component.literal(text));
    }
}
