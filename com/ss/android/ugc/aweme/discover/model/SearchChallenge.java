package com.ss.android.ugc.aweme.discover.model;

import android.text.TextUtils;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.model.SearchChallengeAdData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.ugc.aweme.DcmInfo;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchChallenge implements Serializable {

    @SerializedName("ad_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public SearchChallengeAdData adData;

    @SerializedName("items")
    public List<Aweme> awemes;

    @SerializedName("challenge_info")
    public Challenge challenge;

    @SerializedName("dcm_info")
    public DcmInfo dcmInfo;
    public LogPbBean logPbBean;

    @SerializedName("position")
    public List<Position> position;
    public String requestId;

    public SearchChallengeAdData getAdData() {
        return this.adData;
    }

    public List<Aweme> getAwemes() {
        return this.awemes;
    }

    public Challenge getChallenge() {
        return this.challenge;
    }

    public DcmInfo getDcmInfo() {
        return this.dcmInfo;
    }

    public List<Position> getPosition() {
        return this.position;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public boolean hasAwemeList() {
        List<Aweme> list = this.awemes;
        if (list != null && list.size() >= 3) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.challenge.getCid().hashCode();
    }

    public void setDcmInfo(DcmInfo dcmInfo) {
        this.dcmInfo = dcmInfo;
    }

    public void setRequestId(String str) {
        this.requestId = str;
        Challenge challenge = this.challenge;
        if (challenge != null) {
            challenge.setRequestId(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchChallenge)) {
            return false;
        }
        return TextUtils.equals(this.challenge.getCid(), ((SearchChallenge) obj).challenge.getCid());
    }
}
