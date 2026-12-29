package ru.underground.mod;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;

@Mod(UndergroundMod.MODID)
public class UndergroundMod {
    public static final String MODID = "underground";
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Fictional production inputs: deliberately invented, with no real-world chemical equivalents.
    public static final DeferredItem<Item> GLOW_SPORE = item("glow_spore");
    public static final DeferredItem<Item> SYNTHETIC_RESIN = item("synthetic_resin");
    public static final DeferredItem<Item> SEALED_SOLVENT = item("sealed_solvent");
    public static final DeferredItem<Item> CULTURE_POWDER = item("culture_powder");
    public static final DeferredItem<Item> EMPTY_POUCH = item("empty_pouch");
    public static final DeferredItem<Item> CANNABIS_SEEDS = item("cannabis_seeds");
    public static final DeferredItem<Item> HARVEST_BUNDLE = item("harvest_bundle");

    public static final DeferredItem<Item> CANNABIS = drug("cannabis", MobEffects.MOVEMENT_SLOWDOWN, 0, MobEffects.CONFUSION, 0, 20*25);
    public static final DeferredItem<Item> COCAINE = drug("cocaine", MobEffects.MOVEMENT_SPEED, 1, MobEffects.HUNGER, 0, 20*35);
    public static final DeferredItem<Item> CRACK = drug("crack", MobEffects.MOVEMENT_SPEED, 2, MobEffects.CONFUSION, 0, 20*25);
    public static final DeferredItem<Item> METH = drug("methamphetamine", MobEffects.MOVEMENT_SPEED, 2, MobEffects.DIG_SPEED, 1, 20*45);
    public static final DeferredItem<Item> AMPHETAMINE = drug("amphetamine", MobEffects.MOVEMENT_SPEED, 1, MobEffects.HUNGER, 1, 20*35);
    public static final DeferredItem<Item> MDMA = drug("mdma", MobEffects.CONFUSION, 0, MobEffects.MOVEMENT_SPEED, 0, 20*30);
    public static final DeferredItem<Item> HEROIN = drug("heroin", MobEffects.MOVEMENT_SLOWDOWN, 2, MobEffects.WEAKNESS, 0, 20*40);
    public static final DeferredItem<Item> MORPHINE = drug("morphine", MobEffects.MOVEMENT_SLOWDOWN, 1, MobEffects.WEAKNESS, 0, 20*30);
    public static final DeferredItem<Item> FENTANYL = drug("fentanyl", MobEffects.MOVEMENT_SLOWDOWN, 3, MobEffects.WEAKNESS, 1, 20*30);
    public static final DeferredItem<Item> LSD = drug("lsd", MobEffects.CONFUSION, 1, MobEffects.MOVEMENT_SPEED, 0, 20*60);
    public static final DeferredItem<Item> PSILOCYBIN = drug("psilocybin", MobEffects.CONFUSION, 0, MobEffects.JUMP, 0, 20*45);
    public static final DeferredItem<Item> KETAMINE = drug("ketamine", MobEffects.MOVEMENT_SLOWDOWN, 1, MobEffects.CONFUSION, 1, 20*35);
    public static final DeferredItem<Item> PCP = drug("pcp", MobEffects.CONFUSION, 1, MobEffects.DAMAGE_RESISTANCE, 0, 20*30);
    public static final DeferredItem<Item> MESCALINE = drug("mescaline", MobEffects.CONFUSION, 0, MobEffects.JUMP, 0, 20*50);
    public static final DeferredItem<Item> GHB = drug("ghb", MobEffects.MOVEMENT_SLOWDOWN, 1, MobEffects.WEAKNESS, 0, 20*30);
    public static final DeferredItem<Item> BENZODIAZEPINES = drug("benzodiazepines", MobEffects.MOVEMENT_SLOWDOWN, 1, MobEffects.WEAKNESS, 0, 20*40);

    public static final DeferredBlock<Block> LAB_TABLE = block("lab_table", MapColor.COLOR_GRAY);
    public static final DeferredBlock<Block> STORAGE_BARREL = block("storage_barrel", MapColor.WOOD);
    public static final DeferredBlock<Block> PACKING_STATION = block("packing_station", MapColor.COLOR_BROWN);
    public static final DeferredBlock<Block> GROW_TRAY = block("grow_tray", MapColor.PLANT);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("main", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.underground.main"))
        .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
        .icon(() -> CANNABIS.get().getDefaultInstance())
        .displayItems((params, output) -> {
            output.accept(GLOW_SPORE.get()); output.accept(SYNTHETIC_RESIN.get()); output.accept(SEALED_SOLVENT.get());
            output.accept(CULTURE_POWDER.get()); output.accept(EMPTY_POUCH.get()); output.accept(CANNABIS_SEEDS.get()); output.accept(HARVEST_BUNDLE.get());
            output.accept(CANNABIS.get()); output.accept(COCAINE.get()); output.accept(CRACK.get()); output.accept(METH.get());
            output.accept(AMPHETAMINE.get()); output.accept(MDMA.get()); output.accept(HEROIN.get()); output.accept(MORPHINE.get());
            output.accept(FENTANYL.get()); output.accept(LSD.get()); output.accept(PSILOCYBIN.get()); output.accept(KETAMINE.get());
            output.accept(PCP.get()); output.accept(MESCALINE.get()); output.accept(GHB.get()); output.accept(BENZODIAZEPINES.get());
            output.accept(LAB_TABLE.get()); output.accept(STORAGE_BARREL.get()); output.accept(PACKING_STATION.get()); output.accept(GROW_TRAY.get());
        }).build());

    public UndergroundMod(IEventBus bus) {
        ITEMS.register(bus); BLOCKS.register(bus); TABS.register(bus);
    }

    private static DeferredItem<Item> item(String id) { return ITEMS.registerSimpleItem(id, new Item.Properties()); }
    private static DeferredItem<Item> drug(String id, Holder<net.minecraft.world.effect.MobEffect> effect1, int amp1,
                                            Holder<net.minecraft.world.effect.MobEffect> effect2, int amp2, int duration) {
        return ITEMS.register(id, () -> new DrugItem(new Item.Properties().stacksTo(16), effect1, amp1, effect2, amp2, duration));
    }
    private static DeferredBlock<Block> block(String id, MapColor color) {
        DeferredBlock<Block> b = BLOCKS.registerSimpleBlock(id, BlockBehaviour.Properties.of().mapColor(color).strength(2.0f));
        ITEMS.register(id, () -> new BlockItem(b.get(), new Item.Properties()));
        return b;
    }

    public static class DrugItem extends Item {
        private final Holder<net.minecraft.world.effect.MobEffect> first, second;
        private final int firstAmp, secondAmp, duration;
        public DrugItem(Properties properties, Holder<net.minecraft.world.effect.MobEffect> first, int firstAmp,
                        Holder<net.minecraft.world.effect.MobEffect> second, int secondAmp, int duration) {
            super(properties.food(new net.minecraft.world.food.FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).alwaysEdible().build()));
            this.first=first; this.firstAmp=firstAmp; this.second=second; this.secondAmp=secondAmp; this.duration=duration;
        }
        @Override public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
            ItemStack result = super.finishUsingItem(stack, level, entity);
            if (!level.isClientSide) {
                entity.addEffect(new MobEffectInstance(first, duration, firstAmp));
                entity.addEffect(new MobEffectInstance(second, duration, secondAmp));
                // Abstract game-only adverse effect: no real dosage or pharmacology simulation.
                entity.addEffect(new MobEffectInstance(MobEffects.HUNGER, 20*12, 0));
            }
            return result;
        }
    }
}
