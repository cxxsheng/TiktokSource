package com.ss.android.ugc.aweme.commercialize.search.service;

import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;

/* loaded from: classes15.dex */
public interface ISearchAdDataService {
    void LIZ(Aweme aweme);

    Map<String, Long> LIZIZ();

    void LIZJ(Aweme aweme, String str);

    void LIZLLL();

    void LJ(String str, String str2);

    void LJFF(long j, String str);

    void clear();

    Map<String, String> extractPerformanceEventData(String str, DynamicPatch dynamicPatch, Integer num, int i);

    Map<String, String> extractPerformanceEventData(String str, AwemeRawAd awemeRawAd, Boolean bool, Integer num, int i);

    String getAdExtraData(String str);

    public static final class DefaultImpls {
        public static /* synthetic */ Map extractPerformanceEventData$default(ISearchAdDataService iSearchAdDataService, String str, DynamicPatch dynamicPatch, Integer num, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 8) != 0) {
                    i = 3;
                }
                return iSearchAdDataService.extractPerformanceEventData(str, dynamicPatch, num, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: extractPerformanceEventData");
        }
    }
}
