package com.bytedance.android.shopping.store.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ShopBottomGuessYouLikeDTO implements Serializable {

    @SerializedName("cards")
    public final List<GuessYouLikeCardDTO> guessYouLikeCard;

    @SerializedName("recommend_text")
    public final String recommendText;

    public final List<GuessYouLikeCardDTO> getGuessYouLikeCard() {
        return this.guessYouLikeCard;
    }

    public final String getRecommendText() {
        return this.recommendText;
    }
}
