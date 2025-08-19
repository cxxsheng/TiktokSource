package com.bytedance.squirtle.security.logbook;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class SetConfigQuery {
    public static final /* synthetic */ SetConfigQuery[] $VALUES;
    public static final SetConfigQuery AcceptableSchema;

    static {
        SetConfigQuery setConfigQuery = new SetConfigQuery();
        AcceptableSchema = setConfigQuery;
        $VALUES = new SetConfigQuery[]{setConfigQuery};
    }

    public static SetConfigQuery valueOf(String str) {
        return (SetConfigQuery) Enum.valueOf(SetConfigQuery.class, str);
    }

    public static SetConfigQuery[] values() {
        return (SetConfigQuery[]) $VALUES.clone();
    }
}
