package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class CardProtocolType implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("card_type")
    public String cardType;

    @SerializedName("genre_type")
    public GenreType genreType;

    @SerializedName("kind_type")
    public String kindType;

    public static final class Companion {
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final GenreType getGenreType() {
        return this.genreType;
    }

    public final String getKindType() {
        return this.kindType;
    }

    public final void setCardType(String str) {
        this.cardType = str;
    }

    public final void setGenreType(GenreType genreType) {
        this.genreType = genreType;
    }

    public final void setKindType(String str) {
        this.kindType = str;
    }
}
