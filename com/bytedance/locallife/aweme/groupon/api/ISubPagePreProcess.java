package com.bytedance.locallife.aweme.groupon.api;

import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* loaded from: classes17.dex */
public interface ISubPagePreProcess {
    void LIZ(NearbyPageType nearbyPageType, NearbyOpenSubPageStruct nearbyOpenSubPageStruct);

    boolean LIZIZ(NearbyOpenSubPageStruct nearbyOpenSubPageStruct);

    String LIZJ(NearbyPageType nearbyPageType, String str, String str2, NearbyOpenSubPageStruct nearbyOpenSubPageStruct);

    boolean isMatch(NearbyPageType nearbyPageType, String str);

    NearbyHalfType nearbyHalfType();
}
