package com.ss.android.ugc.aweme.ad.settings;

import X.C1549480qJb;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class TypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TypeEnum[] $VALUES;
    public static final C1549480qJb Companion;
    public final int type;
    public static final TypeEnum START_WITH = new TypeEnum("START_WITH", 0, 0);
    public static final TypeEnum CONTAINS = new TypeEnum("CONTAINS", 1, 1);
    public static final TypeEnum REGEX_MATCHES = new TypeEnum("REGEX_MATCHES", 2, 2);
    public static final TypeEnum REGEX_CONTAINS_MATCH_IN = new TypeEnum("REGEX_CONTAINS_MATCH_IN", 3, 3);
    public static final TypeEnum EQUAL = new TypeEnum("EQUAL", 4, 4);

    public static final /* synthetic */ TypeEnum[] $values() {
        return new TypeEnum[]{START_WITH, CONTAINS, REGEX_MATCHES, REGEX_CONTAINS_MATCH_IN, EQUAL};
    }

    public static EnumEntries<TypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TypeEnum[] values() {
        return (TypeEnum[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0qJb] */
    static {
        TypeEnum[] typeEnumArr$values = $values();
        $VALUES = typeEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(typeEnumArr$values);
        Companion = new Object() { // from class: X.0qJb
        };
    }

    public static TypeEnum valueOf(String str) {
        return (TypeEnum) Enum.valueOf(TypeEnum.class, str);
    }

    @JvmStatic
    public static final boolean isRegex(int i) {
        Companion.getClass();
        if (i != REGEX_MATCHES.getType() && i != REGEX_CONTAINS_MATCH_IN.getType()) {
            return false;
        }
        return true;
    }

    public TypeEnum(String str, int i, int i2) {
        this.type = i2;
    }
}
