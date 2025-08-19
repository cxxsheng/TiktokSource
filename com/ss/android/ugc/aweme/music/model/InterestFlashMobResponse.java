package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;

/* loaded from: classes22.dex */
public final class InterestFlashMobResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("next_cursor")
    public String cursor;

    @SerializedName("flash_mob_sticker")
    public final InteractStickerStruct flashMobData;

    @SerializedName("has_more")
    public boolean hasMore;

    public final InteractStickerStruct LJJLIIIJLJLI() {
        return this.flashMobData;
    }
}
