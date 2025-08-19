package com.ss.android.ugc.aweme.challenge.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes22.dex */
public class LiveChallengeRecommendResponse {

    @SerializedName("challenge_list")
    public List<LiveChallenge> liveChallenges;

    @SerializedName("status_code")
    public int statusCode;

    public final List<LiveChallenge> LIZ() {
        return this.liveChallenges;
    }
}
