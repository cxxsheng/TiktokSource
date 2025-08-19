package com.bytedance.bdp.app.miniapp.se.video.publish.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoPublishCallbackData implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoPublishCallbackData> CREATOR = new Parcelable.Creator<VideoPublishCallbackData>() { // from class: X.0x2L
        @Override // android.os.Parcelable.Creator
        public final VideoPublishCallbackData[] newArray(int i) {
            return new VideoPublishCallbackData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoPublishCallbackData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            VideoPublishCallbackData.ReportExtra reportExtraCreateFromParcel = VideoPublishCallbackData.ReportExtra.CREATOR.createFromParcel(parcel);
            boolean z2 = false;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new VideoPublishCallbackData(reportExtraCreateFromParcel, boolValueOf, z2, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("anchorAttach")
    public final boolean anchorAttach;

    @SerializedName("publishMpId")
    public final String publishMpId;

    @SerializedName("reportExtra")
    public final ReportExtra reportExtra;

    @SerializedName("shareWithStickId")
    public final Boolean shareWithStickId;

    @SerializedName("taskResult")
    public final String taskResult;

    @SerializedName("type")
    public final String type;

    public final VideoPublishCallbackData copy(ReportExtra reportExtra, Boolean bool, boolean z, String str, String type, String str2) {
        Intrinsics.checkNotNullParameter(reportExtra, "reportExtra");
        Intrinsics.checkNotNullParameter(type, "type");
        return new VideoPublishCallbackData(reportExtra, bool, z, str, type, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoPublishCallbackData)) {
            return false;
        }
        VideoPublishCallbackData videoPublishCallbackData = (VideoPublishCallbackData) obj;
        return Intrinsics.areEqual(this.reportExtra, videoPublishCallbackData.reportExtra) && Intrinsics.areEqual(this.shareWithStickId, videoPublishCallbackData.shareWithStickId) && this.anchorAttach == videoPublishCallbackData.anchorAttach && Intrinsics.areEqual(this.publishMpId, videoPublishCallbackData.publishMpId) && Intrinsics.areEqual(this.type, videoPublishCallbackData.type) && Intrinsics.areEqual(this.taskResult, videoPublishCallbackData.taskResult);
    }

    public int hashCode() {
        int iHashCode = this.reportExtra.hashCode() * 31;
        Boolean bool = this.shareWithStickId;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + (this.anchorAttach ? 1231 : 1237)) * 31;
        String str = this.publishMpId;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode()) * 31;
        String str2 = this.taskResult;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPublishCallbackData(reportExtra=");
        sb.append(this.reportExtra);
        sb.append(", shareWithStickId=");
        sb.append(this.shareWithStickId);
        sb.append(", anchorAttach=");
        sb.append(this.anchorAttach);
        sb.append(", publishMpId=");
        sb.append(this.publishMpId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", taskResult=");
        sb.append(this.taskResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(out, "out");
        this.reportExtra.writeToParcel(out, i);
        Boolean bool = this.shareWithStickId;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            out.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        out.writeInt(iBooleanValue);
        out.writeInt(this.anchorAttach ? 1 : 0);
        out.writeString(this.publishMpId);
        out.writeString(this.type);
        out.writeString(this.taskResult);
    }

    public static final class ReportExtra implements Serializable, Parcelable {
        public static final Parcelable.Creator<ReportExtra> CREATOR = new Parcelable.Creator<ReportExtra>() { // from class: X.0x2O
            @Override // android.os.Parcelable.Creator
            public final VideoPublishCallbackData.ReportExtra[] newArray(int i) {
                return new VideoPublishCallbackData.ReportExtra[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VideoPublishCallbackData.ReportExtra createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new VideoPublishCallbackData.ReportExtra(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString());
            }
        };

        @SerializedName("content_scene")
        public final String contentScene;

        @SerializedName("content_style")
        public final String contentStyle;

        @SerializedName("duration")
        public final long duration;

        @SerializedName("publish_group_id")
        public final String publishGroupId;

        public final Object[] LIZ() {
            return new Object[]{this.contentStyle, this.contentScene, Long.valueOf(this.duration), this.publishGroupId};
        }

        public final ReportExtra copy(String contentStyle, String contentScene, long j, String publishGroupId) {
            Intrinsics.checkNotNullParameter(contentStyle, "contentStyle");
            Intrinsics.checkNotNullParameter(contentScene, "contentScene");
            Intrinsics.checkNotNullParameter(publishGroupId, "publishGroupId");
            return new ReportExtra(contentStyle, contentScene, j, publishGroupId);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ReportExtra) {
                return CheckNpe.checkEqual(((ReportExtra) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("VideoPublishCallbackData$ReportExtra:%s,%s,%s,%s", LIZ());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeString(this.contentStyle);
            out.writeString(this.contentScene);
            out.writeLong(this.duration);
            out.writeString(this.publishGroupId);
        }

        public final String getContentScene() {
            return this.contentScene;
        }

        public final String getContentStyle() {
            return this.contentStyle;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final String getPublishGroupId() {
            return this.publishGroupId;
        }

        public ReportExtra(String contentStyle, String contentScene, long j, String publishGroupId) {
            Intrinsics.checkNotNullParameter(contentStyle, "contentStyle");
            Intrinsics.checkNotNullParameter(contentScene, "contentScene");
            Intrinsics.checkNotNullParameter(publishGroupId, "publishGroupId");
            this.contentStyle = contentStyle;
            this.contentScene = contentScene;
            this.duration = j;
            this.publishGroupId = publishGroupId;
        }
    }

    public final boolean getAnchorAttach() {
        return this.anchorAttach;
    }

    public final String getPublishMpId() {
        return this.publishMpId;
    }

    public final ReportExtra getReportExtra() {
        return this.reportExtra;
    }

    public final Boolean getShareWithStickId() {
        return this.shareWithStickId;
    }

    public final String getTaskResult() {
        return this.taskResult;
    }

    public final String getType() {
        return this.type;
    }

    public VideoPublishCallbackData(ReportExtra reportExtra, Boolean bool, boolean z, String str, String type, String str2) {
        Intrinsics.checkNotNullParameter(reportExtra, "reportExtra");
        Intrinsics.checkNotNullParameter(type, "type");
        this.reportExtra = reportExtra;
        this.shareWithStickId = bool;
        this.anchorAttach = z;
        this.publishMpId = str;
        this.type = type;
        this.taskResult = str2;
    }
}
