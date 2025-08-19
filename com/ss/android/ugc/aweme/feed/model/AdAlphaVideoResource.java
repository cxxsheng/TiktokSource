package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdAlphaVideoResource implements Serializable {

    @SerializedName("feed_3d_resources")
    public final UrlModel feed3dResources;

    @SerializedName("interaction_disable")
    public final List<String> interactionDisableTime;

    public final AdAlphaVideoResource copy(List<String> list, UrlModel urlModel) {
        return new AdAlphaVideoResource(list, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdAlphaVideoResource)) {
            return false;
        }
        AdAlphaVideoResource adAlphaVideoResource = (AdAlphaVideoResource) obj;
        return Intrinsics.areEqual(this.interactionDisableTime, adAlphaVideoResource.interactionDisableTime) && Intrinsics.areEqual(this.feed3dResources, adAlphaVideoResource.feed3dResources);
    }

    public int hashCode() {
        List<String> list = this.interactionDisableTime;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        UrlModel urlModel = this.feed3dResources;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdAlphaVideoResource(interactionDisableTime=");
        sb.append(this.interactionDisableTime);
        sb.append(", feed3dResources=");
        sb.append(this.feed3dResources);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getFeed3dResources() {
        return this.feed3dResources;
    }

    public final List<String> getInteractionDisableTime() {
        return this.interactionDisableTime;
    }

    public AdAlphaVideoResource() {
        this(null, null);
    }

    public final boolean valid() {
        boolean z;
        List<String> urlList;
        UrlModel urlModel = this.feed3dResources;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public AdAlphaVideoResource(List<String> list, UrlModel urlModel) {
        this.interactionDisableTime = list;
        this.feed3dResources = urlModel;
    }
}
