package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ImmediatelyRewardInfo implements Serializable {

    @SerializedName("before_follow_template")
    public String beforeFollowTemplate;

    @SerializedName("mutual_follow_template")
    public String mutualFollowTemplate;

    public final String getBeforeFollowTemplate() {
        return this.beforeFollowTemplate;
    }

    public final String getMutualFollowTemplate() {
        return this.mutualFollowTemplate;
    }

    public final void setBeforeFollowTemplate(String str) {
        this.beforeFollowTemplate = str;
    }

    public final void setMutualFollowTemplate(String str) {
        this.mutualFollowTemplate = str;
    }
}
