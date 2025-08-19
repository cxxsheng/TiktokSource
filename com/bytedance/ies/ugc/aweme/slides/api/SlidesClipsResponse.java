package com.bytedance.ies.ugc.aweme.slides.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;

/* loaded from: classes28.dex */
public final class SlidesClipsResponse extends BaseResponse {

    @SerializedName("clips")
    public List<ImageUrlStruct> a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("next_cursor")
    public int c;

    public final List<ImageUrlStruct> LJJLIIIJLJLI() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public final int getNextCursor() {
        return this.c;
    }

    public SlidesClipsResponse() {
        this(null, false, 0);
    }

    public SlidesClipsResponse(List<ImageUrlStruct> list, boolean z, int i) {
        this.a = list;
        this.b = z;
        this.c = i;
    }
}
