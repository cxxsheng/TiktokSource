package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.favorites.model.CollectFolderInnerInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes33.dex */
public final class FavoritesFolderInfo implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("collect_success")
    public Boolean collectSuccess;

    @SerializedName("video_list_info")
    public CollectFolderInnerInfo collectsVideoList;

    @SerializedName("collects_cover")
    public UrlStruct coverStruct;

    @SerializedName("create_time")
    public Long createData;

    @SerializedName("filter_reason")
    public int filterReason;

    @SerializedName("follow_status")
    public Integer followStatus;

    @SerializedName("followed_count")
    public long followedCount;

    @SerializedName("collects_id")
    public Long id;

    @SerializedName("is_default_cover")
    public boolean isDefaultCover;
    public boolean isExisted;
    public boolean isFake;

    @SerializedName("is_normal_status")
    public Boolean isNormalStatus;

    @SerializedName("last_collect_time")
    public Long lastCollectData;

    @SerializedName("collects_name")
    public String name;

    @SerializedName("play_count")
    public long playCount;

    @SerializedName("review_status")
    public int reviewStatus;

    @SerializedName("states")
    public int states;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("user_info")
    public User userInfo;

    @SerializedName("total_number")
    public int videosCount;

    @SerializedName("status")
    public int userStatus = 1;

    @SerializedName("label_text")
    public String labelText = "";

    public static final class Companion {
    }

    /* loaded from: classes17.dex */
    public static final class UrlStruct implements Serializable {

        @SerializedName("height")
        public Integer height;

        @SerializedName("uri")
        public String uri;

        @SerializedName("url_list")
        public List<String> urlList;

        @SerializedName("width")
        public Integer width;

        public final Integer getHeight() {
            return this.height;
        }

        public final String getUri() {
            return this.uri;
        }

        public final List<String> getUrlList() {
            return this.urlList;
        }

        public final Integer getWidth() {
            return this.width;
        }

        public int hashCode() {
            int iHashCode;
            int iHashCode2;
            int iIntValue;
            String str;
            String str2 = this.uri;
            int iIntValue2 = 0;
            if (str2 != null) {
                iHashCode = str2.hashCode();
            } else {
                iHashCode = 0;
            }
            int i = iHashCode * 31;
            List<String> list = this.urlList;
            if (list != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (i + iHashCode2) * 31;
            Integer num = this.width;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i3 = (i2 + iIntValue) * 31;
            Integer num2 = this.height;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            return i3 + iIntValue2;
        }

        public final void setHeight(Integer num) {
            this.height = num;
        }

        public final void setUri(String str) {
            this.uri = str;
        }

        public final void setUrlList(List<String> list) {
            this.urlList = list;
        }

        public final void setWidth(Integer num) {
            this.width = num;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof UrlStruct)) {
                return false;
            }
            UrlStruct urlStruct = (UrlStruct) obj;
            if (!Intrinsics.areEqual(urlStruct.uri, this.uri) || !Intrinsics.areEqual(urlStruct.width, this.width) || !Intrinsics.areEqual(urlStruct.height, this.height)) {
                return false;
            }
            return true;
        }
    }

    public final Boolean getCollectSuccess() {
        return this.collectSuccess;
    }

    public final CollectFolderInnerInfo getCollectsVideoList() {
        return this.collectsVideoList;
    }

    public final UrlStruct getCoverStruct() {
        return this.coverStruct;
    }

    public final Long getCreateData() {
        return this.createData;
    }

    public final int getFilterReason() {
        return this.filterReason;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final long getFollowedCount() {
        return this.followedCount;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final Long getLastCollectData() {
        return this.lastCollectData;
    }

    public final String getName() {
        return this.name;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final int getReviewStatus() {
        return this.reviewStatus;
    }

    public final int getStates() {
        return this.states;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final User getUserInfo() {
        return this.userInfo;
    }

    public final int getUserStatus() {
        return this.userStatus;
    }

    public final int getVideosCount() {
        return this.videosCount;
    }

    public final boolean isDefaultCover() {
        return this.isDefaultCover;
    }

    public final boolean isExisted() {
        return this.isExisted;
    }

    public final boolean isFake() {
        return this.isFake;
    }

    public final Boolean isNormalStatus() {
        return this.isNormalStatus;
    }

    public final boolean isPrivate() {
        if (this.userStatus == 0) {
            return true;
        }
        return false;
    }

    public final boolean isValid() {
        if (this.states == 1) {
            return true;
        }
        return false;
    }

    public final boolean canShare() {
        if (this.userStatus == 1 && this.reviewStatus != 1 && this.filterReason == 0) {
            return true;
        }
        return false;
    }

    public final boolean canShareButPrivate() {
        if (this.userStatus == 0 && this.reviewStatus != 1 && this.filterReason == 0) {
            return true;
        }
        return false;
    }

    public final boolean isDeleted() {
        if (this.filterReason == 3) {
            return true;
        }
        return false;
    }

    public final boolean isVisibleToOthers() {
        if (this.userStatus == 1 && this.filterReason == 0) {
            return true;
        }
        return false;
    }

    public final String simpleCoverUrl() {
        List<String> urlList;
        UrlStruct urlStruct = this.coverStruct;
        if (urlStruct != null && (urlList = urlStruct.getUrlList()) != null) {
            if (urlList.isEmpty()) {
                return "";
            }
            return urlList.get(Random.Default.nextInt(urlList.size()));
        }
        return null;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String str = this.name;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Long l = this.id;
        if (l != null) {
            iHashCode2 = l.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Long l2 = this.createData;
        if (l2 != null) {
            iHashCode3 = l2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Long l3 = this.lastCollectData;
        if (l3 != null) {
            iHashCode4 = l3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        UrlStruct urlStruct = this.coverStruct;
        if (urlStruct != null) {
            iHashCode5 = urlStruct.hashCode();
        }
        return ((((i4 + iHashCode5) * 31) + this.states) * 31) + this.videosCount;
    }

    public final void setCollectSuccess(Boolean bool) {
        this.collectSuccess = bool;
    }

    public final void setCollectsVideoList(CollectFolderInnerInfo collectFolderInnerInfo) {
        this.collectsVideoList = collectFolderInnerInfo;
    }

    public final void setCoverStruct(UrlStruct urlStruct) {
        this.coverStruct = urlStruct;
    }

    public final void setCreateData(Long l) {
        this.createData = l;
    }

    public final void setDefaultCover(boolean z) {
        this.isDefaultCover = z;
    }

    public final void setExisted(boolean z) {
        this.isExisted = z;
    }

    public final void setFake(boolean z) {
        this.isFake = z;
    }

    public final void setFilterReason(int i) {
        this.filterReason = i;
    }

    public final void setFollowStatus(Integer num) {
        this.followStatus = num;
    }

    public final void setFollowedCount(long j) {
        this.followedCount = j;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setLastCollectData(Long l) {
        this.lastCollectData = l;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNormalStatus(Boolean bool) {
        this.isNormalStatus = bool;
    }

    public final void setPlayCount(long j) {
        this.playCount = j;
    }

    public final void setReviewStatus(int i) {
        this.reviewStatus = i;
    }

    public final void setStates(int i) {
        this.states = i;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }

    public final void setUserInfo(User user) {
        this.userInfo = user;
    }

    public final void setUserStatus(int i) {
        this.userStatus = i;
    }

    public final void setVideosCount(int i) {
        this.videosCount = i;
    }

    public final void setLabelText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.labelText = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(FavoritesFolderInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo");
        FavoritesFolderInfo favoritesFolderInfo = (FavoritesFolderInfo) obj;
        if (Intrinsics.areEqual(this.name, favoritesFolderInfo.name) && Intrinsics.areEqual(this.id, favoritesFolderInfo.id) && Intrinsics.areEqual(this.createData, favoritesFolderInfo.createData) && Intrinsics.areEqual(this.lastCollectData, favoritesFolderInfo.lastCollectData) && Intrinsics.areEqual(this.coverStruct, favoritesFolderInfo.coverStruct) && this.states == favoritesFolderInfo.states && this.videosCount == favoritesFolderInfo.videosCount) {
            return true;
        }
        return false;
    }
}
