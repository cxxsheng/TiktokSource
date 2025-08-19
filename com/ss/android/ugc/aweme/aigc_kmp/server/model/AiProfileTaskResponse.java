package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitTaskStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiProfileTaskResponse implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiProfileTaskResponse> CREATOR = new Parcelable.Creator<AiProfileTaskResponse>() { // from class: X.0GFT
        @Override // android.os.Parcelable.Creator
        public final AiProfileTaskResponse[] newArray(int i) {
            return new AiProfileTaskResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiProfileTaskResponse createFromParcel(Parcel parcel) {
            AiPortraitTaskStruct aiPortraitTaskStructCreateFromParcel;
            AigcRetryDetail aigcRetryDetailCreateFromParcel;
            AigcRetryInfo aigcRetryInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            AigcTaskCodeInfo aigcTaskCodeInfoCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                aiPortraitTaskStructCreateFromParcel = null;
            } else {
                aiPortraitTaskStructCreateFromParcel = AiPortraitTaskStruct.CREATOR.createFromParcel(parcel);
            }
            AiPortraitTaskStruct aiPortraitTaskStruct = aiPortraitTaskStructCreateFromParcel;
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                aigcRetryDetailCreateFromParcel = null;
            } else {
                aigcRetryDetailCreateFromParcel = AigcRetryDetail.CREATOR.createFromParcel(parcel);
            }
            AigcRetryDetail aigcRetryDetail = aigcRetryDetailCreateFromParcel;
            if (parcel.readInt() == 0) {
                aigcRetryInfoCreateFromParcel = null;
            } else {
                aigcRetryInfoCreateFromParcel = AigcRetryInfo.CREATOR.createFromParcel(parcel);
            }
            AigcRetryInfo aigcRetryInfo = aigcRetryInfoCreateFromParcel;
            if (parcel.readInt() != 0) {
                aigcTaskCodeInfoCreateFromParcel = AigcTaskCodeInfo.CREATOR.createFromParcel(parcel);
            }
            return new AiProfileTaskResponse(i, string, aiPortraitTaskStruct, arrayListCreateStringArrayList, string2, aigcRetryDetail, aigcRetryInfo, aigcTaskCodeInfoCreateFromParcel);
        }
    };

    @SerializedName("code_info")
    public final AigcTaskCodeInfo codeInfo;

    @SerializedName("not_pass_uri_list")
    public final List<String> noPassUri;

    @SerializedName("retry_detail")
    public final AigcRetryDetail retryDetail;

    @SerializedName("retry_info")
    public final AigcRetryInfo retryInfo;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("sticker_id")
    public final String stickerId;

    @SerializedName("task")
    public final AiPortraitTaskStruct task;

    public final AiProfileTaskResponse copy(int i, String str, AiPortraitTaskStruct aiPortraitTaskStruct, List<String> list, String str2, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo) {
        return new AiProfileTaskResponse(i, str, aiPortraitTaskStruct, list, str2, aigcRetryDetail, aigcRetryInfo, aigcTaskCodeInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiProfileTaskResponse)) {
            return false;
        }
        AiProfileTaskResponse aiProfileTaskResponse = (AiProfileTaskResponse) obj;
        return this.statusCode == aiProfileTaskResponse.statusCode && Intrinsics.areEqual(this.statusMsg, aiProfileTaskResponse.statusMsg) && Intrinsics.areEqual(this.task, aiProfileTaskResponse.task) && Intrinsics.areEqual(this.noPassUri, aiProfileTaskResponse.noPassUri) && Intrinsics.areEqual(this.stickerId, aiProfileTaskResponse.stickerId) && Intrinsics.areEqual(this.retryDetail, aiProfileTaskResponse.retryDetail) && Intrinsics.areEqual(this.retryInfo, aiProfileTaskResponse.retryInfo) && Intrinsics.areEqual(this.codeInfo, aiProfileTaskResponse.codeInfo);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        AiPortraitTaskStruct aiPortraitTaskStruct = this.task;
        int iHashCode2 = (iHashCode + (aiPortraitTaskStruct == null ? 0 : aiPortraitTaskStruct.hashCode())) * 31;
        List<String> list = this.noPassUri;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.stickerId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AigcRetryDetail aigcRetryDetail = this.retryDetail;
        int iHashCode5 = (iHashCode4 + (aigcRetryDetail == null ? 0 : aigcRetryDetail.hashCode())) * 31;
        AigcRetryInfo aigcRetryInfo = this.retryInfo;
        int iHashCode6 = (iHashCode5 + (aigcRetryInfo == null ? 0 : aigcRetryInfo.hashCode())) * 31;
        AigcTaskCodeInfo aigcTaskCodeInfo = this.codeInfo;
        return iHashCode6 + (aigcTaskCodeInfo != null ? aigcTaskCodeInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiProfileTaskResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", task=");
        sb.append(this.task);
        sb.append(", noPassUri=");
        sb.append(this.noPassUri);
        sb.append(", stickerId=");
        sb.append(this.stickerId);
        sb.append(", retryDetail=");
        sb.append(this.retryDetail);
        sb.append(", retryInfo=");
        sb.append(this.retryInfo);
        sb.append(", codeInfo=");
        sb.append(this.codeInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.statusCode);
        dest.writeString(this.statusMsg);
        AiPortraitTaskStruct aiPortraitTaskStruct = this.task;
        if (aiPortraitTaskStruct == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aiPortraitTaskStruct.writeToParcel(dest, i);
        }
        dest.writeStringList(this.noPassUri);
        dest.writeString(this.stickerId);
        AigcRetryDetail aigcRetryDetail = this.retryDetail;
        if (aigcRetryDetail == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcRetryDetail.writeToParcel(dest, i);
        }
        AigcRetryInfo aigcRetryInfo = this.retryInfo;
        if (aigcRetryInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcRetryInfo.writeToParcel(dest, i);
        }
        AigcTaskCodeInfo aigcTaskCodeInfo = this.codeInfo;
        if (aigcTaskCodeInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcTaskCodeInfo.writeToParcel(dest, i);
        }
    }

    public final AigcTaskCodeInfo getCodeInfoImpl() {
        return this.codeInfo;
    }

    public final List<String> getNotPassUriList() {
        return this.noPassUri;
    }

    public final List<String> getNotPassUriListImpl() {
        return this.noPassUri;
    }

    public final AigcRetryDetail getRetryDetail() {
        return this.retryDetail;
    }

    public final AigcRetryDetail getRetryDetailImpl() {
        return this.retryDetail;
    }

    public final AigcRetryInfo getRetryInfoImpl() {
        return this.retryInfo;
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

    public final String getStickerIdImpl() {
        return this.stickerId;
    }

    public final AiPortraitTaskStruct getTask() {
        return this.task;
    }

    public final AiPortraitTaskStruct getTaskImpl() {
        return this.task;
    }

    public final Integer getStatusCode() {
        return Integer.valueOf(this.statusCode);
    }

    public AiProfileTaskResponse() {
        this(-1, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AiProfileTaskResponse(Integer num, String str, AiPortraitTaskStruct aiPortraitTaskStruct, List<String> list, AigcRetryDetail aigcRetryDetail) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this(iIntValue, str, aiPortraitTaskStruct, list, null, aigcRetryDetail, null, null);
    }

    public AiProfileTaskResponse(int i, String str, AiPortraitTaskStruct aiPortraitTaskStruct, List<String> list, String str2, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo) {
        this.statusCode = i;
        this.statusMsg = str;
        this.task = aiPortraitTaskStruct;
        this.noPassUri = list;
        this.stickerId = str2;
        this.retryDetail = aigcRetryDetail;
        this.retryInfo = aigcRetryInfo;
        this.codeInfo = aigcTaskCodeInfo;
    }
}
