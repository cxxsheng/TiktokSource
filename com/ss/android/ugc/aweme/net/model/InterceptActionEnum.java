package com.ss.android.ugc.aweme.net.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class InterceptActionEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterceptActionEnum[] $VALUES;
    public static final InterceptActionEnum CONTINUE;
    public static final InterceptActionEnum DROP;
    public static final InterceptActionEnum EXCEPTION;
    public static final InterceptActionEnum INTERCEPT;

    public static EnumEntries<InterceptActionEnum> getEntries() {
        return $ENTRIES;
    }

    public static InterceptActionEnum[] values() {
        return (InterceptActionEnum[]) $VALUES.clone();
    }

    static {
        InterceptActionEnum interceptActionEnum = new InterceptActionEnum("INTERCEPT", 0);
        INTERCEPT = interceptActionEnum;
        InterceptActionEnum interceptActionEnum2 = new InterceptActionEnum("CONTINUE", 1);
        CONTINUE = interceptActionEnum2;
        InterceptActionEnum interceptActionEnum3 = new InterceptActionEnum("DROP", 2);
        DROP = interceptActionEnum3;
        InterceptActionEnum interceptActionEnum4 = new InterceptActionEnum("EXCEPTION", 3);
        EXCEPTION = interceptActionEnum4;
        InterceptActionEnum[] interceptActionEnumArr = {interceptActionEnum, interceptActionEnum2, interceptActionEnum3, interceptActionEnum4};
        $VALUES = interceptActionEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interceptActionEnumArr);
    }

    public static InterceptActionEnum valueOf(String str) {
        return (InterceptActionEnum) Enum.valueOf(InterceptActionEnum.class, str);
    }

    public InterceptActionEnum(String str, int i) {
    }
}
