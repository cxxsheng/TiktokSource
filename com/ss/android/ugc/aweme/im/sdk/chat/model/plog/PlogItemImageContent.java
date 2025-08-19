package com.ss.android.ugc.aweme.im.sdk.chat.model.plog;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlogItemImageContent extends PlogNoStreamContent {

    @SerializedName("resource_url")
    public PlogImageUrlModel resourceUrl;

    public final PlogImageUrlModel getResourceUrl() {
        return this.resourceUrl;
    }

    public int hashCode() {
        PlogImageUrlModel plogImageUrlModel = this.resourceUrl;
        if (plogImageUrlModel != null) {
            return plogImageUrlModel.hashCode();
        }
        return 0;
    }

    public final void setResourceUrl(PlogImageUrlModel plogImageUrlModel) {
        this.resourceUrl = plogImageUrlModel;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlogItemImageContent)) {
            return false;
        }
        return Intrinsics.areEqual(this.resourceUrl, ((PlogItemImageContent) obj).resourceUrl);
    }
}
