package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.schema;

import android.net.Uri;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class TTPayAnnieSchemaInterceptor extends SchemaInterceptor {
    public final String LIZ = "caijing";

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final String getName() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final boolean convert(ISchemaMutableData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        schemaData.addParam("cj_open_time", new StringParam(String.valueOf(System.currentTimeMillis())), false);
        Boolean value = new BooleanParam(schemaData, "cj_enable_popup_event", null).getValue();
        if (value != null) {
            schemaData.addParam("cj_enable_lifecycle_event", new BooleanParam(Boolean.valueOf(value.booleanValue())), false);
        }
        String value2 = new StringParam(schemaData, "cj_popup_session_id", null).getValue();
        if (value2 != null) {
            schemaData.addParam("cj_session_id", new StringParam(value2), false);
        }
        String value3 = new StringParam(schemaData, "ttpay_annie_query", null).getValue();
        if (value3 == null || StringsKt__StringsKt.isBlank(value3)) {
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry<String, String> entry : schemaData.getQueryItems().entrySet()) {
                if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), "cj_", false, 2, null) && entry.getValue() != null) {
                    builder.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            String encodedQuery = builder.build().getEncodedQuery();
            if (encodedQuery != null && (!StringsKt__StringsKt.isBlank(encodedQuery))) {
                schemaData.addParam("ttpay_annie_query", new StringParam(encodedQuery), false);
            }
        }
        return true;
    }
}
