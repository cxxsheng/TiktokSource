package com.bytedance.pitaya.api.bean;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PTYNativeService implements ReflectionCall {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PTYNativeService[] $VALUES;
    public static final PTYNativeService Normal = new PTYNativeService("Normal", 0);
    public static final PTYNativeService Porn = new PTYNativeService("Porn", 1);

    public static final /* synthetic */ PTYNativeService[] $values() {
        return new PTYNativeService[]{Normal, Porn};
    }

    public static EnumEntries<PTYNativeService> getEntries() {
        return $ENTRIES;
    }

    public static PTYNativeService[] values() {
        return (PTYNativeService[]) $VALUES.clone();
    }

    static {
        PTYNativeService[] pTYNativeServiceArr$values = $values();
        $VALUES = pTYNativeServiceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pTYNativeServiceArr$values);
    }

    public static PTYNativeService valueOf(String str) {
        return (PTYNativeService) Enum.valueOf(PTYNativeService.class, str);
    }

    public PTYNativeService(String str, int i) {
    }
}
