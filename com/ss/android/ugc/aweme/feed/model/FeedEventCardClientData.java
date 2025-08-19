package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedEventCardClientData implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeedEventCardClientData> CREATOR = new C445510HSg(FeedEventCardClientData.class);

    @SerializedName("act_name")
    public final String actName;

    @SerializedName("aweme_list")
    public List<? extends Aweme> awemeList;

    @SerializedName("bubble_info")
    public BubbleInfo bubbleInfo;

    @SerializedName("can_show_card_page_list")
    public List<String> canShowCardPageList;

    @SerializedName("card_type")
    public String cardType;

    @SerializedName("cell_mode")
    public String cellMode;

    @SerializedName("container_type")
    public int containerType;

    @SerializedName("disable_comment_hint")
    public String disableCommentHint;

    @SerializedName("disable_loop_video")
    public boolean disableLoopVideo;

    @SerializedName("disable_vertical_scroll")
    public boolean disableVerticalScroll;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("guide_scene_info")
    public FeedGuideSceneInfo guideSceneInfo;

    @SerializedName("hide_shadow")
    public boolean hideShadow;

    @SerializedName("need_destroy")
    public boolean needDestroy;

    @SerializedName("pop_up_max_progress")
    public int popUpMaxProgress;

    @SerializedName("pop_up_min_progress")
    public int popUpMinProgress;

    @SerializedName("preload_videos")
    public List<PreloadVideoInfo> preLoadVideoUrl;

    @SerializedName("show_action_area")
    public boolean showActionArea;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("survey_style")
    public int surveyStyle;

    @SerializedName("theme")
    public int theme;

    @SerializedName("token")
    public String token;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.awemeList);
        parcel.writeByte(this.disableVerticalScroll ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cellMode);
        parcel.writeInt(this.containerType);
        parcel.writeString(this.disableCommentHint);
        parcel.writeByte(this.disableLoopVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showActionArea ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.canShowCardPageList);
        parcel.writeByte(this.needDestroy ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideShadow ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.theme);
        parcel.writeString(this.actName);
        parcel.writeInt(this.surveyStyle);
        parcel.writeInt(this.popUpMinProgress);
        parcel.writeInt(this.popUpMaxProgress);
        parcel.writeTypedList(this.preLoadVideoUrl);
        parcel.writeString(this.token);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeParcelable(this.bubbleInfo, i);
        parcel.writeParcelable(this.guideSceneInfo, i);
        parcel.writeString(this.cardType);
    }

    public final String getActName() {
        return this.actName;
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final BubbleInfo getBubbleInfo() {
        return this.bubbleInfo;
    }

    public final List<String> getCanShowCardPageList() {
        return this.canShowCardPageList;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getCellMode() {
        return this.cellMode;
    }

    public final int getContainerType() {
        return this.containerType;
    }

    public final String getDisableCommentHint() {
        return this.disableCommentHint;
    }

    public final boolean getDisableLoopVideo() {
        return this.disableLoopVideo;
    }

    public final boolean getDisableVerticalScroll() {
        return this.disableVerticalScroll;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final FeedGuideSceneInfo getGuideSceneInfo() {
        return this.guideSceneInfo;
    }

    public final boolean getHideShadow() {
        return this.hideShadow;
    }

    public final boolean getNeedDestroy() {
        return this.needDestroy;
    }

    public final int getPopUpMaxProgress() {
        return this.popUpMaxProgress;
    }

    public final int getPopUpMinProgress() {
        return this.popUpMinProgress;
    }

    public final List<PreloadVideoInfo> getPreLoadVideoUrl() {
        return this.preLoadVideoUrl;
    }

    public final boolean getShowActionArea() {
        return this.showActionArea;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getSurveyStyle() {
        return this.surveyStyle;
    }

    public final int getTheme() {
        return this.theme;
    }

    public final String getToken() {
        return this.token;
    }

    public FeedEventCardClientData() {
        this.popUpMaxProgress = 100;
        this.preLoadVideoUrl = new ArrayList();
        this.cardType = "";
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setBubbleInfo(BubbleInfo bubbleInfo) {
        this.bubbleInfo = bubbleInfo;
    }

    public final void setCanShowCardPageList(List<String> list) {
        this.canShowCardPageList = list;
    }

    public final void setCardType(String str) {
        this.cardType = str;
    }

    public final void setCellMode(String str) {
        this.cellMode = str;
    }

    public final void setContainerType(int i) {
        this.containerType = i;
    }

    public final void setDisableCommentHint(String str) {
        this.disableCommentHint = str;
    }

    public final void setDisableLoopVideo(boolean z) {
        this.disableLoopVideo = z;
    }

    public final void setDisableVerticalScroll(boolean z) {
        this.disableVerticalScroll = z;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setGuideSceneInfo(FeedGuideSceneInfo feedGuideSceneInfo) {
        this.guideSceneInfo = feedGuideSceneInfo;
    }

    public final void setHideShadow(boolean z) {
        this.hideShadow = z;
    }

    public final void setNeedDestroy(boolean z) {
        this.needDestroy = z;
    }

    public final void setPopUpMaxProgress(int i) {
        this.popUpMaxProgress = i;
    }

    public final void setPopUpMinProgress(int i) {
        this.popUpMinProgress = i;
    }

    public final void setShowActionArea(boolean z) {
        this.showActionArea = z;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setSurveyStyle(int i) {
        this.surveyStyle = i;
    }

    public final void setTheme(int i) {
        this.theme = i;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setPreLoadVideoUrl(List<PreloadVideoInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.preLoadVideoUrl = list;
    }

    public FeedEventCardClientData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.popUpMaxProgress = 100;
        this.preLoadVideoUrl = new ArrayList();
        this.cardType = "";
        this.awemeList = parcel.createTypedArrayList(Aweme.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableVerticalScroll = z;
        this.cellMode = parcel.readString();
        this.containerType = parcel.readInt();
        this.disableCommentHint = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.disableLoopVideo = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.showActionArea = z3;
        this.canShowCardPageList = parcel.createStringArrayList();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.needDestroy = z4;
        this.hideShadow = parcel.readByte() != 0;
        this.theme = parcel.readInt();
        this.actName = parcel.readString();
        this.surveyStyle = parcel.readInt();
        this.popUpMinProgress = parcel.readInt();
        this.popUpMaxProgress = parcel.readInt();
        this.preLoadVideoUrl = parcel.createTypedArrayList(PreloadVideoInfo.CREATOR);
        this.token = parcel.readString();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.bubbleInfo = (BubbleInfo) parcel.readParcelable(BubbleInfo.class.getClassLoader());
        this.guideSceneInfo = (FeedGuideSceneInfo) parcel.readParcelable(FeedGuideSceneInfo.class.getClassLoader());
        this.cardType = parcel.readString();
    }
}
