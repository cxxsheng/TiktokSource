package com.ss.android.ugc.aweme.emoji.model;

import X.C1740000vGt;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes29.dex */
public final class GifSearchKeyResponse extends BaseResponse {

    @SerializedName("vocabs")
    public List<C1740000vGt> a;

    @SerializedName("checksum")
    public String b;

    @SerializedName("topK_vocabs")
    public List<String> c;

    @SerializedName("gif_top_search_vocabs")
    public List<C1740000vGt> d;

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<C1740000vGt> LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final List<String> LJJLIIJ() {
        return this.c;
    }

    public final List<C1740000vGt> LJJLJ() {
        return this.a;
    }
}
