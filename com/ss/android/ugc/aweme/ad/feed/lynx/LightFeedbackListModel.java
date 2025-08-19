package com.ss.android.ugc.aweme.ad.feed.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LightFeedbackListModel implements Serializable {

    @SerializedName("light_feedback_list")
    public final List<FeedbackSceneInfo> lightFeedbackList;

    public final LightFeedbackListModel copy(List<FeedbackSceneInfo> list) {
        return new LightFeedbackListModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LightFeedbackListModel) && Intrinsics.areEqual(this.lightFeedbackList, ((LightFeedbackListModel) obj).lightFeedbackList);
    }

    public int hashCode() {
        List<FeedbackSceneInfo> list = this.lightFeedbackList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LightFeedbackListModel(lightFeedbackList=");
        sb.append(this.lightFeedbackList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<FeedbackSceneInfo> getLightFeedbackList() {
        return this.lightFeedbackList;
    }

    public LightFeedbackListModel() {
        this(null);
    }

    public LightFeedbackListModel(List<FeedbackSceneInfo> list) {
        this.lightFeedbackList = list;
    }
}
