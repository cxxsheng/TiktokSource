package com.ss.android.ugc.aweme.framework.services;

import X.C1964607g1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowSourceService implements IFollowSourceService {
    public static final FollowSourceService INSTANCE = new FollowSourceService();
    public final /* synthetic */ IFollowSourceService $$delegate_0 = com.ss.android.ugc.aweme.services.FollowSourceService.createIFollowSourceServicebyMonsterPlugin(false);

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowChannelIDType(String str) {
        return this.$$delegate_0.getFollowChannelIDType(str);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromPreTypeInFeed(C1964607g1 followContext) {
        Intrinsics.checkNotNullParameter(followContext, "followContext");
        return this.$$delegate_0.getFollowFromPreTypeInFeed(followContext);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromPreTypeInProfile(C1964607g1 followContext) {
        Intrinsics.checkNotNullParameter(followContext, "followContext");
        return this.$$delegate_0.getFollowFromPreTypeInProfile(followContext);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromType(String str) {
        return this.$$delegate_0.getFollowFromType(str);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromTypeInFeed(C1964607g1 followContext) {
        Intrinsics.checkNotNullParameter(followContext, "followContext");
        return this.$$delegate_0.getFollowFromTypeInFeed(followContext);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromTypeInFullScreen(String str, Aweme aweme) {
        return this.$$delegate_0.getFollowFromTypeInFullScreen(str, aweme);
    }
}
