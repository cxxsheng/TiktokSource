package com.ss.ttvideoengine.log;

import X.C13XW;
import X.C1A9R;
import X.C1C7B;
import X.InterfaceC2178821A8v;
import Y.ARunnableS382S0100000_46;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ConcurrentModificationException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public enum VideoEventManager {
    instance;

    public Context mContext;
    public C1A9R mEngineUploader;
    public VideoEventListener mListener;
    public InterfaceC2178821A8v mUploader;
    public JSONArray mJsonArray = new JSONArray();
    public JSONArray mJsonArrayV2 = new JSONArray();
    public int mLoggerVersion = 2;
    public C13XW mergeListener = null;

    public void setUploader(InterfaceC2178821A8v interfaceC2178821A8v) {
    }

    public synchronized JSONArray popAllEvents() {
        JSONArray jSONArray;
        jSONArray = this.mJsonArray;
        this.mJsonArray = new JSONArray();
        return jSONArray;
    }

    public int getLoggerVersion() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLoggerVersion: ");
            sb.append(this.mLoggerVersion);
            TTVideoEngineLog.e("VideoEventManager", StringBuilderCache.release(sb));
        }
        return this.mLoggerVersion;
    }

    public JSONArray popAllEventsV2() {
        JSONArray jSONArray = this.mJsonArrayV2;
        synchronized (VideoEventManager.class) {
            this.mJsonArrayV2 = new JSONArray();
        }
        return jSONArray;
    }

    public void setListener(VideoEventListener videoEventListener) {
        this.mListener = videoEventListener;
    }

    public void setContext(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public synchronized void setEngineUploader(C1A9R c1a9r) {
        this.mEngineUploader = c1a9r;
    }

    public static void showEvent(JSONObject jSONObject) {
        if (((TTVideoEngineLog.getLogNotifyLevel() >> 1) & 1) == 1 || ((TTVideoEngineLog.getLogTurnOn() >> 1) & 1) == 1) {
            try {
                showLongLog(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (ConcurrentModificationException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.vid189", "se", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                TTVideoEngineLog.e("VideoEventManager", e.toString());
            }
        }
    }

    public static void showLongLog(String str) {
        if (str != null) {
            int iMin = 3900;
            if (str.length() > 3900) {
                int length = str.length();
                int i = 0;
                while (iMin < length) {
                    TTVideoEngineLog.d("VideoEventManager", str.substring(i, iMin));
                    i += 3900;
                    iMin = Math.min(iMin + 3900, length);
                }
                TTVideoEngineLog.d("VideoEventManager", str.substring(i, iMin));
                return;
            }
        }
        TTVideoEngineLog.d("VideoEventManager", str);
    }

    public void setLoggerVersion(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLoggerVersion: ");
            sb.append(i);
            TTVideoEngineLog.e("VideoEventManager", StringBuilderCache.release(sb));
        }
        if (i == 1 || i == 2) {
            this.mLoggerVersion = i;
        }
    }

    public synchronized void setMergeListener(C13XW c13xw) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set merge listener:");
            sb.append(c13xw);
            TTVideoEngineLog.d("VideoEventManager", StringBuilderCache.release(sb));
        }
        this.mergeListener = c13xw;
    }

    VideoEventManager() {
    }

    public synchronized void addMergeEvent(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            TTVideoEngineLog.d("VideoEventManager", "null jsonObject");
            return;
        }
        C13XW c13xw = this.mergeListener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callback merge oneplay, listener:");
        sb.append(c13xw);
        TTVideoEngineLog.d("VideoEventManager", StringBuilderCache.release(sb));
        if (c13xw != null) {
            c13xw.onEvent("video_playq", str, jSONObject);
        }
    }

    public void addEvent(boolean z, JSONObject jSONObject) {
        synchronized (VideoEventManager.class) {
            if (jSONObject == null) {
                return;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addEvent  uploadLog = ");
                sb.append(z);
                TTVideoEngineLog.d("VideoEventManager", StringBuilderCache.release(sb));
            }
            C1A9R c1a9r = this.mEngineUploader;
            if (c1a9r != null) {
                c1a9r.onEvent("video_playq", jSONObject);
            } else {
                if (this.mListener != null) {
                    this.mJsonArray.put(jSONObject);
                    this.mListener.onEvent();
                } else {
                    TTVideoEngineLog.e("VideoEventManager", "no listener set");
                }
                C1C7B.LIZ(new ARunnableS382S0100000_46(jSONObject, 23), false);
            }
        }
    }

    public void addEventV2(boolean z, JSONObject jSONObject, String str) {
        synchronized (VideoEventManager.class) {
            if (jSONObject == null) {
                return;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addEventV2  uploadLog = ");
                sb.append(z);
                sb.append(", listener:");
                sb.append(this.mListener);
                sb.append(", uploader:");
                sb.append((Object) null);
                TTVideoEngineLog.d("VideoEventManager", StringBuilderCache.release(sb));
            }
            C1A9R c1a9r = this.mEngineUploader;
            if (c1a9r != null) {
                c1a9r.LIZ(str, jSONObject);
            } else {
                if (this.mListener != null) {
                    this.mJsonArrayV2.put(jSONObject);
                    this.mListener.onEventV2(str);
                } else {
                    TTVideoEngineLog.e("VideoEventManager", "no listener set");
                }
                C1C7B.LIZ(new ARunnableS382S0100000_46(jSONObject, 24), false);
            }
        }
    }
}
