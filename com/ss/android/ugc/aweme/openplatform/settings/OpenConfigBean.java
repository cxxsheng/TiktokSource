package com.ss.android.ugc.aweme.openplatform.settings;

import X.C0LG0;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class OpenConfigBean {

    @SerializedName("h5_share_config")
    public final C0LG0 h5ShareConfig;

    @SerializedName("support_anchors")
    public final int[] supportAnchors;

    public final OpenConfigBean copy(int[] supportAnchors, C0LG0 c0lg0) {
        Intrinsics.checkNotNullParameter(supportAnchors, "supportAnchors");
        return new OpenConfigBean(supportAnchors, c0lg0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenConfigBean(supportAnchors=");
        sb.append(Arrays.toString(this.supportAnchors));
        sb.append(", h5ShareConfig=");
        sb.append(this.h5ShareConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0LG0 getH5ShareConfig() {
        return this.h5ShareConfig;
    }

    public final int[] getSupportAnchors() {
        return this.supportAnchors;
    }

    public int hashCode() {
        return Arrays.hashCode(this.supportAnchors);
    }

    public OpenConfigBean() {
        this(new int[]{10, 13005}, new C0LG0());
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(OpenConfigBean.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.openplatform.settings.OpenConfigBean");
        if (Arrays.equals(this.supportAnchors, ((OpenConfigBean) obj).supportAnchors)) {
            return true;
        }
        return false;
    }

    public OpenConfigBean(int[] supportAnchors, C0LG0 c0lg0) {
        Intrinsics.checkNotNullParameter(supportAnchors, "supportAnchors");
        this.supportAnchors = supportAnchors;
        this.h5ShareConfig = c0lg0;
    }
}
