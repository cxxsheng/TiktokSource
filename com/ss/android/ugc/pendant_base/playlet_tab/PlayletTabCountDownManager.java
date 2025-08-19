package com.ss.android.ugc.pendant_base.playlet_tab;

import X.C1129840fOl;
import X.C1133490fUe;
import X.C1133560fUl;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant_base.playlet_tab.PlayletTabCountDownManager;
import com.ss.android.ugc.pendant_base.playlet_tab.network.IPlayletTabNetApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayletTabCountDownManager {
    public static CountDownTimer LIZIZ;
    public static final PlayletTabCountDownManager LIZ = new PlayletTabCountDownManager();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(479));
    public static final C1133490fUe LIZLLL = new CountDownTimer.CountDownTimerListener() { // from class: X.0fUe
        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
        public final void onStart() {
            C1129840fOl.LIZJ("PlayletTabCountDownManager", "CountDownTimer onStart is called.");
        }

        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
        public final void onFinish() throws JSONException {
            String strLJFF;
            C1133660fUv c1133660fUvLIZ;
            C1129840fOl.LIZJ("PlayletTabCountDownManager", "onFinish is called.");
            PlayletTabCountDownManager.LIZ.getClass();
            PlayletTabCountDownManager.LIZLLL(1.0f);
            C1133560fUl.LIZ.setValue(Boolean.FALSE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendTaskDone is called, from = ");
            sb.append("finish");
            C1129840fOl.LIZ("PlayletTabCountDownManager", StringBuilderCache.release(sb));
            C943390aY2 value = C1133560fUl.LJ.getValue();
            if (value != null && (c1133660fUvLIZ = value.LIZ()) != null) {
                strLJFF = c1133660fUvLIZ.LJFF();
            } else {
                strLJFF = null;
            }
            IPlayletTabNetApi iPlayletTabNetApi = C943380aY1.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playlet_tab_scene", 2);
            jSONObject.put("token", strLJFF);
            C943380aY1.LIZ(jSONObject, AFLambdaS383S0000000_25.get$arr$(643), AFLambdaS383S0000000_25.get$arr$(644));
        }

        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
        public final void onTick(long j) {
            float f;
            PlayletTabCountDownManager.LIZ.getClass();
            long jLIZ = PlayletTabCountDownManager.LIZ();
            if (jLIZ <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid total count: ");
                sb.append(jLIZ);
                String message = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(message, "message");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PlayletTabCountDownManager");
                sb2.append("(),");
                sb2.append(message);
                ALog.w("PlayletALogHelper", StringBuilderCache.release(sb2));
                f = 0.0f;
            } else {
                f = (jLIZ - j) / jLIZ;
            }
            Float fValueOf = Float.valueOf(f);
            if (fValueOf.floatValue() >= 0.0f) {
                PlayletTabCountDownManager.LIZLLL(fValueOf.floatValue());
            } else {
                C1129840fOl.LIZJ("PlayletTabCountDownManager", "onTick is called, invalid progress.");
            }
        }
    };

    public static long LIZ() {
        Long value = C1133560fUl.LIZLLL.getValue();
        if (value != null) {
            return value.longValue();
        }
        C1129840fOl.LIZIZ("PlayletTabCountDownManager", "Failed to get total count, using default value");
        return 0L;
    }

    public static void LIZIZ() {
        long jLIZ;
        long jLIZ2 = LIZ();
        Float value = C1133560fUl.LIZJ.getValue();
        if (value != null) {
            float fFloatValue = value.floatValue();
            LIZ.getClass();
            jLIZ = (long) (fFloatValue * LIZ());
        } else {
            jLIZ = 0;
        }
        long j = jLIZ2 - jLIZ;
        if (j < 0) {
            return;
        }
        CountDownTimer countDownTimer = LIZIZ;
        if (countDownTimer != null && countDownTimer.isPaused()) {
            C1129840fOl.LIZJ("PlayletTabCountDownManager", "resumeTimer is called.");
            CountDownTimer countDownTimer2 = LIZIZ;
            if (countDownTimer2 != null && countDownTimer2.isPaused()) {
                CountDownTimer countDownTimer3 = LIZIZ;
                if (countDownTimer3 != null) {
                    countDownTimer3.resume();
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resumeTimer to startTimer, millisUntilFinished = ");
            sb.append(j);
            sb.append('.');
            C1129840fOl.LIZJ("PlayletTabCountDownManager", StringBuilderCache.release(sb));
            LIZJ(j);
            return;
        }
        LIZJ(j);
    }

    public static void LIZLLL(float f) {
        C1133560fUl.LIZJ.setValue(Float.valueOf(RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f)));
    }

    public static void LIZJ(long j) {
        CountDownTimer countDownTimer = LIZIZ;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        LIZIZ = new CountDownTimer(j, 50L, LIZLLL);
        Lazy lazy = LIZJ;
        QmiHandler.removeCallbacksAndMessages2((Handler) lazy.getValue(), null);
        ((Handler) lazy.getValue()).postDelayed(new Runnable() { // from class: X.0fUg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean value = C1133560fUl.LIZIZ.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(C1133560fUl.LIZ.getValue(), bool)) {
                    CountDownTimer countDownTimer2 = PlayletTabCountDownManager.LIZIZ;
                    if (countDownTimer2 != null) {
                        countDownTimer2.start();
                    }
                    C1129840fOl.LIZJ("PlayletTabCountDownManager", "Timer started");
                }
            }
        }, 1000L);
    }
}
