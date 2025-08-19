package com.bytedance.helios.statichook.lifecycle;

import X.InterfaceC440670H9q;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.detector.ActionParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class ServiceLifecycleHook {
    public static final List<InterfaceC440670H9q> invokers = new ArrayList();

    public static void initInvokers() {
        invokers.add(new InterfaceC440670H9q() { // from class: X.0H9r
            @Override // X.InterfaceC440670H9q
            public final void LIZ(final Service service, final Intent intent, final int i, final int i2) {
                HandlerThreadC1247410iSO.LJ().post(new Runnable() { // from class: X.0iTE
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String e = "onStartCommand";

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context baseContext;
                        int iLIZ;
                        PrivacyEventLegacy privacyEventLegacyLIZ = new ActionParam(null, service, new Object[]{intent, Integer.valueOf(i), Integer.valueOf(i2)}, 102701, System.currentTimeMillis(), false, service.getClass().getName(), null, "Service", this.e).LIZ();
                        C1247770iSy.LIZIZ("AutoStartDetector", "appCheckIfAutoStart: ");
                        if (privacyEventLegacyLIZ != null) {
                            C1247990iTK c1247990iTK = C1247990iTK.LIZJ;
                            if (C1247990iTK.LIZIZ) {
                                synchronized (c1247990iTK) {
                                    HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                                    Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                                    Application application = heliosEnvImpl.LJIIJ;
                                    if (application != null && (baseContext = application.getBaseContext()) != null && C713302jg.LIZ(baseContext)) {
                                        AtomicInteger atomicInteger = C1247990iTK.LIZ;
                                        if (atomicInteger.get() == -1) {
                                            InterfaceC1247890iTA interfaceC1247890iTA = C1248000iTL.LIZ;
                                            if (interfaceC1247890iTA != null) {
                                                iLIZ = interfaceC1247890iTA.LIZ();
                                            } else {
                                                iLIZ = -1;
                                            }
                                            atomicInteger.set(iLIZ);
                                        }
                                        int i3 = atomicInteger.get();
                                        if (i3 == -1) {
                                            C1247990iTK.LIZ();
                                        } else if (i3 != Process.myPid()) {
                                            C1247990iTK.LIZ();
                                            LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
                                            Intrinsics.checkExpressionValueIsNotNull(lifecycleOwner, "ProcessLifecycleOwner.get()");
                                            Lifecycle lifecycle = lifecycleOwner.getLifecycle();
                                            Intrinsics.checkExpressionValueIsNotNull(lifecycle, "ProcessLifecycleOwner.get().lifecycle");
                                            boolean zIsAtLeast = lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("isAppAutoStart isForeground=");
                                            sb.append(zIsAtLeast);
                                            C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb));
                                            boolean z = !zIsAtLeast;
                                            if (z) {
                                                C1247770iSy.LIZIZ("AutoStartDetector", "isAppAutoStart");
                                                privacyEventLegacyLIZ.L0 = 6;
                                                privacyEventLegacyLIZ.f7556X = "AppAutoStartException";
                                                privacyEventLegacyLIZ.R = "BACK_SENSITIVE_CALL";
                                                privacyEventLegacyLIZ.Q = true;
                                                C1247580iSf.LIZIZ(privacyEventLegacyLIZ);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        C1247990iTK.LIZIZ = false;
                    }
                });
            }
        });
    }

    static {
        initInvokers();
    }

    public static void onStartCommand(Service service, Intent intent, int i, int i2) {
        Iterator<InterfaceC440670H9q> it = invokers.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZ(service, intent, i, i2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.statichook.lif.ServiceLifecycleHook", "ostcom5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
