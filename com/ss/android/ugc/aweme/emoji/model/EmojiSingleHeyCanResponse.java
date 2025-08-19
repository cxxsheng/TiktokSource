package com.ss.android.ugc.aweme.emoji.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes29.dex */
public final class EmojiSingleHeyCanResponse extends BaseResponse {

    @SerializedName("stickers")
    public List<EmojiSingleHeyCanStruct> a;

    public final List<EmojiSingleHeyCanStruct> LJJLIIIJLJLI() {
        return this.a;
    }
}
