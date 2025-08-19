package com.ss.android.ugc.aweme.inspire.detail.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecordInspireDetailFeedMobParam implements Serializable {

    @SerializedName("ai_create_page")
    public final String aiCreatePage;

    @SerializedName("ai_enter_from")
    public final String aiEnterFrom;

    @SerializedName("effect_recommend_mob_model")
    public final CreativeRecommendEffectMobModel effectRecommendMobModel;

    public final RecordInspireDetailFeedMobParam copy(String aiEnterFrom, String str, CreativeRecommendEffectMobModel creativeRecommendEffectMobModel) {
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        return new RecordInspireDetailFeedMobParam(aiEnterFrom, str, creativeRecommendEffectMobModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordInspireDetailFeedMobParam)) {
            return false;
        }
        RecordInspireDetailFeedMobParam recordInspireDetailFeedMobParam = (RecordInspireDetailFeedMobParam) obj;
        return Intrinsics.areEqual(this.aiEnterFrom, recordInspireDetailFeedMobParam.aiEnterFrom) && Intrinsics.areEqual(this.aiCreatePage, recordInspireDetailFeedMobParam.aiCreatePage) && Intrinsics.areEqual(this.effectRecommendMobModel, recordInspireDetailFeedMobParam.effectRecommendMobModel);
    }

    public int hashCode() {
        int iHashCode = this.aiEnterFrom.hashCode() * 31;
        String str = this.aiCreatePage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CreativeRecommendEffectMobModel creativeRecommendEffectMobModel = this.effectRecommendMobModel;
        return iHashCode2 + (creativeRecommendEffectMobModel != null ? creativeRecommendEffectMobModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordInspireDetailFeedMobParam(aiEnterFrom=");
        sb.append(this.aiEnterFrom);
        sb.append(", aiCreatePage=");
        sb.append(this.aiCreatePage);
        sb.append(", effectRecommendMobModel=");
        sb.append(this.effectRecommendMobModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAiCreatePage() {
        return this.aiCreatePage;
    }

    public final String getAiEnterFrom() {
        return this.aiEnterFrom;
    }

    public final CreativeRecommendEffectMobModel getEffectRecommendMobModel() {
        return this.effectRecommendMobModel;
    }

    public RecordInspireDetailFeedMobParam(String aiEnterFrom, String str, CreativeRecommendEffectMobModel creativeRecommendEffectMobModel) {
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        this.aiEnterFrom = aiEnterFrom;
        this.aiCreatePage = str;
        this.effectRecommendMobModel = creativeRecommendEffectMobModel;
    }
}
