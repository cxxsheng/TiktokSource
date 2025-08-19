package com.ss.android.ugc.aweme.emoji.similaremoji;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class SimilarEmojiStruct implements Serializable {
    public transient String a = "";

    @SerializedName("author")
    public Author author;

    @SerializedName("sticker")
    public Emoji sticker;

    public final Author getAuthor() {
        return this.author;
    }

    public final String getLogPb() {
        return this.a;
    }

    public final Emoji getSticker() {
        return this.sticker;
    }

    public final void setAuthor(Author author) {
        this.author = author;
    }

    public final void setLogPb(String str) {
        this.a = str;
    }

    public final void setSticker(Emoji emoji) {
        this.sticker = emoji;
    }
}
