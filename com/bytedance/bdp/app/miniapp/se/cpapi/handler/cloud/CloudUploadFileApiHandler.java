package com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud;

import X.AbstractC2228831C5e;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CloudUploadFileApiHandler extends AbstractC2228831C5e {
    public final String LIZIZ;
    public final Lazy LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudUploadFileApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CloudUploadFileApiHandler";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 212));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003d  */
    @Override // X.AbstractC2228831C5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C2228851C5g r8, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r9) {
        /*
            r7 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r3 = r7.LIZIZ
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "envId: "
            r4.<init>(r0)
            java.lang.String r0 = r8.LIZIZ
            r4.append(r0)
            java.lang.String r6 = ", "
            r4.append(r6)
            java.lang.Integer r5 = r8.LJFF
            if (r5 == 0) goto L3d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "downloadTaskId: "
            r1.append(r0)
            int r0 = r5.intValue()
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L3f
        L3d:
            java.lang.String r0 = ""
        L3f:
            r4.append(r0)
            java.lang.String r0 = "cloudPath: "
            r4.append(r0)
            java.lang.String r0 = r8.LIZJ
            r4.append(r0)
            java.lang.String r0 = ", filePath: "
            r4.append(r0)
            java.lang.String r0 = r8.LIZLLL
            r4.append(r0)
            java.lang.String r0 = ", timeout: "
            r4.append(r0)
            java.lang.Long r0 = r8.LJ
            long r0 = r0.longValue()
            r4.append(r0)
            java.lang.String r1 = r4.toString()
            r0 = 0
            r2[r0] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r2)
            com.bytedance.bdp.appbase.base.bdptask.BdpTask$TaskType r2 = com.bytedance.bdp.appbase.base.bdptask.BdpTask.TaskType.IO
            kotlin.jvm.internal.ALambdaS320S0300000_47 r1 = new kotlin.jvm.internal.ALambdaS320S0300000_47
            r0 = 9
            r1.<init>(r7, r8, r9, r0)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudUploadFileApiHandler.LIZ(X.1C5g, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
