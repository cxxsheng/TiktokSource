package com.ss.android.ugc.aweme.lab.model.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class Idea implements Serializable {
    public static final Companion Companion = new Companion();

    /* renamed from: abstract, reason: not valid java name */
    @SerializedName("abstract")
    public final String f49abstract;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("feedback_url")
    public final String feedbackUrl;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("idea_id")
    public final String ideaId;
    public DouLabType labType = DouLabType.OUTER;

    @SerializedName("publish_time")
    public final Long publishTime;

    @SerializedName("rating")
    public final Double rating;

    @SerializedName("snapshots")
    public final UrlModel[] snapshots;

    @SerializedName("tag")
    public final Integer tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("user_count")
    public final String userCount;

    @SerializedName("videos")
    public final UrlModel[] videos;

    public static final class Companion implements Serializable {
    }

    public final String getAbstract() {
        return this.f49abstract;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getFeedbackUrl() {
        return this.feedbackUrl;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getIdeaId() {
        return this.ideaId;
    }

    public final DouLabType getLabType() {
        return this.labType;
    }

    public final Long getPublishTime() {
        return this.publishTime;
    }

    public final Double getRating() {
        return this.rating;
    }

    public final UrlModel[] getSnapshots() {
        return this.snapshots;
    }

    public final Integer getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUserCount() {
        return this.userCount;
    }

    public final UrlModel[] getVideos() {
        return this.videos;
    }

    public final void setLabType(DouLabType douLabType) {
        Intrinsics.checkNotNullParameter(douLabType, "<set-?>");
        this.labType = douLabType;
    }
}
