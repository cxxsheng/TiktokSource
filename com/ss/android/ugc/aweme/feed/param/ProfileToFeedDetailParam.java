package com.ss.android.ugc.aweme.feed.param;

import java.io.Serializable;
import kotlin.Deprecated;

/* loaded from: classes33.dex */
public final class ProfileToFeedDetailParam implements Serializable {
    public boolean isFromPhoneNumber;
    public String pageTabName;
    public String recommendReasonFromPrevious;
    public String secondPreviousPage;
    public String userRecommendReasonRelation;

    @Deprecated(message = "")
    public static /* synthetic */ void getUserRecommendReasonRelation$annotations() {
    }

    public final String getPageTabName() {
        return this.pageTabName;
    }

    public final String getRecommendReasonFromPrevious() {
        return this.recommendReasonFromPrevious;
    }

    public final String getSecondPreviousPage() {
        return this.secondPreviousPage;
    }

    public final String getUserRecommendReasonRelation() {
        return this.userRecommendReasonRelation;
    }

    public final boolean isFromPhoneNumber() {
        return this.isFromPhoneNumber;
    }

    public final void setFromPhoneNumber(boolean z) {
        this.isFromPhoneNumber = z;
    }

    public final void setPageTabName(String str) {
        this.pageTabName = str;
    }

    public final void setRecommendReasonFromPrevious(String str) {
        this.recommendReasonFromPrevious = str;
    }

    public final void setSecondPreviousPage(String str) {
        this.secondPreviousPage = str;
    }

    public final void setUserRecommendReasonRelation(String str) {
        this.userRecommendReasonRelation = str;
    }
}
