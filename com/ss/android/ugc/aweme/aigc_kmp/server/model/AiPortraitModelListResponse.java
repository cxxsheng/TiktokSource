package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiPortraitModelListResponse implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiPortraitModelListResponse> CREATOR = new Parcelable.Creator<AiPortraitModelListResponse>() { // from class: X.0GHK
        @Override // android.os.Parcelable.Creator
        public final AiPortraitModelListResponse[] newArray(int i) {
            return new AiPortraitModelListResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiPortraitModelListResponse createFromParcel(Parcel parcel) {
            AiPortraitUserModelStruct aiPortraitUserModelStructCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                aiPortraitUserModelStructCreateFromParcel = null;
            } else {
                aiPortraitUserModelStructCreateFromParcel = AiPortraitUserModelStruct.CREATOR.createFromParcel(parcel);
            }
            return new AiPortraitModelListResponse(i, string, aiPortraitUserModelStructCreateFromParcel);
        }
    };

    @SerializedName("model_info")
    public final AiPortraitUserModelStruct modelInfo;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final AiPortraitModelListResponse copy(int i, String str, AiPortraitUserModelStruct aiPortraitUserModelStruct) {
        return new AiPortraitModelListResponse(i, str, aiPortraitUserModelStruct);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiPortraitModelListResponse)) {
            return false;
        }
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) obj;
        return this.statusCode == aiPortraitModelListResponse.statusCode && Intrinsics.areEqual(this.statusMsg, aiPortraitModelListResponse.statusMsg) && Intrinsics.areEqual(this.modelInfo, aiPortraitModelListResponse.modelInfo);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        AiPortraitUserModelStruct aiPortraitUserModelStruct = this.modelInfo;
        return iHashCode + (aiPortraitUserModelStruct != null ? aiPortraitUserModelStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiPortraitModelListResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", modelInfo=");
        sb.append(this.modelInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.statusCode);
        dest.writeString(this.statusMsg);
        AiPortraitUserModelStruct aiPortraitUserModelStruct = this.modelInfo;
        if (aiPortraitUserModelStruct == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aiPortraitUserModelStruct.writeToParcel(dest, i);
        }
    }

    public final AiPortraitUserModelStruct getModelInfo() {
        return this.modelInfo;
    }

    public final AiPortraitUserModelStruct getModelInfoImpl() {
        return this.modelInfo;
    }

    public final int getStatusCodeImpl() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getStatusMsgImpl() {
        return this.statusMsg;
    }

    public AiPortraitModelListResponse() {
        this(-1, null, null);
    }

    public final Integer getStatusCode() {
        return Integer.valueOf(this.statusCode);
    }

    public AiPortraitModelListResponse(int i, String str, AiPortraitUserModelStruct aiPortraitUserModelStruct) {
        this.statusCode = i;
        this.statusMsg = str;
        this.modelInfo = aiPortraitUserModelStruct;
    }
}
