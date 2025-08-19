package com.bytedance.bdp.app.miniapp.core.appinst;

import X.C482830Ipq;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppStatusListenerIpcImpl implements MiniAppStatusListenerIpc {
    @Override // com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onAppExit(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpAppStatusListener bdpAppStatusListenerLIZ = C482830Ipq.LIZ(appId);
        if (bdpAppStatusListenerLIZ != null) {
            bdpAppStatusListenerLIZ.onAppExit(i);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onLaunchProgress(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpAppStatusListener bdpAppStatusListenerLIZ = C482830Ipq.LIZ(appId);
        if (bdpAppStatusListenerLIZ != null) {
            bdpAppStatusListenerLIZ.onLaunchProgress(i);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onScreenStateChange(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpAppStatusListener bdpAppStatusListenerLIZ = C482830Ipq.LIZ(appId);
        if (bdpAppStatusListenerLIZ != null) {
            bdpAppStatusListenerLIZ.onScreenStateChange(i);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onAppFallback(String appId, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppStatusListenerIpcImpl", appId);
        }
        BdpAppStatusListener bdpAppStatusListenerLIZ = C482830Ipq.LIZ(appId);
        if (bdpAppStatusListenerLIZ != null) {
            bdpAppStatusListenerLIZ.onAppFallback(str);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onAppConfigReady(String appId, String appConfigJSON) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appConfigJSON, "appConfigJSON");
        try {
            BdpAppStatusListener bdpAppStatusListenerLIZ = C482830Ipq.LIZ(appId);
            if (bdpAppStatusListenerLIZ != null) {
                bdpAppStatusListenerLIZ.onAppConfigDataReady(new JSONObject(appConfigJSON));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.co.app54.min77", "oappconrea2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppStatusListenerIpcImpl", "dispatch onAppConfigReady fail", appId, appConfigJSON);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onMetaReady(String appId, String metaJSON) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(metaJSON, "metaJSON");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppStatusListenerIpcImpl", appId);
        }
        BdpAppStatusListener bdpAppStatusListenerLIZ = C482830Ipq.LIZ(appId);
        if (bdpAppStatusListenerLIZ != null) {
            bdpAppStatusListenerLIZ.onMetaReady(null);
        }
        try {
            BdpAppStatusListener bdpAppStatusListenerLIZ2 = C482830Ipq.LIZ(appId);
            if (bdpAppStatusListenerLIZ2 != null) {
                bdpAppStatusListenerLIZ2.onMetaReady(new JSONObject(metaJSON));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.co.app54.min77", "omet1rea2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppStatusListenerIpcImpl", "dispatch onMetaReady fail", appId, metaJSON);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onCustomEvent(String appId, String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(event, "event");
        BdpAppStatusListener bdpAppStatusListenerLIZ = C482830Ipq.LIZ(appId);
        if (bdpAppStatusListenerLIZ != null) {
            bdpAppStatusListenerLIZ.onCustomEvent(event, bundle);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onLaunchFinish(String appId, int i, String msg, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpAppStatusListener bdpAppStatusListenerLIZ = C482830Ipq.LIZ(appId);
        if (bdpAppStatusListenerLIZ != null) {
            bdpAppStatusListenerLIZ.onLaunchFinish(i, msg, bundle);
        }
    }
}
