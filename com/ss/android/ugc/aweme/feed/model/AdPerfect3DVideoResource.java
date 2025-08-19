package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdPerfect3DVideoResource implements Serializable {

    @SerializedName("feed_3d_video")
    public final Video feed3dResources;

    @SerializedName("interaction_disable")
    public final List<String> interactionDisableTime;

    public final AdPerfect3DVideoResource copy(List<String> list, Video video) {
        return new AdPerfect3DVideoResource(list, video);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdPerfect3DVideoResource)) {
            return false;
        }
        AdPerfect3DVideoResource adPerfect3DVideoResource = (AdPerfect3DVideoResource) obj;
        return Intrinsics.areEqual(this.interactionDisableTime, adPerfect3DVideoResource.interactionDisableTime) && Intrinsics.areEqual(this.feed3dResources, adPerfect3DVideoResource.feed3dResources);
    }

    public int hashCode() {
        List<String> list = this.interactionDisableTime;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Video video = this.feed3dResources;
        return iHashCode + (video != null ? video.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdPerfect3DVideoResource(interactionDisableTime=");
        sb.append(this.interactionDisableTime);
        sb.append(", feed3dResources=");
        sb.append(this.feed3dResources);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Video getFeed3dResources() {
        return this.feed3dResources;
    }

    public final List<String> getInteractionDisableTime() {
        return this.interactionDisableTime;
    }

    public AdPerfect3DVideoResource() {
        this(null, null);
    }

    public AdPerfect3DVideoResource(List<String> list, Video video) {
        this.interactionDisableTime = list;
        this.feed3dResources = video;
    }
}
