package com.bytedance.minigame.merge.cpapi.impl.handler.storage;

import X.AbstractC1802710wu2;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ApiInnerSetStorageHandler extends AbstractC1802710wu2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiInnerSetStorageHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    @Override // X.AbstractC1802710wu2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(X.C1802720wu3 r8, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r9) {
        /*
            r7 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = r8.LIZIZ
            java.lang.String r3 = "paramParser.key"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r0 = r0.length()
            r6 = 1
            if (r0 != 0) goto L24
            java.lang.String r0 = "key"
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildMissingParam(r0)
            java.lang.String r0 = "buildMissingParam(\"key\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L24:
            java.lang.String r1 = r8.LIZLLL
            java.lang.String r0 = "paramParser.cacheType"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length()
            if (r0 != 0) goto L3d
            java.lang.String r0 = "cacheType"
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildMissingParam(r0)
            java.lang.String r0 = "buildMissingParam(\"cacheType\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L3d:
            java.lang.String r2 = r8.LIZLLL
            int r1 = r2.hashCode()
            r0 = -677662361(0xffffffffd79bb167, float:-3.42372479E14)
            if (r1 == r0) goto L82
            r0 = 3599307(0x36ebcb, float:5.043703E-39)
            if (r1 != r0) goto Lb3
            java.lang.String r0 = "user"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb3
            com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService$StorageType r5 = com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService.StorageType.InnerUser
        L58:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.getContext()
            java.lang.Class<com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService> r0 = com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService.class
            com.bytedance.bdp.appbase.context.service.ContextService r4 = r1.getService(r0)
            com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService r4 = (com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService) r4
            java.lang.String r2 = r8.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.lang.String r1 = r8.LIZJ
            java.lang.String r0 = "paramParser.data"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r3 = ""
            com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.BaseStorageResult r2 = r4.setStorage(r2, r1, r3, r5)
            boolean r0 = r2.isSuccess()
            if (r0 == 0) goto L8d
            r0 = 0
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler.buildOkResult$default(r7, r0, r6, r0)
            return r1
        L82:
            java.lang.String r0 = "forever"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb3
            com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService$StorageType r5 = com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService.StorageType.InnerPermanent
            goto L58
        L8d:
            int r1 = r2.getErrorType()
            r0 = 2
            if (r1 == r0) goto Lae
            r0 = 3
            if (r1 == r0) goto La2
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildSetStorageFail()
        L9b:
            java.lang.String r0 = "{\n                when (…          }\n            }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        La2:
            java.lang.String r0 = r2.getExtraInfo()
            if (r0 == 0) goto La9
            r3 = r0
        La9:
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildExceedWholeLimit(r3)
            goto L9b
        Lae:
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildExceedItemLimit()
            goto L9b
        Lb3:
            java.lang.String r0 = r8.LIZLLL
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildInvalidParam(r0)
            java.lang.String r0 = "buildInvalidParam(paramParser.cacheType)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiInnerSetStorageHandler.handleApi(X.0wu3, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
    }
}
