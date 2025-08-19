package com.ss.android.ugc.aweme.juggle.ability.cloudpile;

import X.InterfaceC20279714Gq;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class VideoAreaAdjustActionInfo implements InterfaceC20279714Gq {
    public final AdjustType LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC20279714Gq
    public final int getActionType() {
        return this.LIZIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class AdjustType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AdjustType[] $VALUES;
        public static final AdjustType DOWN;
        public static final AdjustType MID;
        public static final AdjustType NO_ACTION;
        public static final AdjustType UP;

        public static EnumEntries<AdjustType> getEntries() {
            return $ENTRIES;
        }

        public static AdjustType[] values() {
            return (AdjustType[]) $VALUES.clone();
        }

        static {
            AdjustType adjustType = new AdjustType("MID", 0);
            MID = adjustType;
            AdjustType adjustType2 = new AdjustType("UP", 1);
            UP = adjustType2;
            AdjustType adjustType3 = new AdjustType("DOWN", 2);
            DOWN = adjustType3;
            AdjustType adjustType4 = new AdjustType("NO_ACTION", 3);
            NO_ACTION = adjustType4;
            AdjustType[] adjustTypeArr = {adjustType, adjustType2, adjustType3, adjustType4};
            $VALUES = adjustTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(adjustTypeArr);
        }

        public static AdjustType valueOf(String str) {
            return (AdjustType) Enum.valueOf(AdjustType.class, str);
        }

        public AdjustType(String str, int i) {
        }
    }

    public VideoAreaAdjustActionInfo(AdjustType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = 3;
    }
}
