package com.ss.android.ugc.aweme.discover.commodity.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class EcomSearchPathHintCard implements Serializable {

    @SerializedName("prompt_data")
    public final PromptData promptData;

    public final PromptData getPromptData() {
        return this.promptData;
    }
}
