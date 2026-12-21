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
    private static final String BOOK_TITLE = "NVIDIA recipes";
    private KomputerBooks() {}

    public static void onPlayerLogin(PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        var inventory = player.getInventory();
        boolean alreadyHasGuide = false;
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            WrittenBookContent content = inventory.getItem(slot).get(DataComponents.WRITTEN_BOOK_CONTENT);
            if (content != null && BOOK_TITLE.equals(content.title().raw())) {
                alreadyHasGuide = true;
                break;
            }
        }
        if (alreadyHasGuide) return;

        List<Filterable<Component>> pages = List.of(
            page("NVIDIA recipes\n\nKomputer Alpha 0.2.0\n\nКнига рецептов компьютерных деталей. Собирай ПК из компонентов и выбирай их мощность."),
            page("ВИДЕОКАРТЫ\n\n2 GB — железо + редстоун + лазурит.\n4 GB — железо + редстоун + алмаз.\n8 GB — золото + редстоун + алмаз.\n16 GB — золото + алмазы + изумруды."),
            page("ОПЕРАТИВНАЯ ПАМЯТЬ\n\n4 GB — железо + редстоун + кварц.\n8 GB — железо + золото + кварц.\n16 GB — золото + редстоун + алмаз.\n32 GB — золото + алмазы + изумруды."),
            page("SSD НАКОПИТЕЛИ\n\n128 GB — железо + редстоун + кварц.\n256 GB — железо + золото + кварц.\n512 GB — золото + алмаз + редстоун.\n1 TB — золото + алмазы + изумруды."),
            page("ДРУГИЕ ДЕТАЛИ\n\nПроцессор, материнская плата, корпус, монитор, блок питания, кабель и редстоун-схема создаются на верстаке. Вентилятор и термопаста относятся к охлаждению."),
            page("ПРИМЕЧАНИЕ\n\nВ этой Alpha-сборке добавлены варианты объёма и 3D-модели предметов. Полная сборка ПК, установка компонентов и расчёт производительности будут развиваться в следующих версиях.")
        );
        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        book.set(DataComponents.WRITTEN_BOOK_CONTENT,
            new WrittenBookContent(Filterable.passThrough(BOOK_TITLE), "Aliyar team", 0, pages, true));
        if (!player.getInventory().add(book)) player.drop(book, false);
    }

    private static Filterable<Component> page(String text) {
        return Filterable.passThrough(Component.literal(text));
    }
}
