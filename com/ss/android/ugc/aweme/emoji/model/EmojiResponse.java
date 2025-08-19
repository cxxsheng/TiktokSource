package com.ss.android.ugc.aweme.emoji.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes29.dex */
public class EmojiResponse extends BaseResponse {

    @SerializedName("success_items")
    public List<Emoji> a;

    public final List<Emoji> LJJLIIIJLJLI() {
        return this.a;
    }
}
