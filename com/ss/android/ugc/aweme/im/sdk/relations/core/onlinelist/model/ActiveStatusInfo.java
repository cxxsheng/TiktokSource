package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import com.ss.android.ugc.aweme.im.sdk.abtest.ActiveUserListAnimDisableExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ActiveStatusInfo extends RecommendFriendsInfo {
    public ActiveStatusInfo() {
        this(0);
    }

    public ActiveStatusInfo(RecommendFriendsInfo recommendFriendsInfo) {
        Intrinsics.checkNotNullParameter(recommendFriendsInfo, "recommendFriendsInfo");
        LIZJ(recommendFriendsInfo);
    }

    public /* synthetic */ ActiveStatusInfo(int i) {
        this(new RecommendFriendsInfo());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZIZ(Object obj) {
        if ((obj instanceof ActiveStatusInfo) && Intrinsics.areEqual(LJIIL(), ((RecommendFriendsInfo) obj).LJIIL())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZ(Object obj) {
        if (((Number) ActiveUserListAnimDisableExp.LIZ.getValue()).intValue() == 0) {
            if (obj instanceof RecommendFriendsInfo) {
                RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) obj;
                if (Intrinsics.areEqual(getName(), recommendFriendsInfo.getName()) && Intrinsics.areEqual(LJIIL(), recommendFriendsInfo.LJIIL()) && Intrinsics.areEqual(LJII(), recommendFriendsInfo.LJII()) && LJ() == recommendFriendsInfo.LJ() && RecommendFriendsInfo.LIZLLL(LJIILJJIL(), recommendFriendsInfo.LJIILJJIL()) && RecommendFriendsInfo.LIZLLL(LJIJ(), recommendFriendsInfo.LJIJ()) && RecommendFriendsInfo.LIZLLL(LJFF(), recommendFriendsInfo.LJFF()) && RecommendFriendsInfo.LIZLLL(LJIIIIZZ(), recommendFriendsInfo.LJIIIIZZ())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return super.LIZ(obj);
    }
}
