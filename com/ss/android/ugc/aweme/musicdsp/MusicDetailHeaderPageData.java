package com.ss.android.ugc.aweme.musicdsp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class MusicDetailHeaderPageData implements Serializable {

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("process_id")
    public String processId;

    @SerializedName("search_params")
    public String searchParams;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getProcessId() {
        return this.processId;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setProcessId(String str) {
        this.processId = str;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }
}
