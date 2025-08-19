package com.bytedance.squirtle.security.logbook;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class StringConfigQuery {
    public static final /* synthetic */ StringConfigQuery[] $VALUES;
    public static final StringConfigQuery PNSReferKey;

    static {
        StringConfigQuery stringConfigQuery = new StringConfigQuery();
        PNSReferKey = stringConfigQuery;
        $VALUES = new StringConfigQuery[]{stringConfigQuery};
    }

    public static StringConfigQuery valueOf(String str) {
        return (StringConfigQuery) Enum.valueOf(StringConfigQuery.class, str);
    }

    public static StringConfigQuery[] values() {
        return (StringConfigQuery[]) $VALUES.clone();
    }
}
