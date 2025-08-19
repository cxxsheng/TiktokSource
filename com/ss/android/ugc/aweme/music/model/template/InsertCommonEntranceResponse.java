package com.ss.android.ugc.aweme.music.model.template;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes17.dex */
public final class InsertCommonEntranceResponse extends BaseResponse {

    @SerializedName("icon_url")
    public final UrlModel iconUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title = "";

    @SerializedName("sub_title")
    public final String subTitle = "";

    @SerializedName("button_text")
    public final String buttonText = "";

    @SerializedName("entrance_type")
    public final Integer entranceType = -1;

    public final Integer LJJLIIIJLJLI() {
        return this.entranceType;
    }

    public final UrlModel LJJLIIIJLLLLLLLZ() {
        return this.iconUrl;
    }

    public final String LJJLIIJ() {
        return this.subTitle;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getTitle() {
        return this.title;
    }
}
