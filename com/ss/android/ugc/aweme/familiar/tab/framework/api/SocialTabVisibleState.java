package com.ss.android.ugc.aweme.familiar.tab.framework.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SocialTabVisibleState {
    public final boolean LIZ;
    public final VisibleChangeType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SocialTabVisibleState) {
            return CheckNpe.checkEqual(((SocialTabVisibleState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialTabVisibleState:%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class VisibleChangeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VisibleChangeType[] $VALUES;
        public static final VisibleChangeType PARENT_PAGE_CHANGE;
        public static final VisibleChangeType PARENT_SWITCH_CHANGE;
        public static final VisibleChangeType TAB_SWITCH_CHANGE;
        public final int value;

        public static EnumEntries<VisibleChangeType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static VisibleChangeType[] values() {
            return (VisibleChangeType[]) $VALUES.clone();
        }

        static {
            VisibleChangeType visibleChangeType = new VisibleChangeType("TAB_SWITCH_CHANGE", 0, 0);
            TAB_SWITCH_CHANGE = visibleChangeType;
            VisibleChangeType visibleChangeType2 = new VisibleChangeType("PARENT_SWITCH_CHANGE", 1, 1);
            PARENT_SWITCH_CHANGE = visibleChangeType2;
            VisibleChangeType visibleChangeType3 = new VisibleChangeType("PARENT_PAGE_CHANGE", 2, 2);
            PARENT_PAGE_CHANGE = visibleChangeType3;
            VisibleChangeType[] visibleChangeTypeArr = {visibleChangeType, visibleChangeType2, visibleChangeType3};
            $VALUES = visibleChangeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(visibleChangeTypeArr);
        }

        public static VisibleChangeType valueOf(String str) {
            return (VisibleChangeType) Enum.valueOf(VisibleChangeType.class, str);
        }

        public VisibleChangeType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public SocialTabVisibleState(boolean z, VisibleChangeType reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = z;
        this.LIZIZ = reason;
    }
}
