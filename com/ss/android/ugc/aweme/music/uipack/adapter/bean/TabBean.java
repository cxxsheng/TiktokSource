package com.ss.android.ugc.aweme.music.uipack.adapter.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes44.dex */
public final class TabBean {
    public TabItem LIZ = TabItem.RECOMMEND;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class TabItem {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabItem[] $VALUES;
        public static final TabItem COLLECTION;
        public static final TabItem LOCAL;
        public static final TabItem RECOMMEND;

        public static EnumEntries<TabItem> getEntries() {
            return $ENTRIES;
        }

        public static TabItem[] values() {
            return (TabItem[]) $VALUES.clone();
        }

        static {
            TabItem tabItem = new TabItem("RECOMMEND", 0);
            RECOMMEND = tabItem;
            TabItem tabItem2 = new TabItem("COLLECTION", 1);
            COLLECTION = tabItem2;
            TabItem tabItem3 = new TabItem("LOCAL", 2);
            LOCAL = tabItem3;
            TabItem[] tabItemArr = {tabItem, tabItem2, tabItem3};
            $VALUES = tabItemArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabItemArr);
        }

        public static TabItem valueOf(String str) {
            return (TabItem) Enum.valueOf(TabItem.class, str);
        }

        public TabItem(String str, int i) {
        }
    }

    public final boolean LIZ() {
        if (this.LIZ == TabItem.COLLECTION) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ == TabItem.RECOMMEND) {
            return true;
        }
        return false;
    }
}
