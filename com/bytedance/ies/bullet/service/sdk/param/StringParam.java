package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class StringParam extends Param<String> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        return getValue();
    }

    public StringParam(String str) {
        super(str);
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final String stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StringParam(ISchemaData data, String key, String str) {
        this(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, str);
    }
}
