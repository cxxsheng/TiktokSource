package com.minigame.merge.miniapphost.starksdk.modules;

import X.C1C63;
import X.C472780IZd;
import X.InterfaceC490030J3m;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GridGamePanelModel;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GridGamePanelModule implements IBridgeModule {
    public static final /* synthetic */ int LJ = 0;
    public final BdpAppContext LIZ;
    public GridGamePanelModel LIZIZ;
    public int LIZJ;
    public InterfaceC490030J3m LIZLLL;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public final InterfaceC490030J3m getICloudBridge() {
        return this.LIZLLL;
    }

    public final void setICloudBridge(InterfaceC490030J3m interfaceC490030J3m) {
        this.LIZLLL = interfaceC490030J3m;
    }

    public GridGamePanelModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @UNBridgeMethod
    public final void operateGridGamePanel(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("operation") String operationStr) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operationStr, "operationStr");
        GridGamePanelModel gridGamePanelModel = this.LIZIZ;
        if (gridGamePanelModel == null) {
            context.callBackFailed(-1, "createGridGamePanel first");
            return;
        }
        gridGamePanelModel.operation = operationStr;
        gridGamePanelModel.isDataIllegal = false;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mgl_grid_game_panel_config");
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optBoolean("disable_grid_game_panel", false)) {
            BdpPool.runOnMain(new Runnable() { // from class: X.0HCW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(HostAppInfoUtil.getHostApplication(), "功能尚未准备好，晚点再试试吧", 0));
                }
            });
            context.callBackFailed(10302, "In the gray scale experiment, the user will not display");
            GridGamePanelModel gridGamePanelModel2 = this.LIZIZ;
            Intrinsics.checkNotNull(gridGamePanelModel2);
            onGridGamePanelStateChange("error", "In the gray scale experiment, the user will not display", null, gridGamePanelModel2.operateId, 81, "D");
            return;
        }
        GridGamePanelModel gridGamePanelModel3 = this.LIZIZ;
        Intrinsics.checkNotNull(gridGamePanelModel3);
        if (gridGamePanelModel3.isDataIllegal) {
            context.callBackFailed(-1, "operation is illegal");
            return;
        }
        int iHashCode = operationStr.hashCode();
        if (iHashCode != 3202370) {
            if (iHashCode != 3529469) {
                if (iHashCode == 1557372922 && operationStr.equals("destroy")) {
                    this.LIZIZ = null;
                    ((AbsRecommendMiniGameService) this.LIZ.getService(AbsRecommendMiniGameService.class)).destroyRecommendGame(null);
                    context.callBackResult(ApiCallbackData.Builder.Companion.createOk("operateGridGamePanel", null).build().getCallbackDataJson());
                    return;
                }
            } else if (operationStr.equals("show")) {
                final GridGamePanelModel gridGamePanelModel4 = this.LIZIZ;
                Intrinsics.checkNotNull(gridGamePanelModel4);
                AbsRecommendMiniGameService absRecommendMiniGameService = (AbsRecommendMiniGameService) this.LIZ.getService(AbsRecommendMiniGameService.class);
                String recommendType = gridGamePanelModel4.getRecommendType();
                Intrinsics.checkNotNullExpressionValue(recommendType, "gamePanelModel.recommendType");
                absRecommendMiniGameService.showRecommendGame(recommendType, gridGamePanelModel4, new C1C63() { // from class: X.0JM4
                    @Override // X.C1C63
                    public final String getAdId() {
                        return null;
                    }

                    @Override // X.C1C63
                    public final void onClose() throws JSONException {
                        this.LIZ.onGridGamePanelStateChange("close", null, null, gridGamePanelModel4.operateId, null, null);
                    }

                    @Override // X.C1C65
                    public final void onSucceed() throws JSONException {
                        context.callBackResult(ApiCallbackData.Builder.Companion.createOk("operateGridGamePanel", null).build().getCallbackDataJson());
                        this.LIZ.onGridGamePanelStateChange("show", null, null, gridGamePanelModel4.operateId, null, null);
                    }

                    @Override // X.C1C63
                    public void onclick(String str) throws JSONException {
                        this.LIZ.onGridGamePanelStateChange("click", null, str, gridGamePanelModel4.operateId, null, null);
                        this.LIZ.onGridGamePanelStateChange("close", null, null, gridGamePanelModel4.operateId, null, null);
                    }

                    @Override // X.C1C65
                    public final void onFailed(int i, int i2, String errorType, String str) throws JSONException {
                        int i3;
                        String str2;
                        Intrinsics.checkNotNullParameter(errorType, "errorType");
                        int i4 = 1;
                        if (str == null || str.length() == 0) {
                            str = "show panel error";
                        }
                        String str3 = "D";
                        if (Intrinsics.areEqual("Grid game panel has been showed", str)) {
                            i3 = 21101;
                            str2 = "GridGamePanel with the same gridCount can show most one";
                        } else if (i == 40008) {
                            i3 = 10301;
                            i4 = 87;
                            str2 = "feature is not supported in app";
                        } else {
                            i3 = 21102;
                            i4 = 2;
                            str3 = "F";
                            str2 = "Fetch game list error";
                        }
                        context.callBackFailed(i3, str2);
                        this.LIZ.onGridGamePanelStateChange("error", str2, null, gridGamePanelModel4.operateId, Integer.valueOf(i4), str3);
                    }
                });
                return;
            }
        } else if (operationStr.equals("hide")) {
            ((AbsRecommendMiniGameService) this.LIZ.getService(AbsRecommendMiniGameService.class)).hideRecommendGame(null);
            GridGamePanelModel gridGamePanelModel5 = this.LIZIZ;
            Intrinsics.checkNotNull(gridGamePanelModel5);
            onGridGamePanelStateChange("close", null, null, gridGamePanelModel5.operateId, null, null);
            context.callBackResult(ApiCallbackData.Builder.Companion.createOk("operateGridGamePanel", null).build().getCallbackDataJson());
            return;
        }
        context.callBackFailed(-1, "operation is illegal");
        GridGamePanelModel gridGamePanelModel6 = this.LIZIZ;
        Intrinsics.checkNotNull(gridGamePanelModel6);
        onGridGamePanelStateChange("error", "operation is illegal", null, gridGamePanelModel6.operateId, 99, "D");
    }

    @UNBridgeMethod
    public final void createGridGamePanel(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("query") JSONObject jSONObject, @UNBridgeParam("gridCount") String gridCount, @UNBridgeParam("size") String str, @UNBridgeParam("position") JSONObject position) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gridCount, "gridCount");
        Intrinsics.checkNotNullParameter(position, "position");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("gridCount", gridCount);
        if (jSONObject != null) {
            jSONObject2.put("query", jSONObject);
        }
        jSONObject2.put("type", gridCount);
        int i = this.LIZJ;
        this.LIZJ = i + 1;
        jSONObject2.put("operateId", i);
        if (str == null) {
            jSONObject2.put("size", "medium");
        } else {
            jSONObject2.put("size", str);
        }
        jSONObject2.put("position", position);
        this.LIZIZ = new GridGamePanelModel(this.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), "cp");
    }

    public final void onGridGamePanelStateChange(String str, String str2, String str3, int i, Integer num, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", str);
        if (str2 != null) {
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        }
        if (str3 != null) {
            jSONObject.put("appName", str3);
        }
        jSONObject.put("operateId", i);
        if (num != null) {
            jSONObject.put("errorCode", num.intValue());
        }
        if (str4 != null) {
            jSONObject.put("errorType", str4);
        }
        UNBridge.call("OnGridGamePanelStateChanged", jSONObject);
        InterfaceC490030J3m interfaceC490030J3m = this.LIZLLL;
        if (interfaceC490030J3m != null) {
            interfaceC490030J3m.call("OnGridGamePanelStateChanged", jSONObject);
        }
    }
}
