package com.ss.android.ugc.aweme.feed.cache.evaluator;

import X.C02E1;
import X.C02E2;
import X.C02E3;
import X.C5836029f;
import X.InterfaceC1240000iGR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheEvaluatorUseServer;
import com.ss.android.ugc.aweme.feed.cache.experiment.RemoveScoreFilterOpt;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheChooseOpt;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheEvaluatorConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheTimelinessConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheTimelinessOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateUseV2Config;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CacheEvaluator implements InterfaceC1240000iGR {
    public static final CacheEvaluator LIZ = new CacheEvaluator();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((CacheEvaluator$loader$2) new Function0<KevaCacheEvaluateLoader>() { // from class: com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator$loader$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ KevaCacheEvaluateLoader invoke() {
            return new KevaCacheEvaluateLoader();
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((CacheEvaluator$config$2) new Function0<C02E1>() { // from class: com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02E1 invoke() {
            C02E1 c02e1 = FeedCacheEvaluatorConfig.LIZ;
            return (C02E1) FeedCacheEvaluatorConfig.LIZIZ.getValue();
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((CacheEvaluator$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = FeedCacheChooseOpt.LIZ;
            return Boolean.valueOf(((Boolean) FeedCacheChooseOpt.LIZ.getValue()).booleanValue());
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((CacheEvaluator$feedCacheTimelinessOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator$feedCacheTimelinessOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = FeedCacheTimelinessOpt.LIZ;
            return Boolean.valueOf(((Boolean) FeedCacheTimelinessOpt.LIZ.getValue()).booleanValue());
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((CacheEvaluator$feedCacheTimelinessConfig$2) new Function0<C02E2>() { // from class: com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator$feedCacheTimelinessConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02E2 invoke() {
            C02E2 c02e2 = FeedCacheTimelinessConfig.LIZ;
            return (C02E2) FeedCacheTimelinessConfig.LIZIZ.getValue();
        }
    });

    public static C02E3 LIZJ() {
        return (C02E3) LIZIZ.getValue();
    }

    public static int LJFF(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (aid.length() == 0) {
            return -1;
        }
        Integer num = (Integer) LIZJ().LIZIZ(Integer.TYPE, "TIMELINESS", aid);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean LJ(String str, List list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C02E1) LIZJ.getValue()).LIZJ());
        sb.append('_');
        sb.append(str);
        sb.append("_server");
        return LIZLLL(StringBuilderCache.release(sb), "SCORE_SERVER", list);
    }

    @Override // X.InterfaceC1240000iGR
    public final int LIZIZ(String aid, String type) {
        Integer num;
        long jLongValue;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!((Boolean) LIZLLL.getValue()).booleanValue()) {
            return -1;
        }
        int iIntValue = 0;
        if (aid.length() == 0) {
            return -1;
        }
        if (Intrinsics.areEqual(type, "local")) {
            iIntValue = LIZJ().LJFF(aid);
        } else if (Intrinsics.areEqual(type, "server") && (num = (Integer) LIZJ().LIZIZ(Integer.TYPE, "SCORE_SERVER", aid)) != null) {
            iIntValue = num.intValue();
        }
        if (((Boolean) LJ.getValue()).booleanValue()) {
            int iLJFF = LJFF(aid);
            Long l = (Long) LIZJ().LIZIZ(Long.TYPE, "CREATE_TIME", aid);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (iLJFF > 0 && jLongValue > 0 && (System.currentTimeMillis() / 1000) - jLongValue > iLJFF * 60 * 60) {
                return (int) (iIntValue * ((C02E2) LJFF.getValue()).LIZJ());
            }
        }
        return iIntValue;
    }

    @Override // X.InterfaceC1240000iGR
    public final boolean LIZ(String source, final List<? extends Aweme> list) {
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        long jLIZJ;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(list, "list");
        Lazy lazy = LIZJ;
        long jLIZ = ((C02E1) lazy.getValue()).LIZ();
        if (!list.isEmpty()) {
            if (((Boolean) LIZLLL.getValue()).booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((C02E1) lazy.getValue()).LIZJ());
                sb.append('_');
                sb.append(source);
                String strRelease = StringBuilderCache.release(sb);
                try {
                    ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
                    if (iCommonFeedServiceLJJJ != null) {
                        iCommonFeedServiceLJJJ.LJIIL();
                        objCreateFailure = FeedEvaluateServiceImpl.LIZ.LIZ(strRelease, list, ((C02E1) lazy.getValue()).LIZLLL());
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.eva1.CacheEvaluator", "syncSave", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                } else {
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    List list2 = (List) objCreateFailure;
                    if (list2 != null && !list2.isEmpty() && list2.size() == list.size()) {
                        int i = 0;
                        for (Object obj : list2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            int iIntValue = ((Number) obj).intValue();
                            String aid = list.get(i).getAid();
                            if (aid != null && aid.length() != 0 && (((Boolean) RemoveScoreFilterOpt.LIZ.getValue()).booleanValue() || (iIntValue >= 0 && iIntValue <= 100))) {
                                LIZ.getClass();
                                if (LIZJ().LJ(iIntValue, jLIZ, aid) && ArraysKt___ArraysKt.contains((String[]) FeedEvaluateUseV2Config.LIZIZ.getValue(), strRelease)) {
                                    C02E3 c02e3LIZJ = LIZJ();
                                    ICommonFeedService iCommonFeedServiceLJJJ2 = CommonFeedServiceImpl.LJJJ();
                                    if (iCommonFeedServiceLJJJ2 != null) {
                                        iCommonFeedServiceLJJJ2.LJIIL();
                                        jLIZJ = FeedEvaluateServiceImpl.LIZ.LIZJ(strRelease);
                                    } else {
                                        jLIZJ = 0;
                                    }
                                    c02e3LIZJ.LIZ(Long.valueOf(jLIZJ), "CONTENT_EVALUATOR_VERSION", aid);
                                }
                            }
                            i = i2;
                        }
                        if (((Boolean) FeedCacheEvaluatorUseServer.LIZ.getValue()).booleanValue()) {
                            LJ(source, list);
                        }
                        try {
                            ICommonFeedService iCommonFeedServiceLJJJ3 = CommonFeedServiceImpl.LJJJ();
                            if (iCommonFeedServiceLJJJ3 != null) {
                                iCommonFeedServiceLJJJ3.LJIIL();
                                objCreateFailure2 = FeedEvaluateServiceImpl.LIZ.LIZIZ(((C02E2) LJFF.getValue()).LIZIZ() + '_' + source, list);
                            } else {
                                objCreateFailure2 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ca.eva1.CacheEvaluator", "cacheTimeliness", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                        if (thM1869exceptionOrNullimpl2 != null) {
                            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl2);
                        }
                        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = listEmptyList;
                        }
                        List list3 = (List) objCreateFailure2;
                        if (list3 != null && !list3.isEmpty() && list3.size() == list.size()) {
                            int i3 = 0;
                            for (Object obj2 : list3) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                float fFloatValue = ((Number) obj2).floatValue();
                                String aid2 = list.get(i3).getAid();
                                if (aid2 != null && aid2.length() != 0) {
                                    LIZ.getClass();
                                    LIZJ().LIZ(Integer.valueOf((int) fFloatValue), "TIMELINESS", aid2);
                                    LIZJ().LIZ(Long.valueOf(list.get(i3).getCreateTime()), "CREATE_TIME", aid2);
                                }
                                i3 = i4;
                            }
                        }
                        z = true;
                    }
                }
            } else {
                z = false;
            }
            if (!C5836029f.LIZ()) {
                return z;
            }
            Runnable runnable = new Runnable() { // from class: X.029u
                public CallbackRunnable _d_p;

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                /* JADX WARN: Removed duplicated region for block: B:44:0x00fc  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 368
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC5851029u.run():void");
                }
            };
            AtomicBoolean atomicBoolean = PlaytimeEvaluatorHelper.LIZ;
            ((ExecutorService) PlaytimeEvaluatorHelper.LJFF.getValue()).submit(runnable);
            return z;
        }
        return false;
    }

    public static boolean LIZLLL(String str, String str2, List list) {
        Object objCreateFailure;
        long jLIZJ;
        Object obj = null;
        try {
            ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
            if (iCommonFeedServiceLJJJ != null) {
                iCommonFeedServiceLJJJ.LJIIL();
                objCreateFailure = FeedEvaluateServiceImpl.LIZ.LIZIZ(str, list);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.eva1.CacheEvaluator", "saveScore", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        List list2 = (List) obj;
        if (list2 == null || list2.isEmpty() || list2.size() != list.size()) {
            return false;
        }
        int i = 0;
        for (Object obj2 : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue = ((Number) obj2).floatValue();
            String aid = ((Aweme) list.get(i)).getAid();
            if (aid == null || aid.length() == 0) {
                return false;
            }
            LIZ.getClass();
            LIZJ().LIZ(Integer.valueOf((int) fFloatValue), str2, aid);
            C02E3 c02e3LIZJ = LIZJ();
            ICommonFeedService iCommonFeedServiceLJJJ2 = CommonFeedServiceImpl.LJJJ();
            if (iCommonFeedServiceLJJJ2 != null) {
                iCommonFeedServiceLJJJ2.LJIIL();
                jLIZJ = FeedEvaluateServiceImpl.LIZ.LIZJ(str);
            } else {
                jLIZJ = 0;
            }
            c02e3LIZJ.LIZ(Long.valueOf(jLIZJ), "CONTENT_EVALUATOR_VERSION", aid);
            i = i2;
        }
        return true;
    }
}
