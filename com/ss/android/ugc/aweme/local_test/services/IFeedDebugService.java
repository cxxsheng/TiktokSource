package com.ss.android.ugc.aweme.local_test.services;

import com.ss.ugc.aweme.PlacerDebugFilterInfo;
import java.util.List;

/* loaded from: classes21.dex */
public interface IFeedDebugService {
    boolean canDebugModuleShow();

    String getFeedDebugMockInfo();

    String getFollowDebugMockInfo();

    String getNearbyDebugMockInfo();

    void insertDebugAweme(String str, String str2);

    void processDebugFilterInfo(List<PlacerDebugFilterInfo> list);

    void processFollowFilterInfo(String str);

    void processNearbyFilterInfo(String str);
}
