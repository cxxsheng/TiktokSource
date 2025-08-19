package com.ss.android.ugc.aweme.feed.panel;

import X.C2002807mB;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class TabChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabChangeType[] $VALUES;
    public static final TabChangeType BottomChange;
    public static final C2002807mB Companion;
    public static final TabChangeType TopChange;
    public static final TabChangeType UNKNOWN;
    public static final TabChangeType XTabChange;
    public static final Lazy<Map<String, TabChangeType>> map$delegate;
    public final String value;

    public static EnumEntries<TabChangeType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TabChangeType[] values() {
        return (TabChangeType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.07mB] */
    static {
        TabChangeType tabChangeType = new TabChangeType("UNKNOWN", 0, "unknown");
        UNKNOWN = tabChangeType;
        TabChangeType tabChangeType2 = new TabChangeType("TopChange", 1, "TopChange");
        TopChange = tabChangeType2;
        TabChangeType tabChangeType3 = new TabChangeType("BottomChange", 2, "BottomChange");
        BottomChange = tabChangeType3;
        TabChangeType tabChangeType4 = new TabChangeType("XTabChange", 3, "XTabChange");
        XTabChange = tabChangeType4;
        TabChangeType[] tabChangeTypeArr = {tabChangeType, tabChangeType2, tabChangeType3, tabChangeType4};
        $VALUES = tabChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabChangeTypeArr);
        Companion = new Object() { // from class: X.07mB
        };
        map$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(394));
    }

    public static TabChangeType valueOf(String str) {
        return (TabChangeType) Enum.valueOf(TabChangeType.class, str);
    }

    public TabChangeType(String str, int i, String str2) {
        this.value = str2;
    }
}
