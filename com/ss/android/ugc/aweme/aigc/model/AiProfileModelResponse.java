package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiProfileModelResponse implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiProfileModelResponse> CREATOR = new Parcelable.Creator<AiProfileModelResponse>() { // from class: X.0GHM
        @Override // android.os.Parcelable.Creator
        public final AiProfileModelResponse[] newArray(int i) {
            return new AiProfileModelResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiProfileModelResponse createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            AiPortraitModelStruct aiPortraitModelStruct = (AiPortraitModelStruct) parcel.readParcelable(AiProfileModelResponse.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new AiProfileModelResponse(i, string, aiPortraitModelStruct, numValueOf);
        }
    };

    @SerializedName("model")
    public final AiPortraitModelStruct model;

    @SerializedName("remaining_times")
    public final Integer remainingTimes;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final AiProfileModelResponse copy(int i, String str, AiPortraitModelStruct aiPortraitModelStruct, Integer num) {
        return new AiProfileModelResponse(i, str, aiPortraitModelStruct, num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiProfileModelResponse)) {
            return false;
        }
        AiProfileModelResponse aiProfileModelResponse = (AiProfileModelResponse) obj;
        return this.statusCode == aiProfileModelResponse.statusCode && Intrinsics.areEqual(this.statusMsg, aiProfileModelResponse.statusMsg) && Intrinsics.areEqual(this.model, aiProfileModelResponse.model) && Intrinsics.areEqual(this.remainingTimes, aiProfileModelResponse.remainingTimes);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        AiPortraitModelStruct aiPortraitModelStruct = this.model;
        int iHashCode2 = (iHashCode + (aiPortraitModelStruct == null ? 0 : aiPortraitModelStruct.hashCode())) * 31;
        Integer num = this.remainingTimes;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiProfileModelResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", model=");
        sb.append(this.model);
        sb.append(", remainingTimes=");
        sb.append(this.remainingTimes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.statusCode);
        dest.writeString(this.statusMsg);
        dest.writeParcelable(this.model, i);
        Integer num = this.remainingTimes;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public final AiPortraitModelStruct getModel() {
        return this.model;
    }

    public final Integer getRemainingTimes() {
        return this.remainingTimes;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public AiProfileModelResponse() {
        this(-1, null, null, -1);
    }

    public AiProfileModelResponse(int i, String str, AiPortraitModelStruct aiPortraitModelStruct, Integer num) {
        this.statusCode = i;
        this.statusMsg = str;
        this.model = aiPortraitModelStruct;
        this.remainingTimes = num;
    }
}
