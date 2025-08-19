package com.bytedance.ies.ugc.aweme.dito.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DitoIconData implements Serializable {
    public final String imageType;
    public final UrlModel imageUrl;

    public final DitoIconData copy(String str, UrlModel urlModel) {
        return new DitoIconData(str, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoIconData)) {
            return false;
        }
        DitoIconData ditoIconData = (DitoIconData) obj;
        return Intrinsics.areEqual(this.imageType, ditoIconData.imageType) && Intrinsics.areEqual(this.imageUrl, ditoIconData.imageUrl);
    }

    public int hashCode() {
        String str = this.imageType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.imageUrl;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoIconData(imageType=");
        sb.append(this.imageType);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getImageType() {
        return this.imageType;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public DitoIconData() {
        this(null, null);
    }

    public DitoIconData(String str, UrlModel urlModel) {
        this.imageType = str;
        this.imageUrl = urlModel;
    }
}
