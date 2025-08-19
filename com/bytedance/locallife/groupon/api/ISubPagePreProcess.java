package com.bytedance.locallife.groupon.api;

import com.bytedance.locallife.groupon.struct.NearbyOpenSubPageStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* loaded from: classes17.dex */
public interface ISubPagePreProcess {
    String buildFinalSchema(NearbyPageType nearbyPageType, String str, String str2, NearbyOpenSubPageStruct nearbyOpenSubPageStruct);

    boolean isMatch(NearbyPageType nearbyPageType, String str);

    NearbyHalfType nearbyHalfType();

    boolean needPreOpen(NearbyOpenSubPageStruct nearbyOpenSubPageStruct);

    void preprocess(NearbyPageType nearbyPageType, String str, NearbyOpenSubPageStruct nearbyOpenSubPageStruct);
}
