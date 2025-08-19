package com.bytedance.ies.bullet.service.schema;

/* loaded from: classes26.dex */
public interface ISchemaInterceptor {
    boolean convert(ISchemaMutableData iSchemaMutableData);

    String errorMessage();

    String getName();
}
