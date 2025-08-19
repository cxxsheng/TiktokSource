package com.ss.android.ugc.aweme.textcorrection;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes24.dex */
public final class ErrorTextDataRes {
    public final int length = -1;
    public int offset = -1;

    @SerializedName("original_text")
    public final String originalText = "";

    @SerializedName("replacements")
    public final List<Replacements> replacements = new ArrayList();

    public final int getLength() {
        return this.length;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final String getOriginalText() {
        return this.originalText;
    }

    public final List<Replacements> getReplacements() {
        return this.replacements;
    }

    public final void setOffset(int i) {
        this.offset = i;
    }
}
