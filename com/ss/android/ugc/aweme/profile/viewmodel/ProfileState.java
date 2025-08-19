package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C0DWW;
import X.C1IWW;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.State;
import com.bytedance.lighten.core.ImageInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.PostGuideTasks;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class ProfileState implements State {
    public static final C1IWW Companion = new Object() { // from class: X.1IWW
    };
    public final int avatarClickCount;
    public final int curTabType;
    public final Integer currentDownloadSetting;
    public final String enterFrom;
    public final String from;
    public final String fromSearch;
    public final Boolean hasDraftBox;
    public final Boolean hasEntered;
    public final boolean isAvatarClicked;
    public final boolean isBackgroundCoverClicked;
    public final Boolean isPostAwemeEmpty;
    public final Boolean isPostAwemeEmptyWhenPrivateShow;
    public final Boolean isPostGuideShow;
    public final Boolean jumpToLocalAlbumTab;
    public final String livePreviousPage;
    public final Async<Pair<UrlModel, ImageInfo>> loadAvatar;
    public final int localAlbumOnOffChangeCount;
    public final boolean needShowProfileCollectionGuide;
    public final String needUpdateAvatarUrl;
    public final boolean onHiddenChanged;
    public final Boolean postAwemeReady;
    public final Integer postEmptyProfileGuideViewVisibility;
    public final Integer postFirstViewVisibility;
    public final PostGuideTasks postGuideTasks;
    public final Aweme sourceAweme;
    public final String suid;
    public final Boolean switchToFavoriteTab;
    public final String uid;
    public final User user;
    public final boolean userVisibleHint;

    public final ProfileState copy(String str, String str2, User user, Aweme aweme, Async<? extends Pair<? extends UrlModel, ? extends ImageInfo>> loadAvatar, int i, int i2, boolean z, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, Boolean bool3, boolean z2, boolean z3, boolean z4, Integer num, boolean z5, String str7, PostGuideTasks postGuideTasks, Boolean bool4, Boolean bool5, Integer num2, Boolean bool6, Integer num3, int i3, Boolean bool7, Boolean bool8) {
        Intrinsics.checkNotNullParameter(loadAvatar, "loadAvatar");
        return new ProfileState(str, str2, user, aweme, loadAvatar, i, i2, z, str3, str4, str5, str6, bool, bool2, bool3, z2, z3, z4, num, z5, str7, postGuideTasks, bool4, bool5, num2, bool6, num3, i3, bool7, bool8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileState)) {
            return false;
        }
        ProfileState profileState = (ProfileState) obj;
        return Intrinsics.areEqual(this.uid, profileState.uid) && Intrinsics.areEqual(this.suid, profileState.suid) && Intrinsics.areEqual(this.user, profileState.user) && Intrinsics.areEqual(this.sourceAweme, profileState.sourceAweme) && Intrinsics.areEqual(this.loadAvatar, profileState.loadAvatar) && this.avatarClickCount == profileState.avatarClickCount && this.curTabType == profileState.curTabType && this.userVisibleHint == profileState.userVisibleHint && Intrinsics.areEqual(this.needUpdateAvatarUrl, profileState.needUpdateAvatarUrl) && Intrinsics.areEqual(this.livePreviousPage, profileState.livePreviousPage) && Intrinsics.areEqual(this.from, profileState.from) && Intrinsics.areEqual(this.enterFrom, profileState.enterFrom) && Intrinsics.areEqual(this.isPostGuideShow, profileState.isPostGuideShow) && Intrinsics.areEqual(this.isPostAwemeEmpty, profileState.isPostAwemeEmpty) && Intrinsics.areEqual(this.isPostAwemeEmptyWhenPrivateShow, profileState.isPostAwemeEmptyWhenPrivateShow) && this.needShowProfileCollectionGuide == profileState.needShowProfileCollectionGuide && this.isAvatarClicked == profileState.isAvatarClicked && this.isBackgroundCoverClicked == profileState.isBackgroundCoverClicked && Intrinsics.areEqual(this.currentDownloadSetting, profileState.currentDownloadSetting) && this.onHiddenChanged == profileState.onHiddenChanged && Intrinsics.areEqual(this.fromSearch, profileState.fromSearch) && Intrinsics.areEqual(this.postGuideTasks, profileState.postGuideTasks) && Intrinsics.areEqual(this.jumpToLocalAlbumTab, profileState.jumpToLocalAlbumTab) && Intrinsics.areEqual(this.switchToFavoriteTab, profileState.switchToFavoriteTab) && Intrinsics.areEqual(this.postFirstViewVisibility, profileState.postFirstViewVisibility) && Intrinsics.areEqual(this.postAwemeReady, profileState.postAwemeReady) && Intrinsics.areEqual(this.postEmptyProfileGuideViewVisibility, profileState.postEmptyProfileGuideViewVisibility) && this.localAlbumOnOffChangeCount == profileState.localAlbumOnOffChangeCount && Intrinsics.areEqual(this.hasDraftBox, profileState.hasDraftBox) && Intrinsics.areEqual(this.hasEntered, profileState.hasEntered);
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.suid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        User user = this.user;
        int iHashCode3 = (iHashCode2 + (user == null ? 0 : user.hashCode())) * 31;
        Aweme aweme = this.sourceAweme;
        int iHashCode4 = (((((((((iHashCode3 + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.loadAvatar.hashCode()) * 31) + this.avatarClickCount) * 31) + this.curTabType) * 31) + (this.userVisibleHint ? 1231 : 1237)) * 31;
        String str3 = this.needUpdateAvatarUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.livePreviousPage;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.from;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.enterFrom;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.isPostGuideShow;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isPostAwemeEmpty;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isPostAwemeEmptyWhenPrivateShow;
        int iHashCode11 = (((((((iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31) + (this.needShowProfileCollectionGuide ? 1231 : 1237)) * 31) + (this.isAvatarClicked ? 1231 : 1237)) * 31) + (this.isBackgroundCoverClicked ? 1231 : 1237)) * 31;
        Integer num = this.currentDownloadSetting;
        int iHashCode12 = (((iHashCode11 + (num == null ? 0 : num.hashCode())) * 31) + (this.onHiddenChanged ? 1231 : 1237)) * 31;
        String str7 = this.fromSearch;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        PostGuideTasks postGuideTasks = this.postGuideTasks;
        int iHashCode14 = (iHashCode13 + (postGuideTasks == null ? 0 : postGuideTasks.hashCode())) * 31;
        Boolean bool4 = this.jumpToLocalAlbumTab;
        int iHashCode15 = (iHashCode14 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.switchToFavoriteTab;
        int iHashCode16 = (iHashCode15 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num2 = this.postFirstViewVisibility;
        int iHashCode17 = (iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool6 = this.postAwemeReady;
        int iHashCode18 = (iHashCode17 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Integer num3 = this.postEmptyProfileGuideViewVisibility;
        int iHashCode19 = (((iHashCode18 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.localAlbumOnOffChangeCount) * 31;
        Boolean bool7 = this.hasDraftBox;
        int iHashCode20 = (iHashCode19 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.hasEntered;
        return iHashCode20 + (bool8 != null ? bool8.hashCode() : 0);
    }

    public String toString() {
        return "ProfileState(uid=" + this.uid + ", suid=" + this.suid + ", user=" + this.user + ", sourceAweme=" + this.sourceAweme + ", loadAvatar=" + this.loadAvatar + ", avatarClickCount=" + this.avatarClickCount + ", curTabType=" + this.curTabType + ", userVisibleHint=" + this.userVisibleHint + ", needUpdateAvatarUrl=" + this.needUpdateAvatarUrl + ", livePreviousPage=" + this.livePreviousPage + ", from=" + this.from + ", enterFrom=" + this.enterFrom + ", isPostGuideShow=" + this.isPostGuideShow + ", isPostAwemeEmpty=" + this.isPostAwemeEmpty + ", isPostAwemeEmptyWhenPrivateShow=" + this.isPostAwemeEmptyWhenPrivateShow + ", needShowProfileCollectionGuide=" + this.needShowProfileCollectionGuide + ", isAvatarClicked=" + this.isAvatarClicked + ", isBackgroundCoverClicked=" + this.isBackgroundCoverClicked + ", currentDownloadSetting=" + this.currentDownloadSetting + ", onHiddenChanged=" + this.onHiddenChanged + ", fromSearch=" + this.fromSearch + ", postGuideTasks=" + this.postGuideTasks + ", jumpToLocalAlbumTab=" + this.jumpToLocalAlbumTab + ", switchToFavoriteTab=" + this.switchToFavoriteTab + ", postFirstViewVisibility=" + this.postFirstViewVisibility + ", postAwemeReady=" + this.postAwemeReady + ", postEmptyProfileGuideViewVisibility=" + this.postEmptyProfileGuideViewVisibility + ", localAlbumOnOffChangeCount=" + this.localAlbumOnOffChangeCount + ", hasDraftBox=" + this.hasDraftBox + ", hasEntered=" + this.hasEntered + ')';
    }

    public final int getAvatarClickCount() {
        return this.avatarClickCount;
    }

    public final int getCurTabType() {
        return this.curTabType;
    }

    public final Integer getCurrentDownloadSetting() {
        return this.currentDownloadSetting;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getFromSearch() {
        return this.fromSearch;
    }

    public final Boolean getHasDraftBox() {
        return this.hasDraftBox;
    }

    public final Boolean getHasEntered() {
        return this.hasEntered;
    }

    public final Boolean getJumpToLocalAlbumTab() {
        return this.jumpToLocalAlbumTab;
    }

    public final String getLivePreviousPage() {
        return this.livePreviousPage;
    }

    public final Async<Pair<UrlModel, ImageInfo>> getLoadAvatar() {
        return this.loadAvatar;
    }

    public final int getLocalAlbumOnOffChangeCount() {
        return this.localAlbumOnOffChangeCount;
    }

    public final boolean getNeedShowProfileCollectionGuide() {
        return this.needShowProfileCollectionGuide;
    }

    public final String getNeedUpdateAvatarUrl() {
        return this.needUpdateAvatarUrl;
    }

    public final boolean getOnHiddenChanged() {
        return this.onHiddenChanged;
    }

    public final Boolean getPostAwemeReady() {
        return this.postAwemeReady;
    }

    public final Integer getPostEmptyProfileGuideViewVisibility() {
        return this.postEmptyProfileGuideViewVisibility;
    }

    public final Integer getPostFirstViewVisibility() {
        return this.postFirstViewVisibility;
    }

    public final PostGuideTasks getPostGuideTasks() {
        return this.postGuideTasks;
    }

    public final Aweme getSourceAweme() {
        return this.sourceAweme;
    }

    public final String getSuid() {
        return this.suid;
    }

    public final Boolean getSwitchToFavoriteTab() {
        return this.switchToFavoriteTab;
    }

    public final String getUid() {
        return this.uid;
    }

    public final User getUser() {
        return this.user;
    }

    public final boolean getUserVisibleHint() {
        return this.userVisibleHint;
    }

    public final boolean isAvatarClicked() {
        return this.isAvatarClicked;
    }

    public final boolean isBackgroundCoverClicked() {
        return this.isBackgroundCoverClicked;
    }

    public final Boolean isPostAwemeEmpty() {
        return this.isPostAwemeEmpty;
    }

    public final Boolean isPostAwemeEmptyWhenPrivateShow() {
        return this.isPostAwemeEmptyWhenPrivateShow;
    }

    public final Boolean isPostGuideShow() {
        return this.isPostGuideShow;
    }

    public ProfileState() {
        this(null, null, null, null, C0DWW.LIZ, 0, 0, true, null, "", "", "", null, null, null, false, false, false, null, false, "", null, null, null, -1, Boolean.FALSE, -1, 0, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileState(String str, String str2, User user, Aweme aweme, Async<? extends Pair<? extends UrlModel, ? extends ImageInfo>> loadAvatar, int i, int i2, boolean z, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, Boolean bool3, boolean z2, boolean z3, boolean z4, Integer num, boolean z5, String str7, PostGuideTasks postGuideTasks, Boolean bool4, Boolean bool5, Integer num2, Boolean bool6, Integer num3, int i3, Boolean bool7, Boolean bool8) {
        Intrinsics.checkNotNullParameter(loadAvatar, "loadAvatar");
        this.uid = str;
        this.suid = str2;
        this.user = user;
        this.sourceAweme = aweme;
        this.loadAvatar = loadAvatar;
        this.avatarClickCount = i;
        this.curTabType = i2;
        this.userVisibleHint = z;
        this.needUpdateAvatarUrl = str3;
        this.livePreviousPage = str4;
        this.from = str5;
        this.enterFrom = str6;
        this.isPostGuideShow = bool;
        this.isPostAwemeEmpty = bool2;
        this.isPostAwemeEmptyWhenPrivateShow = bool3;
        this.needShowProfileCollectionGuide = z2;
        this.isAvatarClicked = z3;
        this.isBackgroundCoverClicked = z4;
        this.currentDownloadSetting = num;
        this.onHiddenChanged = z5;
        this.fromSearch = str7;
        this.postGuideTasks = postGuideTasks;
        this.jumpToLocalAlbumTab = bool4;
        this.switchToFavoriteTab = bool5;
        this.postFirstViewVisibility = num2;
        this.postAwemeReady = bool6;
        this.postEmptyProfileGuideViewVisibility = num3;
        this.localAlbumOnOffChangeCount = i3;
        this.hasDraftBox = bool7;
        this.hasEntered = bool8;
    }
}
