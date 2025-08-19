package com.ss.android.ugc.aweme.poi.ugc.util;

import X.C1002310c54;
import X.C1910320zhb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcCommentMobHelper {
    public static Boolean LIZ;
    public static PoiUgcFeedItem LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;

    public static String LIZIZ(PoiUgcFeedItem poiUgcFeedItem) {
        if (poiUgcFeedItem != null) {
            List<UrlModel> images = poiUgcFeedItem.getImages();
            if (images != null) {
                if (images.size() <= 0) {
                    if (poiUgcFeedItem == null) {
                        return "0";
                    }
                } else {
                    return ProfileManager.VERSION;
                }
            }
            String content = poiUgcFeedItem.getContent();
            if (content != null && content.length() > 0) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "0";
    }

    public static String LIZJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        ArrayList arrayList = new ArrayList();
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) ditoViewModel.q).get("body");
        if (c1910320zhb != null) {
            C1910320zhb.LJI(arrayList, AFLambdaS395S0000000_37.get$arr$(101), c1910320zhb);
        }
        if (arrayList.size() > 0) {
            return "coi";
        }
        return "";
    }

    public static int LIZ(DitoViewModel ditoViewModel, PoiDetail poiDetail) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        ArrayList arrayList = new ArrayList();
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) ditoViewModel.q).get("body");
        if (c1910320zhb != null) {
            C1910320zhb.LJI(arrayList, AFLambdaS389S0000000_31.get$arr$(106), c1910320zhb);
        }
        ArrayList arrayList2 = new ArrayList();
        C1910320zhb c1910320zhb2 = (C1910320zhb) ((LinkedHashMap) ditoViewModel.q).get("body");
        if (c1910320zhb2 != null) {
            C1910320zhb.LJI(arrayList2, AFLambdaS395S0000000_37.get$arr$(100), c1910320zhb2);
        }
        if (poiDetail != null && (numValueOf = Integer.valueOf(poiDetail.displayStyle)) != null) {
            if (numValueOf.intValue() == 3) {
                return arrayList.size();
            }
            if (numValueOf.intValue() == 4) {
                return arrayList2.size();
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r7, com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption r8) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.util.PoiUgcCommentMobHelper.LIZLLL(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel, com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption):java.lang.String");
    }

    public static void LJ(DitoViewModel viewModel, PoiUgcSearchOption poiUgcSearchOption, PoiBundle poiBundle, String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String strLIZLLL = LIZLLL(viewModel, poiUgcSearchOption);
        HashMap map2 = new HashMap();
        String str7 = "";
        if (poiBundle == null || (str3 = poiBundle.grouponProductId) == null) {
            str3 = "";
        }
        map2.put("spu_id", str3);
        if (str == null) {
            str = "";
        }
        map2.put("poi_id", str);
        if (str2 == null) {
            str2 = "";
        }
        map2.put("module_type", str2);
        if (poiBundle == null || (map = poiBundle.ugcMobParams) == null || (str4 = map.get("enter_from")) == null) {
            str4 = "";
        }
        map2.put("enter_from", str4);
        map2.put("tag_name", strLIZLLL);
        if (poiBundle == null || (str5 = poiBundle.sessionId) == null) {
            str5 = "";
        }
        map2.put("session_id", str5);
        if (poiBundle != null && (str6 = poiBundle.enterId) != null) {
            str7 = str6;
        }
        map2.put("poi_enter_id", str7);
        C1002310c54.LIZJ("fold_valid_rate", map2);
    }
}
