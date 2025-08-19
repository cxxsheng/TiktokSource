package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PermissionModel implements Serializable {

    @SerializedName("comment_permission_status")
    public int commentPermissionStatus;

    @SerializedName("dont_share")
    public boolean dontShare;

    @SerializedName("dont_share_uid_list")
    public List<String> dontShareUidList;

    @SerializedName("download_type")
    public String downloadType;

    @SerializedName("exclude_user_list")
    public List<User> excludeUserList;

    @SerializedName("item_comment")
    public int itemComment;

    @SerializedName("item_danmaku")
    public Integer itemDanmaku;

    @SerializedName("item_download")
    public int itemDownload;

    @SerializedName("item_duet")
    public int itemDuet;

    @SerializedName("item_share")
    public String itemShare;

    @SerializedName("part_see")
    public int partSee;

    @SerializedName("part_see_user_list")
    public List<User> partSeeUserList;

    @SerializedName("private_type")
    public int privateType;

    @SerializedName("should_hide_in_my_works")
    public boolean shouldHideInMyWorks;

    @SerializedName("video_hide_search")
    public int videoHideSearch;

    @SerializedName("xg_private_type")
    public Integer xgPrivateType;

    public final int getCommentPermissionStatus() {
        return this.commentPermissionStatus;
    }

    public final boolean getDontShare() {
        return this.dontShare;
    }

    public final List<String> getDontShareUidList() {
        return this.dontShareUidList;
    }

    public final String getDownloadType() {
        return this.downloadType;
    }

    public final List<User> getExcludeUserList() {
        return this.excludeUserList;
    }

    public final int getItemComment() {
        return this.itemComment;
    }

    public final Integer getItemDanmaku() {
        return this.itemDanmaku;
    }

    public final int getItemDownload() {
        return this.itemDownload;
    }

    public final int getItemDuet() {
        return this.itemDuet;
    }

    public final String getItemShare() {
        return this.itemShare;
    }

    public final int getPartSee() {
        return this.partSee;
    }

    public final List<User> getPartSeeUserList() {
        return this.partSeeUserList;
    }

    public final int getPrivateType() {
        return this.privateType;
    }

    public final boolean getShouldHideInMyWorks() {
        return this.shouldHideInMyWorks;
    }

    public final int getVideoHideSearch() {
        return this.videoHideSearch;
    }

    public final Integer getXgPrivateType() {
        return this.xgPrivateType;
    }

    public PermissionModel() {
        this(0, 0, -1, 0, false, 0, new ArrayList(), null, null, false, 0, new ArrayList(), 0, null, null, new ArrayList());
    }

    public final void setCommentPermissionStatus(int i) {
        this.commentPermissionStatus = i;
    }

    public final void setDontShare(boolean z) {
        this.dontShare = z;
    }

    public final void setDownloadType(String str) {
        this.downloadType = str;
    }

    public final void setItemComment(int i) {
        this.itemComment = i;
    }

    public final void setItemDanmaku(Integer num) {
        this.itemDanmaku = num;
    }

    public final void setItemDownload(int i) {
        this.itemDownload = i;
    }

    public final void setItemDuet(int i) {
        this.itemDuet = i;
    }

    public final void setItemShare(String str) {
        this.itemShare = str;
    }

    public final void setPartSee(int i) {
        this.partSee = i;
    }

    public final void setPrivateType(int i) {
        this.privateType = i;
    }

    public final void setShouldHideInMyWorks(boolean z) {
        this.shouldHideInMyWorks = z;
    }

    public final void setVideoHideSearch(int i) {
        this.videoHideSearch = i;
    }

    public final void setXgPrivateType(Integer num) {
        this.xgPrivateType = num;
    }

    public final void setDontShareUidList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dontShareUidList = list;
    }

    public final void setExcludeUserList(List<User> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.excludeUserList = list;
    }

    public final void setPartSeeUserList(List<User> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.partSeeUserList = list;
    }

    public PermissionModel(int i, int i2, int i3, int i4, boolean z, int i5, List<User> excludeUserList, String str, String str2, boolean z2, int i6, List<User> partSeeUserList, int i7, Integer num, Integer num2, List<String> dontShareUidList) {
        Intrinsics.checkNotNullParameter(excludeUserList, "excludeUserList");
        Intrinsics.checkNotNullParameter(partSeeUserList, "partSeeUserList");
        Intrinsics.checkNotNullParameter(dontShareUidList, "dontShareUidList");
        this.itemComment = i;
        this.itemDownload = i2;
        this.itemDuet = i3;
        this.privateType = i4;
        this.dontShare = z;
        this.videoHideSearch = i5;
        this.excludeUserList = excludeUserList;
        this.downloadType = str;
        this.itemShare = str2;
        this.shouldHideInMyWorks = z2;
        this.partSee = i6;
        this.partSeeUserList = partSeeUserList;
        this.commentPermissionStatus = i7;
        this.xgPrivateType = num;
        this.itemDanmaku = num2;
        this.dontShareUidList = dontShareUidList;
    }
}
