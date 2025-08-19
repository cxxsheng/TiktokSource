package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class Extra implements Serializable {

    @SerializedName("exam_hit_words")
    public int examHitWords;

    public final int getExamHitWords() {
        return this.examHitWords;
    }

    public final void setExamHitWords(int i) {
        this.examHitWords = i;
    }
}
