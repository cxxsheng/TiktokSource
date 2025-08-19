package com.bytedance.common.jato.views.fps;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.views.DoubleReflector;
import com.bytedance.common.jato.views.UIUtils;
import com.bytedance.common.jato.views.fps.WindowState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class WindowFPSManager {
    public static int DEFAULT_MIN_FRAME_INTERVAL = 50;
    public static boolean IS_DEBUG = true;
    public static boolean IS_STRICT_MODE;
    public static List<DebugListener> sDebugListeners = new LinkedList();
    public static WindowFPSManager sInstance;
    public Class clz_ViewRootImpl;
    public Field fld_ViewRootImpl_mUpcomingInTouchMode;
    public Handler mHandler;
    public Map<Integer, SceneState> mScenes = new HashMap();
    public Method mth_View_getViewRootImpl;

    public static synchronized WindowFPSManager getInstance() {
        if (sInstance == null) {
            synchronized (WindowFPSManager.class) {
                sInstance = new WindowFPSManager();
            }
        }
        return sInstance;
    }

    public WindowFPSManager() throws SecurityException {
        if (new File("/data/local/tmp/fpsmanager/disable").exists()) {
            DEFAULT_MIN_FRAME_INTERVAL = -1;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WindowFPSManager_<init>_mHandler");
        this.mHandler = transmitHandler;
        try {
            Method method = DoubleReflector.getMethod(View.class, "getViewRootImpl", new Class[0]);
            this.mth_View_getViewRootImpl = method;
            method.setAccessible(true);
            Class<?> cls = DoubleReflector.getClass("android.view.ViewRootImpl");
            this.clz_ViewRootImpl = cls;
            Field field = DoubleReflector.getField(cls, "mUpcomingWindowFocus");
            this.fld_ViewRootImpl_mUpcomingInTouchMode = field;
            field.setAccessible(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.fp.WindowFPSManager", "<i", "java/lang/Exception", ProfileManager.VERSION);
            reportError(1, e.getMessage());
            DEFAULT_MIN_FRAME_INTERVAL = -1;
        }
    }

    public void setIsStrictMode(boolean z) {
        IS_STRICT_MODE = z;
    }

    public void addDebugListener(DebugListener debugListener) {
        if (debugListener != null) {
            sDebugListeners.add(debugListener);
        }
    }

    public void setDefaultMinFrameInterval(int i) {
        if (i > 0) {
            DEFAULT_MIN_FRAME_INTERVAL = i;
        }
    }

    private void exitScene(SceneState sceneState) {
        this.mScenes.remove(Integer.valueOf(sceneState.activityId));
        Iterator<WindowState> it = sceneState.mWindows.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
    }

    public void stopBackgroundWindow(WindowState windowState, boolean z) {
        if (windowState != null) {
            windowState.setStopBackgroundFrame(z);
        }
    }

    public void detachWindow(Activity activity, WindowState windowState) {
        if (activity != null && windowState != null) {
            UIUtils.checkRunOnUIThread();
            SceneState sceneState = this.mScenes.get(Integer.valueOf(activity.hashCode()));
            if (sceneState != null) {
                sceneState.removeWindow(windowState);
                if (sceneState.mWindows.size() == 0) {
                    exitScene(sceneState);
                }
            }
        }
    }

    public WindowState findWindowState(Activity activity, Window window) {
        SceneState sceneState = this.mScenes.get(Integer.valueOf(activity.hashCode()));
        if (sceneState != null) {
            for (WindowState windowState : sceneState.mWindows) {
                if (windowState.mWindow == window) {
                    return windowState;
                }
            }
            return null;
        }
        return null;
    }

    public void reportError(int i, String str) {
        List<DebugListener> list = sDebugListeners;
        if (list != null && list.size() > 0) {
            Iterator<DebugListener> it = sDebugListeners.iterator();
            while (it.hasNext()) {
                it.next().onError(i, str);
            }
        }
        if (!IS_STRICT_MODE) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" ErrorCode:");
        sb.append(i);
        throw new FPSManagerError(StringBuilderCache.release(sb));
    }

    public WindowState attachWindow(Activity activity, String str, Window window, WindowState.WindowConfig windowConfig) {
        if (activity != null && window != null) {
            UIUtils.checkRunOnUIThread();
            int iHashCode = activity.hashCode();
            SceneState sceneState = this.mScenes.get(Integer.valueOf(iHashCode));
            if (sceneState == null) {
                sceneState = new SceneState(activity);
                this.mScenes.put(Integer.valueOf(iHashCode), sceneState);
            }
            return sceneState.addWindow(str, window, windowConfig);
        }
        return null;
    }
}
