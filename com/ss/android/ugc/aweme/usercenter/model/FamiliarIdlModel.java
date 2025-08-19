package com.ss.android.ugc.aweme.usercenter.model;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class FamiliarIdlModel extends BaseIdlModel {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("reason_code")
    public String reasonCode;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String recommendReason;

    @SerializedName("recommend_reason_data")
    public RecommendReasonData recommendReasonData;

    @SerializedName("template")
    public RecommendTemplateStruct recommendTemplateStruct;

    @SerializedName("score")
    public float score;

    @SerializedName("uid")
    public String uid;

    public final String getExtra() {
        return this.extra;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final String getRecommendReason() {
        return this.recommendReason;
    }

    public final RecommendReasonData getRecommendReasonData() {
        return this.recommendReasonData;
    }

    public final RecommendTemplateStruct getRecommendTemplateStruct() {
        return this.recommendTemplateStruct;
    }

    public final float getScore() {
        return this.score;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel
    public String getPrimaryKey() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setReasonCode(String str) {
        this.reasonCode = str;
    }

    public final void setRecommendReason(String str) {
        this.recommendReason = str;
    }

    public final void setRecommendReasonData(RecommendReasonData recommendReasonData) {
        this.recommendReasonData = recommendReasonData;
    }

    public final void setRecommendTemplateStruct(RecommendTemplateStruct recommendTemplateStruct) {
        this.recommendTemplateStruct = recommendTemplateStruct;
    }

    public final void setScore(float f) {
        this.score = f;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void copyFrom(FamiliarIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.uid = from.uid;
        this.score = from.score;
        this.extra = from.extra;
        this.reasonCode = from.reasonCode;
        this.recommendTemplateStruct = from.recommendTemplateStruct;
        this.recommendReason = from.recommendReason;
        this.recommendReasonData = from.recommendReasonData;
    }
}
