package com.ss.android.ugc.aweme.commercialize.search.service;

import X.C18FO;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdDataService implements ISearchAdDataService {
    public static volatile SearchAdDataService LIZJ;
    public final Map<String, String> LIZ = new LinkedHashMap();
    public final Map<String, Long> LIZIZ = new LinkedHashMap();

    public static SearchAdDataService LJII() {
        if (LIZJ == null) {
            synchronized (SearchAdDataService.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchAdDataService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final Map<String, Long> LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final void LIZLLL() {
        ((LinkedHashMap) this.LIZIZ).clear();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final void clear() {
        ((LinkedHashMap) this.LIZ).clear();
    }

    public static ISearchAdDataService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAdDataService.class, false);
        if (serviceFromMap != null) {
            return (ISearchAdDataService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C18FO.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final String getAdExtraData(String str) {
        if (str != null && str.length() != 0) {
            return (String) ((LinkedHashMap) this.LIZ).get(str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final void LJ(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            this.LIZ.put(str, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final void LJFF(long j, String str) {
        if (str != null && str.length() != 0 && !this.LIZIZ.containsKey(str)) {
            this.LIZIZ.put(str, Long.valueOf(j));
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final void LIZJ(Aweme aweme, String str) {
        SearchData searchAdData;
        SearchData searchAdData2;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null) {
            String str2 = "result";
            if (Intrinsics.areEqual(str, "slide") && !Intrinsics.areEqual("result", searchAdData.getEnterFromType())) {
                str2 = "draw";
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (searchAdData2 = awemeRawAdLIZIZ2.getSearchAdData()) != null) {
                searchAdData2.setEnterFromType(str2);
            }
            AwemeService.LJIJI().LLIIIZ(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final Map<String, String> extractPerformanceEventData(String str, DynamicPatch dynamicPatch, Integer num, int i) {
        Intrinsics.checkNotNullParameter(dynamicPatch, "dynamicPatch");
        return extractPerformanceEventData(str, AdEventUtil.INSTANCE.getLynxAwemeRawAd(dynamicPatch), Boolean.FALSE, num, i);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService
    public final Map<String, String> extractPerformanceEventData(String str, AwemeRawAd awemeRawAd, Boolean bool, Integer num, int i) {
        String string;
        String cardName;
        if (awemeRawAd == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pricing_type", String.valueOf(awemeRawAd.pricingType));
        Long displayType = awemeRawAd.getDisplayType();
        if (displayType == null || (string = displayType.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("display_type", string);
        linkedHashMap.put("ad_style_type", String.valueOf(awemeRawAd.getAdStyleType()));
        linkedHashMap.put("rit", String.valueOf(awemeRawAd.getRit()));
        if (StringExtKt.isNotNullOrEmpty(str)) {
            cardName = AdEventUtil.INSTANCE.getCardName(i, num, str, Intrinsics.areEqual(bool, Boolean.TRUE));
        } else {
            cardName = AdEventUtil.INSTANCE.getCardName(i, num, awemeRawAd, Intrinsics.areEqual(bool, Boolean.TRUE));
        }
        linkedHashMap.put("card_name", cardName);
        return linkedHashMap;
    }
}
