package ru.plank.komputer;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(KomputerMod.MOD_ID)
public final class KomputerMod {
    public static final String MOD_ID = "komputer";

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredBlock<Block> PC_CASE = BLOCKS.registerSimpleBlock(
            "pc_case", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(3.0F));
    public static final DeferredBlock<Block> MONITOR = BLOCKS.registerSimpleBlock(
            "monitor", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.0F));

    public static final DeferredItem<BlockItem> PC_CASE_ITEM = ITEMS.registerSimpleBlockItem("pc_case", PC_CASE);
    public static final DeferredItem<BlockItem> MONITOR_ITEM = ITEMS.registerSimpleBlockItem("monitor", MONITOR);

    public static final DeferredItem<Item> CPU = part("cpu");
    public static final DeferredItem<Item> RAM = part("ram");
    public static final DeferredItem<Item> GPU = part("gpu");
    public static final DeferredItem<Item> SSD = part("ssd");
    public static final DeferredItem<Item> POWER_SUPPLY = part("power_supply");
    public static final DeferredItem<Item> MOTHERBOARD = part("motherboard");
    public static final DeferredItem<Item> CABLE = part("cable");
    public static final DeferredItem<Item> REDSTONE_CIRCUIT = part("redstone_circuit");
    public static final DeferredItem<Item> COOLING_FAN = part("cooling_fan");
    public static final DeferredItem<Item> THERMAL_PASTE = part("thermal_paste");

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register(
            "main", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.komputer.main"))
                    .withTabsBefore(CreativeModeTabs.REDSTONE_BLOCKS)
                    .icon(() -> PC_CASE_ITEM.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(PC_CASE_ITEM.get());
                        output.accept(MONITOR_ITEM.get());
                        output.accept(MOTHERBOARD.get());
                        output.accept(CPU.get());
                        output.accept(RAM.get());
                        output.accept(GPU.get());
                        output.accept(SSD.get());
                        output.accept(POWER_SUPPLY.get());
                        output.accept(CABLE.get());
                        output.accept(REDSTONE_CIRCUIT.get());
                        output.accept(COOLING_FAN.get());
                        output.accept(THERMAL_PASTE.get());
                    }).build());

    public KomputerMod(IEventBus modBus) {
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        TABS.register(modBus);
        NeoForge.EVENT_BUS.addListener(KomputerWorldFiles::onServerStarting);
    }

    private static DeferredItem<Item> part(String name) {
        return ITEMS.registerSimpleItem(name);
    }
}
