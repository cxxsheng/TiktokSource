package com.bytedance.locallife.aweme.groupon.basic.mob;

import X.C1002580c5V;
import X.C1006140cBF;
import X.C500380Jd3;
import X.C972830bJW;
import X.C979750bUg;
import X.C985030bdC;
import X.C989900bl3;
import X.C993790brK;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.ugc.aweme.NearbyFeedDualAnchorInfoStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyMobCommonManager {
    public static final C972830bJW<NearbyMobCommonManager> LJI = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(31));
    public final NearbyPageType LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final HashMap<String, Triple<Long, NearbyCities.CityBean, NearbyFeedStyle>> LIZLLL;
    public final Set<String> LJ;
    public String LJFF;

    public final Map<String, String> LIZ() {
        JSONObject jSONObject = new JSONObject();
        String strLJIIIIZZ = C1006140cBF.LJIIIIZZ(this.LIZ);
        try {
            jSONObject.put("tab_city_code_L2", C1006140cBF.LJII(NearbyPageType.TAB_NEARBY));
            Result.m1866constructorimpl(jSONObject.put("tab_city_code_L3", strLJIIIIZZ));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.mob.NearbyMobCommonManager", "getAlgorithmMobParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        linkedHashMap.put("fresh_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZJ() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = r5.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            if (r1 == r0) goto Lc
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            return r0
        Lc:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r5.LIZ
            java.lang.String r1 = X.C997300bwz.LIZIZ(r0)
            java.lang.String r0 = "life_homepage_fresh_type"
            r4.put(r0, r1)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r5.LIZ
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LIZIZ(r0)
            java.lang.String r3 = ""
            if (r0 == 0) goto L2c
            java.lang.String r1 = r0.getName()
            if (r1 != 0) goto L2d
        L2c:
            r1 = r3
        L2d:
            java.lang.String r0 = "current_location_city"
            r4.put(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper.LIZLLL
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r5.LIZ
            com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper r0 = X.C975750bOE.LIZ(r0)
            if (r0 == 0) goto L60
            X.0bi5 r2 = r0.LIZ()
            if (r2 == 0) goto L46
            java.lang.String r1 = r2.LIZJ
            if (r1 != 0) goto L47
        L46:
            r1 = r3
        L47:
            java.lang.String r0 = "previous_enter_from"
            r4.put(r0, r1)
            if (r2 == 0) goto L52
            java.lang.String r1 = r2.LIZLLL
            if (r1 != 0) goto L53
        L52:
            r1 = r3
        L53:
            java.lang.String r0 = "previous_enter_method"
            r4.put(r0, r1)
            java.util.Map r0 = r5.LIZLLL(r3)
            r4.putAll(r0)
            return r4
        L60:
            r2 = 0
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager.LIZJ():java.util.Map");
    }

    public final HashMap<String, String> LJ() {
        String str;
        String name;
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return new HashMap<>();
        }
        HashMap<String, String> map = new HashMap<>();
        NearbyFeedStyle nearbyFeedStyleLJFF = C1002580c5V.LIZIZ.LIZ(this.LIZ).LIZJ().LJFF();
        if (nearbyFeedStyleLJFF != null && nearbyFeedStyleLJFF.isDual()) {
            str = "life_dual";
        } else {
            str = "full";
        }
        map.put("life_homepage_fresh_type", str);
        map.put("enter_from", C979750bUg.LJIIJ(this.LIZ));
        String strLJII = NearbyC2CardMobUtils.LJII(this.LIZ);
        if (strLJII == null) {
            strLJII = "";
        }
        map.put("tab_city", strLJII);
        String strLJII2 = NearbyC2CardMobUtils.LJII(this.LIZ);
        if (strLJII2 == null) {
            strLJII2 = "";
        }
        map.put("city_name", strLJII2);
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(this.LIZ);
        if (cityBeanLIZIZ == null || (name = cityBeanLIZIZ.getName()) == null) {
            name = "";
        }
        map.put("current_location_city", name);
        map.putAll(LIZLLL(""));
        return map;
    }

    public NearbyMobCommonManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = "";
        this.LIZLLL = new HashMap<>();
        this.LJ = SetsKt__SetsKt.mutableSetOf("fresh_stay_time");
        this.LJFF = C500380Jd3.LIZ();
    }

    public final Map<String, String> LIZIZ(Aweme aweme) {
        boolean z;
        Object obj;
        Object obj2;
        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct;
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.LIZ);
        if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJI()) {
            z = true;
        } else {
            z = false;
        }
        String str = "0";
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_dual_auto", obj);
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ2 = C985030bdC.LIZ(this.LIZ);
        if (nearbyTabPopupMenuManagerLIZ2 != null && nearbyTabPopupMenuManagerLIZ2.LJ()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("purchase_icon", obj2);
        if (aweme != null) {
            int i = aweme.nearbyOuterCardOrder;
            if (i > 0) {
                map.put("life_dual_order", String.valueOf(i));
            }
            nearbyFeedDualAnchorInfoStruct = aweme.nearbyFeedDualAnchorInfo;
        } else {
            nearbyFeedDualAnchorInfoStruct = null;
        }
        String str2 = "";
        if (nearbyFeedDualAnchorInfoStruct != null) {
            if (AwemeRawAdExtensions.LJIIZILJ(nearbyFeedDualAnchorInfoStruct.getName()) || AwemeRawAdExtensions.LJIIZILJ(nearbyFeedDualAnchorInfoStruct.getAnchorIconText())) {
                str = ProfileManager.VERSION;
            }
            map.put("is_show_anchor", str);
            String name = nearbyFeedDualAnchorInfoStruct.getName();
            if (name != null) {
                str2 = name;
            }
            map.put("anchor_text", str2);
            return map;
        }
        map.put("is_show_anchor", "0");
        map.put("anchor_text", "");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.aweme.feed.model.NearbyCities.CityBean r10) {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r9.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r7 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            if (r0 == r7) goto L7
            return
        L7:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LIZIZ(r0)
            java.lang.String r2 = ""
            if (r0 == 0) goto L15
            java.lang.String r4 = r0.getCode()
            if (r4 != 0) goto L16
        L15:
            r4 = r2
        L16:
            if (r10 == 0) goto L1e
            java.lang.String r5 = r10.getCode()
            if (r5 != 0) goto L2c
        L1e:
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager> r0 = com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager.LJIIIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r9.LIZ
            com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager r0 = X.C981400bXL.LIZ(r0)
            if (r0 == 0) goto Lc1
            java.lang.String r5 = r0.LIZJ()
        L2c:
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager> r0 = com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager.LJIIIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r9.LIZ
            com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager r0 = X.C981400bXL.LIZ(r0)
            r1 = 0
            if (r0 == 0) goto Lbe
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r8 = r0.LIZLLL()
        L3b:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r9.LIZ
            com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager r6 = X.C981400bXL.LIZ(r0)
            r0 = 0
            r3 = 1
            if (r6 == 0) goto Lbb
            com.bytedance.keva.Keva r7 = X.C1006140cBF.LJIIZILJ(r7)
            java.lang.String[] r6 = new java.lang.String[r0]
            java.lang.String r0 = "le_re_code_list"
            java.lang.String[] r0 = r7.getStringArray(r0, r6)
            if (r0 == 0) goto L59
            java.util.List r0 = kotlin.collections.ArraysKt.toList(r0)
            if (r0 != 0) goto L5f
        L59:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            if (r0 == 0) goto Lbb
        L5f:
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto Lbb
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r9.LIZ
            com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager r0 = X.C981400bXL.LIZ(r0)
            if (r0 == 0) goto L98
            boolean r0 = com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager.LJFF(r5)
            if (r0 != r3) goto L98
            java.lang.String r0 = "same_city"
        L77:
            r9.LIZIZ = r0
            if (r8 == 0) goto L93
            java.lang.String r0 = r8.getName()
            if (r0 == 0) goto L93
            if (r8 == 0) goto L96
            java.lang.String r0 = r8.getName()
        L87:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L93
            if (r8 == 0) goto L93
            java.lang.String r1 = r8.getName()
        L93:
            r9.LIZJ = r1
            return
        L96:
            r0 = r1
            goto L87
        L98:
            int r0 = r4.length()
            if (r0 == 0) goto Lb8
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r9.LIZ
            com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager r0 = X.C981400bXL.LIZ(r0)
            if (r0 == 0) goto Laf
            boolean r0 = com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager.LJFF(r4)
            if (r0 != r3) goto Laf
            java.lang.String r0 = "before_travel"
            goto L77
        Laf:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r0 == 0) goto Lb8
            java.lang.String r0 = "in_travel"
            goto L77
        Lb8:
            java.lang.String r0 = "travel_other"
            goto L77
        Lbb:
            java.lang.String r0 = "same_city_other"
            goto L77
        Lbe:
            r8 = r1
            goto L3b
        Lc1:
            r5 = r2
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager.LJI(com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean):void");
    }

    public final Map<String, String> LIZLLL(String str) {
        Pair pair;
        String name;
        NearbyFeedStyle nearbyFeedStyle;
        String str2;
        NearbyCities.CityBean cityBean;
        NearbyCities.CityBean cityBean2;
        NearbyPageType nearbyPageType = this.LIZ;
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_NEARBY;
        if (nearbyPageType != nearbyPageType2) {
            return new LinkedHashMap();
        }
        boolean z = false;
        if (str != null && str.length() > 0) {
            z = true;
        }
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Triple<Long, NearbyCities.CityBean, NearbyFeedStyle> triple = this.LIZLLL.get(str);
            if (triple != null && jCurrentTimeMillis > triple.getFirst().longValue() && jCurrentTimeMillis - triple.getFirst().longValue() <= 5000) {
                this.LIZLLL.put(str, null);
                pair = new Pair(triple.getSecond(), triple.getThird());
                if (pair.getFirst() != null) {
                    LJI((NearbyCities.CityBean) pair.getFirst());
                } else {
                    LJI(null);
                }
            } else {
                if (this.LIZLLL.containsKey(str)) {
                    this.LIZLLL.put(str, null);
                }
                pair = null;
                LJI(null);
            }
        } else {
            pair = null;
            LJI(null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ((pair != null && (((cityBean = (NearbyCities.CityBean) pair.getFirst()) != null && (name = cityBean.getName()) != null) || ((cityBean2 = (NearbyCities.CityBean) pair.getFirst()) != null && (name = cityBean2.showName) != null))) || (name = this.LIZJ) != null) {
            linkedHashMap.put("tab_city", name);
            linkedHashMap.put("city_name", name);
        }
        if (pair != null && (nearbyFeedStyle = (NearbyFeedStyle) pair.getSecond()) != null) {
            if (nearbyFeedStyle.isDual()) {
                str2 = "life_dual";
            } else {
                str2 = "full";
            }
            linkedHashMap.put("life_homepage_fresh_type", str2);
        }
        String strLJII = C1006140cBF.LJII(nearbyPageType2);
        linkedHashMap.put("same_city_type", this.LIZIZ);
        NearbyPageType nearbyPageType3 = this.LIZ;
        Object objValueOf = "";
        if (nearbyPageType3 == nearbyPageType2) {
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(nearbyPageType3);
            if (c993790brKLJIIL != null) {
                objValueOf = Integer.valueOf(c993790brKLJIIL.LJJIJ);
            }
            if (Intrinsics.areEqual(objValueOf, (Object) 12)) {
                objValueOf = "homepage_hot_travel_card";
            } else {
                objValueOf = "homepage_fresh_tab";
            }
        }
        linkedHashMap.put("user_enter_from", objValueOf);
        Intrinsics.checkNotNull(strLJII);
        linkedHashMap.put("nearby_city_code", strLJII);
        linkedHashMap.put("tab_city_code_L2", strLJII);
        String strLJIIIIZZ = C1006140cBF.LJIIIIZZ(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "getNearbyDistrictCode(...)");
        linkedHashMap.put("tab_city_code_L3", strLJIIIIZZ);
        linkedHashMap.put("enter_homepage_fresh_id", this.LJFF);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(NearbyCities.CityBean cityBean, NearbyFeedStyle nearbyFeedStyle) {
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return;
        }
        Iterator<T> it = this.LJ.iterator();
        while (it.hasNext()) {
            this.LIZLLL.put(it.next(), new Triple(Long.valueOf(System.currentTimeMillis()), cityBean, nearbyFeedStyle));
        }
    }
}
