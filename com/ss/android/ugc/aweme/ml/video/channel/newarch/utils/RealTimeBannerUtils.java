package com.ss.android.ugc.aweme.ml.video.channel.newarch.utils;

import X.C1688520tvr;
import X.C1B49;
import X.C2203171B4m;
import X.C549470La2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerBigShowCntMax;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerCacheSizeLimit;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerValidType;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestErrorReason;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.SingleBannerFilterReason;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.tab.MLFeedPreloadRepository;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RealTimeBannerUtils {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ML_CHANNEL_BANNER_REPO", 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(376));
    public static final Set<String> LIZJ = new LinkedHashSet();

    public static Map LIZLLL() {
        return (Map) LIZIZ.getValue();
    }

    public static void LJFF() {
        long jLongValue;
        Collection collectionValues = LIZLLL().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            C1B49 c1b49 = (C1B49) obj;
            Integer numLIZLLL = c1b49.LIZLLL();
            if (numLIZLLL != null && numLIZLLL.intValue() == 2) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long lLIZIZ = c1b49.LIZIZ();
                if (lLIZIZ != null) {
                    jLongValue = lLIZIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                if (!DateUtils.LJI(jCurrentTimeMillis, jLongValue)) {
                    arrayList.add(obj);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C1B49) it.next()).LJI(0);
        }
        LJII();
    }

    public static void LJII() {
        Map mapLIZLLL = LIZLLL();
        int size = LIZLLL().size();
        Lazy lazy = MLVideoBannerCacheSizeLimit.LIZ;
        if (size > ((Number) lazy.getValue()).intValue()) {
            int size2 = LIZLLL().size();
            mapLIZLLL = MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.toMap(C1688520tvr.LIZLLL(size2 - ((Number) lazy.getValue()).intValue(), size2, MapsKt___MapsKt.toList(LIZLLL()))));
        }
        try {
            LIZ.storeString("ML_CHANNEL_SHOW_BANNERS", GsonUtil.getGson().toJson(new C549470La2(mapLIZLLL)));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.ut.rea36", "ubanke", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static Map LJ() {
        Pair pair;
        boolean z;
        int iIntValue;
        boolean z2;
        Integer numLIZLLL;
        boolean z3;
        Map mapLIZLLL = LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapLIZLLL.entrySet()) {
            Integer numLIZ = ((C1B49) entry.getValue()).LIZ();
            if (numLIZ != null && numLIZ.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            Integer numLIZJ = ((C1B49) entry.getValue()).LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numLIZLLL2 = ((C1B49) entry.getValue()).LIZLLL();
            if (numLIZLLL2 != null && numLIZLLL2.intValue() == 2 && iIntValue >= ((Number) MLVideoBannerBigShowCntMax.LIZ.getValue()).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Integer numLIZLLL3 = ((C1B49) entry.getValue()).LIZLLL();
            if (((numLIZLLL3 != null && numLIZLLL3.intValue() == 1) || ((numLIZLLL = ((C1B49) entry.getValue()).LIZLLL()) != null && numLIZLLL.intValue() == 3)) && iIntValue >= 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z || z2 || z3) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Integer numLIZ2 = ((C1B49) entry2.getValue()).LIZ();
            if (numLIZ2 != null && numLIZ2.intValue() == 1) {
                pair = TuplesKt.to(entry2.getKey(), SingleBannerFilterReason.CLOSED);
            } else {
                pair = TuplesKt.to(entry2.getKey(), SingleBannerFilterReason.MAX_SHOW_TIME);
            }
            arrayList.add(pair);
        }
        return MapsKt__MapsKt.toMap(arrayList);
    }

    public static void LIZ(String str) {
        C1B49 c1b49 = (C1B49) LIZLLL().get(str);
        if (c1b49 != null) {
            c1b49.LJ(1);
        }
        LJII();
    }

    public static void LIZJ(String str) {
        int iIntValue;
        Set<String> set = LIZJ;
        if (set.contains(str)) {
            return;
        }
        set.add(str);
        C1B49 c1b49 = (C1B49) LIZLLL().get(str);
        if (c1b49 != null) {
            Integer numLIZJ = c1b49.LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            c1b49.LJI(Integer.valueOf(iIntValue + 1));
            c1b49.LJFF(Long.valueOf(System.currentTimeMillis()));
        }
        LJII();
    }

    public static void LIZIZ(MediumVideoBannerStruct banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        if (LIZLLL().containsKey(banner.confId)) {
            C1B49 c1b49 = (C1B49) LIZLLL().get(banner.confId);
            if (c1b49 != null) {
                c1b49.LJII(Integer.valueOf(banner.showStrategy));
            }
        } else {
            String str = banner.confId;
            if (str != null) {
                LIZLLL().put(str, new C1B49(0, 0, Integer.valueOf(banner.showStrategy), -1L));
            }
        }
        LJII();
    }

    public static Pair LJI(PullType pullType, int i) {
        if (MLVideoBannerStrategy.LIZ() != 1) {
            return new Pair(Boolean.FALSE, BannerRequestErrorReason.BANNER_CACHE_STRATEGY);
        }
        if (MLVideoBannerValidType.LIZ() == 0) {
            return new Pair(Boolean.FALSE, BannerRequestErrorReason.NOT_SUPPORT_BANNER);
        }
        if (!MLChannelNewArchExp.LIZ()) {
            return new Pair(Boolean.FALSE, BannerRequestErrorReason.NOT_MATCH_ARCH);
        }
        if (MLFeedPreloadRepository.LIZIZ()) {
            return new Pair(Boolean.FALSE, BannerRequestErrorReason.CHANNELED_INSERT);
        }
        if (C2203171B4m.LIZ()) {
            return new Pair(Boolean.FALSE, BannerRequestErrorReason.UG_INSERT);
        }
        if (pullType == PullType.FIRST_REQUEST) {
            if (!CacheSetting.LIZ().LJI() && !MLChannelCacheCategoryOpt.LIZ().LJJ()) {
                return new Pair(Boolean.FALSE, BannerRequestErrorReason.NOT_MATCH_CACHE_MODE);
            }
            return new Pair(Boolean.TRUE, null);
        }
        if (i == 0 && pullType == PullType.LOAD_MORE_OUTER) {
            return new Pair(Boolean.TRUE, null);
        }
        return new Pair(Boolean.FALSE, BannerRequestErrorReason.NOT_MATCH_PULL_TYPE);
    }
}
