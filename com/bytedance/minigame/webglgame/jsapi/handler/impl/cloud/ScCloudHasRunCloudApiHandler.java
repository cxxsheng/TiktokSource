package com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ScCloudHasRunCloudApiHandler extends AbsSyncApiHandler {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r4) {
        /*
            r3 = this;
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r2 = new com.bytedance.bdp.appbase.base.entity.SandboxJsonObject
            r2.<init>()
            com.minigame.merge.miniapp.cloudminigame.base.IBatManManger r0 = X.C489900J2z.LIZ()
            if (r0 == 0) goto L25
            boolean r1 = r0.LJFF()
            r0 = 1
            if (r1 != r0) goto L25
        L17:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "is_run_cloud_game"
            r2.put(r0, r1)
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r3.buildOkResult(r2)
            return r0
        L25:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud.ScCloudHasRunCloudApiHandler.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScCloudHasRunCloudApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
