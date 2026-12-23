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
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredBlock<Block> PC_CASE = BLOCKS.registerSimpleBlock("pc_case", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(3.0F));
    public static final DeferredBlock<Block> MONITOR = BLOCKS.registerSimpleBlock("monitor", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.0F));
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
    public static final DeferredItem<Item> DOUBLE_FAN = part("double_fan");
    public static final DeferredItem<Item> TRIPLE_FAN = part("triple_fan");
    public static final DeferredItem<Item> THERMAL_PASTE = part("thermal_paste");

    public static final DeferredItem<Item> GPU_2GB = part("gpu_2gb");
    public static final DeferredItem<Item> GPU_4GB = part("gpu_4gb");
    public static final DeferredItem<Item> GPU_8GB = part("gpu_8gb");
    public static final DeferredItem<Item> GPU_16GB = part("gpu_16gb");
    public static final DeferredItem<Item> RAM_4GB = part("ram_4gb");
    public static final DeferredItem<Item> RAM_8GB = part("ram_8gb");
    public static final DeferredItem<Item> RAM_16GB = part("ram_16gb");
    public static final DeferredItem<Item> RAM_32GB = part("ram_32gb");
    public static final DeferredItem<Item> SSD_128GB = part("ssd_128gb");
    public static final DeferredItem<Item> SSD_256GB = part("ssd_256gb");
    public static final DeferredItem<Item> SSD_512GB = part("ssd_512gb");
    public static final DeferredItem<Item> SSD_1TB = part("ssd_1tb");

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("main", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.komputer.main"))
        .withTabsBefore(CreativeModeTabs.REDSTONE_BLOCKS)
        .icon(() -> PC_CASE_ITEM.get().getDefaultInstance())
        .displayItems((parameters, output) -> {
            output.accept(PC_CASE_ITEM.get()); output.accept(MONITOR_ITEM.get());
            output.accept(MOTHERBOARD.get()); output.accept(CPU.get());
            output.accept(RAM.get()); output.accept(RAM_4GB.get()); output.accept(RAM_8GB.get());
            output.accept(RAM_16GB.get()); output.accept(RAM_32GB.get());
            output.accept(GPU.get()); output.accept(GPU_2GB.get()); output.accept(GPU_4GB.get());
            output.accept(GPU_8GB.get()); output.accept(GPU_16GB.get());
            output.accept(SSD.get()); output.accept(SSD_128GB.get()); output.accept(SSD_256GB.get());
            output.accept(SSD_512GB.get()); output.accept(SSD_1TB.get());
            output.accept(POWER_SUPPLY.get()); output.accept(CABLE.get()); output.accept(REDSTONE_CIRCUIT.get());
            output.accept(COOLING_FAN.get()); output.accept(DOUBLE_FAN.get()); output.accept(TRIPLE_FAN.get()); output.accept(THERMAL_PASTE.get());
        }).build());

    public KomputerMod(IEventBus modBus) {
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        TABS.register(modBus);
        NeoForge.EVENT_BUS.addListener(KomputerWorldFiles::onServerStarting);
        NeoForge.EVENT_BUS.addListener(KomputerBooks::onPlayerLogin);
    }

    private static DeferredItem<Item> part(String name) { return ITEMS.registerSimpleItem(name); }
}
