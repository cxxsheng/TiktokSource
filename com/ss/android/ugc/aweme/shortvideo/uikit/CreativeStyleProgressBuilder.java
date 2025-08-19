package com.ss.android.ugc.aweme.shortvideo.uikit;

import X.C1883160yzn;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CreativeStyleProgressBuilder {
    public final C1883160yzn LIZ = new C1883160yzn(0);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CancelType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CancelType[] $VALUES;
        public static final CancelType GONE;
        public static final CancelType VISIBLE;
        public static final CancelType VISIBLE_AFTER_15S;
        public static final CancelType VISIBLE_AFTER_5S;

        public static EnumEntries<CancelType> getEntries() {
            return $ENTRIES;
        }

        public static CancelType[] values() {
            return (CancelType[]) $VALUES.clone();
        }

        static {
            CancelType cancelType = new CancelType("GONE", 0);
            GONE = cancelType;
            CancelType cancelType2 = new CancelType("VISIBLE", 1);
            VISIBLE = cancelType2;
            CancelType cancelType3 = new CancelType("VISIBLE_AFTER_5S", 2);
            VISIBLE_AFTER_5S = cancelType3;
            CancelType cancelType4 = new CancelType("VISIBLE_AFTER_15S", 3);
            VISIBLE_AFTER_15S = cancelType4;
            CancelType[] cancelTypeArr = {cancelType, cancelType2, cancelType3, cancelType4};
            $VALUES = cancelTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cancelTypeArr);
        }

        public static CancelType valueOf(String str) {
            return (CancelType) Enum.valueOf(CancelType.class, str);
        }

        public CancelType(String str, int i) {
        }
    }

    public final void LIZ(CancelType cancelViewVisibleType) {
        Intrinsics.checkNotNullParameter(cancelViewVisibleType, "cancelViewVisibleType");
        C1883160yzn c1883160yzn = this.LIZ;
        c1883160yzn.getClass();
        c1883160yzn.LIZ = cancelViewVisibleType;
    }
}
