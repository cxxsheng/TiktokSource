package com.ss.android.ugc.aweme.miniapp.ad;

import android.app.Activity;
import android.net.Uri;
import com.bytedance.android.ad.sdk.api.applog.IAppLogDepend;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.process.HostProcessBridge;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class MiniAppAdSdkAppLogDepend implements IAppLogDepend {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    static {
        new Companion(0);
    }

    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public final void onPause(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public final void onResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final void LIZ() {
        Iterator<String> itKeys;
        try {
            JSONObject netCommonParams = HostProcessBridge.getNetCommonParams();
            if (netCommonParams != null && (itKeys = netCommonParams.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.LIZ.put(next, netCommonParams.optString(next, ""));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.min58", "incomp", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppAdSdkAppLogDepend", e);
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public final void onEventV3(final String event, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdSdkAppLogDepend.onEventV3.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).onEventV3(event, jSONObject);
            }
        });
    }

    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public final void putNetCommonParams(Map<String, String> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZ.isEmpty()) {
            LIZ();
        }
        params.putAll(this.LIZ);
    }

    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public final String addNetCommonParams(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.LIZ.isEmpty()) {
            LIZ();
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.min58", "anet1comp", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppAdSdkAppLogDepend", e);
            return url;
        }
    }
}
