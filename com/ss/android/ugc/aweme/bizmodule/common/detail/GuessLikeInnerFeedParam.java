package com.ss.android.ugc.aweme.bizmodule.common.detail;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;

/* loaded from: classes17.dex */
public final class GuessLikeInnerFeedParam extends NearbyInnerFeedParam {
    public AwemeRawAd adData;
    public Map<String, String> awemeMessage;
    public long diggCount;
    public Map<String, ? extends Object> requestParamsPage;
    public Map<String, String> trackParamsPage;
    public Map<String, String> trackParamsSelf;
    public int userDigged;
    public String cardId = "";
    public String guessLikeScene = "";

    public final AwemeRawAd getAdData() {
        return this.adData;
    }

    public final Map<String, String> getAwemeMessage() {
        return this.awemeMessage;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final long getDiggCount() {
        return this.diggCount;
    }

    public final String getGuessLikeScene() {
        return this.guessLikeScene;
    }

    public final Map<String, Object> getRequestParamsPage() {
        return this.requestParamsPage;
    }

    public final Map<String, String> getTrackParamsPage() {
        return this.trackParamsPage;
    }

    public final Map<String, String> getTrackParamsSelf() {
        return this.trackParamsSelf;
    }

    public final int getUserDigged() {
        return this.userDigged;
    }

    public final void setAdData(AwemeRawAd awemeRawAd) {
        this.adData = awemeRawAd;
    }

    public final void setAwemeMessage(Map<String, String> map) {
        this.awemeMessage = map;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setDiggCount(long j) {
        this.diggCount = j;
    }

    public final void setGuessLikeScene(String str) {
        this.guessLikeScene = str;
    }

    public final void setRequestParamsPage(Map<String, ? extends Object> map) {
        this.requestParamsPage = map;
    }

    public final void setTrackParamsPage(Map<String, String> map) {
        this.trackParamsPage = map;
    }

    public final void setTrackParamsSelf(Map<String, String> map) {
        this.trackParamsSelf = map;
    }

    public final void setUserDigged(int i) {
        this.userDigged = i;
    }
}
