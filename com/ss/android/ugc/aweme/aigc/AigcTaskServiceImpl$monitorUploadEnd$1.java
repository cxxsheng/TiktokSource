package com.ss.android.ugc.aweme.aigc;

import X.C0GK2;
import com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes2.dex */
public final class AigcTaskServiceImpl$monitorUploadEnd$1 extends Lambda implements Function1<C0GK2, Unit> {
    public final /* synthetic */ int $errorCode;
    public final /* synthetic */ List<String> $filePath;
    public final /* synthetic */ int $isPreload;
    public final /* synthetic */ AigcRequestOptions $requestOptions;
    public final /* synthetic */ int $status;
    public final /* synthetic */ AigcTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcTaskServiceImpl$monitorUploadEnd$1(AigcTaskServiceImpl aigcTaskServiceImpl, List<String> list, int i, int i2, int i3, AigcRequestOptions aigcRequestOptions) {
        super(1);
        this.this$0 = aigcTaskServiceImpl;
        this.$filePath = list;
        this.$errorCode = i;
        this.$status = i2;
        this.$isPreload = i3;
        this.$requestOptions = aigcRequestOptions;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C0GK2 r6) {
        /*
            r5 = this;
            X.0GK2 r6 = (X.C0GK2) r6
            java.lang.String r0 = "$this$stepEndAndReport"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitorParamProvidersKt.LIZJ(r6)
            com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl r0 = r5.this$0
            java.util.List<java.lang.String> r4 = r5.$filePath
            r0.getClass()
            if (r4 == 0) goto L19
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L4e
        L19:
            r0 = 1
            r1 = 0
            if (r0 == 0) goto L4e
        L1e:
            java.lang.String r0 = "file_size_KB"
            r6.param(r0, r1)
            java.lang.String r1 = "error_code"
            int r0 = r5.$errorCode
            r6.param(r1, r0)
            java.lang.String r1 = "status"
            int r0 = r5.$status
            r6.param(r1, r0)
            java.lang.String r1 = "is_preload"
            int r0 = r5.$isPreload
            r6.param(r1, r0)
            com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions r0 = r5.$requestOptions
            if (r0 == 0) goto L4b
            kotlin.jvm.functions.Function0<java.lang.String> r0 = r0.LIZIZ
            if (r0 == 0) goto L4b
            java.lang.Object r1 = r0.invoke()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "request_background_state"
            r6.param(r0, r1)
        L4b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4e:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r4.iterator()
        L5d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L80
            long r0 = r1.length()
        L78:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.add(r0)
            goto L5d
        L80:
            r0 = 0
            goto L78
        L83:
            java.util.Iterator r4 = r3.iterator()
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lbd
            java.lang.Object r1 = r4.next()
        L91:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lad
            java.lang.Object r0 = r4.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            java.lang.Number r1 = (java.lang.Number) r1
            long r0 = r1.longValue()
            long r0 = r0 + r2
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto L91
        Lad:
            java.lang.Number r1 = (java.lang.Number) r1
            long r0 = r1.longValue()
            double r2 = (double) r0
            r0 = 4652218415073722368(0x4090000000000000, double:1024.0)
            double r2 = r2 / r0
            long r1 = java.lang.Math.round(r2)
            goto L1e
        Lbd:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Empty collection can't be reduced."
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$monitorUploadEnd$1.invoke(java.lang.Object):java.lang.Object");
    }
}
