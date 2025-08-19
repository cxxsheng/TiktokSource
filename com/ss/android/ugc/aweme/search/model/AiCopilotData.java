package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiCopilotData implements Serializable {

    @SerializedName("deep_think_generation_finish_title")
    public String deepThinkGenerationFinishTitle;

    @SerializedName("deep_think_generation_title")
    public String deepThinkGenerationTitle;

    @SerializedName("generation_finish_title")
    public String generationFinishTitle;

    @SerializedName("generation_title")
    public String generationTitle;

    @SerializedName("logo_dark")
    public String logoDark;

    @SerializedName("logo_light")
    public String logoLight;

    public final String getDeepThinkGenerationFinishTitle() {
        return this.deepThinkGenerationFinishTitle;
    }

    public final String getDeepThinkGenerationTitle() {
        return this.deepThinkGenerationTitle;
    }

    public final String getGenerationFinishTitle() {
        return this.generationFinishTitle;
    }

    public final String getGenerationTitle() {
        return this.generationTitle;
    }

    public final String getLogoDark() {
        return this.logoDark;
    }

    public final String getLogoLight() {
        return this.logoLight;
    }

    public final void setDeepThinkGenerationFinishTitle(String str) {
        this.deepThinkGenerationFinishTitle = str;
    }

    public final void setDeepThinkGenerationTitle(String str) {
        this.deepThinkGenerationTitle = str;
    }

    public final void setGenerationFinishTitle(String str) {
        this.generationFinishTitle = str;
    }

    public final void setGenerationTitle(String str) {
        this.generationTitle = str;
    }

    public final void setLogoDark(String str) {
        this.logoDark = str;
    }

    public final void setLogoLight(String str) {
        this.logoLight = str;
    }
}
