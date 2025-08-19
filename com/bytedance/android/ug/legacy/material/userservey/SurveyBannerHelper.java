package com.bytedance.android.ug.legacy.material.userservey;

import X.C1920030zxG;
import Y.AConsumerS134S0100000_47;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS406S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SurveyBannerHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SurveyBannerHelper$localSurveyBannerInfos$2) new Function0<List<? extends C1920030zxG>>() { // from class: com.bytedance.android.ug.legacy.material.userservey.SurveyBannerHelper$localSurveyBannerInfos$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends C1920030zxG> invoke() {
            List<C1920030zxG> list = LocalSurveyBannerListExp.LIZ;
            return (List) LocalSurveyBannerListExp.LIZIZ.getValue();
        }
    });
    public static final Keva LIZIZ;
    public static Disposable LIZJ;
    public static C1920030zxG LIZLLL;
    public static PthreadTimer LJ;
    public static long LJFF;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("SURVEY_LOCAL_BANNER_REPO_KEY", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LJFF = -1L;
    }

    @JvmStatic
    public static final void LIZ() {
        TeenModeServiceProxy teenModeServiceProxy = TeenModeServiceProxy.INSTANCE;
        if (!teenModeServiceProxy.isTeenModeON()) {
            Lazy lazy = LIZ;
            if (!((List) lazy.getValue()).isEmpty()) {
                for (C1920030zxG c1920030zxG : (List) lazy.getValue()) {
                    if (!LIZIZ.getBoolean(c1920030zxG.LIZIZ(), false)) {
                        LIZLLL = c1920030zxG;
                    }
                }
                C1920030zxG c1920030zxG2 = LIZLLL;
                if (c1920030zxG2 == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("localSurveyBannerInfo is null, banner list is ");
                    sb.append(LIZ.getValue());
                    ALog.d("SurveyBannerHelper", StringBuilderCache.release(sb));
                    return;
                }
                int iLJI = c1920030zxG2.LJI();
                if (iLJI > 0) {
                    long j = iLJI * 1000;
                    LJFF = j;
                    PthreadTimer pthreadTimer = LJ;
                    if (pthreadTimer != null) {
                        pthreadTimer.cancel();
                    }
                    PthreadTimer pthreadTimer2 = new PthreadTimer("SurveyBannerHelper");
                    LJ = pthreadTimer2;
                    pthreadTimer2.schedule(new SurveyBannerHelper$timeSchedule$1$1(j, c1920030zxG2), j);
                }
                LIZJ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS134S0100000_47((Function1) AFLambdaS406S0000000_47.get$arr$(2), 11));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refuse show Banner, teen mode is ");
        sb2.append(teenModeServiceProxy.isTeenModeON());
        sb2.append(", localSurveyBannerInfo: ");
        sb2.append(LIZ.getValue());
        ALog.d("SurveyBannerHelper", StringBuilderCache.release(sb2));
    }
}
