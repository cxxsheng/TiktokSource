package com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateModalWebviewStateApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OperateModalWebviewStateApiHandler extends AbsOperateModalWebviewStateApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateModalWebviewStateApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateModalWebviewStateApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateModalWebviewStateApiHandler.ParamParser r7, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r8) throws java.lang.NumberFormatException {
        /*
            r6 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r5 = com.bytedance.bdp.appbase.service.protocol.inner.InnerService.INVALID_WEB_VIEW_ID
            java.lang.String r1 = r7.id     // Catch: java.lang.NumberFormatException -> L18
            java.lang.String r0 = "paramParser.id"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.NumberFormatException -> L18
            int r5 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L18
            goto L24
        L18:
            r4 = move-exception
            java.lang.String r3 = "java/lang/NumberFormatException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.mi.me.cp.im.ha.inn3.mod11.ope90"
            java.lang.String r0 = "hapi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L24:
            java.lang.Integer r0 = r7.show
            if (r0 == 0) goto L48
            int r0 = r0.intValue()
            r3 = 1
            if (r0 != r3) goto L48
        L2f:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getContext()
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.inner.InnerService> r0 = com.bytedance.bdp.appbase.service.protocol.inner.InnerService.class
            com.bytedance.bdp.appbase.context.service.ContextService r2 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.inner.InnerService r2 = (com.bytedance.bdp.appbase.service.protocol.inner.InnerService) r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.OperateModalWebviewStateApiHandler$handleApi$1 r0 = new com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.OperateModalWebviewStateApiHandler$handleApi$1
            r0.<init>()
            r2.operateModalWebViewShowState(r1, r3, r0)
            return
        L48:
            r3 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.OperateModalWebviewStateApiHandler.handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateModalWebviewStateApiHandler$ParamParser, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
