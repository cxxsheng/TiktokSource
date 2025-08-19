package com.ss.android.ugc.aweme.preinstall;

import X.C0II0;
import X.C0II1;
import X.C0II4;
import X.C0II5;
import X.C436140Gwj;
import X.C468270IHu;
import X.C468280IHv;
import X.C468290IHw;
import X.C468300IHx;
import X.C468310IHy;
import X.C468320IHz;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.splash.IPreinstallApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PreinstallUtils {
    public static boolean LIZ;

    public static void LIZJ(Context context) {
        IPreinstallApi iPreinstallApi = (IPreinstallApi) ServiceManager.get().getService(IPreinstallApi.class);
        if (iPreinstallApi != null) {
            iPreinstallApi.startPermissionActivity(context);
        }
    }

    public static boolean LIZIZ(Context context) {
        IPreinstallApi iPreinstallApi;
        if (!AppContextManager.INSTANCE.isPreinstall()) {
            return false;
        }
        if (!ToolUtils.getCurProcessName(context).endsWith("permission") && LIZ && ((iPreinstallApi = (IPreinstallApi) ServiceManager.get().getService(IPreinstallApi.class)) == null || !iPreinstallApi.isNeedToDecodedSoByZoin(context))) {
            return false;
        }
        return true;
    }

    public static void LIZ(Application application) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.isPreinstall()) {
            final boolean zIsPreinstall = appContextManager.isPreinstall();
            C468290IHw c468290IHw = new C468310IHy().LIZ;
            c468290IHw.getClass();
            c468290IHw.LIZ = new C0II5() { // from class: X.0II3
            };
            c468290IHw.LIZIZ = new C0II4() { // from class: X.0II2
            };
            c468290IHw.LIZJ = new C0II1() { // from class: X.0II7
                @Override // X.C0II1
                public void onMonitorEvent(C0II6 c0ii6) {
                    C1285280jRT.LIZ();
                    throw null;
                }

                @Override // X.C0II1
                public void onAppLogEvent(String str, JSONObject jSONObject) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.preinstall.depend.PreInstallEventConfigImpl", "com.ss.android.ugc.aweme.preinstall.depend.PreInstallEventConfigImpl", "onAppLogEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                }
            };
            final C468270IHu c468270IHu = C0II0.LIZ;
            c468270IHu.LIZJ = zIsPreinstall;
            if (c468270IHu.LIZ == null) {
                c468270IHu.LIZ = application.getApplicationContext();
            }
            C468300IHx c468300IHx = C468320IHz.LIZ;
            C0II5 c0ii5 = c468290IHw.LIZ;
            c468300IHx.LIZ = c468290IHw.LIZIZ;
            c468300IHx.LIZIZ = c468290IHw.LIZJ;
            Runnable runnable = new Runnable() { // from class: X.0IHt
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
                /* JADX WARN: Type inference failed for: r2v0, types: [X.0Hcf] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r6 = this;
                        X.0IHu r5 = r1
                        android.content.Context r0 = r5.LIZ
                        java.lang.String r4 = "YZSdkManager"
                        if (r0 != 0) goto L38
                        boolean r0 = X.C468280IHv.LIZIZ()
                        if (r0 == 0) goto L28
                        X.0II4 r2 = X.C468280IHv.LIZ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "YZ_ALOG_"
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.getClass()
                        java.lang.String r0 = "checkYZSdkSpHelperInit() mAppContext has not init"
                        com.ss.android.agilelogger.ALog.e(r1, r0)
                    L28:
                        boolean r0 = r2
                        if (r0 == 0) goto L88
                        X.0IHu r3 = r1
                        android.content.Context r2 = r3.LIZ
                        X.0IHs r0 = X.C468250IHs.LIZJ
                        if (r0 != 0) goto L85
                        java.lang.Class<X.0IHs> r1 = X.C468250IHs.class
                        monitor-enter(r1)
                        goto L75
                    L38:
                        X.0Hcf r0 = r5.LIZIZ
                        if (r0 != 0) goto L6f
                        java.util.concurrent.atomic.AtomicBoolean r3 = X.C468270IHu.LJ
                        boolean r0 = r3.get()
                        if (r0 != 0) goto L6f
                        java.util.concurrent.locks.ReentrantLock r0 = r5.LIZLLL
                        r0.lock()
                        X.0Hcf r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L89
                        if (r0 != 0) goto L64
                        boolean r0 = r3.get()     // Catch: java.lang.Throwable -> L89
                        if (r0 != 0) goto L64
                        X.0Hcf r2 = new X.0Hcf     // Catch: java.lang.Throwable -> L89
                        android.content.Context r1 = r5.LIZ     // Catch: java.lang.Throwable -> L89
                        boolean r0 = r5.LIZJ     // Catch: java.lang.Throwable -> L89
                        r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L89
                        r5.LIZIZ = r2     // Catch: java.lang.Throwable -> L89
                        r1 = 0
                        r0 = 1
                        r3.compareAndSet(r1, r0)     // Catch: java.lang.Throwable -> L89
                        goto L69
                    L64:
                        java.lang.String r0 = "ensureYZSdkSpHelperInit() inner, sp init already"
                        X.C468280IHv.LIZ(r4, r0)     // Catch: java.lang.Throwable -> L89
                    L69:
                        java.util.concurrent.locks.ReentrantLock r0 = r5.LIZLLL
                        r0.unlock()
                        goto L28
                    L6f:
                        java.lang.String r0 = "ensureYZSdkSpHelperInit() sp init already"
                        X.C468280IHv.LIZ(r4, r0)
                        goto L28
                    L75:
                        X.0IHs r0 = X.C468250IHs.LIZJ     // Catch: java.lang.Throwable -> L82
                        if (r0 != 0) goto L80
                        X.0IHs r0 = new X.0IHs     // Catch: java.lang.Throwable -> L82
                        r0.<init>(r2)     // Catch: java.lang.Throwable -> L82
                        X.C468250IHs.LIZJ = r0     // Catch: java.lang.Throwable -> L82
                    L80:
                        monitor-exit(r1)     // Catch: java.lang.Throwable -> L82
                        goto L85
                    L82:
                        r0 = move-exception
                        monitor-exit(r1)     // Catch: java.lang.Throwable -> L82
                        throw r0
                    L85:
                        r3.getClass()
                    L88:
                        return
                    L89:
                        r1 = move-exception
                        java.util.concurrent.locks.ReentrantLock r0 = r5.LIZLLL
                        r0.unlock()
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC468260IHt.run():void");
                }
            };
            if (c0ii5 != null) {
                TTExecutors.getNormalExecutor().submit(runnable);
                C468280IHv.LIZ("YZConfigManager", "executeRunnable is called, use executor provided by host");
            } else {
                C468280IHv.LIZ("YZConfigManager", "executeRunnable is called, but use sdk inner executor");
                C436140Gwj.LIZ.submit(runnable);
            }
        }
    }

    public static void LIZLLL(Context context, Intent intent) {
        IPreinstallApi iPreinstallApi = (IPreinstallApi) ServiceManager.get().getService(IPreinstallApi.class);
        if (iPreinstallApi != null) {
            iPreinstallApi.startPermissionActivityWithIntent(context, intent);
        }
    }
}
