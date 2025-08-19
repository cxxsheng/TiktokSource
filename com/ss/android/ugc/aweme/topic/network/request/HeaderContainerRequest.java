package com.ss.android.ugc.aweme.topic.network.request;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class HeaderContainerRequest implements Serializable {

    @SerializedName("ch_id")
    public String challengeId;

    @SerializedName("click_reason")
    public int clickReason;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("hashtag_name")
    public String hashtagName;

    @SerializedName("query_type")
    public int queryType;

    @SerializedName("rec_age_stage")
    public int recAgeStage = AccountProxyService.userService().getCurUser().recommendAgeStage;
}
