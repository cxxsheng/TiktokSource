package com.bytedance.bdp.appbase.route.contextservice.entity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class OpenSchemaError {
    public static final /* synthetic */ OpenSchemaError[] $VALUES;
    public static final OpenSchemaError HOST_CANNOT_OPEN_SCHEMA;

    public static OpenSchemaError valueOf(String str) {
        return (OpenSchemaError) Enum.valueOf(OpenSchemaError.class, str);
    }

    public static OpenSchemaError[] values() {
        return (OpenSchemaError[]) $VALUES.clone();
    }

    static {
        OpenSchemaError openSchemaError = new OpenSchemaError();
        HOST_CANNOT_OPEN_SCHEMA = openSchemaError;
        $VALUES = new OpenSchemaError[]{openSchemaError};
    }
}
