package com.ss.android.ugc.aweme.shortvideo.model;

import java.io.Serializable;

/* loaded from: classes11.dex */
public final class HotSpotModel implements Serializable {
    public String contributionHotSpot;
    public String hotSpotSentence;
    public String hotSpotTag;
    public String sentenceId;

    public final String getContributionHotSpot() {
        return this.contributionHotSpot;
    }

    public final String getHotSpotSentence() {
        return this.hotSpotSentence;
    }

    public final String getHotSpotTag() {
        return this.hotSpotTag;
    }

    public final String getSentenceId() {
        return this.sentenceId;
    }

    public final void setContributionHotSpot(String str) {
        this.contributionHotSpot = str;
    }

    public final void setHotSpotSentence(String str) {
        this.hotSpotSentence = str;
    }

    public final void setHotSpotTag(String str) {
        this.hotSpotTag = str;
    }

    public final void setSentenceId(String str) {
        this.sentenceId = str;
    }
}
