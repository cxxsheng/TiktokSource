package com.ss.android.ugc.aweme.search.life.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class LifeMallConfig implements Serializable {

    @SerializedName("guess_config")
    public GuessSearchConfig guessSearchConfig;

    @SerializedName("is_show_guess")
    public boolean isShowGuess;

    @SerializedName("sug_config")
    public SugConfig sugConfig;

    public final GuessSearchConfig getGuessSearchConfig() {
        return this.guessSearchConfig;
    }

    public final SugConfig getSugConfig() {
        return this.sugConfig;
    }

    public final boolean isShowGuess() {
        return this.isShowGuess;
    }

    public final void setGuessSearchConfig(GuessSearchConfig guessSearchConfig) {
        this.guessSearchConfig = guessSearchConfig;
    }

    public final void setShowGuess(boolean z) {
        this.isShowGuess = z;
    }

    public final void setSugConfig(SugConfig sugConfig) {
        this.sugConfig = sugConfig;
    }
}
