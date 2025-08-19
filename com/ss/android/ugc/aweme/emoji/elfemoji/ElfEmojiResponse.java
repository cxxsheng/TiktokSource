package com.ss.android.ugc.aweme.emoji.elfemoji;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;

/* loaded from: classes29.dex */
public final class ElfEmojiResponse extends BaseResponse {

    @SerializedName("render_status")
    public Integer a = -1;

    @SerializedName("resource_id")
    public Long b;

    @SerializedName("total_count")
    public Integer c;

    @SerializedName("version")
    public Long d;

    @SerializedName("icon_url")
    public UrlModel e;

    @SerializedName("sticker_type")
    public Integer f;

    @SerializedName("stickers")
    public List<? extends Emoji> g;

    public final Integer LJJLIIIJLJLI() {
        return this.a;
    }

    public final Long LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final List<Emoji> getEmojiList() {
        return this.g;
    }

    public final void LJJLIIJ(Long l) {
        this.b = l;
    }

    public final void LJJLJ(Integer num) {
        this.f = num;
    }

    public final void LJJLJLI(Long l) {
        this.d = l;
    }

    public final void setEmojiList(List<? extends Emoji> list) {
        this.g = list;
    }
}
