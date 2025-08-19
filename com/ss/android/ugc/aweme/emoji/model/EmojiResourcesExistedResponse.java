package com.ss.android.ugc.aweme.emoji.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes12.dex */
public final class EmojiResourcesExistedResponse extends BaseResponse {

    @SerializedName("sticker_info_map")
    public final Map<String, Emoji> a;

    public final Map<String, Emoji> LJJLIIIJLJLI() {
        return this.a;
    }
}
