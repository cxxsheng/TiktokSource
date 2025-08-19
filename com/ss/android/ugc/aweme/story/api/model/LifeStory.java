package com.ss.android.ugc.aweme.story.api.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.story.api.model.redpackage.LifeActivity;
import com.ss.android.ugc.aweme.story.api.model.redpackage.ThirdPlatformInfo;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public class LifeStory implements Serializable {

    @SerializedName("author")
    public User author;

    @SerializedName("author_user_id")
    public long authorUserId;

    @SerializedName("aweme_type")
    public int awemeType;

    @SerializedName("cmt_swt")
    public boolean cmtSwt;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("duration")
    public int duration;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("image_info")
    public ImageInfo imageInfo;

    @SerializedName("interaction_stickers")
    public List<InteractStickerStruct> interactStickerStructs;

    @SerializedName("label_large")
    public UrlModel labelLarge;

    @SerializedName("label_thumb")
    public UrlModel labelThumb;

    @SerializedName("life_activity_info")
    public LifeActivity lifeActivityInfo;

    @SerializedName("share_url")
    public String shareUrl;

    @SerializedName("stickers")
    public String stickers;

    @SerializedName("story_id")
    public String storyId;

    @SerializedName("third_platform_info")
    public ThirdPlatformInfo thirdPlatformInfo;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public Video video;

    public User getAuthor() {
        return this.author;
    }

    public long getAuthorUserId() {
        return this.authorUserId;
    }

    public int getAwemeType() {
        return this.awemeType;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public ImageInfo getImageInfo() {
        return this.imageInfo;
    }

    public List<InteractStickerStruct> getInteractStickerStructs() {
        return this.interactStickerStructs;
    }

    public UrlModel getLabelLarge() {
        return this.labelLarge;
    }

    public UrlModel getLabelThumb() {
        return this.labelThumb;
    }

    public LifeActivity getLifeActivityInfo() {
        return this.lifeActivityInfo;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getStickers() {
        return this.stickers;
    }

    public String getStoryId() {
        return this.storyId;
    }

    public ThirdPlatformInfo getThirdPlatformInfo() {
        return this.thirdPlatformInfo;
    }

    public Video getVideo() {
        return this.video;
    }

    public boolean isCmtSwt() {
        return this.cmtSwt;
    }

    public void setAuthor(User user) {
        this.author = user;
    }

    public void setAuthorUserId(long j) {
        this.authorUserId = j;
    }

    public void setAwemeType(int i) {
        this.awemeType = i;
    }

    public void setCmtSwt(boolean z) {
        this.cmtSwt = z;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setImageInfo(ImageInfo imageInfo) {
        this.imageInfo = imageInfo;
    }

    public void setInteractStickerStructs(List<InteractStickerStruct> list) {
        this.interactStickerStructs = list;
    }

    public void setLabelLarge(UrlModel urlModel) {
        this.labelLarge = urlModel;
    }

    public void setLabelThumb(UrlModel urlModel) {
        this.labelThumb = urlModel;
    }

    public void setLifeActivityInfo(LifeActivity lifeActivity) {
        this.lifeActivityInfo = lifeActivity;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setStickers(String str) {
        this.stickers = str;
    }

    public void setStoryId(String str) {
        this.storyId = str;
    }

    public void setThirdPlatformInfo(ThirdPlatformInfo thirdPlatformInfo) {
        this.thirdPlatformInfo = thirdPlatformInfo;
    }

    public void setVideo(Video video) {
        this.video = video;
    }
}
