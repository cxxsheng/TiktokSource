package com.ss.android.ugc.aweme.publishcheck.publicationexamine;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS4S2110000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublicationExamineMob {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BlockType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BlockType[] $VALUES;
        public static final BlockType CountOver;
        public static final BlockType Private;
        public static final BlockType Shop;
        public static final BlockType StarAtlas;
        public final int mobType;

        public static EnumEntries<BlockType> getEntries() {
            return $ENTRIES;
        }

        public final int getMobType() {
            return this.mobType;
        }

        public static BlockType[] values() {
            return (BlockType[]) $VALUES.clone();
        }

        static {
            BlockType blockType = new BlockType("CountOver", 0, 1);
            CountOver = blockType;
            BlockType blockType2 = new BlockType("Shop", 1, 2);
            Shop = blockType2;
            BlockType blockType3 = new BlockType("Private", 2, 3);
            Private = blockType3;
            BlockType blockType4 = new BlockType("StarAtlas", 3, 4);
            StarAtlas = blockType4;
            BlockType[] blockTypeArr = {blockType, blockType2, blockType3, blockType4};
            $VALUES = blockTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(blockTypeArr);
        }

        public static BlockType valueOf(String str) {
            return (BlockType) Enum.valueOf(BlockType.class, str);
        }

        public BlockType(String str, int i, int i2) {
            this.mobType = i2;
        }
    }

    public static void LIZ(EventMapBuilder builder, BaseShortVideoContext editModel) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        PublicationExamineController.LIZ.getClass();
        PublicationExamineConfig publicationExamineConfigLJFF = PublicationExamineController.LJFF();
        if (publicationExamineConfigLJFF != null && PublicationExamineController.LJIIIIZZ(editModel, publicationExamineConfigLJFF)) {
            builder.appendParam("type", publicationExamineConfigLJFF.getItemType());
        }
    }

    public static void LIZJ(BaseShortVideoContext baseShortVideoContext, PublicationExamineConfig config, BlockType blockType) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(blockType, "blockType");
        CreativeMonitorExperiment.LJII("item_check_privacy_toast_show", new ALambdaS241S0300000_18(baseShortVideoContext, config, blockType, 19));
    }

    public static void LIZIZ(String str, PublicationExamineConfig publicationExamineConfig, String errorMsg, boolean z) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("item_check_cancel_failed", new ALambdaS4S2110000_18(str, publicationExamineConfig, errorMsg, z, 1));
    }
}
