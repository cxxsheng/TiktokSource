package com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniSubtitleData implements Serializable {

    @SerializedName("enable_mandarin_translation")
    public Boolean enableMandarinTranslation;

    @SerializedName("is_mandarin_translation")
    public Boolean isMandarinTranslation;

    @SerializedName("translation_language")
    public String translationLanguage;

    public final InfiniSubtitleData copy(Boolean bool, Boolean bool2, String str) {
        return new InfiniSubtitleData(bool, bool2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniSubtitleData)) {
            return false;
        }
        InfiniSubtitleData infiniSubtitleData = (InfiniSubtitleData) obj;
        return Intrinsics.areEqual(this.enableMandarinTranslation, infiniSubtitleData.enableMandarinTranslation) && Intrinsics.areEqual(this.isMandarinTranslation, infiniSubtitleData.isMandarinTranslation) && Intrinsics.areEqual(this.translationLanguage, infiniSubtitleData.translationLanguage);
    }

    public int hashCode() {
        Boolean bool = this.enableMandarinTranslation;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isMandarinTranslation;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.translationLanguage;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSubtitleData(enableMandarinTranslation=");
        sb.append(this.enableMandarinTranslation);
        sb.append(", isMandarinTranslation=");
        sb.append(this.isMandarinTranslation);
        sb.append(", translationLanguage=");
        sb.append(this.translationLanguage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnableMandarinTranslation() {
        return this.enableMandarinTranslation;
    }

    public final String getTranslationLanguage() {
        return this.translationLanguage;
    }

    public final Boolean isMandarinTranslation() {
        return this.isMandarinTranslation;
    }

    public InfiniSubtitleData() {
        this(null, null, null);
    }

    public final void setEnableMandarinTranslation(Boolean bool) {
        this.enableMandarinTranslation = bool;
    }

    public final void setMandarinTranslation(Boolean bool) {
        this.isMandarinTranslation = bool;
    }

    public final void setTranslationLanguage(String str) {
        this.translationLanguage = str;
    }

    public InfiniSubtitleData(Boolean bool, Boolean bool2, String str) {
        this.enableMandarinTranslation = bool;
        this.isMandarinTranslation = bool2;
        this.translationLanguage = str;
    }
}
