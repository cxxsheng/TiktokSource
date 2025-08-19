package com.ss.android.ugc.aweme.tools.infini.applytemplate.async;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcAsyncTemplateEnterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcAsyncTemplateEnterType[] $VALUES;
    public static final AigcAsyncTemplateEnterType AI_PROCESS;
    public static final AigcAsyncTemplateEnterType LONG_CONNECT;
    public static final AigcAsyncTemplateEnterType QUERY;
    public final int value;

    public static EnumEntries<AigcAsyncTemplateEnterType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AigcAsyncTemplateEnterType[] values() {
        return (AigcAsyncTemplateEnterType[]) $VALUES.clone();
    }

    static {
        AigcAsyncTemplateEnterType aigcAsyncTemplateEnterType = new AigcAsyncTemplateEnterType("AI_PROCESS", 0, 1);
        AI_PROCESS = aigcAsyncTemplateEnterType;
        AigcAsyncTemplateEnterType aigcAsyncTemplateEnterType2 = new AigcAsyncTemplateEnterType("QUERY", 1, 2);
        QUERY = aigcAsyncTemplateEnterType2;
        AigcAsyncTemplateEnterType aigcAsyncTemplateEnterType3 = new AigcAsyncTemplateEnterType("LONG_CONNECT", 2, 3);
        LONG_CONNECT = aigcAsyncTemplateEnterType3;
        AigcAsyncTemplateEnterType[] aigcAsyncTemplateEnterTypeArr = {aigcAsyncTemplateEnterType, aigcAsyncTemplateEnterType2, aigcAsyncTemplateEnterType3};
        $VALUES = aigcAsyncTemplateEnterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcAsyncTemplateEnterTypeArr);
    }

    public static AigcAsyncTemplateEnterType valueOf(String str) {
        return (AigcAsyncTemplateEnterType) Enum.valueOf(AigcAsyncTemplateEnterType.class, str);
    }

    public AigcAsyncTemplateEnterType(String str, int i, int i2) {
        this.value = i2;
    }
}
