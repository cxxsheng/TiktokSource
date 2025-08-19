package com.bytedance.minigame.merge.cpapi.impl.handler.adInteration;

import X.C1C63;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel;
import com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* loaded from: classes4.dex */
public class OperateGridGamePanel extends AbsGameAsyncApiHandler {
    public final int APP_NOT_SUPPORT_ERROR;
    public final int APP_NOT_SUPPORT_SERVICE_ERROR;
    public final int FETCH_GAME_LIST_ERROR;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (r2.equals("show") == false) goto L15;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d1  */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r14) {
        /*
            r13 = this;
            com.bytedance.minigame.merge.cpapi.impl.handler.entity.GridGamePanelModel r1 = new com.bytedance.minigame.merge.cpapi.impl.handler.entity.GridGamePanelModel
            r5 = r13
            com.bytedance.bdp.appbase.context.BdpAppContext r3 = r5.getContext()
            r6 = r14
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = r6.getJsonParams()
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "cp"
            r1.<init>(r3, r2, r0)
            java.lang.String r0 = "mgl_grid_game_panel_config"
            org.json.JSONObject r2 = X.C472780IZd.LIZIZ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3 = 0
            if (r2 == 0) goto L2a
            java.lang.String r0 = "disable_grid_game_panel"
            boolean r0 = r2.optBoolean(r0, r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L2a:
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L54
            com.bytedance.minigame.merge.cpapi.impl.handler.adInteration.OperateGridGamePanel$1 r0 = new com.bytedance.minigame.merge.cpapi.impl.handler.adInteration.OperateGridGamePanel$1
            r0.<init>()
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.runOnMain(r0)
            r4 = 10302(0x283e, float:1.4436E-41)
            java.lang.String r3 = "I"
            java.lang.String r2 = "In the gray scale experiment, the user will not display"
            r0 = 81
            r5.callbackFail(r2, r4, r0, r3)
            java.lang.String r7 = "error"
            java.lang.String r8 = "In the gray scale experiment, the user will not display"
            r9 = 0
            int r10 = r1.operateId
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.lang.String r12 = "I"
            r5.callJsBack(r6, r7, r8, r9, r10, r11, r12)
            return
        L54:
            boolean r0 = r1.isDataIllegal
            if (r0 == 0) goto L5e
            java.lang.String r0 = "operation is illegal"
            r5.callbackInternalError(r0)
            return
        L5e:
            java.lang.String r2 = r1.operation
            r2.getClass()
            int r0 = r2.hashCode()
            switch(r0) {
                case 3202370: goto L81;
                case 3529469: goto L8a;
                case 1557372922: goto L93;
                default: goto L6a;
            }
        L6a:
            r3 = -1
        L6b:
            r9 = 0
            switch(r3) {
                case 0: goto L9d;
                case 1: goto Ld1;
                case 2: goto Lbe;
                default: goto L6f;
            }
        L6f:
            java.lang.String r7 = "error"
            java.lang.String r8 = "operation is illegal"
            int r10 = r1.operateId
            r0 = 99
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.lang.String r12 = "D"
            r5.callJsBack(r6, r7, r8, r9, r10, r11, r12)
            return
        L81:
            java.lang.String r0 = "hide"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6b
            goto L6a
        L8a:
            java.lang.String r0 = "show"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld1
            goto L6a
        L93:
            java.lang.String r0 = "destroy"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6a
            r3 = 2
            goto L6b
        L9d:
            com.bytedance.bdp.appbase.context.BdpAppContext r2 = r5.getContext()
            java.lang.Class<com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService> r0 = com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r2.getService(r0)
            com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService r0 = (com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService) r0
            r0.hideRecommendGame(r9)
            java.lang.String r7 = "close"
            int r0 = r1.operateId
            r5 = r5
            r6 = r6
            r8 = r9
            r9 = r9
            r10 = r0
            r11 = r9
            r12 = r9
            r5.callJsBack(r6, r7, r8, r9, r10, r11, r12)
            r5.callbackOk()
            return
        Lbe:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getContext()
            java.lang.Class<com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService> r0 = com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService r0 = (com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService) r0
            r0.destroyRecommendGame(r9)
            r5.callbackOk()
            return
        Ld1:
            r5.showRecommendGrid(r6, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.adInteration.OperateGridGamePanel.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }

    public void setToast(String str, BdpAppContext bdpAppContext) {
        DuxToast.showText(bdpAppContext.getApplicationContext(), str, 17, 0, 0, 0, 1);
    }

    public OperateGridGamePanel(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.APP_NOT_SUPPORT_SERVICE_ERROR = 40008;
        this.APP_NOT_SUPPORT_ERROR = 10301;
        this.FETCH_GAME_LIST_ERROR = 21102;
    }

    private void showRecommendGrid(final ApiInvokeInfo apiInvokeInfo, final GamePanelModel gamePanelModel) {
        ((AbsRecommendMiniGameService) getContext().getService(AbsRecommendMiniGameService.class)).showRecommendGame(gamePanelModel.getRecommendType(), gamePanelModel, new C1C63() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.adInteration.OperateGridGamePanel.2
            @Override // X.C1C63
            public String getAdId() {
                return null;
            }

            @Override // X.C1C63
            public void onClose() {
                OperateGridGamePanel.this.callJsBack(apiInvokeInfo, "close", null, null, gamePanelModel.operateId, null, null);
            }

            @Override // X.C1C65
            public void onSucceed() {
                OperateGridGamePanel.this.callbackOk();
                OperateGridGamePanel.this.callJsBack(apiInvokeInfo, "show", null, null, gamePanelModel.operateId, null, null);
            }

            @Override // X.C1C63
            public void onclick(String str) {
                OperateGridGamePanel.this.callJsBack(apiInvokeInfo, "click", null, str, gamePanelModel.operateId, null, null);
                OperateGridGamePanel.this.callJsBack(apiInvokeInfo, "close", null, null, gamePanelModel.operateId, null, null);
            }

            @Override // X.C1C65
            public void onFailed(int i, int i2, String str, String str2) {
                int i3;
                String str3 = str2;
                if (str3 == null || str3.isEmpty()) {
                    str3 = "show panel error";
                }
                String str4 = "D";
                if ("Grid game panel has been showed".equals(str3)) {
                    str3 = "GridGamePanel with the same gridCount can show most one";
                    i3 = 1;
                    i = 21101;
                } else if (i == 40008) {
                    i = 10301;
                    str3 = "feature is not supported in app";
                    i3 = 87;
                } else {
                    str4 = "F";
                    if (i2 == 21101) {
                        i3 = 91;
                    } else {
                        i = 21102;
                        str3 = "Fetch game list error";
                        i3 = 2;
                    }
                }
                OperateGridGamePanel.this.callbackFail(str3, i, i3, str4);
                OperateGridGamePanel.this.callJsBack(apiInvokeInfo, "error", str3, null, gamePanelModel.operateId, Integer.valueOf(i3), str4);
            }
        });
    }

    public void callJsBack(ApiInvokeInfo apiInvokeInfo, String str, String str2, String str3, int i, Integer num, String str4) {
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("state", str);
        if (str2 != null) {
            sandboxJsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        }
        if (str3 != null) {
            sandboxJsonObject.put("appName", str3);
        }
        sandboxJsonObject.put("operateId", Integer.valueOf(i));
        if ("error".equals(str)) {
            sandboxJsonObject.put("errorCode", num);
            sandboxJsonObject.put("errorType", str4);
        }
        apiInvokeInfo.getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.create(getCurrentApiRuntime(), "onGridGamePanelStateChange", new BdpCpApiInvokeParam(sandboxJsonObject)).build());
    }
}
