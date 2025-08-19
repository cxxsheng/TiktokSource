package com.ss.android.ugc.aweme.emoji.store.store.search.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;

/* loaded from: classes29.dex */
public final class StickerSearchResponse extends AbsEmojiStoreSearchReq {

    @SerializedName("stickers")
    public List<? extends Emoji> stickers;

    public final List<Emoji> getStickers() {
        return this.stickers;
    }

    public final void setStickers(List<? extends Emoji> list) {
        this.stickers = list;
    }
}
