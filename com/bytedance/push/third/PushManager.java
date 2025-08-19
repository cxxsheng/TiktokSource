package com.bytedance.push.third;

import O.O;
import X.C0HAV;
import X.C0HBJ;
import X.C0HBU;
import X.C0HK2;
import X.C0HKM;
import X.C0HZ3;
import X.C0HZ6;
import X.C0HZA;
import X.C0HZS;
import X.C0HZX;
import X.C443360HJz;
import X.C444590HOs;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushManager implements C0HZS {
    public static volatile PushManager sPushManager;

    public boolean requestRemoveVoipNotification(Context context, int i) {
        return false;
    }

    public static PushManager inst() {
        if (sPushManager == null) {
            synchronized (PushManager.class) {
                if (sPushManager == null) {
                    sPushManager = new PushManager();
                }
            }
        }
        return sPushManager;
    }

    @Override // X.C0HZS
    public boolean isPushAvailable(Context context, int i) {
        C0HZS c0hzsLIZIZ = PushChannelHelper.LJIIJJI(context).LIZIZ(i);
        if (c0hzsLIZIZ != null) {
            try {
                return c0hzsLIZIZ.isPushAvailable(context, i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushManager", "isPushAvailable", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    @Override // X.C0HZS
    public boolean checkThirdPushConfig(String str, Context context) {
        Set setKeySet;
        boolean z;
        Map<Integer, C0HBJ<C0HZX>> map = PushChannelHelper.LJIIJJI(context).LIZ;
        if (map == null) {
            setKeySet = null;
        } else {
            setKeySet = ((HashMap) map).keySet();
        }
        Iterator it = setKeySet.iterator();
        boolean zLIZ = true;
        boolean zCheckThirdPushConfig = true;
        while (true) {
            z = false;
            if (it.hasNext()) {
                C0HZS c0hzsLIZIZ = PushChannelHelper.LJIIJJI(context).LIZIZ(((Integer) it.next()).intValue());
                if (c0hzsLIZIZ != null) {
                    try {
                        zCheckThirdPushConfig &= c0hzsLIZIZ.checkThirdPushConfig(str, context);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushManager", "checkThirdPushConfig", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        C0HZA.LJ(str, O.C("check pushType error: ", Log.getStackTraceString(th)));
                        zCheckThirdPushConfig = false;
                    }
                }
            } else {
                try {
                    break;
                } catch (PackageManager.NameNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.thi2.PushManager", "checkThirdPushConfig", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C0HZA.LJ(str, O.C("check pushType error: ", Log.getStackTraceString(e)));
                    return z;
                }
            }
        }
        boolean zLIZ2 = C444590HOs.LIZ(context, str) & zCheckThirdPushConfig;
        C0HK2 c0hk2LIZIZ = C443360HJz.LIZJ(context).LIZIZ();
        if (c0hk2LIZIZ != null) {
            zLIZ = c0hk2LIZIZ.LIZ();
        }
        z = zLIZ2 & zLIZ;
        return z;
    }

    @Override // X.C0HZS
    public void unregisterPush(Context context, int i) {
        C0HZS c0hzsLIZIZ = PushChannelHelper.LJIIJJI(context).LIZIZ(i);
        if (c0hzsLIZIZ != null) {
            try {
                if (!needDisableChannelInvoke(context, i)) {
                    C0HZA.LJIIIZ("PushManager", "allowPushProcess is true so allow start unregister " + i);
                    c0hzsLIZIZ.unregisterPush(context, i);
                    C0HZ6 c0hz6 = (C0HZ6) C0HZ3.LJIJJLI.LIZLLL();
                    c0hz6.getClass();
                    C0HZA.LIZIZ("ProfileIdServiceImpl", "onPushAdapterUnregister");
                    c0hz6.LIZ(c0hzsLIZIZ, false);
                    return;
                }
                C0HZA.LJIIIZ("PushManager", "allowPushProcess is false so not unregister " + i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushManager", "unregisterPush", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean needDisableChannelInvoke(android.content.Context r8, int r9) {
        /*
            r7 = this;
            com.bytedance.push.third.PushChannelHelper r0 = com.bytedance.push.third.PushChannelHelper.LJIIJJI(r8)
            r0.getClass()
            r0 = 7
            r6 = 0
            r3 = 1
            if (r9 == r0) goto L9c
            r0 = 10
            if (r9 == r0) goto L9c
            r0 = 11
            if (r9 == r0) goto L9c
            if (r9 != r3) goto Lb1
            boolean r0 = com.ss.android.message.util.ToolUtils.LJJIIJ()
            if (r0 != 0) goto L9c
        L1c:
            boolean r0 = com.ss.android.message.util.ToolUtils.LJJIIZ(r8)
            if (r0 == 0) goto Laf
            com.bytedance.android.service.manager.PushServiceManager r0 = com.bytedance.android.service.manager.PushServiceManager.get()
            com.bytedance.android.service.manager.alliance.IAllianceService r0 = r0.getIAllianceService()
            boolean r0 = r0.allowStartOthersProcessFromSmp()
            if (r0 != 0) goto Laf
            r5 = 1
        L31:
            java.lang.String r4 = "PushManager"
            if (r5 == 0) goto L5c
            r0 = 21
            if (r9 != r0) goto L5c
            com.bytedance.android.service.manager.PushServiceManager r0 = com.bytedance.android.service.manager.PushServiceManager.get()
            com.bytedance.android.service.manager.alliance.IAllianceService r0 = r0.getIAllianceService()
            boolean r2 = r0.allowSyncInSmpWhenProcessIsolate()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "try register sync,allowSyncInSmpWhenProcessIsolate is "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0HZA.LIZIZ(r4, r0)
            if (r2 == 0) goto L5c
            r5 = 0
        L5c:
            com.bytedance.push.third.PushChannelHelper r0 = com.bytedance.push.third.PushChannelHelper.LJIIJJI(r8)
            r0.getClass()
            r0 = 6
            if (r9 == r0) goto L9d
            if (r9 == r3) goto L9d
            r3 = 0
        L69:
            r2 = 0
        L6a:
            if (r5 != 0) goto L6e
            if (r2 == 0) goto L6f
        L6e:
            r6 = 1
        L6f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "allowPushProcess is "
            r1.append(r0)
            r0 = r6 ^ 1
            r1.append(r0)
            java.lang.String r0 = " because needDisablePushProcessOnSmpProcess is "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " and needDisableWhenStrictMode is "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " and needDisableNonMainProcess is "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0HZA.LJIIIZ(r4, r0)
        L9c:
            return r6
        L9d:
            r3 = 1
            X.0HZ3 r0 = X.C0HZ3.LJIJJLI
            X.0HYp r0 = r0.LJIIJ()
            X.0HZ1 r0 = (X.C0HZ1) r0
            r0.LJJ()
            boolean r0 = r0.d
            if (r0 != 0) goto L69
            r2 = 1
            goto L6a
        Laf:
            r5 = 0
            goto L31
        Lb1:
            r0 = 22
            if (r9 != r0) goto L1c
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.third.PushManager.needDisableChannelInvoke(android.content.Context, int):boolean");
    }

    @Override // X.C0HZS
    public void registerPush(Context context, int i) {
        C0HZS c0hzsLIZIZ = PushChannelHelper.LJIIJJI(context).LIZIZ(i);
        if (c0hzsLIZIZ != null) {
            try {
                if (!needDisableChannelInvoke(context, i)) {
                    C0HZA.LJIIIZ("PushManager", "allowPushProcess is true so allow start register " + i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("channel", i);
                    ((C0HBU) C0HKM.LIZ(C0HBU.class)).onEventV3("push_registered", jSONObject);
                    C0HZ3.LJIIZILJ().LJIIZILJ(i);
                    C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
                    ((C0HAV) c0hz3.LJIILLIIL()).LIZIZ(i);
                    c0hzsLIZIZ.registerPush(context, i);
                    C0HZ6 c0hz6 = (C0HZ6) c0hz3.LIZLLL();
                    c0hz6.getClass();
                    C0HZA.LIZIZ("ProfileIdServiceImpl", "onPushAdapterRegister");
                    if (!c0hz6.LIZIZ.booleanValue()) {
                        c0hz6.LIZ(c0hzsLIZIZ, true);
                        return;
                    } else {
                        c0hz6.LIZIZ(c0hzsLIZIZ);
                        return;
                    }
                }
                C0HZA.LJIIIZ("PushManager", "allowPushProcess is false so not register " + i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushManager", "registerPush", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJ("PushManager", "the exception is occurred when registerPush for " + i + " and message is " + th.getMessage());
            }
        }
    }

    @Override // X.C0HZS
    public void setAlias(Context context, String str, int i) {
        C0HZS c0hzsLIZIZ = PushChannelHelper.LJIIJJI(context).LIZIZ(i);
        if (c0hzsLIZIZ != null) {
            try {
                c0hzsLIZIZ.setAlias(context, str, i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushManager", "setAlias", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // X.C0HZS
    public void trackPush(Context context, int i, Object obj) {
        C0HZS c0hzsLIZIZ = PushChannelHelper.LJIIJJI(context).LIZIZ(i);
        if (c0hzsLIZIZ != null) {
            try {
                c0hzsLIZIZ.trackPush(context, i, obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushManager", "trackPush", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
