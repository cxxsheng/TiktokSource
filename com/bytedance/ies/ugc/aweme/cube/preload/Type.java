package com.bytedance.ies.ugc.aweme.cube.preload;

import X.C537880KwR;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Type[] $VALUES;
    public static final C537880KwR Companion;
    public static final Type DownloadIfNotExist;
    public static final Type ForceUpdate;
    public static final Type FromLocal;

    public static EnumEntries<Type> getEntries() {
        return $ENTRIES;
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0KwR] */
    static {
        Type type = new Type("FromLocal", 0);
        FromLocal = type;
        Type type2 = new Type("ForceUpdate", 1);
        ForceUpdate = type2;
        Type type3 = new Type("DownloadIfNotExist", 2);
        DownloadIfNotExist = type3;
        Type[] typeArr = {type, type2, type3};
        $VALUES = typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        Companion = new Object() { // from class: X.0KwR
        };
    }

    public static Type valueOf(String str) {
        return (Type) Enum.valueOf(Type.class, str);
    }

    public Type(String str, int i) {
    }
}
