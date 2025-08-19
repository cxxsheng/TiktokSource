package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import X.C416970GGm;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiPortraitModelStruct implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiPortraitModelStruct> CREATOR = new Parcelable.Creator<AiPortraitModelStruct>() { // from class: X.0GFN
        @Override // android.os.Parcelable.Creator
        public final AiPortraitModelStruct[] newArray(int i) {
            return new AiPortraitModelStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiPortraitModelStruct createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            boolean z;
            boolean z2;
            boolean z3;
            Long lValueOf;
            AigcRetryDetail aigcRetryDetailCreateFromParcel;
            AigcRetryInfo aigcRetryInfoCreateFromParcel;
            AigcTaskCodeInfo aigcTaskCodeInfoCreateFromParcel;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            UrlStruct urlStruct = (UrlStruct) parcel.readSerializable();
            int i = parcel.readInt();
            long j = parcel.readLong();
            int i2 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string2 = parcel.readString();
            UrlStruct urlStruct2 = (UrlStruct) parcel.readSerializable();
            String string3 = parcel.readString();
            int i5 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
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
            if (parcel.readInt() == 0) {
                aigcTaskCodeInfoCreateFromParcel = null;
            } else {
                aigcTaskCodeInfoCreateFromParcel = AigcTaskCodeInfo.CREATOR.createFromParcel(parcel);
            }
            AigcTaskCodeInfo aigcTaskCodeInfo = aigcTaskCodeInfoCreateFromParcel;
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new AiPortraitModelStruct(string, urlStruct, i, j, i2, arrayList, z, z2, string2, urlStruct2, string3, i5, z3, lValueOf, aigcRetryDetail, aigcRetryInfo, aigcTaskCodeInfo, z4);
        }
    };

    @SerializedName("code_info")
    public final AigcTaskCodeInfo codeInfo;

    @SerializedName("cover")
    public final UrlStruct cover;

    @SerializedName("create_time")
    public final long createTime;

    @SerializedName("download_addr")
    public final UrlStruct downloadAddr;

    @SerializedName("enable_delete")
    public final boolean enableDelete;

    @SerializedName("enable_reset")
    public final boolean enableReset;

    @SerializedName("enable_retry")
    public final boolean enableRetry;

    @SerializedName("is_default")
    public boolean isDefault;

    @SerializedName("model_id")
    public final String modelId;

    @SerializedName("model_user_type")
    public final int modelUserType;

    @SerializedName("original_images")
    public final List<UrlStruct> originalImages;

    @SerializedName("retry_detail")
    public final AigcRetryDetail retryDetail;

    @SerializedName("retry_info")
    public final AigcRetryInfo retryInfo;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("task_status")
    public final int taskStatus;

    @SerializedName("user_id")
    public final Long userId;

    @SerializedName("waiting_minutes")
    public final int waitingMinutes;

    @SerializedName("wait_time_tip")
    public final String waitingTimeTip;

    public final AiPortraitModelStruct copy(String str, UrlStruct urlStruct, int i, long j, int i2, List<UrlStruct> list, boolean z, boolean z2, String str2, UrlStruct urlStruct2, String str3, int i3, boolean z3, Long l, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo, boolean z4) {
        return new AiPortraitModelStruct(str, urlStruct, i, j, i2, list, z, z2, str2, urlStruct2, str3, i3, z3, l, aigcRetryDetail, aigcRetryInfo, aigcTaskCodeInfo, z4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiPortraitModelStruct)) {
            return false;
        }
        AiPortraitModelStruct aiPortraitModelStruct = (AiPortraitModelStruct) obj;
        return Intrinsics.areEqual(this.modelId, aiPortraitModelStruct.modelId) && Intrinsics.areEqual(this.cover, aiPortraitModelStruct.cover) && this.taskStatus == aiPortraitModelStruct.taskStatus && this.createTime == aiPortraitModelStruct.createTime && this.waitingMinutes == aiPortraitModelStruct.waitingMinutes && Intrinsics.areEqual(this.originalImages, aiPortraitModelStruct.originalImages) && this.enableReset == aiPortraitModelStruct.enableReset && this.enableDelete == aiPortraitModelStruct.enableDelete && Intrinsics.areEqual(this.taskId, aiPortraitModelStruct.taskId) && Intrinsics.areEqual(this.downloadAddr, aiPortraitModelStruct.downloadAddr) && Intrinsics.areEqual(this.waitingTimeTip, aiPortraitModelStruct.waitingTimeTip) && this.modelUserType == aiPortraitModelStruct.modelUserType && this.isDefault == aiPortraitModelStruct.isDefault && Intrinsics.areEqual(this.userId, aiPortraitModelStruct.userId) && Intrinsics.areEqual(this.retryDetail, aiPortraitModelStruct.retryDetail) && Intrinsics.areEqual(this.retryInfo, aiPortraitModelStruct.retryInfo) && Intrinsics.areEqual(this.codeInfo, aiPortraitModelStruct.codeInfo) && this.enableRetry == aiPortraitModelStruct.enableRetry;
    }

    public int hashCode() {
        String str = this.modelId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlStruct urlStruct = this.cover;
        int iHashCode2 = (((iHashCode + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31) + this.taskStatus) * 31;
        long j = this.createTime;
        int i = (((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.waitingMinutes) * 31;
        List<UrlStruct> list = this.originalImages;
        int iHashCode3 = (((((i + (list == null ? 0 : list.hashCode())) * 31) + (this.enableReset ? 1231 : 1237)) * 31) + (this.enableDelete ? 1231 : 1237)) * 31;
        String str2 = this.taskId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlStruct urlStruct2 = this.downloadAddr;
        int iHashCode5 = (iHashCode4 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        String str3 = this.waitingTimeTip;
        int iHashCode6 = (((((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.modelUserType) * 31) + (this.isDefault ? 1231 : 1237)) * 31;
        Long l = this.userId;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        AigcRetryDetail aigcRetryDetail = this.retryDetail;
        int iHashCode8 = (iHashCode7 + (aigcRetryDetail == null ? 0 : aigcRetryDetail.hashCode())) * 31;
        AigcRetryInfo aigcRetryInfo = this.retryInfo;
        int iHashCode9 = (iHashCode8 + (aigcRetryInfo == null ? 0 : aigcRetryInfo.hashCode())) * 31;
        AigcTaskCodeInfo aigcTaskCodeInfo = this.codeInfo;
        return ((iHashCode9 + (aigcTaskCodeInfo != null ? aigcTaskCodeInfo.hashCode() : 0)) * 31) + (this.enableRetry ? 1231 : 1237);
    }

    public String toString() {
        return "AiPortraitModelStruct(modelId=" + this.modelId + ", cover=" + this.cover + ", taskStatus=" + this.taskStatus + ", createTime=" + this.createTime + ", waitingMinutes=" + this.waitingMinutes + ", originalImages=" + this.originalImages + ", enableReset=" + this.enableReset + ", enableDelete=" + this.enableDelete + ", taskId=" + this.taskId + ", downloadAddr=" + this.downloadAddr + ", waitingTimeTip=" + this.waitingTimeTip + ", modelUserType=" + this.modelUserType + ", isDefault=" + this.isDefault + ", userId=" + this.userId + ", retryDetail=" + this.retryDetail + ", retryInfo=" + this.retryInfo + ", codeInfo=" + this.codeInfo + ", enableRetry=" + this.enableRetry + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.modelId);
        dest.writeSerializable(this.cover);
        dest.writeInt(this.taskStatus);
        dest.writeLong(this.createTime);
        dest.writeInt(this.waitingMinutes);
        List<UrlStruct> list = this.originalImages;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<UrlStruct> it = list.iterator();
            while (it.hasNext()) {
                dest.writeSerializable(it.next());
            }
        }
        dest.writeInt(this.enableReset ? 1 : 0);
        dest.writeInt(this.enableDelete ? 1 : 0);
        dest.writeString(this.taskId);
        dest.writeSerializable(this.downloadAddr);
        dest.writeString(this.waitingTimeTip);
        dest.writeInt(this.modelUserType);
        dest.writeInt(this.isDefault ? 1 : 0);
        Long l = this.userId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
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
        dest.writeInt(this.enableRetry ? 1 : 0);
    }

    public final AigcTaskCodeInfo getCodeInfo() {
        return this.codeInfo;
    }

    public final AigcTaskCodeInfo getCodeInfoImpl() {
        return this.codeInfo;
    }

    public final UrlStruct getCoverImpl() {
        return this.cover;
    }

    public final long getCreateTimeImpl() {
        return this.createTime;
    }

    public final UrlStruct getDownloadAddrImpl() {
        return this.downloadAddr;
    }

    public final boolean getEnableDeleteImpl() {
        return this.enableDelete;
    }

    public final boolean getEnableResetImpl() {
        return this.enableReset;
    }

    public final boolean getEnableRetryImpl() {
        return this.enableRetry;
    }

    public final boolean getIsDefaultImpl() {
        return this.isDefault;
    }

    public final String getModeIdImpl() {
        return this.modelId;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final int getModelUserTypeImpl() {
        return this.modelUserType;
    }

    public final List<UrlStruct> getOriginalImagesImpl() {
        return this.originalImages;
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

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskIdImpl() {
        return this.taskId;
    }

    public final int getTaskStatusImpl() {
        return this.taskStatus;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final Long getUserIdImpl() {
        return this.userId;
    }

    public final String getWaitTimeTip() {
        return this.waitingTimeTip;
    }

    public final String getWaitTimeTipImpl() {
        return this.waitingTimeTip;
    }

    public final int getWaitingMinutesImpl() {
        return this.waitingMinutes;
    }

    public final Long getCreateTime() {
        return Long.valueOf(this.createTime);
    }

    public final Boolean getEnableDelete() {
        return Boolean.valueOf(this.enableDelete);
    }

    public final Boolean getEnableReset() {
        return Boolean.valueOf(this.enableReset);
    }

    public final Boolean getEnableRetry() {
        return Boolean.valueOf(this.enableRetry);
    }

    public final Boolean getIsDefault() {
        return Boolean.valueOf(this.isDefault);
    }

    public final Integer getModelUserType() {
        return Integer.valueOf(this.modelUserType);
    }

    public final Integer getTaskStatus() {
        return Integer.valueOf(this.taskStatus);
    }

    public final Integer getWaitingMinutes() {
        return Integer.valueOf(this.waitingMinutes);
    }

    public final UrlModel getCover() {
        UrlStruct urlStruct = this.cover;
        if (urlStruct != null) {
            return C416970GGm.LIZ(urlStruct);
        }
        return null;
    }

    public final UrlModel getDownloadAddr() {
        UrlStruct urlStruct = this.downloadAddr;
        if (urlStruct != null) {
            return C416970GGm.LIZ(urlStruct);
        }
        return null;
    }

    public final List<UrlModel> getOriginalImages() {
        List<UrlStruct> list = this.originalImages;
        if (list != null) {
            return C416970GGm.LIZIZ(list);
        }
        return null;
    }

    public AiPortraitModelStruct() {
        this(null, null, -1, -1L, 30, null, false, false, null, null, null, -1, false, null, null, null, null, false);
    }

    public final void setDefault(boolean z) {
        this.isDefault = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AiPortraitModelStruct(String str, UrlModel urlModel, int i, long j, int i2, List<? extends UrlModel> list, boolean z, boolean z2, String str2, UrlModel urlModel2, String str3, int i3, boolean z3, Long l, boolean z4, AigcRetryDetail aigcRetryDetail, AigcTaskCodeInfo aigcTaskCodeInfo) {
        UrlStruct urlStructLIZJ;
        List<UrlStruct> listLIZLLL;
        if (urlModel != null) {
            urlStructLIZJ = C416970GGm.LIZJ(urlModel);
        } else {
            urlStructLIZJ = null;
        }
        if (list != null) {
            listLIZLLL = C416970GGm.LIZLLL(list);
        } else {
            listLIZLLL = null;
        }
        this(str, urlStructLIZJ, i, j, i2, listLIZLLL, z, z2, str2, urlModel2 != null ? C416970GGm.LIZJ(urlModel2) : null, str3, i3, z3, l, aigcRetryDetail, null, aigcTaskCodeInfo, z4);
    }

    public AiPortraitModelStruct(String str, UrlStruct urlStruct, int i, long j, int i2, List<UrlStruct> list, boolean z, boolean z2, String str2, UrlStruct urlStruct2, String str3, int i3, boolean z3, Long l, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo, boolean z4) {
        this.modelId = str;
        this.cover = urlStruct;
        this.taskStatus = i;
        this.createTime = j;
        this.waitingMinutes = i2;
        this.originalImages = list;
        this.enableReset = z;
        this.enableDelete = z2;
        this.taskId = str2;
        this.downloadAddr = urlStruct2;
        this.waitingTimeTip = str3;
        this.modelUserType = i3;
        this.isDefault = z3;
        this.userId = l;
        this.retryDetail = aigcRetryDetail;
        this.retryInfo = aigcRetryInfo;
        this.codeInfo = aigcTaskCodeInfo;
        this.enableRetry = z4;
    }
}
