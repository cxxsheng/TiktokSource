package com.ss.android.ugc.aweme.framework.services;

import X.C1964607g1;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes33.dex */
public interface IFollowSourceService {
    int getFollowChannelIDType(String str);

    int getFollowFromPreTypeInFeed(C1964607g1 c1964607g1);

    int getFollowFromPreTypeInProfile(C1964607g1 c1964607g1);

    int getFollowFromType(String str);

    int getFollowFromTypeInFeed(C1964607g1 c1964607g1);

    int getFollowFromTypeInFullScreen(String str, Aweme aweme);
}
