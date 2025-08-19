package com.ss.android.ugc.aweme.emoji.clonex.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import java.util.List;

/* loaded from: classes29.dex */
public final class CloneXMultiEmojiResponse extends BaseResponse {

    @SerializedName("render_status")
    public int a;

    @SerializedName("etag")
    public String b;

    @SerializedName("emojis")
    public List<? extends CloneXEmoji> c;

    @SerializedName("total_count")
    public int d;

    @SerializedName("icon_url")
    public UrlModel e;

    @SerializedName("avatar_version")
    public Long[] f;

    public final List<CloneXEmoji> LJJLIIIJLJLI() {
        return this.c;
    }

    public final Long[] LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final String LJJLIIJ() {
        return this.b;
    }

    public final UrlModel LJJLJ() {
        return this.e;
    }

    public final int LJJLJLI() {
        return this.a;
    }

    public final int getTotalCount() {
        return this.d;
    }
}
