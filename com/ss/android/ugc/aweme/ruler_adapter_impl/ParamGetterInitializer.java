package com.ss.android.ugc.aweme.ruler_adapter_impl;

import X.C716602kD;
import X.C721202kx;
import Y.AConsumerS114S0100000_27;
import android.os.SystemClock;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;

/* loaded from: classes21.dex */
public final class ParamGetterInitializer {
    public static long LIZ;
    public static long LIZIZ;
    public static boolean LIZJ = true;
    public static boolean LIZLLL;
    public static long LJ;
    public static Disposable LJFF;
    public static boolean LJI;

    public static void LIZ() {
        if (LJI) {
            return;
        }
        LJI = true;
        LIZ = SystemClock.elapsedRealtime();
        LIZIZ = SystemClock.elapsedRealtime();
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(93), 67));
        appMonitor.getActivityResumedOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(94), 67));
        appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(96), 67));
        C721202kx.LJIIJ(new C716602kD("has_agreed_privacy", AFLambdaS325S0000000_27.get$arr$(1354)));
        C721202kx.LJIIJ(new C716602kD("is_basic_mode", AFLambdaS297S0000000_1.get$arr$(801)));
        C721202kx.LJIIJ(new C716602kD("app_status", AFLambdaS325S0000000_27.get$arr$(1355)));
        C721202kx.LJIIJ(new C716602kD("cold_launch_duration", AFLambdaS325S0000000_27.get$arr$(1356)));
        C721202kx.LJIIJ(new C716602kD("hot_launch_duration", AFLambdaS325S0000000_27.get$arr$(1357)));
        C721202kx.LJIIJ(new C716602kD("current_page", AFLambdaS297S0000000_1.get$arr$(802)));
        C721202kx.LJIIJ(new C716602kD("is_in_splash", AFLambdaS325S0000000_27.get$arr$(1358)));
        C721202kx.LJIIJ(new C716602kD("location_request_interval", AFLambdaS325S0000000_27.get$arr$(1359)));
        C721202kx.LJIIJ(new C716602kD("is_teen_mode", AFLambdaS323S0000000_25.get$arr$(416)));
        C721202kx.LJIIJ(new C716602kD("enable_auto_read_clip_board", AFLambdaS325S0000000_27.get$arr$(1352)));
        C721202kx.LJIIJ(new C716602kD("enter_background_duration", AFLambdaS325S0000000_27.get$arr$(1353)));
    }
}
