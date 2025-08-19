package com.bytedance.android.xrtc.js;

import X.C1837720xoV;
import X.InterfaceC1302190jsk;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.ab.FixSubThreadCallbackCrash;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class OpenAvCallBridgeMethod extends BaseCommonJavaMethod {
    public static final /* synthetic */ int a = 0;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public OpenAvCallBridgeMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        final String strOptString;
        final int i;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("to_sec_uid");
        } else {
            strOptString = null;
        }
        if (strOptString != null && strOptString.length() != 0) {
            String strOptString2 = jSONObject.optString("source");
            int iOptInt = jSONObject.optInt("voip_type", 1);
            int iOptInt2 = jSONObject.optInt("auto_sticker_panel", 1);
            if (iOptInt == 1) {
                i = 0;
            } else {
                i = 1;
            }
            final AwemeCallExtraParam awemeCallExtraParam = new AwemeCallExtraParam(null, null, null, strOptString2, strOptString2, null, Integer.valueOf(i), 0, null, null, null, false, null, false, new AwemeCallExtraParam.ApplyEffectParams(iOptInt2, null, null), null, null, null, true, null, 0, null, 0, false, false, null, null, null, null, strOptString, new XrMobParams(XrMobEnterFrom.OTHER.getValue(), XrMobEnterMethod.OTHER.getValue(), null, null));
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            final ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(iReturn, 2);
            XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XrtcSdkProxy # openAvCallForJsb toUid=");
            sb.append((Object) null);
            sb.append(", toSecUid=");
            sb.append(strOptString);
            sb.append(", voipType=");
            sb.append(1);
            sb.append(", cameraOffStatus=");
            sb.append(i);
            xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
            XrtcSdkProxy.LJFF(InitScene.JSB, 3, null, new InterfaceC1302190jsk() { // from class: X.0jt7
                public final /* synthetic */ Long LIZ = null;
                public final /* synthetic */ int LIZJ = 1;

                @Override // X.InterfaceC1302190jsk
                public final void onFailed(int i2) {
                }

                @Override // X.InterfaceC1302190jsk
                public final void onSuccess() {
                    IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                    if (iXrtcSdkServiceLJ != null) {
                        Long l = this.LIZ;
                        String str = strOptString;
                        int i2 = this.LIZJ;
                        int i3 = i;
                        Object obj = awemeCallExtraParam;
                        Function0<Unit> function0 = aLambdaS855S0100000_24;
                        iXrtcSdkServiceLJ.LJJJJ(l, str, i2, i3, obj, AFLambdaS326S0000000_28.get$arr$(19));
                        if (function0 != null) {
                            function0.invoke();
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                    }
                    Logger.throwException(new RuntimeException("call openAvCallForJsb, but service not found"));
                }
            }, ((Boolean) FixSubThreadCallbackCrash.LIZ.getValue()).booleanValue(), 4);
            return;
        }
        if (iReturn != null) {
            iReturn.onFailed(0, "invalid second uid");
        }
    }
}
