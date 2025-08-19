package com.ss.android.ugc.aweme.mix.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class MixInfo implements Serializable {

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("mix_info")
    public MixStruct mixInfo;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;
}
