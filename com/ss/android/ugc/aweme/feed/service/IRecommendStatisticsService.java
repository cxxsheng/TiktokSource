package com.ss.android.ugc.aweme.feed.service;

import X.C03WZ;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public interface IRecommendStatisticsService {
    void addFeatureSequenceProvider(C03WZ c03wz);

    JSONArray getFeatureSequence();

    JSONArray getFeatureSequenceWithOutChangeData();

    void onEventV3ForFeedMobLancet(String str, JSONObject jSONObject);

    void removeFeatureSequenceProvider(C03WZ c03wz);
}
