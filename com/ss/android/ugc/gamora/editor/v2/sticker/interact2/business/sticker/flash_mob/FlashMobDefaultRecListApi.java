package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C2306101F8j;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public interface FlashMobDefaultRecListApi extends InterfaceC383470Ety {
    void mJ0(Function1 function1);

    MutableLiveData rS();

    public static final class FlashMobRecList {
        public final List<C2306101F8j> LIZ;
        public final FlashMobRecType LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FlashMobRecList) {
                return CheckNpe.checkEqual(((FlashMobRecList) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("FlashMobDefaultRecListApi$FlashMobRecList:%s,%s", LIZ());
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class FlashMobRecType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ FlashMobRecType[] $VALUES;
            public static final FlashMobRecType CONFIG_REC;
            public static final FlashMobRecType DEFAULT_REC;
            public static final FlashMobRecType FRAME_REC;

            public static EnumEntries<FlashMobRecType> getEntries() {
                return $ENTRIES;
            }

            public static FlashMobRecType[] values() {
                return (FlashMobRecType[]) $VALUES.clone();
            }

            static {
                FlashMobRecType flashMobRecType = new FlashMobRecType("FRAME_REC", 0);
                FRAME_REC = flashMobRecType;
                FlashMobRecType flashMobRecType2 = new FlashMobRecType("DEFAULT_REC", 1);
                DEFAULT_REC = flashMobRecType2;
                FlashMobRecType flashMobRecType3 = new FlashMobRecType("CONFIG_REC", 2);
                CONFIG_REC = flashMobRecType3;
                FlashMobRecType[] flashMobRecTypeArr = {flashMobRecType, flashMobRecType2, flashMobRecType3};
                $VALUES = flashMobRecTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(flashMobRecTypeArr);
            }

            public static FlashMobRecType valueOf(String str) {
                return (FlashMobRecType) Enum.valueOf(FlashMobRecType.class, str);
            }

            public FlashMobRecType(String str, int i) {
            }
        }

        public FlashMobRecList(List<C2306101F8j> list, FlashMobRecType type) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(type, "type");
            this.LIZ = list;
            this.LIZIZ = type;
        }
    }
}
