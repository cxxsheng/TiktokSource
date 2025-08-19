package com.ss.android.ugc.aweme.live.goodsshelves.service;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveLocalLifeGoodsDisplayService {
    public static final LiveLocalLifeGoodsDisplayService LIZ = new LiveLocalLifeGoodsDisplayService();
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final Set<String> LIZLLL = new LinkedHashSet();
    public static final Set<String> LJ = new LinkedHashSet();
    public static final Set<String> LJFF = new LinkedHashSet();
    public static final Map<String, Set<String>> LJI = new LinkedHashMap();
    public static String LJII = "all";

    public final void clearCurrentDisplayingGoods() {
        LIZIZ.clear();
    }

    public final int getCurrentDisplayedGoodsSize() {
        return LIZJ.size();
    }

    public final int getMpDisplayedGoods() {
        return LIZLLL.size();
    }

    public final int getMpTakeoutDisplayedGoods() {
        return LJFF.size();
    }

    public final int getTakeoutDisplayedGoods() {
        return LJ.size();
    }

    public final void clearDisplayedGoods() {
        LIZIZ.clear();
        LIZJ.clear();
        LIZLLL.clear();
        LJFF.clear();
        LJ.clear();
        ((LinkedHashMap) LJI).clear();
        LJII = "all";
    }

    public final String getProductNumJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((LinkedHashMap) LJI).entrySet()) {
            jSONObject.put((String) entry.getKey(), ((Set) entry.getValue()).size());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setCurrentListTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LJII = str;
    }

    public final void addCurrentDisplayedGoods(LiveGoodsShelvesCard liveGoodsShelvesCard) {
        LiveLocalLifeCardData card_data;
        String grouponId;
        Integer numValueOf;
        if (liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && (grouponId = card_data.getGrouponId()) != null) {
            LIZJ.add(grouponId);
            if (liveGoodsShelvesCard.getLive_card_type() == 20) {
                LIZLLL.add(grouponId);
            }
            LiveLocalLifeCardData card_data2 = liveGoodsShelvesCard.getCard_data();
            if (card_data2 != null && card_data2.getProductType() == 14) {
                LJ.add(grouponId);
            }
            LiveLocalLifeCardData card_data3 = liveGoodsShelvesCard.getCard_data();
            if (card_data3 != null) {
                numValueOf = Integer.valueOf(card_data3.getProductType());
            } else {
                numValueOf = null;
            }
            if (LiveLocalLifeUtil.LJIIIIZZ(numValueOf)) {
                LJFF.add(grouponId);
            }
            Map<String, Set<String>> map = LJI;
            Set<String> linkedHashSet = (Set) ((LinkedHashMap) map).get(LJII);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
                map.put(LJII, linkedHashSet);
            }
            linkedHashSet.add(grouponId);
        }
    }
}
