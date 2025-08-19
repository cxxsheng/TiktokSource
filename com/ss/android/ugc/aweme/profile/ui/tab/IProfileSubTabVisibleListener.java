package com.ss.android.ugc.aweme.profile.ui.tab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes33.dex */
public interface IProfileSubTabVisibleListener {
    void Bf(boolean z, VisibleChangeType visibleChangeType);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes32.dex */
    public static final class VisibleChangeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VisibleChangeType[] $VALUES;
        public static final VisibleChangeType PARENT_PAGE_CHANGE;
        public static final VisibleChangeType PARENT_SWITCH_CHANGE;
        public static final VisibleChangeType PARENT_TAB_SWITCH_CHANGE;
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
            VisibleChangeType visibleChangeType2 = new VisibleChangeType("PARENT_TAB_SWITCH_CHANGE", 1, 1);
            PARENT_TAB_SWITCH_CHANGE = visibleChangeType2;
            VisibleChangeType visibleChangeType3 = new VisibleChangeType("PARENT_SWITCH_CHANGE", 2, 2);
            PARENT_SWITCH_CHANGE = visibleChangeType3;
            VisibleChangeType visibleChangeType4 = new VisibleChangeType("PARENT_PAGE_CHANGE", 3, 3);
            PARENT_PAGE_CHANGE = visibleChangeType4;
            VisibleChangeType[] visibleChangeTypeArr = {visibleChangeType, visibleChangeType2, visibleChangeType3, visibleChangeType4};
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
}
