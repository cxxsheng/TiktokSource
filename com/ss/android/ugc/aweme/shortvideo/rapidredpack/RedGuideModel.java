package com.ss.android.ugc.aweme.shortvideo.rapidredpack;

import X.C1126130fIm;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;

/* loaded from: classes19.dex */
public final class RedGuideModel {
    public static final C1126130fIm Companion = new Object() { // from class: X.0fIm
    };

    @SerializedName("bubble_text")
    public final String bubbleDesc;

    @SerializedName("bubble_title")
    public final String bubbleTitle;

    @SerializedName("limit_times")
    public final int limitTimes;

    @SerializedName("low_quality_guide_video")
    public final Video lowQualityGuideVideo;

    @SerializedName("publish_times")
    public final int publishTimes;

    @SerializedName("show_bubble")
    public final boolean showBubble;
    public final String toast;

    @SerializedName("face_score_threshold")
    public final float faceScoreThreshold = 0.5f;

    @SerializedName("quality_score_threshold")
    public final float qualityScoreThreshold = 0.5f;

    public final String getBubbleDesc() {
        return this.bubbleDesc;
    }

    public final String getBubbleTitle() {
        return this.bubbleTitle;
    }

    public final float getFaceScoreThreshold() {
        return this.faceScoreThreshold;
    }

    public final int getLimitTimes() {
        return this.limitTimes;
    }

    public final Video getLowQualityGuideVideo() {
        return this.lowQualityGuideVideo;
    }

    public final int getPublishTimes() {
        return this.publishTimes;
    }

    public final float getQualityScoreThreshold() {
        return this.qualityScoreThreshold;
    }

    public final boolean getShowBubble() {
        return this.showBubble;
    }

    public final String getToast() {
        return this.toast;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedGuideModel(showBubble=");
        sb.append(this.showBubble);
        sb.append(", bubbleTitle=");
        sb.append(this.bubbleTitle);
        sb.append(", bubbleDesc=");
        sb.append(this.bubbleDesc);
        sb.append(", publishTimes=");
        sb.append(this.publishTimes);
        sb.append(", limitTimes=");
        sb.append(this.limitTimes);
        sb.append(", lowQualityGuideVideo=");
        sb.append(this.lowQualityGuideVideo);
        sb.append(", faceScoreThreshold=");
        sb.append(this.faceScoreThreshold);
        sb.append(", qualityScoreThreshold=");
        sb.append(this.qualityScoreThreshold);
        sb.append(", toast=");
        sb.append(this.toast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
