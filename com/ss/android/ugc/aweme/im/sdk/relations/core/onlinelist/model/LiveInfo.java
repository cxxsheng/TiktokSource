package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LiveInfo extends RecommendFriendsInfo {
    public LiveInfo() {
        this(new RecommendFriendsInfo());
    }

    public LiveInfo(RecommendFriendsInfo recommendFriendsInfo) {
        Intrinsics.checkNotNullParameter(recommendFriendsInfo, "recommendFriendsInfo");
        LIZJ(recommendFriendsInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZIZ(Object obj) {
        if ((obj instanceof LiveInfo) && Intrinsics.areEqual(LJIIL(), ((RecommendFriendsInfo) obj).LJIIL())) {
            return true;
        }
        return false;
    }
}
