package com.bytedance.apm.trace.fps;

import X.C1276150jCk;
import X.C1285970jSa;
import X.C1287650jVI;
import X.C1287700jVN;
import X.C1287790jVW;
import X.C1287810jVY;
import X.InterfaceC1287800jVX;
import X.InterfaceC1287820jVZ;
import X.InterfaceC1287830jVa;
import X.RunnableC1287660jVJ;
import Y.ASListenerS17S0100000_27;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class FpsTracer {
    public static boolean sFullFpsTracer;
    public boolean mCollectWhenNotHit;
    public int mCounter;
    public final JSONObject mExtra;
    public C1287810jVY mFPSFpsRecordView;
    public volatile boolean mFPSState;
    public Choreographer.FrameCallback mFrameCallback;
    public LinkedList<Integer> mFrameCostList;
    public InterfaceC1287830jVa mFrameMetricsCallback;
    public IDropFrameCallback mIDropFrameCallback;
    public IFPSCallBack mIFPSCallBack;
    public InterfaceC1287820jVZ mIFrameCallBack;
    public long mLastFrameNanos;
    public C1287700jVN mRealFpsTracer;
    public float mScrollDistanceX;
    public float mScrollDistanceY;
    public float mScrollSpeedX;
    public float mScrollSpeedY;
    public long mStartTimeNanos;
    public String mType;
    public Window mWindow;
    public WindowManager mWindowManager;
    public HashMap<String, String> tags;
    public static final Long MONITOR_INTERVAL = 200L;
    public static final Long MAX_INTERVAL = 1000L;

    public interface IDropFrameCallback {
        void LIZ(JSONObject jSONObject);
    }

    public interface IFPSCallBack {
        void fpsCallBack(double d);
    }

    /* renamed from: com_bytedance_apm_trace_fps_FpsTracer_-1399942956_android_view_WindowManager_addView, reason: not valid java name */
    public static void m339x6c939fd3(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
        WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
        windowManager.addView(view, layoutParams);
    }

    /* renamed from: com_bytedance_apm_trace_fps_FpsTracer_-1399942956_android_view_WindowManager_removeView, reason: not valid java name */
    public static void m340xe3e0d13c(WindowManager windowManager, View view) {
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    public static void com_bytedance_apm_trace_fps_FpsTracer_837642189_android_view_WindowManager_removeView(WindowManager windowManager, View view) {
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    private void startLowJellyBean() {
        throw null;
    }

    public boolean getMonitorFPSStatus() {
        return this.mFPSState;
    }

    public static String getInjectScene() {
        return C1276150jCk.LIZ();
    }

    private boolean isFpsDropSampleHit() {
        return C1285970jSa.LIZIZ("fps_drop", this.mType);
    }

    private boolean isSampleHit() {
        return C1285970jSa.LIZIZ("fps", this.mType);
    }

    private void resetScrollInfo() {
        this.mScrollSpeedX = 0.0f;
        this.mScrollSpeedY = 0.0f;
        this.mScrollDistanceX = 0.0f;
        this.mScrollDistanceY = 0.0f;
    }

    private void startHighJellyBean() {
        synchronized (this) {
            this.mFrameCostList.clear();
        }
        startJellyBean();
    }

    private void endHighJellyBean() {
        if (!this.mFPSState) {
            return;
        }
        calculateFps();
        if (this.mFrameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(this.mFrameCallback);
        }
        doReport();
        this.mFPSState = false;
    }

    public void endLowJellyBean() {
        if (!this.mFPSState) {
            return;
        }
        try {
            com_bytedance_apm_trace_fps_FpsTracer_837642189_android_view_WindowManager_removeView(this.mWindowManager, null);
            throw null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.tra2.fp.FpsTracer", "endLowJellyBean", "java/lang/Exception", ProfileManager.VERSION);
            this.mFPSState = false;
        }
    }

    public boolean isNeedTraceFps() {
        if (ApmContext.isNeedSalvage()) {
            if (isFpsDropSampleHit() || isSampleHit()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public synchronized void stop() {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.LJFF();
        } else {
            endHighJellyBean();
            removeScene(this.mType);
        }
    }

    private void calculateFps() {
        int i;
        long j = this.mLastFrameNanos - this.mStartTimeNanos;
        if (j > 0 && (i = this.mCounter) > 1) {
            long j2 = ((((i - 1) * 1000) * 1000) * 1000) / j;
            IFPSCallBack iFPSCallBack = this.mIFPSCallBack;
            if (iFPSCallBack != null) {
                iFPSCallBack.fpsCallBack(j2);
            }
            C1287650jVI c1287650jVI = C1287790jVW.LIZ;
            HashMap<String, String> map = this.tags;
            c1287650jVI.getClass();
            AsyncEventManager.getInstance().post(new RunnableC1287660jVJ(c1287650jVI, this.mType, map, j2));
        }
    }

    private void doReport() {
        synchronized (this) {
            if (this.mFrameCostList.isEmpty()) {
                return;
            }
            final LinkedList<Integer> linkedList = this.mFrameCostList;
            this.mFrameCostList = new LinkedList<>();
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jVL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        if (ListUtils.isEmpty(linkedList)) {
                            return;
                        }
                        float f = C1289940jYz.LIZ;
                        int i = C1289940jYz.LIZIZ;
                        int i2 = i - 1;
                        int[] iArr = new int[i2 + 1];
                        int iIntValue = 0;
                        for (Integer num : linkedList) {
                            int iMax = Math.max(Math.min(FpsTracer.getDroppedCount(num.intValue(), f), i2), 0);
                            iArr[iMax] = iArr[iMax] + 1;
                            iIntValue += num.intValue() / 100;
                        }
                        JSONObject jSONObject = new JSONObject();
                        for (int i3 = 0; i3 <= i2; i3++) {
                            if (iArr[i3] > 0) {
                                jSONObject.put(String.valueOf(i3), iArr[i3]);
                            }
                        }
                        FpsTracer.IDropFrameCallback iDropFrameCallback = this.b.mIDropFrameCallback;
                        if (iDropFrameCallback != null) {
                            iDropFrameCallback.LIZ(JsonUtils.copyJson(jSONObject));
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(Scene.SCENE_SERVICE, this.b.mType);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("total_scroll_time", iIntValue);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.b.mScrollSpeedX);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(this.b.mScrollSpeedY);
                        jSONObject3.put("velocity", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.b.mScrollDistanceX);
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb2.append(this.b.mScrollDistanceY);
                        jSONObject3.put("distance", StringBuilderCache.release(sb2));
                        JSONObject jSONObject4 = this.b.mExtra;
                        if (jSONObject4 != null) {
                            jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject4);
                        }
                        jSONObject3.put("drop_time_rate", 1.0f - ((linkedList.size() * 1.0f) / ((int) (iIntValue / f))));
                        PerfData perfData = new PerfData("fps_drop", this.b.mType, jSONObject, jSONObject2, jSONObject3);
                        C1285770jSG.LIZ(perfData, true);
                        perfData.LIZLLL.put("refresh_rate", i);
                        C1284700jQX.LJI().LIZIZ(perfData);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.tra2.fp.FpsTracer$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        if (ApmContext.isDebugMode()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            });
        }
    }

    private void startJellyBean() {
        this.mStartTimeNanos = -1L;
        this.mLastFrameNanos = -1L;
        this.mCounter = 0;
        this.mFrameCallback = new Choreographer.FrameCallback() { // from class: X.0jVR
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                FpsTracer fpsTracer = this.a;
                if (fpsTracer.mStartTimeNanos == -1) {
                    fpsTracer.mStartTimeNanos = j;
                }
                fpsTracer.getClass();
                FpsTracer fpsTracer2 = this.a;
                fpsTracer2.mCounter++;
                if (fpsTracer2.mFPSState) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
                FpsTracer fpsTracer3 = this.a;
                fpsTracer3.doDropCompute(fpsTracer3.mLastFrameNanos, j);
                this.a.mLastFrameNanos = j;
            }
        };
        try {
            Choreographer.getInstance().postFrameCallback(this.mFrameCallback);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.tra2.fp.FpsTracer", "startJellyBean", "java/lang/Exception", ProfileManager.VERSION);
            this.mFPSState = false;
            this.mStartTimeNanos = -1L;
            this.mLastFrameNanos = -1L;
            this.mCounter = 0;
            this.mFrameCallback = null;
        }
    }

    public void start() {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.LJ();
            return;
        }
        if (this.mFPSState) {
            return;
        }
        if (!this.mCollectWhenNotHit && !isNeedTraceFps()) {
            return;
        }
        resetScrollInfo();
        startHighJellyBean();
        addScene(this.mType);
        this.mFPSState = true;
    }

    public static void setFullFpsTracer(boolean z) {
        sFullFpsTracer = z;
    }

    public void removeTag(String str) {
        this.tags.remove(str);
    }

    public void setForceCollect(boolean z) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN == null) {
            return;
        }
        c1287700jVN.LJIILJJIL = z;
    }

    public void setFrameMetricsCallback(InterfaceC1287830jVa interfaceC1287830jVa) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.getClass();
        }
    }

    public void setIBlockTimeCallBack(InterfaceC1287800jVX interfaceC1287800jVX) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.LJFF = interfaceC1287800jVX;
        }
    }

    public void setIFrameCallBack(InterfaceC1287820jVZ interfaceC1287820jVZ) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.getClass();
        }
    }

    public void setStopReport(boolean z) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN == null) {
            return;
        }
        c1287700jVN.LJIILLIIL = z;
    }

    public void setWindow(Window window) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.LIZLLL(window);
        }
    }

    public FpsTracer(String str) {
        this(str, true);
    }

    public static void addScene(String str) {
        C1276150jCk.LIZJ = true;
        C1276150jCk.LIZ.add(str);
    }

    public static void removeScene(String str) {
        C1276150jCk.LIZJ = true;
        C1276150jCk.LIZ.remove(str);
    }

    public void setDropFrameCallback(IDropFrameCallback iDropFrameCallback) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.LJ = iDropFrameCallback;
        }
        this.mIDropFrameCallback = iDropFrameCallback;
    }

    public void setIFPSCallBack(IFPSCallBack iFPSCallBack) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.LIZJ(iFPSCallBack);
        }
        this.mIFPSCallBack = iFPSCallBack;
    }

    public void startRecyclerView(RecyclerView recyclerView) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.getClass();
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(new ASListenerS17S0100000_27(c1287700jVN, 1));
                return;
            }
            return;
        }
        if (recyclerView == null) {
            return;
        }
        recyclerView.addOnScrollListener(new ASListenerS17S0100000_27(this, 0));
    }

    public FpsTracer(String str, boolean z) {
        this(str, z, null);
    }

    public void addTag(String str, String str2) {
        this.tags.put(str, str2);
    }

    public static int getDroppedCount(int i, float f) {
        int i2 = (int) (f * 100.0f);
        return ((i + (i2 - 1)) / i2) - 1;
    }

    public void setScrollDistance(float f, float f2) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.LJIIJJI = f;
            c1287700jVN.LJIIL = f2;
        } else {
            this.mScrollDistanceX = f;
            this.mScrollDistanceY = f2;
        }
    }

    public void setScrollSpeed(float f, float f2) {
        C1287700jVN c1287700jVN = this.mRealFpsTracer;
        if (c1287700jVN != null) {
            c1287700jVN.LJIIIZ = f;
            c1287700jVN.LJIIJ = f2;
        } else {
            this.mScrollSpeedX = f;
            this.mScrollSpeedY = f2;
        }
    }

    public void doDropCompute(long j, long j2) {
        if (this.mLastFrameNanos <= 0) {
            return;
        }
        long j3 = j2 - j;
        if (j3 / 1000000 <= 0) {
            return;
        }
        synchronized (this) {
            if (this.mFrameCostList.size() > 20000) {
                this.mFrameCostList.poll();
            }
            this.mFrameCostList.add(Integer.valueOf(((int) j3) / 10000));
        }
    }

    public FpsTracer(String str, boolean z, JSONObject jSONObject) {
        this.tags = new HashMap<>();
        this.mScrollSpeedX = 0.0f;
        this.mScrollSpeedY = 0.0f;
        this.mScrollDistanceX = 0.0f;
        this.mScrollDistanceY = 0.0f;
        this.mFPSFpsRecordView = null;
        this.mWindowManager = null;
        this.mStartTimeNanos = -1L;
        this.mLastFrameNanos = -1L;
        this.mCounter = 0;
        this.mExtra = jSONObject;
        if (sFullFpsTracer) {
            this.mRealFpsTracer = new C1287700jVN(str, z, jSONObject);
            return;
        }
        this.mType = str;
        this.mCollectWhenNotHit = z;
        this.mFrameCostList = new LinkedList<>();
    }
}
