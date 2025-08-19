package com.ss.android.ugc.aweme.ml.video.channel.repository.params;

import X.C1B44;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PullType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PullType[] $VALUES;
    public static final PullType BOTTOM_TAB;
    public static final PullType CHANNELED_PRELOAD;
    public static final PullType CLICK_BACK_REFRESH;
    public static final C1B44 Companion;
    public static final PullType EXPIRED;
    public static final PullType FIRST_DID_REFRESH;
    public static final PullType FIRST_INSTALL_FIRST_REQUEST;
    public static final PullType FIRST_PAGE_PRELOAD;
    public static final PullType FIRST_REQUEST;
    public static final PullType FIRST_REQUEST_INNER;
    public static final PullType FIRST_REQUEST_LANDSCAPE;
    public static final PullType LOAD_INSERT;

    @Deprecated(message = "不要再使用", replaceWith = @ReplaceWith(expression = "LOAD_MORE_OUTER、LOAD_MORE_INNER、LOAD_MORE_LANDSCAPE", imports = {}))
    public static final PullType LOAD_MORE;
    public static final PullType LOAD_MORE_INNER;
    public static final PullType LOAD_MORE_LANDSCAPE;
    public static final PullType LOAD_MORE_OUTER;
    public static final PullType LOGIN_CHANGE;
    public static final PullType NO_DID_PRELOAD;
    public static final PullType PERSONAL_RECOMMEND_CHANGE;

    @Deprecated(message = "不要再使用")
    public static final PullType PRELOAD;
    public static final PullType PRELOAD_INNER;
    public static final PullType PRELOAD_LANDSCAPE;
    public static final PullType REFRESH;
    public static final PullType REFRESH_UG_JUMP;
    public static final PullType TEEN_MODE_CHANGE;
    public static final PullType TOP_TAB;
    public final String value;

    public static EnumEntries<PullType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PullType[] values() {
        return (PullType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v54, types: [X.1B44] */
    static {
        PullType pullType = new PullType("FIRST_REQUEST", 0, "0");
        FIRST_REQUEST = pullType;
        PullType pullType2 = new PullType("REFRESH", 1, "31");
        REFRESH = pullType2;
        PullType pullType3 = new PullType("LOAD_MORE", 2, "2");
        LOAD_MORE = pullType3;
        PullType pullType4 = new PullType("FIRST_INSTALL_FIRST_REQUEST", 3, "4");
        FIRST_INSTALL_FIRST_REQUEST = pullType4;
        PullType pullType5 = new PullType("PRELOAD", 4, "8");
        PRELOAD = pullType5;
        PullType pullType6 = new PullType("PRELOAD_INNER", 5, "20");
        PRELOAD_INNER = pullType6;
        PullType pullType7 = new PullType("PRELOAD_LANDSCAPE", 6, "21");
        PRELOAD_LANDSCAPE = pullType7;
        PullType pullType8 = new PullType("FIRST_PAGE_PRELOAD", 7, "24");
        FIRST_PAGE_PRELOAD = pullType8;
        PullType pullType9 = new PullType("NO_DID_PRELOAD", 8, "46");
        NO_DID_PRELOAD = pullType9;
        PullType pullType10 = new PullType("LOAD_INSERT", 9, "26");
        LOAD_INSERT = pullType10;
        PullType pullType11 = new PullType("FIRST_DID_REFRESH", 10, "27");
        FIRST_DID_REFRESH = pullType11;
        PullType pullType12 = new PullType("TOP_TAB", 11, "29");
        TOP_TAB = pullType12;
        PullType pullType13 = new PullType("BOTTOM_TAB", 12, "30");
        BOTTOM_TAB = pullType13;
        PullType pullType14 = new PullType("LOGIN_CHANGE", 13, "32");
        LOGIN_CHANGE = pullType14;
        PullType pullType15 = new PullType("EXPIRED", 14, "33");
        EXPIRED = pullType15;
        PullType pullType16 = new PullType("LOAD_MORE_OUTER", 15, "34");
        LOAD_MORE_OUTER = pullType16;
        PullType pullType17 = new PullType("LOAD_MORE_INNER", 16, "35");
        LOAD_MORE_INNER = pullType17;
        PullType pullType18 = new PullType("LOAD_MORE_LANDSCAPE", 17, "36");
        LOAD_MORE_LANDSCAPE = pullType18;
        PullType pullType19 = new PullType("FIRST_REQUEST_INNER", 18, "37");
        FIRST_REQUEST_INNER = pullType19;
        PullType pullType20 = new PullType("FIRST_REQUEST_LANDSCAPE", 19, "38");
        FIRST_REQUEST_LANDSCAPE = pullType20;
        PullType pullType21 = new PullType("TEEN_MODE_CHANGE", 20, "39");
        TEEN_MODE_CHANGE = pullType21;
        PullType pullType22 = new PullType("PERSONAL_RECOMMEND_CHANGE", 21, "40");
        PERSONAL_RECOMMEND_CHANGE = pullType22;
        PullType pullType23 = new PullType("REFRESH_UG_JUMP", 22, "43");
        REFRESH_UG_JUMP = pullType23;
        PullType pullType24 = new PullType("CHANNELED_PRELOAD", 23, "45");
        CHANNELED_PRELOAD = pullType24;
        PullType pullType25 = new PullType("CLICK_BACK_REFRESH", 24, "47");
        CLICK_BACK_REFRESH = pullType25;
        PullType[] pullTypeArr = {pullType, pullType2, pullType3, pullType4, pullType5, pullType6, pullType7, pullType8, pullType9, pullType10, pullType11, pullType12, pullType13, pullType14, pullType15, pullType16, pullType17, pullType18, pullType19, pullType20, pullType21, pullType22, pullType23, pullType24, pullType25};
        $VALUES = pullTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pullTypeArr);
        Companion = new Object() { // from class: X.1B44
        };
    }

    public static PullType valueOf(String str) {
        return (PullType) Enum.valueOf(PullType.class, str);
    }

    public PullType(String str, int i, String str2) {
        this.value = str2;
    }
}
