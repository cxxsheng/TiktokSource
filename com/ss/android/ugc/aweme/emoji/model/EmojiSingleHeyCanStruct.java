package com.ss.android.ugc.aweme.emoji.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class EmojiSingleHeyCanStruct implements Serializable {

    @SerializedName("author")
    public com.ss.android.ugc.aweme.emoji.shop.Author author;

    @SerializedName("sticker")
    public Emoji emoji;

    public final com.ss.android.ugc.aweme.emoji.shop.Author getAuthor() {
        return this.author;
    }

    public final Emoji getEmoji() {
        return this.emoji;
    }

    public final void setAuthor(com.ss.android.ugc.aweme.emoji.shop.Author author) {
        this.author = author;
    }

    public final void setEmoji(Emoji emoji) {
        this.emoji = emoji;
    }
}
