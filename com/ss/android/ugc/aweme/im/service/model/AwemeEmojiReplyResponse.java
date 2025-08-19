package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes18.dex */
public final class AwemeEmojiReplyResponse extends BaseResponse {

    @SerializedName("display_name_list")
    public List<String> a;

    @SerializedName("sticker_show_names")
    public Map<String, String> b;

    @SerializedName("use_default_emoji")
    public int c;

    public final Map<String, String> LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<String> getEmojiList() {
        return this.a;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        if (this.c != 0) {
            return true;
        }
        return false;
    }
}
