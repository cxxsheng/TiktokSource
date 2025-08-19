package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class LanguageData implements Serializable {

    @SerializedName("current_language")
    public String currentLanguage;

    @SerializedName("original_language")
    public final String originalLanguage;

    private Object[] getObjects() {
        return new Object[]{this.currentLanguage, this.originalLanguage};
    }

    public final LanguageData copy(String currentLanguage, String originalLanguage) {
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter(originalLanguage, "originalLanguage");
        return new LanguageData(currentLanguage, originalLanguage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LanguageData) {
            return CheckNpe.checkEqual(((LanguageData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LanguageData:%s,%s", getObjects());
    }

    public final String getCurrentLanguage() {
        return this.currentLanguage;
    }

    public final String getOriginalLanguage() {
        return this.originalLanguage;
    }

    public final void setCurrentLanguage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentLanguage = str;
    }

    public LanguageData(String currentLanguage, String originalLanguage) {
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter(originalLanguage, "originalLanguage");
        this.currentLanguage = currentLanguage;
        this.originalLanguage = originalLanguage;
    }
}
