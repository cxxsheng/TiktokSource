package com.ss.android.ugc.aweme.ad.feed.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FeedbackSceneInfo implements Serializable {

    @SerializedName("display_ratio")
    public final int displayRatio;

    @SerializedName("feedback_list")
    public final List<FeedbackItem> feedbackList;

    @SerializedName("feedback_style_type")
    public final Integer feedbackStyleType;

    @SerializedName("feedback_title")
    public final String feedbackTitle;

    @SerializedName("pop_up_duration")
    public final float popUpDuration;

    @SerializedName(Scene.SCENE_SERVICE)
    public final int scene;

    @SerializedName("show_feedback_seconds")
    public final int showFeedbackSeconds;

    public final FeedbackSceneInfo copy(int i, Integer num, String str, float f, int i2, int i3, List<FeedbackItem> list) {
        return new FeedbackSceneInfo(i, num, str, f, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackSceneInfo)) {
            return false;
        }
        FeedbackSceneInfo feedbackSceneInfo = (FeedbackSceneInfo) obj;
        return this.displayRatio == feedbackSceneInfo.displayRatio && Intrinsics.areEqual(this.feedbackStyleType, feedbackSceneInfo.feedbackStyleType) && Intrinsics.areEqual(this.feedbackTitle, feedbackSceneInfo.feedbackTitle) && Float.compare(this.popUpDuration, feedbackSceneInfo.popUpDuration) == 0 && this.scene == feedbackSceneInfo.scene && this.showFeedbackSeconds == feedbackSceneInfo.showFeedbackSeconds && Intrinsics.areEqual(this.feedbackList, feedbackSceneInfo.feedbackList);
    }

    public int hashCode() {
        int i = this.displayRatio * 31;
        Integer num = this.feedbackStyleType;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.feedbackTitle;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.popUpDuration)) * 31) + this.scene) * 31) + this.showFeedbackSeconds) * 31;
        List<FeedbackItem> list = this.feedbackList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackSceneInfo(displayRatio=");
        sb.append(this.displayRatio);
        sb.append(", feedbackStyleType=");
        sb.append(this.feedbackStyleType);
        sb.append(", feedbackTitle=");
        sb.append(this.feedbackTitle);
        sb.append(", popUpDuration=");
        sb.append(this.popUpDuration);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", showFeedbackSeconds=");
        sb.append(this.showFeedbackSeconds);
        sb.append(", feedbackList=");
        sb.append(this.feedbackList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDisplayRatio() {
        return this.displayRatio;
    }

    public final List<FeedbackItem> getFeedbackList() {
        return this.feedbackList;
    }

    public final Integer getFeedbackStyleType() {
        return this.feedbackStyleType;
    }

    public final String getFeedbackTitle() {
        return this.feedbackTitle;
    }

    public final float getPopUpDuration() {
        return this.popUpDuration;
    }

    public final int getScene() {
        return this.scene;
    }

    public final int getShowFeedbackSeconds() {
        return this.showFeedbackSeconds;
    }

    public FeedbackSceneInfo() {
        this(10000, null, null, 0.2f, 0, 1, null);
    }

    public FeedbackSceneInfo(int i, Integer num, String str, float f, int i2, int i3, List<FeedbackItem> list) {
        this.displayRatio = i;
        this.feedbackStyleType = num;
        this.feedbackTitle = str;
        this.popUpDuration = f;
        this.scene = i2;
        this.showFeedbackSeconds = i3;
        this.feedbackList = list;
    }
}
