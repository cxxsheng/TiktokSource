package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import X.C18YD;
import X.InterfaceC1569450qpo;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashPredictServiceImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SplashPredictServiceImpl implements ISplashPredictService {
    public static volatile SplashPredictServiceImpl LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(116));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(115));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 27));

    public static SplashPredictServiceImpl LIZJ() {
        if (LIZLLL == null) {
            synchronized (SplashPredictServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SplashPredictServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashPredictService
    public final boolean LIZIZ() {
        return ((Keva) this.LIZ.getValue()).contains(LIZLLL(LJ(System.currentTimeMillis())));
    }

    public final Calendar LJ(long j) {
        Calendar calendar = Calendar.getInstance((Locale) this.LIZIZ.getValue());
        calendar.setTimeInMillis(j);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public static String LIZLLL(Calendar calendar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(calendar.get(1));
        sb.append('-');
        sb.append(calendar.get(2) + 1);
        sb.append('-');
        sb.append(calendar.get(5));
        sb.append('-');
        sb.append(calendar.get(11));
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashPredictService
    public final void LIZ(List<? extends InterfaceC1569450qpo> list) {
        long jLJJIL;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                InterfaceC1569450qpo interfaceC1569450qpo = (InterfaceC1569450qpo) obj;
                if (StringUtilsKt.isNonNullOrEmpty(interfaceC1569450qpo.LJJI()) && (interfaceC1569450qpo.LIZJ() == 1 || interfaceC1569450qpo.LIZJ() == -1)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1569450qpo interfaceC1569450qpo2 = (InterfaceC1569450qpo) it.next();
                long jLJIIZILJ = interfaceC1569450qpo2.LJIIZILJ();
                if (interfaceC1569450qpo2 instanceof C18YD) {
                    jLJJIL = ((C18YD) interfaceC1569450qpo2).LJJIL();
                } else {
                    jLJJIL = 1209600000 + jLJIIZILJ;
                }
                Calendar calendarLJ = LJ(jLJIIZILJ);
                Calendar calendarLJ2 = LJ(jLJJIL);
                ArrayList arrayList2 = new ArrayList();
                while (calendarLJ.getTimeInMillis() <= calendarLJ2.getTimeInMillis()) {
                    arrayList2.add(LIZLLL(calendarLJ));
                    calendarLJ.add(11, 1);
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!((Keva) this.LIZ.getValue()).contains(str)) {
                        ((Keva) this.LIZ.getValue()).storeBoolean(str, true);
                    }
                }
            }
        }
        Task.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT).continueWith(new Continuation() { // from class: X.02eG
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Set<String> setKeySet;
                SplashPredictServiceImpl splashPredictServiceImpl = this.a;
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
                    ArrayList arrayList3 = new ArrayList();
                    Map<String, ?> all = ((Keva) splashPredictServiceImpl.LIZ.getValue()).getAll();
                    if (all != null && (setKeySet = all.keySet()) != null) {
                        for (String str2 : setKeySet) {
                            if (jCurrentTimeMillis > ((SimpleDateFormat) splashPredictServiceImpl.LIZJ.getValue()).parse(str2).getTime()) {
                                Intrinsics.checkNotNull(str2);
                                arrayList3.add(str2);
                            }
                        }
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        ((Keva) splashPredictServiceImpl.LIZ.getValue()).erase((String) it3.next());
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.se.SplashPredictServiceImpl$removeInvalidData$1", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
        }, Task.BACKGROUND_EXECUTOR);
    }
}
