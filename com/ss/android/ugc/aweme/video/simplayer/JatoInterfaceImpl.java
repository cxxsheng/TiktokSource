package com.ss.android.ugc.aweme.video.simplayer;

import X.C625102Pe;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.gfx.PositionUpdateProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.sdk.api.IJatoInterface;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.video.simplayer.JatoInterfaceImpl;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public class JatoInterfaceImpl implements IJatoInterface {
    public static Method surfacePositionLost_uiRtSyncMethod;
    public static Method updateSurfacePosition_renderWorkerMethod;
    public boolean isSetToFixAndroid9CrashForSurfaceView;
    public Handler mHandler;
    public Field surfaceField;
    public ConcurrentHashSet surfaceViewClasses;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IJatoInterface
    public boolean isJatoLibraryLoaded() {
        return JatoXL.isInited();
    }

    public JatoInterfaceImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JatoInterfaceImpl_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.isSetToFixAndroid9CrashForSurfaceView = false;
        this.surfaceViewClasses = new ConcurrentHashSet();
    }

    public static ViewParent getViewRootImpl(View view) {
        View rootView;
        if (!view.isAttachedToWindow() || (rootView = view.getRootView()) == null) {
            return null;
        }
        return rootView.getParent();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IJatoInterface
    public void fixAndroid8and9CrashForSurfaceViewClass(Class cls) {
        if (!PlayerSettingCenter.isFixAllSurfaceViewCrashesForAndroid8and9()) {
            this.surfaceViewClasses.add(cls);
        }
        if (this.isSetToFixAndroid9CrashForSurfaceView) {
            return;
        }
        JatoXL.proxyRenderNodePositionUpdate(new PositionUpdateProxy.PositionUpdateListener() { // from class: X.0XCw
            @Override // com.bytedance.common.jato.gfx.PositionUpdateProxy.PositionUpdateListener
            public final boolean positionLost(Object obj, long j) throws NoSuchMethodException, SecurityException {
                if (!PlayerSettingCenter.isFixAllSurfaceViewCrashesForAndroid8and9() && !this.LIZ.surfaceViewClasses.contains(obj.getClass())) {
                    return false;
                }
                this.LIZ.surfacePositionLost_uiRtSync(obj, j);
                return true;
            }

            @Override // com.bytedance.common.jato.gfx.PositionUpdateProxy.PositionUpdateListener
            public final boolean positionChanged(Object obj, long j, int i, int i2, int i3, int i4) throws NoSuchMethodException, SecurityException {
                if (!PlayerSettingCenter.isFixAllSurfaceViewCrashesForAndroid8and9() && !this.LIZ.surfaceViewClasses.contains(obj.getClass())) {
                    return false;
                }
                this.LIZ.updateSurfacePosition_renderWorker(obj, j, i, i2, i3, i4);
                return true;
            }
        });
        this.isSetToFixAndroid9CrashForSurfaceView = true;
    }

    public boolean isMainSurfaceValid(Object obj) throws SecurityException {
        try {
            View view = (View) obj;
            Surface surface = (Surface) view.getTag(R.id.zj__res_0x7f0aa6b6);
            if (surface == null) {
                ViewParent viewRootImpl = getViewRootImpl(view);
                if (viewRootImpl == null) {
                    return false;
                }
                if (this.surfaceField == null) {
                    Field fieldLIZ = C625102Pe.LIZ(viewRootImpl.getClass(), "mSurface");
                    this.surfaceField = fieldLIZ;
                    fieldLIZ.setAccessible(true);
                }
                surface = (Surface) this.surfaceField.get(viewRootImpl);
                view.setTag(R.id.zj__res_0x7f0aa6b6, surface);
            }
            return surface.isValid();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.jat2", "ismaisurval", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public void surfacePositionLost_uiRtSync(final Object obj, final long j) throws NoSuchMethodException, SecurityException {
        if (surfacePositionLost_uiRtSyncMethod == null) {
            try {
                Method declaredMethod = SurfaceView.class.getDeclaredMethod("surfacePositionLost_uiRtSync", Long.TYPE);
                surfacePositionLost_uiRtSyncMethod = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.jat2", "sur4uir", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        AsyncStackHandler.postAtFrontOfQueue(this.mHandler, new Runnable() { // from class: X.0WCX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                try {
                    if (this.c.isMainSurfaceValid(obj)) {
                        JatoInterfaceImpl.surfacePositionLost_uiRtSyncMethod.invoke(obj, Long.valueOf(j));
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.sim1.JatoInterfaceImpl$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public void updateSurfacePosition_renderWorker(final Object obj, final long j, final int i, final int i2, final int i3, final int i4) throws NoSuchMethodException, SecurityException {
        if (updateSurfacePosition_renderWorkerMethod == null) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = SurfaceView.class.getDeclaredMethod("updateSurfacePosition_renderWorker", Long.TYPE, cls, cls, cls, cls);
                updateSurfacePosition_renderWorkerMethod = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.jat2", "upd4ren5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        AsyncStackHandler.postAtFrontOfQueue(this.mHandler, new Runnable() { // from class: X.0WCW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                try {
                    if (this.g.isMainSurfaceValid(obj)) {
                        JatoInterfaceImpl.updateSurfacePosition_renderWorkerMethod.invoke(obj, Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.sim1.JatoInterfaceImpl$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
