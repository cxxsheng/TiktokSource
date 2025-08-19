package com.bytedance.bdp.bdpbase.service.schema;

/* loaded from: classes4.dex */
public enum SchemaActionEnum {
    ENCODE_SCHEMA(1),
    CHECK_SCHEMA(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    SchemaActionEnum(int i) {
        this.value = i;
    }
}
