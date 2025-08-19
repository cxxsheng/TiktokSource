package com.bytedance.android.shopping.store.tabkit.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Type[] $VALUES;
    public static final Type ACTIVITY;
    public static final Type FRAGMENT;

    public static EnumEntries<Type> getEntries() {
        return $ENTRIES;
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }

    static {
        Type type = new Type("ACTIVITY", 0);
        ACTIVITY = type;
        Type type2 = new Type("FRAGMENT", 1);
        FRAGMENT = type2;
        Type[] typeArr = {type, type2};
        $VALUES = typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
    }

    public static Type valueOf(String str) {
        return (Type) Enum.valueOf(Type.class, str);
    }

    public Type(String str, int i) {
    }
}
