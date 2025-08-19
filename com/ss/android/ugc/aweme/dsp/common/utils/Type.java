package com.ss.android.ugc.aweme.dsp.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Type[] $VALUES;
    public static final Type NET;
    public static final Type TRANSLATE;
    public String value;

    public static EnumEntries<Type> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }

    static {
        Type type = new Type("NET", 0, "net");
        NET = type;
        Type type2 = new Type("TRANSLATE", 1, "translate");
        TRANSLATE = type2;
        Type[] typeArr = {type, type2};
        $VALUES = typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
    }

    public final void setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    public static Type valueOf(String str) {
        return (Type) Enum.valueOf(Type.class, str);
    }

    public Type(String str, int i, String str2) {
        this.value = str2;
    }
}
