package com.bytedance.ies.bullet.service.receiver;

import X.C439330H4m;
import X.InterfaceC439340H4n;
import android.content.Context;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class BulletReceiverCenter {
    public static final BulletReceiverCenter INSTANCE = new BulletReceiverCenter();
    public static final C439330H4m LIZ = new C439330H4m();
    public static boolean LIZIZ;

    public static void LIZIZ(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        C439330H4m c439330H4m = LIZ;
        c439330H4m.getClass();
        synchronized (c439330H4m.LIZ) {
            c439330H4m.LIZ.remove(containerId);
        }
    }

    public final void registerAllReceiver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!LIZIZ) {
                C439330H4m c439330H4m = LIZ;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c439330H4m, intentFilter);
                LIZIZ = true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.rec3.bul48", "regalrec4", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(String containerId, InterfaceC439340H4n listener) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C439330H4m c439330H4m = LIZ;
        c439330H4m.getClass();
        synchronized (c439330H4m.LIZ) {
            if (!c439330H4m.LIZ.containsKey(containerId)) {
                c439330H4m.LIZ.put(containerId, listener);
            }
        }
    }
}
