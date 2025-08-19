package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.commenttopbarcontentconsumption;

import X.C1EEE;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class VideoExpandContentParam implements Serializable {
    public static final C1EEE Companion = new Object() { // from class: X.1EEE
    };
    public final int sceneId;
    public final int screenSize;
    public final int totalPanelHeight;
    public final VideoDoubleFeedParam videoDoubleFeedParam;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.screenSize), Integer.valueOf(this.totalPanelHeight), Integer.valueOf(this.sceneId), this.videoDoubleFeedParam};
    }

    public final VideoExpandContentParam copy(int i, int i2, int i3, VideoDoubleFeedParam videoDoubleFeedParam) {
        Intrinsics.checkNotNullParameter(videoDoubleFeedParam, "videoDoubleFeedParam");
        return new VideoExpandContentParam(i, i2, i3, videoDoubleFeedParam);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoExpandContentParam) {
            return CheckNpe.checkEqual(((VideoExpandContentParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoExpandContentParam:%s,%s,%s,%s", LIZ());
    }

    public final int getSceneId() {
        return this.sceneId;
    }

    public final int getScreenSize() {
        return this.screenSize;
    }

    public final int getTotalPanelHeight() {
        return this.totalPanelHeight;
    }

    public final VideoDoubleFeedParam getVideoDoubleFeedParam() {
        return this.videoDoubleFeedParam;
    }

    public VideoExpandContentParam() {
        this(0, 0, 1, new VideoDoubleFeedParam("", null, null, null, 0, 0, null, null));
    }

    public VideoExpandContentParam(int i, int i2, int i3, VideoDoubleFeedParam videoDoubleFeedParam) {
        Intrinsics.checkNotNullParameter(videoDoubleFeedParam, "videoDoubleFeedParam");
        this.screenSize = i;
        this.totalPanelHeight = i2;
        this.sceneId = i3;
        this.videoDoubleFeedParam = videoDoubleFeedParam;
    }
}
