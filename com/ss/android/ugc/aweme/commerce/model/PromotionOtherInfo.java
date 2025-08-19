package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class PromotionOtherInfo implements Serializable, Parcelable {

    @SerializedName("card_predict_duration")
    public int cardPredictDuration;

    @SerializedName("order_share_recommend")
    public boolean isOrderShareRecommend;

    @SerializedName("recall_reason")
    public String recallReason;
    public static final Parcelable.Creator<PromotionOtherInfo> CREATOR = new C445510HSg(PromotionOtherInfo.class);
    public static final ProtoAdapter<PromotionOtherInfo> ADAPTER = new ProtobufAwemePromotionOtherStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.recallReason);
        parcel.writeInt(this.cardPredictDuration);
        parcel.writeByte(this.isOrderShareRecommend ? (byte) 1 : (byte) 0);
    }

    public int getCardPredictDuration() {
        return this.cardPredictDuration;
    }

    public String getRecallReason() {
        return this.recallReason;
    }

    public boolean isOrderShareRecommend() {
        return this.isOrderShareRecommend;
    }

    public PromotionOtherInfo() {
        this.recallReason = "";
    }

    public void setCardPredictDuration(int i) {
        this.cardPredictDuration = i;
    }

    public void setOrderShareRecommend(boolean z) {
        this.isOrderShareRecommend = z;
    }

    public void setRecallReason(String str) {
        this.recallReason = str;
    }

    public PromotionOtherInfo(Parcel parcel) {
        boolean z;
        this.recallReason = "";
        this.recallReason = parcel.readString();
        this.cardPredictDuration = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isOrderShareRecommend = z;
    }
}
