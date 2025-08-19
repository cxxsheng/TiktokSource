package com.bytedance.minigame.merge.cpapi.impl.handler.ad;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* loaded from: classes4.dex */
public class OperateGamePanelApiHandler extends AbsGameAsyncApiHandler {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r1.equals("show") == false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r6) {
        /*
            r5 = this;
            com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel r3 = new com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = r6.getJsonParams()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "cp"
            r3.<init>(r1, r0)
            boolean r0 = r3.isDataIllegal
            java.lang.String r4 = "operation is illegal"
            if (r0 == 0) goto L19
            r5.callbackInternalError(r4)
            return
        L19:
            java.lang.String r1 = r3.operation
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case 3202370: goto L2b;
                case 3529469: goto L35;
                case 1557372922: goto L3e;
                default: goto L25;
            }
        L25:
            java.lang.String r0 = "error"
            r5.callJsBack(r6, r0, r4)
            return
        L2b:
            java.lang.String r0 = "hide"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L25
            r0 = 0
            goto L47
        L35:
            java.lang.String r0 = "show"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L5f
            goto L25
        L3e:
            java.lang.String r0 = "destroy"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L25
            r0 = 2
        L47:
            r2 = 0
            switch(r0) {
                case 0: goto L4c;
                case 1: goto L5f;
                case 2: goto L78;
                default: goto L4b;
            }
        L4b:
            goto L25
        L4c:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getContext()
            java.lang.Class<com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService> r0 = com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService r0 = (com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService) r0
            r0.hideRecommendGame(r2)
            r5.callbackOk()
            return
        L5f:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getContext()
            java.lang.Class<com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService> r0 = com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService.class
            com.bytedance.bdp.appbase.context.service.ContextService r2 = r1.getService(r0)
            com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService r2 = (com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService) r2
            java.lang.String r1 = r3.getRecommendType()
            com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateGamePanelApiHandler$1 r0 = new com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateGamePanelApiHandler$1
            r0.<init>()
            r2.showRecommendGame(r1, r3, r0)
            return
        L78:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getContext()
            java.lang.Class<com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService> r0 = com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService r0 = (com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService) r0
            r0.destroyRecommendGame(r2)
            r5.callbackOk()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateGamePanelApiHandler.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }

    public OperateGamePanelApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public void callJsBack(ApiInvokeInfo apiInvokeInfo, String str, String str2) {
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("state", str);
        if (str2 != null) {
            sandboxJsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        }
        apiInvokeInfo.getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.create(getCurrentApiRuntime(), "onGridGamePanelStateChange", new BdpCpApiInvokeParam(sandboxJsonObject)).build());
    }
}
