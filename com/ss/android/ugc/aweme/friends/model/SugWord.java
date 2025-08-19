package com.ss.android.ugc.aweme.friends.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SugWord implements Serializable {

    @SerializedName(alternate = {"group_id"}, value = "id")
    public String id;

    @SerializedName("impr_id")
    public String imprId;

    @SerializedName("params")
    public Params params;

    @SerializedName(alternate = {"words_content"}, value = "word")
    public String word;

    @SerializedName("words_image")
    public UrlModel wordImg;

    @SerializedName("words_position")
    public int wordPosition;

    @SerializedName("words_source")
    public String wordSource;

    @SerializedName("words_type")
    public String wordType;

    public final String getId() {
        return this.id;
    }

    public final String getImprId() {
        return this.imprId;
    }

    public final Params getParams() {
        return this.params;
    }

    public final String getWord() {
        return this.word;
    }

    public final UrlModel getWordImg() {
        return this.wordImg;
    }

    public final int getWordPosition() {
        return this.wordPosition;
    }

    public final String getWordSource() {
        return this.wordSource;
    }

    public final String getWordType() {
        return this.wordType;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setImprId(String str) {
        this.imprId = str;
    }

    public final void setParams(Params params) {
        this.params = params;
    }

    public final void setWord(String str) {
        this.word = str;
    }

    public final void setWordImg(UrlModel urlModel) {
        this.wordImg = urlModel;
    }

    public final void setWordPosition(int i) {
        this.wordPosition = i;
    }

    public final void setWordSource(String str) {
        this.wordSource = str;
    }

    public final void setWordType(String str) {
        this.wordType = str;
    }
}
