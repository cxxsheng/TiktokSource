package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C1799160woJ;
import X.C1799200woN;
import X.C1799250woS;
import X.C2228691C4q;
import X.C481000Imt;
import X.InterfaceC1799260woT;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeCallback;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ShareModule implements IBridgeModule {
    public final Activity LIZ;
    public final BdpAppContext LIZIZ;

    public void onShareAppMessage(final JSONObject jSONObject) {
        UNBridge.call("OnShareAppMessage", jSONObject, new UNBridgeCallback() { // from class: X.0woR
            @Override // com.bytedance.unbridge.UNBridgeCallback
            public final void onTimeout() {
                BdpLogger.i("ShareModule", "OnShareAppMessage Timeout");
                C1799250woS.LIZ(this.LIZIZ.LIZIZ, null, jSONObject);
            }

            @Override // com.bytedance.unbridge.UNBridgeCallback
            public final void onSuccess(JSONObject jSONObject2) {
                BdpLogger.i("ShareModule", "OnShareAppMessage onSuccess ");
            }

            @Override // com.bytedance.unbridge.UNBridgeCallback
            public final void onFailed(int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OnShareAppMessage onFail errCode");
                sb.append(i);
                sb.append(" errMsg ");
                sb.append(str);
                BdpLogger.w("ShareModule", StringBuilderCache.release(sb));
                C1799250woS.LIZ(this.LIZIZ.LIZIZ, null, jSONObject);
            }
        });
    }

    public ShareModule(Activity activity, BdpAppContext bdpAppContext) {
        this.LIZ = activity;
        this.LIZIZ = bdpAppContext;
    }

    @UNBridgeMethod
    public void ucShare(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("shareJson") JSONObject jSONObject) {
        String appId;
        Activity activity = this.LIZ;
        if (activity != null && !activity.isFinishing() && !this.LIZ.isDestroyed()) {
            if (C481000Imt.LIZJ() || ((appId = HostAppInfoUtil.getHostInfo().getAppId()) != null && appId.equals("1967"))) {
                BdpLogger.e("ShareModule", "ucShare - invalid host");
                uNBridgeContext.callBackFailed(-1, "invalid host");
                return;
            } else {
                if (jSONObject == null) {
                    BdpLogger.e("ShareModule", "ucShare - invalid shareJson");
                    uNBridgeContext.callBackFailed(-1, "invalid shareJson");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ucShare - shareJson: ");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                BdpLogger.d("ShareModule", StringBuilderCache.release(sb));
                C1799250woS.LIZ(this.LIZIZ, new C1799160woJ(uNBridgeContext), jSONObject);
                return;
            }
        }
        BdpLogger.e("ShareModule", "ucShare - invalid activity");
        uNBridgeContext.callBackFailed(-1, "invalid activity");
    }

    @UNBridgeMethod
    public void shareMessageToFriend(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("openId") String openId, @UNBridgeParam("templateId") String str, @UNBridgeParam("query") String str2) throws JSONException {
        JSONObject jSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" shareMessageToFriend --> ");
        sb.append(str2);
        BdpLogger.d("ShareModule", StringBuilderCache.release(sb));
        SandboxAppService sandboxAppService = (SandboxAppService) this.LIZIZ.getService(SandboxAppService.class);
        DeviceInfoService deviceInfoService = (DeviceInfoService) this.LIZIZ.getService(DeviceInfoService.class);
        String session = sandboxAppService.getPlatformSession();
        String str3 = "";
        if (TextUtils.isEmpty(session)) {
            session = "";
        }
        String appId = this.LIZIZ.getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            appId = "";
        }
        String deviceId = deviceInfoService.getRealtimeDeviceInfo().getDeviceId();
        if (!TextUtils.isEmpty(deviceId)) {
            str3 = deviceId;
        }
        String aid = HostAppInfoUtil.getHostInfo().getAppId();
        if (TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.ShareModule", "shareMessageToFriend", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ShareModule", "parse query error");
            }
        } else {
            jSONObject = null;
        }
        BdpAppContext bdpAppContext = this.LIZIZ;
        final C1799200woN c1799200woN = new C1799200woN(this, uNBridgeContext, appId, str3, str, aid, session, jSONObject);
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(aid, "aid");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://minigame.zijieapi.com/mgplatform/api/apps/open/get_user_related_info?mp_id=");
        sb2.append(appId);
        sb2.append("&openid=");
        sb2.append(openId);
        sb2.append("&aid=");
        sb2.append(aid);
        sb2.append("&session=");
        sb2.append(session);
        String strRelease = StringBuilderCache.release(sb2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("content-type", "application/json");
        jSONObject2.put("open-session", session);
        C2228691C4q.LIZIZ(bdpAppContext, strRelease, "GET", jSONObject2, null, new InterfaceC1799260woT() { // from class: X.0woP
            @Override // X.InterfaceC1799260woT
            public final void LIZ(String state, String str4, String str5) {
                int iOptInt;
                Intrinsics.checkNotNullParameter(state, "state");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getGameUserInfo-->resp-->state-->");
                sb3.append(state);
                sb3.append(",errMsg-->");
                sb3.append(str4);
                sb3.append(",data-->");
                sb3.append(str5);
                BdpLogger.e("ShareModule", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("http request error, state->");
                sb4.append(state);
                sb4.append(", errMsg->");
                sb4.append(str4);
                String strRelease2 = StringBuilderCache.release(sb4);
                if (TextUtils.equals(state, "success") && str5 != null) {
                    JSONObject jSONObject3 = new JSONObject(str5);
                    JSONObject dataJsonObj = jSONObject3.optJSONObject("data");
                    strRelease2 = jSONObject3.optString("err_msg");
                    Intrinsics.checkNotNullExpressionValue(strRelease2, "jsonResp.optString(\"err_msg\")");
                    iOptInt = jSONObject3.optInt("err_no");
                    if (iOptInt == 0) {
                        InterfaceC1799230woQ interfaceC1799230woQ = c1799200woN;
                        Intrinsics.checkNotNullExpressionValue(dataJsonObj, "dataJsonObj");
                        interfaceC1799230woQ.onSuccess(dataJsonObj);
                        return;
                    }
                } else {
                    iOptInt = -1;
                }
                c1799200woN.onFailed(iOptInt, strRelease2);
            }
        });
    }
}
