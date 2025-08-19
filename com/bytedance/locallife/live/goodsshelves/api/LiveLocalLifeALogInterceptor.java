package com.bytedance.locallife.live.goodsshelves.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LiveLocalLifeALogInterceptor implements Interceptor {
    public static final List<String> a = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/data/life/live/agg/card/detail/", "/data/life/live/pack_life_component/", "/data/life/live/preview/pack_life_component/"});

    public final String LIZ(TypedOutput typedOutput) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (typedOutput == null) {
                return "";
            }
            typedOutput.writeTo(byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "buffer.toByteArray()");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            return new String(byteArray, UTF_8);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.api.liv203", "botstr", "java/io/IOException", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r11) {
        /*
            r10 = this;
            java.lang.String r5 = ""
            java.lang.String r7 = "url"
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.bytedance.retrofit2.client.Request r9 = r11.request()
            java.lang.String r8 = r9.getPath()
            java.lang.String r6 = r9.getUrl()
            java.util.List<java.lang.String> r4 = com.bytedance.locallife.live.goodsshelves.api.LiveLocalLifeALogInterceptor.a     // Catch: java.lang.Throwable -> Lbe
            boolean r0 = r4.contains(r8)     // Catch: java.lang.Throwable -> Lbe
            if (r0 == 0) goto L46
            java.lang.String r1 = r9.getMethod()     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = "POST"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> Lbe
            if (r0 == 0) goto L4f
            com.bytedance.retrofit2.mime.TypedOutput r0 = r9.getBody()     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r3 = r10.LIZ(r0)     // Catch: java.lang.Throwable -> Lbe
        L31:
            java.lang.String r2 = "request_start"
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lbe
            r1.<init>()     // Catch: java.lang.Throwable -> Lbe
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)     // Catch: java.lang.Throwable -> Lbe
            r1.put(r7, r6)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = "params"
            r1.put(r0, r3)     // Catch: java.lang.Throwable -> Lbe
            X.C2322351Foc.LIZ(r2, r1)     // Catch: java.lang.Throwable -> Lbe
        L46:
            com.bytedance.retrofit2.SsResponse r9 = r11.proceed(r9)     // Catch: java.lang.Throwable -> Lbe
            boolean r1 = r4.contains(r8)     // Catch: java.lang.Throwable -> Lbe
            goto L51
        L4f:
            r3 = r5
            goto L31
        L51:
            java.lang.String r0 = "response"
            if (r1 != 0) goto L59
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)     // Catch: java.lang.Throwable -> Lbe
            return r9
        L59:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r8 = "x-tt-logid"
            r4 = 0
            java.util.List r0 = r9.headers()     // Catch: java.lang.Throwable -> Lbe
            if (r0 == 0) goto L8e
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> Lbe
        L69:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> Lbe
            if (r0 == 0) goto L8a
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> Lbe
            r0 = r2
            com.bytedance.retrofit2.client.Header r0 = (com.bytedance.retrofit2.client.Header) r0     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> Lbe
            r0 = 1
            boolean r0 = kotlin.text.StringsKt.equals(r8, r1, r0)     // Catch: java.lang.Throwable -> Lbe
            if (r0 == 0) goto L69
        L81:
            com.bytedance.retrofit2.client.Header r2 = (com.bytedance.retrofit2.client.Header) r2     // Catch: java.lang.Throwable -> Lbe
            if (r2 == 0) goto L8e
            java.lang.String r1 = r2.getValue()     // Catch: java.lang.Throwable -> Lbe
            goto L8c
        L8a:
            r2 = r4
            goto L81
        L8c:
            if (r1 != 0) goto L8f
        L8e:
            r1 = r5
        L8f:
            int r8 = r9.code()     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r4 = r9.message()     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r3 = "request_end"
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lbe
            r2.<init>()     // Catch: java.lang.Throwable -> Lbe
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)     // Catch: java.lang.Throwable -> Lbe
            r2.put(r7, r6)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = "log_id"
            r2.put(r0, r1)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = "status_code"
            java.lang.String r0 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> Lbe
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = "status_msg"
            if (r4 != 0) goto Lb7
            r4 = r5
        Lb7:
            r2.put(r0, r4)     // Catch: java.lang.Throwable -> Lbe
            X.C2322351Foc.LIZ(r3, r2)     // Catch: java.lang.Throwable -> Lbe
            return r9
        Lbe:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.l.goo1.api.liv203"
            java.lang.String r2 = "int"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            r1.put(r7, r6)
            java.lang.String r0 = r4.getMessage()
            if (r0 == 0) goto Ldc
            r5 = r0
        Ldc:
            java.lang.String r0 = "error_msg"
            r1.put(r0, r5)
            java.lang.String r0 = "request_error"
            X.C2322351Foc.LIZ(r0, r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.api.LiveLocalLifeALogInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }
}
