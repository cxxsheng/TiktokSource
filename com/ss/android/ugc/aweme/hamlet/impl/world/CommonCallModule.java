package com.ss.android.ugc.aweme.hamlet.impl.world;

import X.C12QO;
import X.C12QP;
import X.C12R8;
import X.C12RP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CommonCallModule implements IVBridgeModule {
    public final String tag;
    public final String tunnel;

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule
    public String getBridgeTunnel() {
        return this.tunnel;
    }

    public final String getTag() {
        return this.tag;
    }

    @VBridgeMethod(callName = "addCommonParams")
    public final void addCommonParams(@VBridgeParam("param") Map<String, ? extends Object> map) {
        C12QP.LIZ.LIZ(map);
    }

    public CommonCallModule(String tunnel) {
        Intrinsics.checkNotNullParameter(tunnel, "tunnel");
        this.tunnel = tunnel;
        this.tag = "CommonCallModule";
    }

    @VBridgeMethod(callName = "showLoadingDialog")
    public final void showLoadingDialog(@VBridgeParam("show") boolean z) {
        WorldActivity worldActivity = C12R8.LIZJ;
        if (worldActivity != null) {
            HamletPool.LIZJ(new C12RP(z, worldActivity));
        }
    }

    @VBridgeMethod(callName = "trackEvent")
    public final void trackEvent(@VBridgeParam("eventName") String eventName, @VBridgeParam(optional = true, value = "data") String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        WorldTechMonitor.trackEvent(eventName, str);
    }

    @VBridgeMethod(callName = "teaEvent")
    public final void teaEvent(@VBridgeParam("eventName") String eventName, @VBridgeParam(optional = true, value = "data") String str) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldMonitor", "pajsonob", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = LogUtil.LIZ;
                LogUtil.LIZ("WorldMonitor", "Invalid JSON String:" + th);
                jSONObject = new JSONObject();
            }
            C12QO.LIZ(eventName, jSONObject);
        }
    }
}
