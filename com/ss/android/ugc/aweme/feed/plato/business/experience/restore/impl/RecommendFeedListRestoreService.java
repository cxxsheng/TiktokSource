package com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl;

import X.C1240580iHN;
import X.C1240610iHQ;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.experiment.FeedRestoreConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedFilterChargeContent;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheDeleteNoPbAidConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheDeleteUsedAidConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiCheckSavedAidConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiDeleteWhenSaveConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedListRestoreInfoLoader;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedRestoreManager;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RecommendFeedListRestoreService implements IRecommendFeedListRestoreService {
    public static volatile RecommendFeedListRestoreService LIZ;

    public static RecommendFeedListRestoreService LJIIJ() {
        if (LIZ == null) {
            synchronized (RecommendFeedListRestoreService.class) {
                if (LIZ == null) {
                    LIZ = new RecommendFeedListRestoreService();
                }
            }
        }
        return LIZ;
    }

    public static IRecommendFeedListRestoreService LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecommendFeedListRestoreService.class, false);
        if (serviceFromMap != null) {
            return (IRecommendFeedListRestoreService) serviceFromMap;
        }
        return LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService
    public final synchronized void LIZJ() {
        C1240610iHQ c1240610iHQLIZ = RestoreChooseFirstFeedConfig.LIZ();
        Aweme awemeLJ = C1240580iHN.LJ();
        if (awemeLJ != null) {
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(awemeLJ);
            C1240580iHN.LJIIIZ(c1240610iHQLIZ.LJ(), c1240610iHQLIZ.LJFF(), listListOf);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService
    public final synchronized boolean LJ() {
        if (!FeedRestoreConfig.LIZ()) {
            return false;
        }
        return C1240580iHN.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService
    public final synchronized List<String> LIZ() {
        ArrayList arrayList;
        boolean z;
        List listLIZLLL = C1240580iHN.LIZLLL();
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZLLL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            boolean z2 = true;
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z || FeedListRestoreInfoLoader.LIZJ(str)) {
                z2 = false;
            }
            if (z2) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService
    public final synchronized void LJI() {
        List<String> list;
        if (!FeedRestoreConfig.LIZ()) {
            return;
        }
        FeedRestoreManager feedRestoreManager = FeedRestoreManager.a;
        List<String> list2 = CollectionsKt___CollectionsKt.toList(FeedListRestoreInfoLoader.LIZIZ());
        if (list2 != null) {
            for (String str : list2) {
                if (str.length() > 0) {
                    FeedListRestoreInfoLoader.LIZ(str);
                }
            }
        }
        if (UnconsumedFeedCacheDeleteUsedAidConfig.LIZ() && (list = CollectionsKt___CollectionsKt.toList((ConcurrentHashSet) FeedListRestoreInfoLoader.LIZIZ.getValue())) != null) {
            for (String str2 : list) {
                if (str2.length() > 0) {
                    FeedListRestoreInfoLoader.LIZ(str2);
                }
            }
        }
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            sb.append(File.separator);
            sb.append("feedrestorelist");
            FilesKt__UtilsKt.deleteRecursively(new File(StringBuilderCache.release(sb)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService
    public final synchronized void LJIIIIZZ() {
        int i;
        List<String> listLIZJ;
        List<String> list;
        if (!FeedRestoreConfig.LIZ()) {
            return;
        }
        FeedRestoreManager.f.clear();
        ConcurrentHashSet concurrentHashSetLIZIZ = FeedListRestoreInfoLoader.LIZIZ();
        ArrayList arrayList = new ArrayList();
        Iterator it = concurrentHashSetLIZIZ.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            Intrinsics.checkNotNull(str);
            if (str.length() > 0 && FeedListRestoreInfoLoader.LIZJ(str)) {
                arrayList.add(next);
            }
        }
        List<String> list2 = CollectionsKt___CollectionsKt.toList(arrayList);
        if (list2 != null) {
            i = 0;
            for (String str2 : list2) {
                if (str2.length() > 0) {
                    FeedListRestoreInfoLoader.LIZ(str2);
                    C1240580iHN.LIZIZ(str2);
                    i++;
                }
            }
        } else {
            i = 0;
        }
        if (UnconsumedFeedCacheDeleteUsedAidConfig.LIZ() && (list = CollectionsKt___CollectionsKt.toList((ConcurrentHashSet) FeedListRestoreInfoLoader.LIZIZ.getValue())) != null) {
            for (String str3 : list) {
                if (str3.length() > 0) {
                    FeedListRestoreInfoLoader.LIZ(str3);
                    C1240580iHN.LIZIZ(str3);
                }
            }
        }
        if (((Boolean) UnconsumedFeedCacheDeleteNoPbAidConfig.LIZ.getValue()).booleanValue() && (listLIZJ = C1240580iHN.LIZJ()) != null) {
            for (String str4 : listLIZJ) {
                if (str4.length() > 0) {
                    FeedListRestoreInfoLoader.LIZ(str4);
                    C1240580iHN.LIZIZ(str4);
                    i++;
                }
            }
        }
        if (i > 0) {
            FeedRestoreManager.h = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService
    public final synchronized FeedItemList LIZIZ(List<String> aidList) {
        Intrinsics.checkNotNullParameter(aidList, "aidList");
        return C1240580iHN.LJI(aidList);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService
    public final synchronized void LJII(String aid) {
        String jSONString;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!FeedRestoreConfig.LIZ()) {
            return;
        }
        FeedRestoreManager feedRestoreManager = FeedRestoreManager.a;
        if (aid.length() > 0) {
            List list = CollectionsKt___CollectionsKt.toList(FeedListRestoreInfoLoader.LIZIZ());
            if (list != null && list.contains(aid)) {
                FeedListRestoreInfoLoader.LIZ(aid);
                FeedRestoreManager.h = false;
                C1240580iHN.LIZIZ(aid);
            } else if (UnconsumedFeedCacheDeleteUsedAidConfig.LIZ()) {
                List list2 = CollectionsKt___CollectionsKt.toList((ConcurrentHashSet) FeedListRestoreInfoLoader.LIZIZ.getValue());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("usedAidList:");
                if (list2 == null) {
                    jSONString = null;
                } else {
                    jSONString = FormatExtensionKtKt.toJSONString(list2);
                }
                sb.append(jSONString);
                Logger.d("feedRestore", StringBuilderCache.release(sb));
                if (list2 != null && list2.contains(aid)) {
                    FeedListRestoreInfoLoader.LIZ(aid);
                    C1240580iHN.LIZIZ(aid);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService
    public final synchronized boolean LIZLLL(RestoreScene scene, Function0<? extends List<? extends Aweme>> dataGetter) {
        IAwemeService iAwemeServiceLJIJI;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dataGetter, "dataGetter");
        if (!FeedRestoreConfig.LIZ()) {
            return false;
        }
        List<? extends Aweme> listInvoke = dataGetter.invoke();
        if (listInvoke == null || listInvoke.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listInvoke) {
            if (((Set) FeedRestoreConfig.LIZJ.getValue()).contains(Integer.valueOf(((Aweme) obj).getAwemeType()))) {
                arrayList.add(obj);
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
        if (arrayList2.isEmpty()) {
            return false;
        }
        String strLJII = C1240580iHN.LJII();
        if (strLJII == null) {
            return false;
        }
        List<String> listLIZ = LIZ();
        if (((Boolean) UnconsumedFeedCacheMultiDeleteWhenSaveConfig.LIZ.getValue()).booleanValue()) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((Aweme) it2.next()).getAid());
            }
            Iterator it3 = ((ArrayList) listLIZ).iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (!((Boolean) UnconsumedFeedCacheMultiCheckSavedAidConfig.LIZ.getValue()).booleanValue() || !arrayList3.contains(str)) {
                    LJII(str);
                }
            }
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            Aweme aweme2 = (Aweme) it4.next();
            String aid = aweme2.getAid();
            if (!((Boolean) UnconsumedFeedCacheMultiCheckSavedAidConfig.LIZ.getValue()).booleanValue() || !CollectionsKt___CollectionsKt.contains(listLIZ, aid)) {
                if (aid != null && aid.length() != 0 && C1240580iHN.LIZ(aweme2, strLJII)) {
                    FeedListRestoreInfoLoader.LJ(scene, aid);
                    FeedRestoreManager feedRestoreManager = FeedRestoreManager.a;
                }
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService
    public final synchronized void LJFF(int i, long j, List preloadFeedList) {
        Intrinsics.checkNotNullParameter(preloadFeedList, "preloadFeedList");
        C1240580iHN.LJIIIZ(i, j, preloadFeedList);
    }
}
