package com.bytedance.android.shopping.anchorv4.voavhs.processflow;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ProcessFlowBusinessMeta implements Serializable {

    @SerializedName("link_url")
    public final String linkUrl;

    public final AnchorV4ProcessFlowBusinessMeta copy(String str) {
        return new AnchorV4ProcessFlowBusinessMeta(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnchorV4ProcessFlowBusinessMeta) && Intrinsics.areEqual(this.linkUrl, ((AnchorV4ProcessFlowBusinessMeta) obj).linkUrl);
    }

    public int hashCode() {
        String str = this.linkUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ProcessFlowBusinessMeta(linkUrl=");
        sb.append(this.linkUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public AnchorV4ProcessFlowBusinessMeta() {
        this(null);
    }

    public AnchorV4ProcessFlowBusinessMeta(String str) {
        this.linkUrl = str;
    }
}
