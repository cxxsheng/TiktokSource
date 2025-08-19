package com.ss.android.ugc.aweme.specact.interactVideo;

import X.C1140990fgk;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LastActivityVideoResource implements Serializable {

    @SerializedName("activity_video_resource")
    public final C1140990fgk[] activityVideoResource;

    public final LastActivityVideoResource copy(C1140990fgk[] c1140990fgkArr) {
        return new LastActivityVideoResource(c1140990fgkArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LastActivityVideoResource) && Intrinsics.areEqual(this.activityVideoResource, ((LastActivityVideoResource) obj).activityVideoResource);
    }

    public int hashCode() {
        C1140990fgk[] c1140990fgkArr = this.activityVideoResource;
        if (c1140990fgkArr == null) {
            return 0;
        }
        return Arrays.hashCode(c1140990fgkArr);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LastActivityVideoResource(activityVideoResource=");
        sb.append(Arrays.toString(this.activityVideoResource));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1140990fgk[] getActivityVideoResource() {
        return this.activityVideoResource;
    }

    public LastActivityVideoResource() {
        this(null);
    }

    public LastActivityVideoResource(C1140990fgk[] c1140990fgkArr) {
        this.activityVideoResource = c1140990fgkArr;
    }
}
