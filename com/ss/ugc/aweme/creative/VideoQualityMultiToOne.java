package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.VideoQualityMultiToOne;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class VideoQualityMultiToOne implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityMultiToOne> CREATOR = new Parcelable.Creator<VideoQualityMultiToOne>() { // from class: X.0TcF
        @Override // android.os.Parcelable.Creator
        public final VideoQualityMultiToOne[] newArray(int i) {
            return new VideoQualityMultiToOne[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityMultiToOne createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoQualityMultiToOne(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String reason;

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("template_resolution")
    public String templateResolution;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.reason);
        dest.writeString(this.templateId);
        dest.writeString(this.templateResolution);
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTemplateResolution() {
        return this.templateResolution;
    }

    public VideoQualityMultiToOne() {
        this(null, null, null);
    }

    public final void setReason(String str) {
        this.reason = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setTemplateResolution(String str) {
        this.templateResolution = str;
    }

    public VideoQualityMultiToOne(String str, String str2, String str3) {
        this.reason = str;
        this.templateId = str2;
        this.templateResolution = str3;
    }
}
