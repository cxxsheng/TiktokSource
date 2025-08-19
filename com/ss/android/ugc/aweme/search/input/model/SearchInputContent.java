package com.ss.android.ugc.aweme.search.input.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchInputContent implements Serializable {

    @SerializedName("deep_think_selected")
    public final Boolean deepThinkSelected;

    @SerializedName("input_text")
    public final String inputText;

    @SerializedName("input_text_source")
    public final String inputTextSource;

    @SerializedName("should_disable_sug")
    public final boolean shouldDisableSug;

    public final Boolean getDeepThinkSelected() {
        return this.deepThinkSelected;
    }

    public final String getInputText() {
        return this.inputText;
    }

    public final String getInputTextSource() {
        return this.inputTextSource;
    }

    public final boolean getShouldDisableSug() {
        return this.shouldDisableSug;
    }

    public SearchInputContent() {
        this(null, null, true, null);
    }

    public SearchInputContent(String str, String str2, boolean z, Boolean bool) {
        this.inputText = str;
        this.inputTextSource = str2;
        this.shouldDisableSug = z;
        this.deepThinkSelected = bool;
    }
}
