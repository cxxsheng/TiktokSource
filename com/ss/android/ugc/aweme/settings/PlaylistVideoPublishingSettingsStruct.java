package com.ss.android.ugc.aweme.settings;

import X.C2199551Aw2;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes42.dex */
public class PlaylistVideoPublishingSettingsStruct implements Serializable {

    @SerializedName("anchor_url")
    public String anchorUrl;
    public static final C2199551Aw2 Companion = new Object() { // from class: X.1Aw2
    };
    public static final String PUBLISHING_BUTTON_TEXT = "歌单视频";
    public static final String TOAST_UNDER_REVIEW = "歌单审核中，通过后支持发视频";
    public static final String TOAST_SELF_VISIBLE = "该歌单暂不支持发视频";
    public static final String TOAST_PRIVATE_PLAYLIST = "仅公开歌单支持发视频";
    public static final String TOAST_EMPTY_PLAYLIST = "歌单内至少需有一首歌";
    public static final String PUBLISHING_BUTTON_GUIDE = "为歌单添加视频并发布";
    public static final String ANCHOR_GUIDE_BANNER_TEXT = "创建歌单与大家分享宝藏歌曲吧";
    public static final String TOAST_ENTER_RECORDING = "为歌单添加视频";

    @SerializedName("publishing_button_text")
    public String publishingButtonText = PUBLISHING_BUTTON_TEXT;

    @SerializedName("toast_under_review")
    public String toastUnderReview = TOAST_UNDER_REVIEW;

    @SerializedName("toast_self_visible")
    public String toastSelfVisible = TOAST_SELF_VISIBLE;

    @SerializedName("toast_private_playlist")
    public String toastPrivatePlaylist = TOAST_PRIVATE_PLAYLIST;

    @SerializedName("toast_empty_playlist")
    public String toastEmptyPlaylist = TOAST_EMPTY_PLAYLIST;

    @SerializedName("publishing_button_guide")
    public String publishingButtonGuide = PUBLISHING_BUTTON_GUIDE;

    @SerializedName("anchor_guide_banner_text")
    public String anchorGuideBannerText = ANCHOR_GUIDE_BANNER_TEXT;

    @SerializedName("toast_enter_recording")
    public String toastEnterRecording = TOAST_ENTER_RECORDING;

    public final String getAnchorGuideBannerText() {
        return this.anchorGuideBannerText;
    }

    public final String getAnchorUrl() {
        return this.anchorUrl;
    }

    public final String getPublishingButtonGuide() {
        return this.publishingButtonGuide;
    }

    public final String getPublishingButtonText() {
        return this.publishingButtonText;
    }

    public final String getToastEmptyPlaylist() {
        return this.toastEmptyPlaylist;
    }

    public final String getToastEnterRecording() {
        return this.toastEnterRecording;
    }

    public final String getToastPrivatePlaylist() {
        return this.toastPrivatePlaylist;
    }

    public final String getToastSelfVisible() {
        return this.toastSelfVisible;
    }

    public final String getToastUnderReview() {
        return this.toastUnderReview;
    }

    public final void setAnchorGuideBannerText(String str) {
        this.anchorGuideBannerText = str;
    }

    public final void setAnchorUrl(String str) {
        this.anchorUrl = str;
    }

    public final void setPublishingButtonGuide(String str) {
        this.publishingButtonGuide = str;
    }

    public final void setPublishingButtonText(String str) {
        this.publishingButtonText = str;
    }

    public final void setToastEmptyPlaylist(String str) {
        this.toastEmptyPlaylist = str;
    }

    public final void setToastEnterRecording(String str) {
        this.toastEnterRecording = str;
    }

    public final void setToastPrivatePlaylist(String str) {
        this.toastPrivatePlaylist = str;
    }

    public final void setToastSelfVisible(String str) {
        this.toastSelfVisible = str;
    }

    public final void setToastUnderReview(String str) {
        this.toastUnderReview = str;
    }
}
