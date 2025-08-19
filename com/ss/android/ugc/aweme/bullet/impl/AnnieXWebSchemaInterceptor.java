package com.ss.android.ugc.aweme.bullet.impl;

import android.net.Uri;
import com.bytedance.ies.bullet.secure.HybridSecureUtil;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.ss.android.common.applog.AppLog;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class AnnieXWebSchemaInterceptor extends SchemaInterceptor {
    public final String name = "AnnieXWeb";

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public String getName() {
        return this.name;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public boolean convert(ISchemaMutableData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Boolean value = new BooleanParam(schemaData, "append_common_params", null).getValue();
        if (value != null && value.booleanValue()) {
            value.booleanValue();
            StringBuilder sb = new StringBuilder(schemaData.getOriginUrl().toString());
            Lazy lazy = HybridSecureUtil.LIZ;
            if (HybridSecureUtil.LIZ(schemaData.getOriginUrl())) {
                AppLog.appendCommonParams(sb, false);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri uri = Uri.parse(StringsKt__StringsKt.trim((CharSequence) string).toString());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            schemaData.LIZIZ(uri);
            return true;
        }
        return true;
    }
}
