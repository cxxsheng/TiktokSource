package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes2.dex */
public class PrivateUrlModel extends BaseResponse {

    @SerializedName("hybrid_label")
    public List<AwemeHybridLabelModel> hybridLabels;

    @SerializedName("label_private")
    public UrlModel labelPrivate;

    @SerializedName("video_text")
    public List<AwemeTextLabelModel> textVideoLabels;

    public final UrlModel LJJLIIIJLJLI() {
        return this.labelPrivate;
    }

    public final void LJJLIIIJLLLLLLLZ(UrlModel urlModel) {
        this.labelPrivate = urlModel;
    }
}
