package com.bytedance.android.livesdk.liveinit.other;

import X.C04OK;
import X.C1408510meE;
import X.C1486070ofK;
import X.C2388441IVb;
import X.InterfaceC1269100j1N;
import X.InterfaceC944590aZy;
import android.app.Activity;
import android.app.ActivityManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.floatview.IFloatWindowManager;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowManager;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.InitThread;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveOtherLazyInitUnit extends AbsLiveInitUnit {
    public static final LiveOtherLazyInitUnit INSTANCE = new LiveOtherLazyInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveOtherLazyInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.ENTER_ROOM;
    }

    public final void reportAnchorApplicationExitInfo() {
        InterfaceC944590aZy interfaceC944590aZy = NewBroadcastMonitor.LIZIZ;
        if (interfaceC944590aZy != null) {
            interfaceC944590aZy.o6();
        }
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public long postDelayTime() {
        LiveInitAssistant.INSTANCE.getClass();
        return LiveInitAssistant.LJII.LIZLLL.LIZ();
    }

    private final void initNewVideoInnerFloatManager() {
        ILiveService liveService = TTLiveSDKContext.getLiveService();
        if (liveService != null) {
            liveService.getVideoFloatManager();
        }
        C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
        ServiceManager.registerService(IFloatWindowManager.class, C04OK.LIZ());
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public InitThread lazyInitThread() {
        LiveInitAssistant.INSTANCE.getClass();
        return getInitThreadWithConfig(LiveInitAssistant.LJII.LIZJ.LJ());
    }

    private final void initHookForAlphaVideoSurfaceView() {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i == 30 || i == 31 || i == 32) && LiveFlavorUtils.isDouyin) {
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.SurfaceViewHacker").getDeclaredMethod("initHook", new Class[0]);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liveinit.oth.LiveOtherLazyInitUnit", "initHookForAlphaVideoSurfaceView", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void reportDeviceTotalMemory() {
        try {
            if (C1408510meE.LIZ.getValue().booleanValue()) {
                Object systemService = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context().getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                ((ActivityManager) systemService).getMemoryInfo(new ActivityManager.MemoryInfo());
                String strValueOf = String.valueOf(r0.totalMem / 1.07374182E9f);
                HashMap map = new HashMap();
                map.put("total_memory_GB", strValueOf);
                Npth.addTags(map);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liveinit.oth.LiveOtherLazyInitUnit", "reportDeviceTotalMemory", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initialize() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.liveinit.other.LiveOtherLazyInitUnit.initialize():void");
    }

    private final void reportWatchingTag(final IHostApp iHostApp) {
        iHostApp.registerLiveLifeCycleListener(new InterfaceC1269100j1N() { // from class: X.0aEo
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                boolean z;
                FragmentManager supportFragmentManager;
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    List<Class> allLiveActivity = iHostApp.getAllLiveActivity();
                    boolean z2 = true;
                    if (allLiveActivity != null) {
                        Iterator<Class> it = allLiveActivity.iterator();
                        while (it.hasNext()) {
                            if (it.next().isInstance(activity)) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                    } else {
                        z = false;
                    }
                    C931440aEl.LIZJ(z);
                    if (!z || !(activity instanceof FragmentActivity) || (supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager()) == null) {
                        z2 = false;
                    } else {
                        Iterator<Fragment> it2 = supportFragmentManager.getFragments().iterator();
                        while (it2.hasNext()) {
                            if (it2.next() instanceof InterfaceC282640Avj) {
                                break;
                            }
                        }
                        z2 = false;
                    }
                    C931440aEl.LJ(z2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liveinit.oth.LiveOtherLazyInitUnit$reportWatchingTag$1", "oacres33", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) {
                if (z && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && !z2 && !C931460aEn.LIZ) {
                    C931460aEn.LIZ = true;
                }
            }
        });
    }
}
