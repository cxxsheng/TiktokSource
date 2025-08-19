package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareFeedInfo extends RecommendFriendsInfo {
    public ShareFeedInfo() {
        this(new RecommendFriendsInfo());
    }

    public ShareFeedInfo(RecommendFriendsInfo recommendFriendsInfo) {
        Intrinsics.checkNotNullParameter(recommendFriendsInfo, "recommendFriendsInfo");
        LIZJ(recommendFriendsInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZIZ(Object obj) {
        if ((obj instanceof ShareFeedInfo) && Intrinsics.areEqual(LJIIL(), ((RecommendFriendsInfo) obj).LJIIL())) {
            return true;
        }
        return false;
    }
}
