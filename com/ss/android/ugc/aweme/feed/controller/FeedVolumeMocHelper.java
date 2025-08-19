package com.ss.android.ugc.aweme.feed.controller;

import X.C1020003s3;
import android.app.Activity;
import android.media.AudioManager;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.apimetric.WindowCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class FeedVolumeMocHelper {
    public static String LIZ;
    public static WeakReference<Aweme> LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(255));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(848));
    public static int LJ = -1;
    public static final PublishSubject<Integer> LJFF;
    public static Disposable LJI;
    public static Disposable LJII;
    public static final WeakHashMap<Activity, Boolean> LJIIIIZZ;

    public static AudioManager LIZJ() {
        return (AudioManager) LIZJ.getValue();
    }

    public static int LJ() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(LIZJ(), 3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.con2.fee45", "gstr1vo", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    static {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LJFF = publishSubjectCreate;
        LJIIIIZZ = new WeakHashMap<>();
    }

    public static int LIZIZ() {
        try {
            if (!LIZJ().isWiredHeadsetOn() && !LIZJ().isBluetoothScoOn()) {
                if (!LIZJ().isBluetoothA2dpOn()) {
                    return 0;
                }
                return 1;
            }
            return 1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.con2.fee45", "chhea1seplu3in", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public static String LIZLLL() {
        Aweme aweme;
        WeakReference<Aweme> weakReference = LIZIZ;
        if (weakReference != null && (aweme = weakReference.get()) != null) {
            if (aweme.isAd()) {
                return "ad";
            }
            if (aweme.isLive()) {
                return "live";
            }
            return "general_video";
        }
        return "";
    }

    public static void LIZ(Activity activity) {
        Window.Callback callback;
        WeakHashMap<Activity, Boolean> weakHashMap = LJIIIIZZ;
        Boolean bool = weakHashMap.get(activity);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        weakHashMap.put(activity, bool2);
        WindowCallback.e.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window != null && (callback = window.getCallback()) != null) {
            WindowCallback windowCallback = new WindowCallback(callback);
            window.setCallback(windowCallback);
            AFLambdaS398S0000000_40 aFLambdaS398S0000000_40 = AFLambdaS398S0000000_40.get$arr$(44);
            Intrinsics.checkNotNullParameter(aFLambdaS398S0000000_40, "<set-?>");
            windowCallback.c = aFLambdaS398S0000000_40;
        }
    }

    public static float LJFF(int i) {
        float fRoundToInt = -1.0f;
        try {
            float fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = (GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(LIZJ(), 3) * 1.0f) / ((Number) LIZLLL.getValue()).intValue();
            fRoundToInt = (MathKt__MathJVMKt.roundToInt(fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume * r1) * 1.0f) / ((float) Math.pow(10.0d, i));
            return fRoundToInt;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.con2.fee45", "gstr1vopct", "java/lang/Throwable", ProfileManager.VERSION);
            return fRoundToInt;
        }
    }

    public static float LJI(int i) {
        float fIntValue;
        try {
            fIntValue = (i * 1.0f) / ((Number) LIZLLL.getValue()).intValue();
            try {
                fIntValue = (MathKt__MathJVMKt.roundToInt(fIntValue * r1) * 1.0f) / ((float) Math.pow(10.0d, 2));
                return fIntValue;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.con2.fee45", "gvopct", "java/lang/Throwable", ProfileManager.VERSION);
                return fIntValue;
            }
        } catch (Throwable th2) {
            th = th2;
            fIntValue = -1.0f;
        }
    }

    public static void LJII(String str, boolean z) {
        if (z) {
            LIZ = str;
        } else {
            if (C1020003s3.LIZIZ(str) || !C1020003s3.LIZ(LIZ, str)) {
                return;
            }
            LIZ = "";
        }
    }

    public static void LJIIIIZZ(Aweme aweme, boolean z) {
        Aweme aweme2;
        if (aweme != null) {
            if (z) {
                LIZIZ = new WeakReference<>(aweme);
                return;
            }
            WeakReference<Aweme> weakReference = LIZIZ;
            if (weakReference != null) {
                aweme2 = weakReference.get();
            } else {
                aweme2 = null;
            }
            if (!Intrinsics.areEqual(aweme, aweme2)) {
                return;
            }
            LIZIZ = null;
        }
    }
}
