package com.ss.android.ugc.aweme.friends;

import X.C854700XYb;
import X.C854710XYc;
import java.io.Serializable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AddFriendsPageParams implements Serializable {
    public static final C854710XYc Companion = new Object() { // from class: X.0XYc
    };
    public final Map<String, String> coinParams;
    public final String enterFrom;
    public final String entertype;
    public final int newRecommendCount;
    public final String noticeType;
    public final String previousPage;
    public final int recommendUserType;
    public final String topUidIds = null;
    public final String unreadRecommendUsers;

    public final Map<String, String> getCoinParams() {
        return this.coinParams;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEntertype() {
        return this.entertype;
    }

    public final int getNewRecommendCount() {
        return this.newRecommendCount;
    }

    public final String getNoticeType() {
        return this.noticeType;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final int getRecommendUserType() {
        return this.recommendUserType;
    }

    public final String getTopUidIds() {
        return this.topUidIds;
    }

    public final String getUnreadRecommendUsers() {
        return this.unreadRecommendUsers;
    }

    @JvmStatic
    public static final AddFriendsPageParams build() {
        Companion.getClass();
        return new C854700XYb().LIZ();
    }

    @JvmStatic
    public static final AddFriendsPageParams build(Function1<? super C854700XYb, Unit> block) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        C854700XYb c854700XYb = new C854700XYb();
        block.invoke(c854700XYb);
        return c854700XYb.LIZ();
    }

    public AddFriendsPageParams(C854700XYb c854700XYb, DefaultConstructorMarker defaultConstructorMarker) {
        this.newRecommendCount = c854700XYb.LIZ;
        this.recommendUserType = c854700XYb.LIZIZ;
        this.enterFrom = c854700XYb.LIZJ;
        this.previousPage = c854700XYb.LIZLLL;
        this.entertype = c854700XYb.LJ;
        this.unreadRecommendUsers = c854700XYb.LJFF;
        this.noticeType = c854700XYb.LJI;
        this.coinParams = c854700XYb.LJII;
    }
}
