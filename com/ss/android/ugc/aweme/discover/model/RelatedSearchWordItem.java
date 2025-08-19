package com.ss.android.ugc.aweme.discover.model;

import X.C709902j8;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class RelatedSearchWordItem implements Serializable {
    public transient boolean isMobShow;

    @SerializedName("related_img")
    public String relatedImg;

    @SerializedName("related_word")
    public String relatedWord;

    @SerializedName("extra_info")
    public RelatedWordExtraInfo relatedWordExtraInfo;
    public transient boolean replaceQueryAfterClick;

    @SerializedName("word_record")
    public Word word;

    public String getRelatedImg() {
        return this.relatedImg;
    }

    public String getRelatedWord() {
        return this.relatedWord;
    }

    public RelatedWordExtraInfo getRelatedWordExtraInfo() {
        return this.relatedWordExtraInfo;
    }

    public Word getWord() {
        return this.word;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.relatedWord;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode + 31) * 31;
        String str2 = this.relatedImg;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Word word = this.word;
        if (word != null) {
            iHashCode3 = word.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        RelatedWordExtraInfo relatedWordExtraInfo = this.relatedWordExtraInfo;
        if (relatedWordExtraInfo != null) {
            iHashCode4 = relatedWordExtraInfo.hashCode();
        }
        return i3 + iHashCode4;
    }

    public void setRelatedImg(String str) {
        this.relatedImg = str;
    }

    public void setRelatedWord(String str) {
        this.relatedWord = str;
    }

    public void setRelatedWordExtraInfo(RelatedWordExtraInfo relatedWordExtraInfo) {
        this.relatedWordExtraInfo = relatedWordExtraInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelatedSearchWordItem)) {
            return false;
        }
        RelatedSearchWordItem relatedSearchWordItem = (RelatedSearchWordItem) obj;
        if (!C709902j8.LIZ(this.relatedWord, relatedSearchWordItem.relatedWord) || !C709902j8.LIZ(this.relatedImg, relatedSearchWordItem.relatedImg) || !C709902j8.LIZ(this.relatedWordExtraInfo, relatedSearchWordItem.relatedWordExtraInfo)) {
            return false;
        }
        return C709902j8.LIZ(this.word, relatedSearchWordItem.word);
    }
}
