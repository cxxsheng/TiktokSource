package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C11F5;
import X.C19500911Bc;
import X.C1IWV;
import X.C808400Vgh;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.profile.model.SafeInfoNoticeMsg;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class MyProfileGuideState implements State {
    public static final C1IWV Companion = new Object() { // from class: X.1IWV
    };
    public final boolean avatarHasLoaded;
    public final Integer currentDownloadSetting;
    public final Boolean hasEntered;
    public final boolean hasGuideShowed;
    public final boolean hasPermissionPopUp;
    public final Boolean hasProfileTip;
    public final boolean hasSurveyDetermined;
    public final boolean needCheckI18nRecommendUserDialog;
    public final boolean postListHasLoaded;
    public final List<C19500911Bc> profileTip;
    public final Boolean profileTipsFromRefresh;
    public final long pushTime;
    public final SafeInfoNoticeMsg safeInfoNoticeMsg;
    public final Boolean shouldShowFavoritePrivacy;
    public final C11F5 surveyData;
    public final C808400Vgh vcdGuideData;
    public final boolean vcdGuideLoaded;

    public final MyProfileGuideState copy(boolean z, boolean z2, boolean z3, boolean z4, C11F5 c11f5, SafeInfoNoticeMsg safeInfoNoticeMsg, Integer num, boolean z5, C808400Vgh c808400Vgh, boolean z6, boolean z7, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, List<C19500911Bc> profileTip, long j) {
        Intrinsics.checkNotNullParameter(profileTip, "profileTip");
        return new MyProfileGuideState(z, z2, z3, z4, c11f5, safeInfoNoticeMsg, num, z5, c808400Vgh, z6, z7, bool, bool2, bool3, bool4, profileTip, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MyProfileGuideState)) {
            return false;
        }
        MyProfileGuideState myProfileGuideState = (MyProfileGuideState) obj;
        return this.hasGuideShowed == myProfileGuideState.hasGuideShowed && this.postListHasLoaded == myProfileGuideState.postListHasLoaded && this.avatarHasLoaded == myProfileGuideState.avatarHasLoaded && this.hasSurveyDetermined == myProfileGuideState.hasSurveyDetermined && Intrinsics.areEqual(this.surveyData, myProfileGuideState.surveyData) && Intrinsics.areEqual(this.safeInfoNoticeMsg, myProfileGuideState.safeInfoNoticeMsg) && Intrinsics.areEqual(this.currentDownloadSetting, myProfileGuideState.currentDownloadSetting) && this.vcdGuideLoaded == myProfileGuideState.vcdGuideLoaded && Intrinsics.areEqual(this.vcdGuideData, myProfileGuideState.vcdGuideData) && this.hasPermissionPopUp == myProfileGuideState.hasPermissionPopUp && this.needCheckI18nRecommendUserDialog == myProfileGuideState.needCheckI18nRecommendUserDialog && Intrinsics.areEqual(this.shouldShowFavoritePrivacy, myProfileGuideState.shouldShowFavoritePrivacy) && Intrinsics.areEqual(this.hasEntered, myProfileGuideState.hasEntered) && Intrinsics.areEqual(this.hasProfileTip, myProfileGuideState.hasProfileTip) && Intrinsics.areEqual(this.profileTipsFromRefresh, myProfileGuideState.profileTipsFromRefresh) && Intrinsics.areEqual(this.profileTip, myProfileGuideState.profileTip) && this.pushTime == myProfileGuideState.pushTime;
    }

    public int hashCode() {
        int i = (((((((this.hasGuideShowed ? 1231 : 1237) * 31) + (this.postListHasLoaded ? 1231 : 1237)) * 31) + (this.avatarHasLoaded ? 1231 : 1237)) * 31) + (this.hasSurveyDetermined ? 1231 : 1237)) * 31;
        C11F5 c11f5 = this.surveyData;
        int iHashCode = (i + (c11f5 == null ? 0 : c11f5.hashCode())) * 31;
        SafeInfoNoticeMsg safeInfoNoticeMsg = this.safeInfoNoticeMsg;
        int iHashCode2 = (iHashCode + (safeInfoNoticeMsg == null ? 0 : safeInfoNoticeMsg.hashCode())) * 31;
        Integer num = this.currentDownloadSetting;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + (this.vcdGuideLoaded ? 1231 : 1237)) * 31;
        C808400Vgh c808400Vgh = this.vcdGuideData;
        int iHashCode4 = (((((iHashCode3 + (c808400Vgh == null ? 0 : c808400Vgh.hashCode())) * 31) + (this.hasPermissionPopUp ? 1231 : 1237)) * 31) + (this.needCheckI18nRecommendUserDialog ? 1231 : 1237)) * 31;
        Boolean bool = this.shouldShowFavoritePrivacy;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasEntered;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hasProfileTip;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.profileTipsFromRefresh;
        int iHashCode8 = (((iHashCode7 + (bool4 != null ? bool4.hashCode() : 0)) * 31) + this.profileTip.hashCode()) * 31;
        long j = this.pushTime;
        return iHashCode8 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "MyProfileGuideState(hasGuideShowed=" + this.hasGuideShowed + ", postListHasLoaded=" + this.postListHasLoaded + ", avatarHasLoaded=" + this.avatarHasLoaded + ", hasSurveyDetermined=" + this.hasSurveyDetermined + ", surveyData=" + this.surveyData + ", safeInfoNoticeMsg=" + this.safeInfoNoticeMsg + ", currentDownloadSetting=" + this.currentDownloadSetting + ", vcdGuideLoaded=" + this.vcdGuideLoaded + ", vcdGuideData=" + this.vcdGuideData + ", hasPermissionPopUp=" + this.hasPermissionPopUp + ", needCheckI18nRecommendUserDialog=" + this.needCheckI18nRecommendUserDialog + ", shouldShowFavoritePrivacy=" + this.shouldShowFavoritePrivacy + ", hasEntered=" + this.hasEntered + ", hasProfileTip=" + this.hasProfileTip + ", profileTipsFromRefresh=" + this.profileTipsFromRefresh + ", profileTip=" + this.profileTip + ", pushTime=" + this.pushTime + ')';
    }

    public final boolean getAvatarHasLoaded() {
        return this.avatarHasLoaded;
    }

    public final Integer getCurrentDownloadSetting() {
        return this.currentDownloadSetting;
    }

    public final Boolean getHasEntered() {
        return this.hasEntered;
    }

    public final boolean getHasGuideShowed() {
        return this.hasGuideShowed;
    }

    public final boolean getHasPermissionPopUp() {
        return this.hasPermissionPopUp;
    }

    public final Boolean getHasProfileTip() {
        return this.hasProfileTip;
    }

    public final boolean getHasSurveyDetermined() {
        return this.hasSurveyDetermined;
    }

    public final boolean getNeedCheckI18nRecommendUserDialog() {
        return this.needCheckI18nRecommendUserDialog;
    }

    public final boolean getPostListHasLoaded() {
        return this.postListHasLoaded;
    }

    public final List<C19500911Bc> getProfileTip() {
        return this.profileTip;
    }

    public final Boolean getProfileTipsFromRefresh() {
        return this.profileTipsFromRefresh;
    }

    public final long getPushTime() {
        return this.pushTime;
    }

    public final SafeInfoNoticeMsg getSafeInfoNoticeMsg() {
        return this.safeInfoNoticeMsg;
    }

    public final Boolean getShouldShowFavoritePrivacy() {
        return this.shouldShowFavoritePrivacy;
    }

    public final C11F5 getSurveyData() {
        return this.surveyData;
    }

    public final C808400Vgh getVcdGuideData() {
        return this.vcdGuideData;
    }

    public final boolean getVcdGuideLoaded() {
        return this.vcdGuideLoaded;
    }

    public MyProfileGuideState() {
        this(false, false, false, false, null, null, null, false, null, false, true, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), 0L);
    }

    public MyProfileGuideState(boolean z, boolean z2, boolean z3, boolean z4, C11F5 c11f5, SafeInfoNoticeMsg safeInfoNoticeMsg, Integer num, boolean z5, C808400Vgh c808400Vgh, boolean z6, boolean z7, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, List<C19500911Bc> profileTip, long j) {
        Intrinsics.checkNotNullParameter(profileTip, "profileTip");
        this.hasGuideShowed = z;
        this.postListHasLoaded = z2;
        this.avatarHasLoaded = z3;
        this.hasSurveyDetermined = z4;
        this.surveyData = c11f5;
        this.safeInfoNoticeMsg = safeInfoNoticeMsg;
        this.currentDownloadSetting = num;
        this.vcdGuideLoaded = z5;
        this.vcdGuideData = c808400Vgh;
        this.hasPermissionPopUp = z6;
        this.needCheckI18nRecommendUserDialog = z7;
        this.shouldShowFavoritePrivacy = bool;
        this.hasEntered = bool2;
        this.hasProfileTip = bool3;
        this.profileTipsFromRefresh = bool4;
        this.profileTip = profileTip;
        this.pushTime = j;
    }
}
