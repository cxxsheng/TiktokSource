package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ScreenModule implements IBridgeModule {
    public final BdpAppContext LIZ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public ScreenModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @UNBridgeMethod
    public final void getScreenBrightness(@UNBridgeParam UNBridgeContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Float screenBrightness = ((DeviceService) this.LIZ.getService(DeviceService.class)).getScreenBrightness();
        if (screenBrightness != null) {
            float fFloatValue = screenBrightness.floatValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", Float.valueOf(fFloatValue));
            context.callBackResult(jSONObject);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        context.callBackFailed(-1, "Failed to get screen brightness.");
    }

    @UNBridgeMethod
    public final void setKeepScreenOn(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("keepScreenOn") boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((DeviceService) this.LIZ.getService(DeviceService.class)).getScreenManager().setKeepScreenOnState(z, new SimpleOperateListener() { // from class: X.0JD2
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public final void onSuccess() throws JSONException {
                context.callBackResult(MapsKt__MapsKt.emptyMap());
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public final void onCommonError(BaseOperateResult operateResult) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                UNBridgeContext uNBridgeContext = context;
                Integer netErrorCode = operateResult.getNetErrorCode();
                if (netErrorCode != null) {
                    iIntValue = netErrorCode.intValue();
                } else {
                    iIntValue = -1;
                }
                String errMsg = operateResult.getErrMsg();
                if (errMsg == null) {
                    errMsg = "";
                }
                uNBridgeContext.callBackFailed(iIntValue, errMsg);
            }
        });
    }

    @UNBridgeMethod
    public final void setScreenBrightness(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("value") double d) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((DeviceService) this.LIZ.getService(DeviceService.class)).setScreenBrightness((float) d, new ResultCallback() { // from class: X.0JMY
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback
            public final void onSucceed() throws JSONException {
                context.callBackResult(MapsKt__MapsKt.emptyMap());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback
            public final void onFailed(String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                context.callBackFailed(-1, extraMsg);
            }
        });
    }

    @UNBridgeMethod
    public final void setDeviceOrientation(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("value") String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        if (((MiniGameLiveCastService) this.LIZ.getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
            context.callBackFailed(21100, "can't set device orientation in live");
            return;
        }
        if (((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            context.callBackFailed(21101, "can't set device orientation in x screen");
        } else if (((FeedDirectPlayCardService) this.LIZ.getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            context.callBackFailed(21102, "can't set device orientation in direct play");
        } else {
            ((ScreenOrientationService) this.LIZ.getService(ScreenOrientationService.class)).setScreenOrientation(Intrinsics.areEqual(value, "landscape"), new ALambdaS895S0100000_11(context, 88));
        }
    }
}
