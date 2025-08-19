package com.ss.android.ugc.aweme.net.model;

import X.C1I5C;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class ScopeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScopeEnum[] $VALUES;
    public static final C1I5C Companion;
    public final int scope;
    public static final ScopeEnum ALL = new ScopeEnum("ALL", 0, 0);
    public static final ScopeEnum LOCAL_TEST = new ScopeEnum("LOCAL_TEST", 1, 1);
    public static final ScopeEnum IN_HOUSE = new ScopeEnum("IN_HOUSE", 2, 2);
    public static final ScopeEnum OFFLINE = new ScopeEnum("OFFLINE", 3, 3);
    public static final ScopeEnum ONLINE = new ScopeEnum("ONLINE", 4, 4);

    public static final /* synthetic */ ScopeEnum[] $values() {
        return new ScopeEnum[]{ALL, LOCAL_TEST, IN_HOUSE, OFFLINE, ONLINE};
    }

    public static EnumEntries<ScopeEnum> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final boolean isValidScope(String str, int i) {
        Companion.getClass();
        return C1I5C.LIZ(str, i);
    }

    public final int getScope() {
        return this.scope;
    }

    public static ScopeEnum[] values() {
        return (ScopeEnum[]) $VALUES.clone();
    }

    static {
        ScopeEnum[] scopeEnumArr$values = $values();
        $VALUES = scopeEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(scopeEnumArr$values);
        Companion = new C1I5C();
    }

    public static ScopeEnum valueOf(String str) {
        return (ScopeEnum) Enum.valueOf(ScopeEnum.class, str);
    }

    public ScopeEnum(String str, int i, int i2) {
        this.scope = i2;
    }
}
