package com.bytedance.minigame.merge.cpapi.impl.handler.storage;

import X.AbstractC1802730wu4;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ApiInnerGetStorageHandler extends AbstractC1802730wu4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiInnerGetStorageHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    @Override // X.AbstractC1802730wu4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(X.C1802740wu5 r6, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r7) {
        /*
            r5 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getContext()
            java.lang.Class<com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService> r0 = com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService.class
            com.bytedance.bdp.appbase.context.service.ContextService r4 = r1.getService(r0)
            com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService r4 = (com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService) r4
            java.lang.String r0 = r6.LIZIZ
            java.lang.String r3 = "paramParser.key"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r0 = r0.length()
            if (r0 != 0) goto L2f
            java.lang.String r0 = "key"
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r5.buildMissingParam(r0)
            java.lang.String r0 = "buildMissingParam(\"key\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L2f:
            java.lang.String r2 = r6.LIZJ
            int r1 = r2.hashCode()
            r0 = -677662361(0xffffffffd79bb167, float:-3.42372479E14)
            if (r1 == r0) goto L6e
            r0 = 3599307(0x36ebcb, float:5.043703E-39)
            if (r1 != r0) goto L86
            java.lang.String r0 = "user"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L86
            com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService$StorageType r1 = com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService.StorageType.InnerUser
        L4a:
            java.lang.String r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageResult r1 = r4.getStorage(r0, r1)
            boolean r0 = r1.isSuccess()
            if (r0 == 0) goto L79
            X.0wu6 r3 = new X.0wu6
            r3.<init>()
            java.lang.String r2 = r1.data
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r1 = r3.LIZ
            java.lang.String r0 = "data"
            r1.put(r0, r2)
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = r3.LIZ
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r5.buildOkResult(r0)
            return r1
        L6e:
            java.lang.String r0 = "forever"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L86
            com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService$StorageType r1 = com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService.StorageType.InnerPermanent
            goto L4a
        L79:
            java.lang.String r0 = r6.LIZIZ
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r5.buildDataNotFound(r0)
            java.lang.String r0 = "{\n                buildD…Parser.key)\n            }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L86:
            java.lang.String r0 = r6.LIZJ
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r5.buildInvalidParam(r0)
            java.lang.String r0 = "buildInvalidParam(paramParser.cacheType)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiInnerGetStorageHandler.handleApi(X.0wu5, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
    }
}
