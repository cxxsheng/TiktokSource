package com.ss.android.ugc.aweme.compliance.api.interfaces;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PendantImages {

    @SerializedName("folding_url")
    public final UrlModel foldingUrl;

    public final PendantImages copy(UrlModel urlModel) {
        return new PendantImages(urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PendantImages) && Intrinsics.areEqual(this.foldingUrl, ((PendantImages) obj).foldingUrl);
    }

    public int hashCode() {
        UrlModel urlModel = this.foldingUrl;
        if (urlModel == null) {
            return 0;
        }
        return urlModel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantImages(foldingUrl=");
        sb.append(this.foldingUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getFoldingUrl() {
        return this.foldingUrl;
    }

    public PendantImages() {
        this(null);
    }

    public PendantImages(UrlModel urlModel) {
        this.foldingUrl = urlModel;
    }
}
