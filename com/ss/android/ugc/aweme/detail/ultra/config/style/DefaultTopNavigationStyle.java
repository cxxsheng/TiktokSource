package com.ss.android.ugc.aweme.detail.ultra.config.style;

import X.C0LOW;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultTopNavigationStyle implements C0LOW {
    public final String LIZ;
    public final SearchEntranceStyle LIZIZ;

    public DefaultTopNavigationStyle() {
        this(null, null, 3);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SearchEntranceStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SearchEntranceStyle[] $VALUES;
        public static final SearchEntranceStyle BAR;
        public static final SearchEntranceStyle ICON;
        public static final SearchEntranceStyle NONE;

        public static EnumEntries<SearchEntranceStyle> getEntries() {
            return $ENTRIES;
        }

        public static SearchEntranceStyle[] values() {
            return (SearchEntranceStyle[]) $VALUES.clone();
        }

        static {
            SearchEntranceStyle searchEntranceStyle = new SearchEntranceStyle("NONE", 0);
            NONE = searchEntranceStyle;
            SearchEntranceStyle searchEntranceStyle2 = new SearchEntranceStyle("ICON", 1);
            ICON = searchEntranceStyle2;
            SearchEntranceStyle searchEntranceStyle3 = new SearchEntranceStyle("BAR", 2);
            BAR = searchEntranceStyle3;
            SearchEntranceStyle[] searchEntranceStyleArr = {searchEntranceStyle, searchEntranceStyle2, searchEntranceStyle3};
            $VALUES = searchEntranceStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(searchEntranceStyleArr);
        }

        public static SearchEntranceStyle valueOf(String str) {
            return (SearchEntranceStyle) Enum.valueOf(SearchEntranceStyle.class, str);
        }

        public SearchEntranceStyle(String str, int i) {
        }
    }

    public DefaultTopNavigationStyle(String title, SearchEntranceStyle searchEntranceStyle, int i) {
        title = (i & 1) != 0 ? "" : title;
        searchEntranceStyle = (i & 2) != 0 ? SearchEntranceStyle.ICON : searchEntranceStyle;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(searchEntranceStyle, "searchEntranceStyle");
        this.LIZ = title;
        this.LIZIZ = searchEntranceStyle;
    }
}
