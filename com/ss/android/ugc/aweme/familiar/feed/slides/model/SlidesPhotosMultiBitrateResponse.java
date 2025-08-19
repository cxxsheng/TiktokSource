package com.ss.android.ugc.aweme.familiar.feed.slides.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.ImageGearedStruct;
import java.util.List;

/* loaded from: classes54.dex */
public final class SlidesPhotosMultiBitrateResponse extends BaseResponse {

    @SerializedName("img_bitrate")
    public List<ImageGearedStruct> a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("next_cursor")
    public int c;

    public final List<ImageGearedStruct> LJJLIIIJLJLI() {
        return this.a;
    }

    public SlidesPhotosMultiBitrateResponse() {
        this(null, false, 0);
    }

    public SlidesPhotosMultiBitrateResponse(List<ImageGearedStruct> list, boolean z, int i) {
        this.a = list;
        this.b = z;
        this.c = i;
    }
}
