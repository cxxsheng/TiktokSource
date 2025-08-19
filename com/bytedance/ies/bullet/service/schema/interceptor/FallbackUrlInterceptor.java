package com.bytedance.ies.bullet.service.schema.interceptor;

import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;

/* loaded from: classes26.dex */
public final class FallbackUrlInterceptor extends SchemaInterceptor {
    public final String name = "FallbackUrl";

    private final void hookConvert(ISchemaMutableData iSchemaMutableData) {
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public String getName() {
        return this.name;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData r18) {
        /*
            r17 = this;
            java.lang.String r0 = "schemaData"
            r4 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.Map r0 = r4.getQueryItems()
            java.lang.String r3 = "fallback_url"
            java.lang.Object r8 = r0.get(r3)
            java.lang.String r8 = (java.lang.String) r8
            r2 = 1
            if (r8 == 0) goto L7a
            r9 = 35
            r10 = 0
            r12 = 6
            r13 = 0
            r11 = r10
            int r1 = kotlin.text.StringsKt.indexOf$default(r8, r9, r10, r11, r12, r13)
            java.lang.String r7 = "substring(...)"
            r6 = -1
            if (r1 != r6) goto L80
            r9 = r8
        L26:
            java.lang.String r8 = ""
        L28:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r9)
            r1 = 2
            r0 = 0
            r12 = 63
            boolean r0 = kotlin.text.StringsKt.contains$default(r9, r12, r10, r1, r0)
            if (r0 != 0) goto L3a
            r5.append(r12)
        L3a:
            java.lang.String r0 = "&prev_kit_type=LYNX"
            r5.append(r0)
            java.util.Map r1 = r4.getQueryItems()
            java.lang.String r0 = "url"
            java.lang.Object r11 = r1.get(r0)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto L6b
            r15 = 6
            r16 = 0
            r13 = r10
            r14 = r10
            int r1 = kotlin.text.StringsKt.indexOf$default(r11, r12, r13, r14, r15, r16)
            java.lang.String r0 = "&prev_url="
            r5.append(r0)
            if (r1 == r6) goto L64
            java.lang.String r11 = r11.substring(r10, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r7)
        L64:
            java.lang.String r0 = android.net.Uri.encode(r11)
            r5.append(r0)
        L6b:
            r5.append(r8)
            com.bytedance.ies.bullet.service.sdk.param.StringParam r1 = new com.bytedance.ies.bullet.service.sdk.param.StringParam
            java.lang.String r0 = r5.toString()
            r1.<init>(r0)
            r4.addParam(r3, r1, r2)
        L7a:
            r0 = r17
            r0.hookConvert(r4)
            return r2
        L80:
            java.lang.String r9 = r8.substring(r10, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r7)
            if (r1 == r6) goto L26
            int r0 = r8.length()
            java.lang.String r8 = r8.substring(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r7)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.schema.interceptor.FallbackUrlInterceptor.convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData):boolean");
    }
}
