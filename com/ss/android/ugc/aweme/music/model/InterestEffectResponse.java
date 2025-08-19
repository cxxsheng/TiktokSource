package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.List;

/* loaded from: classes22.dex */
public final class InterestEffectResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("next_cursor")
    public String cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("sticker_info")
    public final NewFaceStickerBean stickerInfo;

    public final NewFaceStickerBean LJJLIIIJLJLI() {
        return this.stickerInfo;
    }
}
