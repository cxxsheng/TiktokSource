package com.ss.android.ad.splash.core;

import X.C18YD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAdGradeRepertory {
    public static final Lazy<SplashAdGradeRepertory> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS342S0000000_44.get$arr$(86));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(148));

    public final Keva LIZIZ() {
        return (Keva) this.LIZ.getValue();
    }

    public final int LIZJ() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(LIZIZ().getLong("marketing_last_show_time", 0L));
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance()");
        if (calendar.get(1) != calendar2.get(1) || calendar.get(6) != calendar2.get(6)) {
            return 0;
        }
        return LIZIZ().getInt("marketing_today_show_count", 0);
    }

    public final boolean LIZ() {
        int i = LIZIZ().getInt("marketing_show_limit", 0);
        int iLIZJ = LIZJ();
        if (i != 0 && iLIZJ >= i) {
            return false;
        }
        if (System.currentTimeMillis() - LIZIZ().getLong("marketing_last_show_time", 0L) < LIZIZ().getLong("marketing_show_interval", 0L)) {
            return false;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.SplashAdGradeRepertory", "getMarketingSplashInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (((List) new Gson().fromJson(LIZIZ().getString("marketing_info", null), new TypeToken<List<? extends Long>>() { // from class: X.01mM
        }.getType())) == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(List<C18YD> list) {
        try {
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<C18YD> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(it.next().k));
                }
                LIZIZ().storeString("marketing_info", new Gson().toJson(arrayList));
            } else {
                LIZIZ().storeString("marketing_info", null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.SplashAdGradeRepertory", "saveMarketingSplashInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
