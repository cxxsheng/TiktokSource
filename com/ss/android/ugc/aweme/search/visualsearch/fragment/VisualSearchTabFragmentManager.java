package com.ss.android.ugc.aweme.search.visualsearch.fragment;

import X.C098S;
import X.C1195180h69;
import X.C1195780h77;
import X.C802880VUt;
import X.C961020b0T;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.discover.mob.Tab;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionCommTabText;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionGeneralTabText;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionQuestionTabText;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchEntranceDrawCircleWhiteList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchHideBorderAndPoint;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualSearchTabFragmentManager {
    public static final C1195180h69 LIZ;
    public static final C1195180h69 LIZIZ;
    public static Map<String, List<C1195180h69>> LIZJ;
    public static C961020b0T LIZLLL;
    public static final C1195180h69 LJ;
    public static final Lazy LJFF;

    static {
        C1195180h69 c1195180h69;
        Lazy lazy = SearchVisionGeneralTabText.LIZ;
        LIZ = new C1195180h69("general", (String) SearchVisionGeneralTabText.LIZ.getValue(), "vision_general", 1);
        int intValue = ABManager.getInstance().getIntValue(true, "visual_search_ecom_tab_style", 31744, 0);
        if (intValue != 1 && intValue != 2 && intValue != 3) {
            Lazy lazy2 = SearchVisionCommTabText.LIZ;
            c1195180h69 = new C1195180h69("ecommerce", (String) SearchVisionCommTabText.LIZ.getValue(), "vision_goods", 1);
        } else {
            c1195180h69 = new C1195180h69("ecommerce", "同款商品", "vision_goods", 1);
        }
        LIZIZ = c1195180h69;
        Lazy lazy3 = SearchVisionQuestionTabText.LIZ;
        LJ = new C1195180h69("vision_question", (String) SearchVisionQuestionTabText.LIZ.getValue(), "vision_question", 2);
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(943));
    }

    @JvmStatic
    public static final String LIZJ() {
        ArrayList arrayList = new ArrayList();
        List<C1195180h69> listLIZLLL = LIZLLL(null, null);
        if (listLIZLLL != null) {
            int i = 0;
            for (Object obj : listLIZLLL) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String strLIZIZ = ((C1195180h69) obj).LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                arrayList.add(new Tab(i, strLIZIZ));
                i = i2;
            }
        }
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static ScrollBackgroundHolder LIZ(String str) {
        if (((Boolean) VSearchHideBorderAndPoint.LIZ.getValue()).booleanValue() && VSearchEntranceDrawCircleWhiteList.LIZ(str)) {
            return new MixCircleBackgroundHolder();
        }
        return new C1195780h77();
    }

    @JvmStatic
    public static final String LIZIZ(int i, String str) {
        C1195180h69 c1195180h69;
        String strLIZ;
        List<C1195180h69> listLIZLLL = LIZLLL(str, null);
        if (listLIZLLL == null || (c1195180h69 = listLIZLLL.get(i)) == null || (strLIZ = c1195180h69.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    @JvmStatic
    public static final List<C1195180h69> LIZLLL(String str, C961020b0T c961020b0T) {
        Boolean boolValueOf;
        if (!Intrinsics.areEqual(LIZLLL, c961020b0T)) {
            LIZLLL = c961020b0T;
            LIZJ = null;
        }
        if (LIZJ == null) {
            Pair[] pairArr = new Pair[2];
            ArrayList arrayList = new ArrayList();
            C1195180h69 c1195180h69 = LJ;
            arrayList.add(c1195180h69);
            pairArr[0] = TuplesKt.to("question", arrayList);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(LIZ);
            if (!C802880VUt.LIZ()) {
                arrayList2.add(LIZIZ);
            }
            if (((IAvOutsideAbService) LJFF.getValue()).abSearchVisionQuestionTabEnable()) {
                if (c961020b0T != null) {
                    boolValueOf = Boolean.valueOf(c961020b0T.LIZ);
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZ(boolValueOf)) {
                    arrayList2.add(c1195180h69);
                }
            }
            pairArr[1] = TuplesKt.to("scan", arrayList2);
            LIZJ = MapsKt__MapsKt.mutableMapOf(pairArr);
        }
        Map<String, List<C1195180h69>> map = LIZJ;
        if (map == null) {
            return null;
        }
        if (str == null) {
            str = "scan";
        }
        return map.get(str);
    }
}
