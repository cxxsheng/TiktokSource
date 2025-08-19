package com.ss.android.ugc.aweme.miniluna.idl.user;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MasterInfo {

    @SerializedName("master_type")
    public String masterType = "";

    @SerializedName("ranking_id")
    public String rankingId = "";

    @SerializedName("ranking_no")
    public String rankingNo = "";

    public final String getMasterType() {
        return this.masterType;
    }

    public final String getRankingId() {
        return this.rankingId;
    }

    public final String getRankingNo() {
        return this.rankingNo;
    }

    public final void setMasterType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.masterType = str;
    }

    public final void setRankingId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rankingId = str;
    }

    public final void setRankingNo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rankingNo = str;
    }
}
