package com.ss.android.ugc.aweme.textcorrection;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes24.dex */
public final class TextCorrectResult {
    public List<ErrorTextDataRes> matches;

    @SerializedName("user_language")
    public String userLanguage = "";

    public final List<ErrorTextDataRes> getMatches() {
        return this.matches;
    }

    public final String getUserLanguage() {
        return this.userLanguage;
    }

    public final void setMatches(List<ErrorTextDataRes> list) {
        this.matches = list;
    }

    public final void setUserLanguage(String str) {
        this.userLanguage = str;
    }
}
