package com.ss.android.ugc.aweme.familiar.friends_story.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.bean.InteractiveInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2DiskModel implements Serializable {

    @SerializedName("aid")
    public final String aid;

    @SerializedName("interactive_info")
    public final InteractiveInfo interactiveInfo;

    public final Story2DiskModel copy(String str, InteractiveInfo interactiveInfo) {
        return new Story2DiskModel(str, interactiveInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Story2DiskModel)) {
            return false;
        }
        Story2DiskModel story2DiskModel = (Story2DiskModel) obj;
        return Intrinsics.areEqual(this.aid, story2DiskModel.aid) && Intrinsics.areEqual(this.interactiveInfo, story2DiskModel.interactiveInfo);
    }

    public int hashCode() {
        String str = this.aid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        InteractiveInfo interactiveInfo = this.interactiveInfo;
        return iHashCode + (interactiveInfo != null ? interactiveInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Story2DiskModel(aid=");
        sb.append(this.aid);
        sb.append(", interactiveInfo=");
        sb.append(this.interactiveInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAid() {
        return this.aid;
    }

    public final InteractiveInfo getInteractiveInfo() {
        return this.interactiveInfo;
    }

    public Story2DiskModel() {
        this(null, null);
    }

    public Story2DiskModel(String str, InteractiveInfo interactiveInfo) {
        this.aid = str;
        this.interactiveInfo = interactiveInfo;
    }
}
