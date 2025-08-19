package com.bytedance.article.common.monitor;

import X.C1287890jVg;
import X.C1287900jVh;
import X.InterfaceC1287910jVi;
import X.InterfaceC1287920jVj;
import android.content.Context;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.DebugLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.article.common.monitor.MonitorFPS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MonitorFPS {
    public static final Long MONITOR_INTERVAL;
    public static final Long MONITOR_INTERVAL_NANOS;
    public static HashMap<String, C1287890jVg> mTimerInfo;
    public C1287900jVh mFPSFpsRecordView;
    public volatile boolean mFPSState;
    public Choreographer.FrameCallback mFrameCallback;
    public InterfaceC1287910jVi mIFPSCallBack;
    public InterfaceC1287920jVj mIFrameCallBack;
    public String mType;
    public WindowManager mWindowManager;
    public static final Long MAX_INTERVAL = 1000L;
    public static int INTEVERAL = 120;
    public static AsyncEventManager.IMonitorTimeTask fpsTimerTask = new AsyncEventManager.IMonitorTimeTask() { // from class: X.0jVd
        @Override // com.bytedance.apm.thread.AsyncEventManager.IMonitorTimeTask
        public void onTimeEvent(long j) throws JSONException {
            if (!MonitorFPS.mTimerInfo.isEmpty()) {
                long j2 = j / 1000;
                Iterator<Map.Entry<String, C1287890jVg>> it = MonitorFPS.mTimerInfo.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, C1287890jVg> next = it.next();
                    String key = next.getKey();
                    C1287890jVg value = next.getValue();
                    if (j2 - value.LIZJ >= MonitorFPS.INTEVERAL) {
                        it.remove();
                        float f = value.LIZIZ / value.LIZ;
                        if (ApmContext.isDebugMode()) {
                            String str = DebugLogger.TAG_PERF;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("agg fps: ");
                            sb.append(key);
                            sb.append(" , value: ");
                            sb.append(f);
                            Logger.i(str, StringBuilderCache.release(sb));
                        }
                        if (f > 60.0f) {
                            f = 60.0f;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("fps", f);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(Scene.SCENE_SERVICE, key);
                            ApmAgent.monitorPerformance("fps", key, jSONObject, jSONObject2, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.art1.com.mon.MonitorFPS$3", "onTimeEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }
    };

    /* renamed from: com_bytedance_article_common_monitor_MonitorFPS_-451250572_android_view_WindowManager_removeView, reason: not valid java name */
    public static void m344xdf36282e(WindowManager windowManager, View view) {
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    public static void com_bytedance_article_common_monitor_MonitorFPS_1710337221_android_view_WindowManager_addView(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
        WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
        windowManager.addView(view, layoutParams);
    }

    public static void com_bytedance_article_common_monitor_MonitorFPS_1710337221_android_view_WindowManager_removeView(WindowManager windowManager, View view) {
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    public void setIFPSCallBack(InterfaceC1287910jVi interfaceC1287910jVi) {
    }

    public void setIFrameCallBack(InterfaceC1287920jVj interfaceC1287920jVj) {
    }

    private void startBase() {
        throw null;
    }

    public boolean getMonitorFPSStatus() {
        return this.mFPSState;
    }

    public void start() {
        if (!this.mFPSState) {
            this.mFPSState = true;
            startJellyBean();
        }
    }

    private void startJellyBean() {
        this.mFrameCallback = new Choreographer.FrameCallback() { // from class: X.0jVf
            public long a = -1;
            public int b;

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                if (this.a == -1) {
                    this.a = j;
                }
                this.c.getClass();
                long j2 = j - this.a;
                if (j2 > MonitorFPS.MONITOR_INTERVAL_NANOS.longValue()) {
                    this.c.getClass();
                    MonitorFPS.monitorFPSOnTimer(this.c.mType, (float) ((((this.b * 1000) * 1000) / j2) * MonitorFPS.MAX_INTERVAL.longValue()));
                    this.c.mFPSState = false;
                    return;
                }
                this.b++;
                Choreographer.getInstance().postFrameCallback(this);
            }
        };
        Choreographer.getInstance().postFrameCallback(this.mFrameCallback);
    }

    public synchronized void stop() {
        if (this.mFPSState) {
            this.mFPSState = false;
            if (this.mFrameCallback != null) {
                Choreographer.getInstance().removeFrameCallback(this.mFrameCallback);
            }
        }
    }

    static {
        Long l = 200L;
        MONITOR_INTERVAL = l;
        MONITOR_INTERVAL_NANOS = Long.valueOf(l.longValue() * 1000 * 1000);
        AsyncEventManager.getInstance().addTimeTask(fpsTimerTask);
        mTimerInfo = new HashMap<>();
    }

    public MonitorFPS(Context context, String str) {
        this.mType = str;
    }

    public static void monitorFPSOnTimer(final String str, final float f) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jVe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                String str2 = str;
                C1287890jVg c1287890jVg = MonitorFPS.mTimerInfo.get(str2);
                if (c1287890jVg == null) {
                    c1287890jVg = new C1287890jVg(f, jCurrentTimeMillis);
                } else {
                    c1287890jVg.LIZIZ += f;
                    c1287890jVg.LIZ++;
                }
                MonitorFPS.mTimerInfo.put(str2, c1287890jVg);
                if (ApmContext.isDebugMode()) {
                    String str3 = DebugLogger.TAG_PERF;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fps: ");
                    sb.append(str);
                    sb.append(" , value: ");
                    sb.append(f);
                    Logger.i(str3, StringBuilderCache.release(sb));
                }
            }
        });
    }
}
