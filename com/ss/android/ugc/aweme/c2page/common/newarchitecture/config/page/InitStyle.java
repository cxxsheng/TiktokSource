package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class InitStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InitStyle[] $VALUES;
    public static final InitStyle LOADING;
    public static final InitStyle NONE;
    public static final InitStyle SKELETON;

    public static EnumEntries<InitStyle> getEntries() {
        return $ENTRIES;
    }

    public static InitStyle[] values() {
        return (InitStyle[]) $VALUES.clone();
    }

    static {
        InitStyle initStyle = new InitStyle("SKELETON", 0);
        SKELETON = initStyle;
        InitStyle initStyle2 = new InitStyle("LOADING", 1);
        LOADING = initStyle2;
        InitStyle initStyle3 = new InitStyle("NONE", 2);
        NONE = initStyle3;
        InitStyle[] initStyleArr = {initStyle, initStyle2, initStyle3};
        $VALUES = initStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(initStyleArr);
    }

    public static InitStyle valueOf(String str) {
        return (InitStyle) Enum.valueOf(InitStyle.class, str);
    }

    public InitStyle(String str, int i) {
    }
}
