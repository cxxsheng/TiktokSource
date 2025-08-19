package com.ss.android.ugc.aweme.bizmodule.guide;

import X.C1006140cBF;
import X.C972830bJW;
import X.C979700bUb;
import X.C989900bl3;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleKeva;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyTripGuideManager {
    public static final C972830bJW<NearbyTripGuideManager> LJIIIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(174));
    public final NearbyPageType LIZ;
    public final Lazy LIZIZ;
    public final Set<String> LIZJ;
    public volatile boolean LIZLLL;
    public Integer LJ;
    public volatile boolean LJFF;
    public List<String> LJI;
    public volatile boolean LJII;
    public Boolean LJIIIIZZ;

    public final Keva LJ() {
        return (Keva) this.LIZIZ.getValue();
    }

    public final NearbyFeedStyle LIZ() {
        if (LJI()) {
            String strLIZJ = LIZJ();
            if (LJI() && LIZIZ(strLIZJ)) {
                NearbyFeedStyleKeva nearbyFeedStyleKevaLIZ = NearbyFeedStyleKeva.LIZJ.LIZ(this.LIZ, true);
                if (nearbyFeedStyleKevaLIZ != null) {
                    return nearbyFeedStyleKevaLIZ.LIZ();
                }
                return null;
            }
            return NearbyFeedStyle.FULL;
        }
        return null;
    }

    public final String LIZJ() {
        C979700bUb c979700bUbLJIIJJI = C989900bl3.LJIIJJI(this.LIZ);
        if (c979700bUbLJIIJJI != null) {
            String strLJII = C1006140cBF.LJII(this.LIZ);
            Intrinsics.checkNotNullExpressionValue(strLJII, "getNearbyCityCode(...)");
            String strLIZ = c979700bUbLJIIJJI.LIZ("city_code", strLJII);
            if (strLIZ != null) {
                return strLIZ;
            }
        }
        String strLJII2 = C1006140cBF.LJII(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(strLJII2, "getNearbyCityCode(...)");
        return strLJII2;
    }

    public final boolean LJI() {
        Boolean boolValueOf;
        Boolean bool;
        if (this.LJII) {
            bool = this.LJIIIIZZ;
        } else {
            if (LJ().contains("dual_guide_ab")) {
                boolValueOf = Boolean.valueOf(LJ().getBoolean("dual_guide_ab", false));
            } else {
                boolValueOf = null;
            }
            this.LJIIIIZZ = boolValueOf;
            this.LJII = true;
            bool = this.LJIIIIZZ;
        }
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final NearbyCities.CityBean LIZLLL() {
        C979700bUb c979700bUbLJIIJJI;
        String strLIZ;
        try {
            c979700bUbLJIIJJI = C989900bl3.LJIIJJI(this.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.nea105", "gneaciwund", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (c979700bUbLJIIJJI != null && (strLIZ = c979700bUbLJIIJJI.LIZ("city_code", "")) != null && strLIZ.length() > 0) {
            Object objFromJson = new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c979700bUbLJIIJJI.LIZLLL), NearbyCities.CityBean.class);
            NearbyCities.CityBean cityBean = (NearbyCities.CityBean) objFromJson;
            cityBean.setCode(c979700bUbLJIIJJI.LIZ("city_code", ""));
            cityBean.setName(c979700bUbLJIIJJI.LIZ("roam_city_name", ""));
            return (NearbyCities.CityBean) objFromJson;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(this.LIZ);
        if (cityBeanLJIIJ == null) {
            NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(this.LIZ);
            if (cityBeanLIZIZ == null) {
                return null;
            }
            return cityBeanLIZIZ;
        }
        return cityBeanLJIIJ;
    }

    public NearbyTripGuideManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 291));
        new HashMap();
        this.LIZJ = SetsKt__SetsKt.mutableSetOf("fresh_stay_time");
    }

    public static boolean LJFF(String cityCode) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        if (cityCode.length() == 0) {
            return false;
        }
        String[] stringArray = C1006140cBF.LJIIZILJ(NearbyPageType.TAB_NEARBY).getStringArray("le_re_code_list", new String[0]);
        if (((stringArray == null || (listEmptyList = ArraysKt___ArraysKt.toList(stringArray)) == null) && (listEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null) || listEmptyList.isEmpty()) {
            return false;
        }
        return listEmptyList.contains(cityCode);
    }

    public final boolean LIZIZ(String str) {
        List<String> list;
        List<String> list2;
        String[] stringArray;
        if (LJFF(str) || str.length() == 0) {
            return false;
        }
        if (this.LJFF) {
            list2 = this.LJI;
        } else {
            if (LJ().contains("dual_guide_city_code_list") && (stringArray = LJ().getStringArray("dual_guide_city_code_list", new String[0])) != null) {
                list = ArraysKt___ArraysKt.toList(stringArray);
            } else {
                list = null;
            }
            this.LJI = list;
            this.LJFF = true;
            list2 = this.LJI;
        }
        if (list2 == null || !list2.contains(str)) {
            return false;
        }
        return true;
    }

    public final boolean LJII(String targetCityCode, String lastCityCode, NearbyFeedStyle curFeedStyle) {
        Intrinsics.checkNotNullParameter(targetCityCode, "targetCityCode");
        Intrinsics.checkNotNullParameter(lastCityCode, "lastCityCode");
        Intrinsics.checkNotNullParameter(curFeedStyle, "curFeedStyle");
        if (!LJI()) {
            return false;
        }
        if (LIZIZ(targetCityCode)) {
            if (LIZIZ(lastCityCode)) {
                return false;
            }
            NearbyFeedStyleKeva nearbyFeedStyleKevaLIZ = NearbyFeedStyleKeva.LIZJ.LIZ(this.LIZ, true);
            if (nearbyFeedStyleKevaLIZ != null && curFeedStyle == nearbyFeedStyleKevaLIZ.LIZ()) {
                return false;
            }
        } else if (LIZIZ(lastCityCode)) {
            if (curFeedStyle == NearbyFeedStyle.FULL) {
                return false;
            }
        } else if (curFeedStyle == NearbyFeedStyle.FULL) {
            return false;
        }
        return true;
    }
}
