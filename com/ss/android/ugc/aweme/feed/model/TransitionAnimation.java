package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class TransitionAnimation implements Serializable {

    @SerializedName("transition_info")
    public final TransferInfo transferInfo;

    @SerializedName("transition_image_url")
    public final UrlModel transitionImage;

    public final TransferInfo getTransferInfo() {
        return this.transferInfo;
    }

    public final UrlModel getTransitionImage() {
        return this.transitionImage;
    }

    public TransitionAnimation() {
        this(null, null);
    }

    public TransitionAnimation(TransferInfo transferInfo, UrlModel urlModel) {
        this.transferInfo = transferInfo;
        this.transitionImage = urlModel;
    }
}
