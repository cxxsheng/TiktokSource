package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class PublishEvaluateResponse extends BaseCommentResponse {

    @SerializedName("can_create_aweme")
    public final int canCreateAweme;

    @SerializedName("create_aweme_config")
    public final CreateAwemeConfig createAwemeConfig;

    @SerializedName("create_aweme_toast")
    public final String createAwemeToast;

    @SerializedName("create_aweme_toast_type")
    public final int createAwemeToastType;

    public final int LJJLIIIJLLLLLLLZ() {
        return this.canCreateAweme;
    }

    public final String LJJLIIJ() {
        return this.createAwemeToast;
    }

    public final int LJJLJ() {
        return this.createAwemeToastType;
    }

    public final CreateAwemeConfig getCreateAwemeConfig() {
        return this.createAwemeConfig;
    }
}
