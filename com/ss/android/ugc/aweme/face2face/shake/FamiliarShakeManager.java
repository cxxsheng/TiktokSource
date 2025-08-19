package com.ss.android.ugc.aweme.face2face.shake;

import X.C1381380lwT;
import X.C1465205hf;
import X.C1HR4;
import X.C2246981CqL;
import X.C2250391Cvq;
import X.C2361691HQe;
import X.C2361711HQg;
import X.C3209016e;
import X.RunnableC2250401Cvr;
import Y.ACallableS139S0200000_48;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.ies.motion.MotionConfig;
import com.bytedance.ies.motion.MotionSensitivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeAction;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeManager;
import com.ss.android.ugc.aweme.nunki.FamiliarShakeDegradeAB;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarShakeManager {
    public static int LIZ;
    public static int LIZIZ;
    public static boolean LIZJ;
    public static IMotionDetector LJ;
    public static final FamiliarShakeAction LIZLLL = new FamiliarShakeAction();
    public static final ExecutorService LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public static void LJ() {
        C2246981CqL.LIZ("stopSync");
        if (LIZJ) {
            IMotionDetector iMotionDetector = LJ;
            if (iMotionDetector != null) {
                iMotionDetector.stop();
            }
            LIZJ = false;
        }
    }

    public static boolean LIZ() {
        Integer numLIZIZ;
        if (C3209016e.LIZ() != 0 && (numLIZIZ = C1465205hf.LIZLLL.LIZIZ(AccountProxyService.userService().getCurUserId())) != null && numLIZIZ.intValue() == 0 && C1381380lwT.LIZ() && ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            return true;
        }
        return false;
    }

    public static void LIZJ() {
        if (((Boolean) FamiliarShakeDegradeAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        C2250391Cvq c2250391Cvq = C2250391Cvq.a;
        try {
            if (ABManager.getInstance().getIntValue(true, "familiar_shake_no_guard_enable_type", 31744, 0) != 0) {
                if (!C2250391Cvq.b) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(c2250391Cvq);
                    C2250391Cvq.b = true;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fac1.sha16.FamiliarShareManagerSensorGuard", "guard", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C2246981CqL.LIZ("startSync");
        if (LIZJ) {
            return;
        }
        if (LIZ()) {
            LIZIZ();
        } else {
            C2246981CqL.LIZ("shake not enable, skip start");
        }
    }

    public static void LIZIZ() {
        C2246981CqL.LIZ("realStart");
        if (!LIZJ) {
            LIZJ = true;
            if (LJ == null || LIZ != LIZIZ) {
                int i = LIZIZ;
                LIZ = i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createDetector, frequencyMode=");
                sb.append(i);
                C2246981CqL.LIZ(StringBuilderCache.release(sb));
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                MotionConfig.Builder builder = new MotionConfig.Builder();
                builder.LIZ = "familiar";
                builder.LIZIZ = 100;
                MotionSensitivity motionSensitivity = MotionSensitivity.MEDIUM;
                Intrinsics.checkNotNullParameter(motionSensitivity, "<set-?>");
                builder.LJI = motionSensitivity;
                String str = (String) FamiliarMotionKitConfig.LIZ.getValue();
                if (str == null) {
                    str = "";
                }
                builder.LJIIIIZZ = str;
                builder.LJIIJ = "bpea-device_douyidou_familiar_scene";
                builder.LJ = false;
                if (i == 1) {
                    builder.LJII = 2;
                }
                MotionConfig motionConfigLIZ = builder.LIZ(applicationContext);
                C2361711HQg.LIZ.getClass();
                IMotionDetector iMotionDetectorLIZ = C2361711HQg.LIZ(motionConfigLIZ);
                C2361691HQe c2361691HQe = new C2361691HQe(motionSensitivity);
                c2361691HQe.LJI = false;
                iMotionDetectorLIZ.LIZLLL(c2361691HQe);
                iMotionDetectorLIZ.LIZJ(new C1HR4() { // from class: X.1CqD
                    @Override // X.C1HR4
                    public final boolean LIZIZ() {
                        return FamiliarShakeManager.LIZLLL.LJIIIIZZ();
                    }

                    @Override // X.C1HR4
                    public final void LIZ() {
                        FamiliarShakeAction familiarShakeAction = FamiliarShakeManager.LIZLLL;
                        familiarShakeAction.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onShakeTrigger, lastTime:");
                        sb2.append(FamiliarShakeAction.a);
                        sb2.append(", current:");
                        sb2.append(jElapsedRealtime);
                        C2246981CqL.LIZ(StringBuilderCache.release(sb2));
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            C2246981CqL.LIZ("onShake() showNotification");
                            FamiliarShakeAction.a = jElapsedRealtime;
                            Task.call(new ACallableS139S0200000_48(familiarShakeAction, currentActivity, 0), Task.UI_THREAD_EXECUTOR);
                        }
                    }
                });
                LJ = iMotionDetectorLIZ;
            }
            IMotionDetector iMotionDetector = LJ;
            if (iMotionDetector != null) {
                iMotionDetector.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            }
        }
    }

    public static void LIZLLL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopAsync, ");
        sb.append(reason);
        C2246981CqL.LIZ(StringBuilderCache.release(sb));
        LJFF.execute(new RunnableC2250401Cvr(AFLambdaS346S0000000_48.get$arr$(130)));
    }

    public static void LJFF(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchFrequencyMode, isLowFrequency=");
        sb.append(z);
        C2246981CqL.LIZ(StringBuilderCache.release(sb));
        LIZIZ = z ? 1 : 0;
        if (LIZ == z) {
            C2246981CqL.LIZ("switchFrequencyMode, skip");
        } else {
            LJFF.execute(new RunnableC2250401Cvr(AFLambdaS346S0000000_48.get$arr$(131)));
        }
    }
}
