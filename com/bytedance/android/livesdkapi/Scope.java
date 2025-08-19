package com.bytedance.android.livesdkapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class Scope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scope[] $VALUES;
    public static final Scope BOTH;
    public static final Scope EXTERNAL;
    public static final Scope INTERNAL;

    public static EnumEntries<Scope> getEntries() {
        return $ENTRIES;
    }

    public static Scope[] values() {
        return (Scope[]) $VALUES.clone();
    }

    static {
        Scope scope = new Scope("EXTERNAL", 0);
        EXTERNAL = scope;
        Scope scope2 = new Scope("INTERNAL", 1);
        INTERNAL = scope2;
        Scope scope3 = new Scope("BOTH", 2);
        BOTH = scope3;
        Scope[] scopeArr = {scope, scope2, scope3};
        $VALUES = scopeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scopeArr);
    }

    public static Scope valueOf(String str) {
        return (Scope) Enum.valueOf(Scope.class, str);
    }

    public Scope(String str, int i) {
    }
}
