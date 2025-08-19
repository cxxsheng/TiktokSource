package com.tt.miniapphost.ad.ipc.wrapper;

import X.C19HY;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdIpcEventListener {
    public C19HY mTarget;

    public interface Holder {
        public static final AdIpcEventListener INSTANCE = new AdIpcEventListener();
    }

    public static AdIpcEventListener mainProxy() {
        return Holder.INSTANCE;
    }

    public static C19HY newChildProxy() {
        return new C19HY() { // from class: com.tt.miniapphost.ad.ipc.wrapper.AdIpcEventListener.1
            private JSONObject concurrentJSONObject(JSONObject jSONObject) {
                return concurrentJSONObject(jSONObject, 2);
            }

            private JSONObject concurrentJSONObject(JSONObject jSONObject, int i) {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    return new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.min1.ad.ip.wr.AdIpcEventListener$1", "concurrentJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
                    if (i <= 0) {
                        return null;
                    }
                    Thread.yield();
                    return concurrentJSONObject(jSONObject, i - 1);
                }
            }

            @Override // com.ss.android.excitingvideo.IAdEventListener
            public void onAdEventV3(Context context, String str, JSONObject jSONObject) {
                AdIpcBridge.logAdEventV3(str, concurrentJSONObject(jSONObject));
            }

            @Override // com.ss.android.excitingvideo.IAdEventListener
            public void onAdEvent(Context context, String str, String str2, long j, long j2, String str3, JSONObject jSONObject, int i) {
                AdIpcBridge.logAdEvent(str, str2, j, j2, str3, concurrentJSONObject(jSONObject), i);
            }
        };
    }

    public void setTarget(C19HY c19hy) {
        this.mTarget = c19hy;
    }

    public void onAdEventV3(Context context, String str, JSONObject jSONObject) {
        C19HY c19hy = this.mTarget;
        if (c19hy != null) {
            c19hy.onAdEventV3(context, str, jSONObject);
        }
    }

    public void onAdEvent(Context context, String str, String str2, long j, long j2, String str3, JSONObject jSONObject, int i) {
        C19HY c19hy = this.mTarget;
        if (c19hy != null) {
            c19hy.onAdEvent(context, str, str2, j, j2, str3, jSONObject, i);
        }
    }
}
