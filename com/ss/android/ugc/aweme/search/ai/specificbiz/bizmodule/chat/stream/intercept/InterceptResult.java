package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class InterceptResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterceptResult[] $VALUES;
    public static final InterceptResult Drop;
    public static final InterceptResult Intercepted;
    public static final InterceptResult PassThrough;
    public static final InterceptResult Pending;

    public static EnumEntries<InterceptResult> getEntries() {
        return $ENTRIES;
    }

    public static InterceptResult[] values() {
        return (InterceptResult[]) $VALUES.clone();
    }

    static {
        InterceptResult interceptResult = new InterceptResult("Drop", 0);
        Drop = interceptResult;
        InterceptResult interceptResult2 = new InterceptResult("PassThrough", 1);
        PassThrough = interceptResult2;
        InterceptResult interceptResult3 = new InterceptResult("Pending", 2);
        Pending = interceptResult3;
        InterceptResult interceptResult4 = new InterceptResult("Intercepted", 3);
        Intercepted = interceptResult4;
        InterceptResult[] interceptResultArr = {interceptResult, interceptResult2, interceptResult3, interceptResult4};
        $VALUES = interceptResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interceptResultArr);
    }

    public static InterceptResult valueOf(String str) {
        return (InterceptResult) Enum.valueOf(InterceptResult.class, str);
    }

    public InterceptResult(String str, int i) {
    }
}
