package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateMobInfo;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticAigcInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcAsyncTemplateInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcAsyncTemplateInfo> CREATOR = new Parcelable.Creator<AigcAsyncTemplateInfo>() { // from class: X.0GYF
        @Override // android.os.Parcelable.Creator
        public final AigcAsyncTemplateInfo[] newArray(int i) {
            return new AigcAsyncTemplateInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcAsyncTemplateInfo createFromParcel(Parcel parcel) {
            AigcAsyncTemplateMobInfo aigcAsyncTemplateMobInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            PixelPlasticAigcInfo pixelPlasticAigcInfo = (PixelPlasticAigcInfo) parcel.readParcelable(AigcAsyncTemplateInfo.class.getClassLoader());
            if (parcel.readInt() == 0) {
                aigcAsyncTemplateMobInfoCreateFromParcel = null;
            } else {
                aigcAsyncTemplateMobInfoCreateFromParcel = AigcAsyncTemplateMobInfo.CREATOR.createFromParcel(parcel);
            }
            return new AigcAsyncTemplateInfo(string, string2, string3, i, string4, string5, pixelPlasticAigcInfo, aigcAsyncTemplateMobInfoCreateFromParcel);
        }
    };

    @SerializedName("aigc_request_params")
    public String aigcRequestParams;

    @SerializedName("aigc_result")
    public String aigcResult;

    @SerializedName("mob_info")
    public AigcAsyncTemplateMobInfo mobInfo;

    @SerializedName("mv_source")
    public String mvSource;

    @SerializedName("pixel_plastic_aigc_info")
    public PixelPlasticAigcInfo pixelPlasticAigcInfo;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("task_status")
    public int taskStatus;

    @SerializedName("template_id")
    public String templateId;

    public final AigcAsyncTemplateInfo copy(String str, String str2, String str3, int i, String str4, String str5, PixelPlasticAigcInfo pixelPlasticAigcInfo, AigcAsyncTemplateMobInfo aigcAsyncTemplateMobInfo) {
        return new AigcAsyncTemplateInfo(str, str2, str3, i, str4, str5, pixelPlasticAigcInfo, aigcAsyncTemplateMobInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcAsyncTemplateInfo)) {
            return false;
        }
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo = (AigcAsyncTemplateInfo) obj;
        return Intrinsics.areEqual(this.templateId, aigcAsyncTemplateInfo.templateId) && Intrinsics.areEqual(this.taskId, aigcAsyncTemplateInfo.taskId) && Intrinsics.areEqual(this.mvSource, aigcAsyncTemplateInfo.mvSource) && this.taskStatus == aigcAsyncTemplateInfo.taskStatus && Intrinsics.areEqual(this.aigcRequestParams, aigcAsyncTemplateInfo.aigcRequestParams) && Intrinsics.areEqual(this.aigcResult, aigcAsyncTemplateInfo.aigcResult) && Intrinsics.areEqual(this.pixelPlasticAigcInfo, aigcAsyncTemplateInfo.pixelPlasticAigcInfo) && Intrinsics.areEqual(this.mobInfo, aigcAsyncTemplateInfo.mobInfo);
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.taskId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mvSource;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.taskStatus) * 31;
        String str4 = this.aigcRequestParams;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.aigcResult;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PixelPlasticAigcInfo pixelPlasticAigcInfo = this.pixelPlasticAigcInfo;
        int iHashCode6 = (iHashCode5 + (pixelPlasticAigcInfo == null ? 0 : pixelPlasticAigcInfo.hashCode())) * 31;
        AigcAsyncTemplateMobInfo aigcAsyncTemplateMobInfo = this.mobInfo;
        return iHashCode6 + (aigcAsyncTemplateMobInfo != null ? aigcAsyncTemplateMobInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcAsyncTemplateInfo(templateId=");
        sb.append(this.templateId);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", mvSource=");
        sb.append(this.mvSource);
        sb.append(", taskStatus=");
        sb.append(this.taskStatus);
        sb.append(", aigcRequestParams=");
        sb.append(this.aigcRequestParams);
        sb.append(", aigcResult=");
        sb.append(this.aigcResult);
        sb.append(", pixelPlasticAigcInfo=");
        sb.append(this.pixelPlasticAigcInfo);
        sb.append(", mobInfo=");
        sb.append(this.mobInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        dest.writeString(this.taskId);
        dest.writeString(this.mvSource);
        dest.writeInt(this.taskStatus);
        dest.writeString(this.aigcRequestParams);
        dest.writeString(this.aigcResult);
        dest.writeParcelable(this.pixelPlasticAigcInfo, i);
        AigcAsyncTemplateMobInfo aigcAsyncTemplateMobInfo = this.mobInfo;
        if (aigcAsyncTemplateMobInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcAsyncTemplateMobInfo.writeToParcel(dest, i);
        }
    }

    public final String getAigcRequestParams() {
        return this.aigcRequestParams;
    }

    public final String getAigcResult() {
        return this.aigcResult;
    }

    public final AigcAsyncTemplateMobInfo getMobInfo() {
        return this.mobInfo;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public final PixelPlasticAigcInfo getPixelPlasticAigcInfo() {
        return this.pixelPlasticAigcInfo;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public AigcAsyncTemplateInfo() {
        this(null, null, null, 0, null, null, null, null);
    }

    public final boolean checkValid() {
        if (StringExtKt.isNotNullOrEmpty(this.templateId) && StringExtKt.isNotNullOrEmpty(this.taskId) && StringExtKt.isNotNullOrEmpty(this.aigcRequestParams)) {
            return true;
        }
        return false;
    }

    public final void setAigcRequestParams(String str) {
        this.aigcRequestParams = str;
    }

    public final void setAigcResult(String str) {
        this.aigcResult = str;
    }

    public final void setMobInfo(AigcAsyncTemplateMobInfo aigcAsyncTemplateMobInfo) {
        this.mobInfo = aigcAsyncTemplateMobInfo;
    }

    public final void setMvSource(String str) {
        this.mvSource = str;
    }

    public final void setPixelPlasticAigcInfo(PixelPlasticAigcInfo pixelPlasticAigcInfo) {
        this.pixelPlasticAigcInfo = pixelPlasticAigcInfo;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskStatus(int i) {
        this.taskStatus = i;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public AigcAsyncTemplateInfo(String str, String str2, String str3, int i, String str4, String str5, PixelPlasticAigcInfo pixelPlasticAigcInfo, AigcAsyncTemplateMobInfo aigcAsyncTemplateMobInfo) {
        this.templateId = str;
        this.taskId = str2;
        this.mvSource = str3;
        this.taskStatus = i;
        this.aigcRequestParams = str4;
        this.aigcResult = str5;
        this.pixelPlasticAigcInfo = pixelPlasticAigcInfo;
        this.mobInfo = aigcAsyncTemplateMobInfo;
    }
}
