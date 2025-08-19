package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class PopularRecommendConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<PopularRecommendConfig> CREATOR = new C445510HSg(PopularRecommendConfig.class);
    public static final Companion Companion = new Companion();

    @SerializedName("block_reason")
    public final String blockReason;

    @SerializedName("fusion_card_id")
    public String fusionCardId;

    @SerializedName("fusion_card_last")
    public boolean isLastFusionCard;

    @SerializedName("suggest_words_params")
    public Map<String, String> popularRecommendRequestParams;

    @SerializedName("suggest_words_config")
    public int popularRecommendStrategy;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.popularRecommendStrategy);
        parcel.writeMap(this.popularRecommendRequestParams);
        parcel.writeString(this.fusionCardId);
        parcel.writeByte(this.isLastFusionCard ? (byte) 1 : (byte) 0);
        parcel.writeString(this.blockReason);
    }

    public final String getBlockReason() {
        return this.blockReason;
    }

    public final String getFusionCardId() {
        return this.fusionCardId;
    }

    public final Map<String, String> getPopularRecommendRequestParams() {
        return this.popularRecommendRequestParams;
    }

    public final int getPopularRecommendStrategy() {
        return this.popularRecommendStrategy;
    }

    public final boolean isLastFusionCard() {
        return this.isLastFusionCard;
    }

    public PopularRecommendConfig() {
        this.popularRecommendStrategy = -1;
    }

    public final void setFusionCardId(String str) {
        this.fusionCardId = str;
    }

    public final void setLastFusionCard(boolean z) {
        this.isLastFusionCard = z;
    }

    public final void setPopularRecommendRequestParams(Map<String, String> map) {
        this.popularRecommendRequestParams = map;
    }

    public final void setPopularRecommendStrategy(int i) {
        this.popularRecommendStrategy = i;
    }

    public PopularRecommendConfig(Parcel parcel) {
        boolean z;
        this.popularRecommendStrategy = -1;
        this.popularRecommendStrategy = parcel.readInt();
        this.popularRecommendRequestParams = parcel.readHashMap(PopularRecommendConfig.class.getClassLoader());
        this.fusionCardId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isLastFusionCard = z;
        this.blockReason = parcel.readString();
    }
}
