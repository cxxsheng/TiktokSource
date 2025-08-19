package com.ss.android.ugc.aweme.feed.cache.unconsumed;

import X.C1240580iHN;
import X.C1240610iHQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator;
import com.ss.android.ugc.aweme.feed.cache.loader.store.ItemInfoSaver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedFilterChargeContent;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnConsumedFeedCacheSaveConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiDeleteWhenSaveConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCachePreloadBestFeedConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.experience.filter.FeedFilterServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedListRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedRestoreManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class UnConsumedFeedListCacheService {
    public static final Lazy<UnConsumedFeedListCacheService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(846));
    public final AtomicBoolean LIZ = new AtomicBoolean(false);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
    public final void LIZ(int i) {
        boolean z;
        Object obj;
        Object objCreateFailure;
        List<IndexedValue> listTake;
        ?? r1;
        IAwemeService iAwemeServiceLJIJI;
        int size;
        boolean z2 = false;
        try {
            if (!this.LIZ.compareAndSet(false, true)) {
                return;
            }
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.unconsumed.UnConsumedFeedListCacheService", "choandsaunrca", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
            if (RestoreChooseFirstFeedConfig.LIZ().LIZJ() > 0) {
                if (!UnConsumedFeedCacheSaveConfig.LIZ(i)) {
                    this.LIZ.set(false);
                    return;
                }
                C1240610iHQ c1240610iHQLIZ = RestoreChooseFirstFeedConfig.LIZ();
                IRecommendFeedListRestoreService iRecommendFeedListRestoreServiceLJIIIZ = RecommendFeedListRestoreService.LJIIIZ();
                List<String> listLIZ = iRecommendFeedListRestoreServiceLJIIIZ.LIZ();
                if (!((Boolean) UnconsumedFeedCacheMultiDeleteWhenSaveConfig.LIZ.getValue()).booleanValue()) {
                    int iLIZLLL = c1240610iHQLIZ.LIZLLL();
                    if (listLIZ != null) {
                        size = listLIZ.size();
                    } else {
                        size = 0;
                    }
                    if (iLIZLLL <= size) {
                        if (UnconsumedFeedCachePreloadBestFeedConfig.LIZ()) {
                            iRecommendFeedListRestoreServiceLJIIIZ.LIZJ();
                            FeedRestoreManager feedRestoreManager = FeedRestoreManager.a;
                            FeedRestoreManager.h = true;
                        }
                        this.LIZ.set(false);
                        return;
                    }
                }
                FeedUnreadIndexHolder feedUnreadIndexHolder = FeedUnreadIndexHolder.LIZ;
                String strLIZIZ = c1240610iHQLIZ.LIZIZ();
                feedUnreadIndexHolder.getClass();
                int iLIZLLL2 = FeedUnreadIndexHolder.LIZLLL(strLIZIZ);
                if (iLIZLLL2 < 0) {
                    if (UnconsumedFeedCachePreloadBestFeedConfig.LIZ()) {
                        iRecommendFeedListRestoreServiceLJIIIZ.LIZJ();
                        FeedRestoreManager feedRestoreManager2 = FeedRestoreManager.a;
                        FeedRestoreManager.h = true;
                    }
                    this.LIZ.set(false);
                    return;
                }
                List listLIZIZ = FeedUnreadIndexHolder.LIZIZ(c1240610iHQLIZ.LIZIZ());
                if (listLIZIZ != null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(listLIZIZ);
                    if (!copyOnWriteArrayList.isEmpty() && iLIZLLL2 < copyOnWriteArrayList.size()) {
                        try {
                            List listSubList = copyOnWriteArrayList.subList(iLIZLLL2, copyOnWriteArrayList.size());
                            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : listSubList) {
                                if (((Set) RestoreChooseFirstFeedConfig.LIZJ.getValue()).contains(Integer.valueOf(((Aweme) obj2).getAwemeType()))) {
                                    arrayList.add(obj2);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                Aweme aweme = (Aweme) next;
                                if (RestoreChooseFirstFeedFilterChargeContent.LIZ() <= 0 || (iAwemeServiceLJIJI = AwemeService.LJIJI()) == null || !iAwemeServiceLJIJI.LJ(aweme)) {
                                    arrayList2.add(next);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                Aweme aweme2 = (Aweme) next2;
                                Lazy lazy = FeedFilterServiceImpl.LIZ;
                                String strLJI = c1240610iHQLIZ.LJI();
                                Intrinsics.checkNotNull(aweme2);
                                if (FeedFilterServiceImpl.LIZ(aweme2, strLJI) == null || (!r0.booleanValue())) {
                                    arrayList3.add(next2);
                                }
                            }
                            Result.m1866constructorimpl(arrayList3);
                            obj = arrayList3;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.unconsumed.UnConsumedFeedListCacheService", "choandsaunrca", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure2 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure2);
                            obj = objCreateFailure2;
                        }
                        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                        Object obj3 = obj;
                        if (zM1872isFailureimpl) {
                            obj3 = null;
                        }
                        List<? extends Aweme> list = (List) obj3;
                        if (list != null && !list.isEmpty()) {
                            Integer[] numArrLJIIJ = c1240610iHQLIZ.LJIIJ();
                            ArrayList arrayList4 = new ArrayList(numArrLJIIJ.length);
                            int i2 = 0;
                            for (Integer num : numArrLJIIJ) {
                                i2++;
                                try {
                                    arrayList4.add(TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(num.intValue())));
                                } catch (Throwable th2) {
                                    th = th2;
                                    z = false;
                                    this.LIZ.set(z);
                                    throw th;
                                }
                            }
                            Map<Integer, Integer> map = MapsKt__MapsKt.toMap(arrayList4);
                            Ref.IntRef intRef = new Ref.IntRef();
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            try {
                                ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
                                if (iCommonFeedServiceLJJJ != null) {
                                    iCommonFeedServiceLJJJ.LJIIL();
                                    objCreateFailure = FeedEvaluateServiceImpl.LIZ.LIZ(c1240610iHQLIZ.LJI(), list, map);
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.f.ca.unconsumed.UnConsumedFeedListCacheService", "choandsaunrca", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th3);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                                this.LIZ.set(false);
                                return;
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            List list2 = (List) objCreateFailure;
                            if (list2 != null && !list2.isEmpty() && !list.isEmpty() && list2.size() == list.size()) {
                                CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                                if (c1240610iHQLIZ.LIZ() > 0) {
                                    listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.withIndex(list2), new Comparator() { // from class: X.02CB
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t2, T t3) {
                                            return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((IndexedValue) t3).getValue(), (Integer) ((IndexedValue) t2).getValue());
                                        }
                                    }), c1240610iHQLIZ.LIZLLL()), c1240610iHQLIZ.LIZ());
                                } else {
                                    listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.withIndex(list2), new Comparator() { // from class: X.02CC
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t2, T t3) {
                                            return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((IndexedValue) t3).getValue(), (Integer) ((IndexedValue) t2).getValue());
                                        }
                                    }), c1240610iHQLIZ.LIZLLL());
                                }
                                for (IndexedValue indexedValue : listTake) {
                                    if (((Number) indexedValue.getValue()).intValue() >= c1240610iHQLIZ.LJIIIIZZ() && (r1 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, indexedValue.getIndex())) != 0) {
                                        copyOnWriteArrayList2.add(r1);
                                        if (!booleanRef.element) {
                                            intRef.element = ((Number) indexedValue.getValue()).intValue();
                                            objectRef.element = r1;
                                            booleanRef.element = true;
                                        }
                                    }
                                    z2 = false;
                                }
                                if (copyOnWriteArrayList2.isEmpty()) {
                                    if (UnconsumedFeedCachePreloadBestFeedConfig.LIZ()) {
                                        iRecommendFeedListRestoreServiceLJIIIZ.LIZJ();
                                        FeedRestoreManager feedRestoreManager3 = FeedRestoreManager.a;
                                        FeedRestoreManager.h = true;
                                    }
                                    this.LIZ.set(z2);
                                    return;
                                }
                                boolean zLIZLLL = iRecommendFeedListRestoreServiceLJIIIZ.LIZLLL(RestoreScene.SCENE_CHOOSE_FIRST_FEED, new ALambdaS565S0200000_40(copyOnWriteArrayList2, (CopyOnWriteArrayList<Aweme>) this, (UnConsumedFeedListCacheService) 11));
                                CopyOnWriteArrayList copyOnWriteArrayList3 = new CopyOnWriteArrayList();
                                if (UnconsumedFeedCachePreloadBestFeedConfig.LIZ()) {
                                    if (!((Boolean) UnconsumedFeedCacheMultiDeleteWhenSaveConfig.LIZ.getValue()).booleanValue() && listLIZ != null && !listLIZ.isEmpty()) {
                                        String str = null;
                                        for (String str2 : listLIZ) {
                                            int iLIZIZ = CacheEvaluator.LIZ.LIZIZ(str2, "local");
                                            if (iLIZIZ > intRef.element) {
                                                intRef.element = iLIZIZ;
                                                str = str2;
                                            }
                                        }
                                        if (str != null && str.length() > 0) {
                                            Aweme awemeLJFF = C1240580iHN.LJFF(str);
                                            T t2 = awemeLJFF;
                                            if (awemeLJFF == null) {
                                                t2 = (Aweme) objectRef.element;
                                            }
                                            objectRef.element = t2;
                                        }
                                    }
                                    T t3 = objectRef.element;
                                    if (t3 != 0) {
                                        copyOnWriteArrayList3.add(t3);
                                        FeedRestoreManager feedRestoreManager4 = FeedRestoreManager.a;
                                        FeedRestoreManager.h = true;
                                    }
                                } else {
                                    if (!zLIZLLL) {
                                        this.LIZ.set(false);
                                        return;
                                    }
                                    copyOnWriteArrayList3.addAll(copyOnWriteArrayList2);
                                }
                                ItemInfoSaver.LIZJ(copyOnWriteArrayList2);
                                CacheEvaluator.LIZ.LIZ(c1240610iHQLIZ.LJII(), copyOnWriteArrayList2);
                                iRecommendFeedListRestoreServiceLJIIIZ.LJFF(c1240610iHQLIZ.LJ(), c1240610iHQLIZ.LJFF(), copyOnWriteArrayList3);
                                this.LIZ.set(false);
                                return;
                            }
                            if (UnconsumedFeedCachePreloadBestFeedConfig.LIZ()) {
                                iRecommendFeedListRestoreServiceLJIIIZ.LIZJ();
                                FeedRestoreManager feedRestoreManager5 = FeedRestoreManager.a;
                                FeedRestoreManager.h = true;
                            }
                            this.LIZ.set(false);
                            return;
                        }
                        if (UnconsumedFeedCachePreloadBestFeedConfig.LIZ()) {
                            iRecommendFeedListRestoreServiceLJIIIZ.LIZJ();
                            FeedRestoreManager feedRestoreManager6 = FeedRestoreManager.a;
                            FeedRestoreManager.h = true;
                        }
                        this.LIZ.set(false);
                        return;
                    }
                }
                if (UnconsumedFeedCachePreloadBestFeedConfig.LIZ()) {
                    iRecommendFeedListRestoreServiceLJIIIZ.LIZJ();
                    FeedRestoreManager feedRestoreManager7 = FeedRestoreManager.a;
                    FeedRestoreManager.h = true;
                }
                this.LIZ.set(false);
                return;
            }
            this.LIZ.set(false);
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }
}
