package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes17.dex */
public final class MusicDetailInterestResponse extends BaseResponse {

    @SerializedName("common_entrance_response")
    public final CommonEntranceResponse commonEntranceResponse;

    @SerializedName("sticker_response")
    public final EffectResponse effectResponse;

    @SerializedName("flashmob_response")
    public final FlashMobResponse flashMobResponse;

    @SerializedName("template_response")
    public final TemplateResponse templateResponse;

    public final CommonEntranceResponse getCommonEntranceResponse() {
        return this.commonEntranceResponse;
    }

    public final EffectResponse getEffectResponse() {
        return this.effectResponse;
    }

    public final FlashMobResponse getFlashMobResponse() {
        return this.flashMobResponse;
    }

    public final TemplateResponse getTemplateResponse() {
        return this.templateResponse;
    }
}
