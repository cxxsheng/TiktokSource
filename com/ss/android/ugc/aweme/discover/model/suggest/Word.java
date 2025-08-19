package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes20.dex */
public final class Word implements Serializable {

    @SerializedName("force_update_rank")
    public Boolean forceUpdateRank;

    @SerializedName(alternate = {"group_id"}, value = "id")
    public String id;

    @SerializedName("impr_id")
    public String imprId;
    public boolean isCachedWord;
    public boolean isCardEffect;
    public boolean isLocalWord;
    public boolean isMasked;
    public boolean isShowed;
    public boolean isSpringTask;

    @SerializedName("params")
    public Params params;

    @SerializedName("product_id")
    public String productId;

    @SerializedName(alternate = {"words_content"}, value = "word")
    public String word;

    @SerializedName("words_image")
    public UrlModel wordImg;

    @SerializedName("words_position")
    public int wordPosition;

    @SerializedName("words_source")
    public String wordSource;
    public int wordType;

    @SerializedName("words_type")
    public String _wordType = "0";

    @SerializedName("request_id")
    public String requestId = "";

    public final Boolean getForceUpdateRank() {
        return this.forceUpdateRank;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImprId() {
        return this.imprId;
    }

    public final Params getParams() {
        return this.params;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRequestId() {
        return this.requestId;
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

    public final boolean isCachedWord() {
        return this.isCachedWord;
    }

    public final boolean isCardEffect() {
        return this.isCardEffect;
    }

    public final boolean isLocalWord() {
        return this.isLocalWord;
    }

    public final boolean isMasked() {
        return this.isMasked;
    }

    public final boolean isShowed() {
        return this.isShowed;
    }

    public final boolean isSpringTask() {
        return this.isSpringTask;
    }

    public Word() {
    }

    public int hashCode() {
        String str = this.word;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final int getWordType() {
        Integer intOrNull;
        String str = this._wordType;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final Word copyForStore() {
        Params paramsCopyForStore;
        Word word = new Word();
        word.id = this.id;
        word.word = this.word;
        word.wordPosition = this.wordPosition;
        word.wordSource = this.wordSource;
        Params params = this.params;
        if (params != null) {
            paramsCopyForStore = params.copyForStore();
        } else {
            paramsCopyForStore = null;
        }
        word.params = paramsCopyForStore;
        word.imprId = this.imprId;
        word.wordImg = this.wordImg;
        word.forceUpdateRank = this.forceUpdateRank;
        word.productId = this.productId;
        word._wordType = this._wordType;
        word.requestId = this.requestId;
        word.isShowed = this.isShowed;
        word.isMasked = this.isMasked;
        word.isLocalWord = this.isLocalWord;
        word.isSpringTask = this.isSpringTask;
        return word;
    }

    public final void setCachedWord(boolean z) {
        this.isCachedWord = z;
    }

    public final void setCardEffect(boolean z) {
        this.isCardEffect = z;
    }

    public final void setForceUpdateRank(Boolean bool) {
        this.forceUpdateRank = bool;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setImprId(String str) {
        this.imprId = str;
    }

    public final void setLocalWord(boolean z) {
        this.isLocalWord = z;
    }

    public final void setMasked(boolean z) {
        this.isMasked = z;
    }

    public final void setParams(Params params) {
        this.params = params;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setShowed(boolean z) {
        this.isShowed = z;
    }

    public final void setSpringTask(boolean z) {
        this.isSpringTask = z;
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

    public final void setWordType(int i) {
        this.wordType = i;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(Word.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.suggest.Word");
        if (Intrinsics.areEqual(this.word, ((Word) obj).word)) {
            return true;
        }
        return false;
    }

    public Word(String str, String str2) {
        this.id = str;
        this.word = str2;
    }

    public Word(String str, String str2, String str3) {
        this.id = str;
        this.word = str2;
        this.imprId = str3;
    }
}
