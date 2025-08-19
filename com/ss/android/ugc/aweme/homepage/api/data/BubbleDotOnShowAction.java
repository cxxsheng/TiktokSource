package com.ss.android.ugc.aweme.homepage.api.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class BubbleDotOnShowAction implements Parcelable {
    public static final Parcelable.Creator<BubbleDotOnShowAction> CREATOR = new C445510HSg(BubbleDotOnShowAction.class);

    @SerializedName("action_api_url")
    public final String actionApiUrl;

    @SerializedName("action_param")
    public final String actionParam;

    @SerializedName("action_type")
    public final int actionType;

    @SerializedName("polling_interval")
    public final int pollingInterval;

    @SerializedName("polling_limit")
    public final Integer pollingLimit;

    public final BubbleDotOnShowAction copy(int i, String str, Integer num, int i2, String str2) {
        return new BubbleDotOnShowAction(i, str, num, i2, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleDotOnShowAction)) {
            return false;
        }
        BubbleDotOnShowAction bubbleDotOnShowAction = (BubbleDotOnShowAction) obj;
        return this.actionType == bubbleDotOnShowAction.actionType && Intrinsics.areEqual(this.actionParam, bubbleDotOnShowAction.actionParam) && Intrinsics.areEqual(this.pollingLimit, bubbleDotOnShowAction.pollingLimit) && this.pollingInterval == bubbleDotOnShowAction.pollingInterval && Intrinsics.areEqual(this.actionApiUrl, bubbleDotOnShowAction.actionApiUrl);
    }

    public int hashCode() {
        int i = this.actionType * 31;
        String str = this.actionParam;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.pollingLimit;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.pollingInterval) * 31;
        String str2 = this.actionApiUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleDotOnShowAction(actionType=");
        sb.append(this.actionType);
        sb.append(", actionParam=");
        sb.append(this.actionParam);
        sb.append(", pollingLimit=");
        sb.append(this.pollingLimit);
        sb.append(", pollingInterval=");
        sb.append(this.pollingInterval);
        sb.append(", actionApiUrl=");
        sb.append(this.actionApiUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.actionType);
        parcel.writeString(this.actionParam);
        if (this.pollingLimit == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.pollingLimit.intValue());
        }
        parcel.writeInt(this.pollingInterval);
        parcel.writeString(this.actionApiUrl);
    }

    public final String getActionApiUrl() {
        return this.actionApiUrl;
    }

    public final String getActionParam() {
        return this.actionParam;
    }

    public final int getActionType() {
        return this.actionType;
    }

    public final int getPollingInterval() {
        return this.pollingInterval;
    }

    public final Integer getPollingLimit() {
        return this.pollingLimit;
    }

    public BubbleDotOnShowAction() {
        this(0, "", 1000, 0, "");
    }

    public BubbleDotOnShowAction(Parcel parcel) {
        Integer numValueOf;
        this(0, "", 1000, 0, "");
        this.actionType = parcel.readInt();
        this.actionParam = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.pollingLimit = numValueOf;
        this.pollingInterval = parcel.readInt();
        this.actionApiUrl = parcel.readString();
    }

    public BubbleDotOnShowAction(int i, String str, Integer num, int i2, String str2) {
        this.actionType = i;
        this.actionParam = str;
        this.pollingLimit = num;
        this.pollingInterval = i2;
        this.actionApiUrl = str2;
    }
}
