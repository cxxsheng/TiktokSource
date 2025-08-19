package com.ss.android.ugc.aweme.pitaya;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaResult;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishPitayaResult implements Serializable, Parcelable {
    public static final Parcelable.Creator<PublishPitayaResult> CREATOR = new Parcelable.Creator<PublishPitayaResult>() { // from class: X.0T56
        @Override // android.os.Parcelable.Creator
        public final PublishPitayaResult[] newArray(int i) {
            return new PublishPitayaResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishPitayaResult createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new PublishPitayaResult(z, string, string2, string3, string4, string5, j, z2, parcel.readInt());
        }
    };
    public String businessName;
    public long duration;
    public int errorCode;
    public String modelInput;
    public String modelOutPut;
    public String modelVersion;
    public boolean publishResult;
    public String scene;
    public boolean success;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.publishResult ? 1 : 0);
        dest.writeString(this.scene);
        dest.writeString(this.businessName);
        dest.writeString(this.modelVersion);
        dest.writeString(this.modelInput);
        dest.writeString(this.modelOutPut);
        dest.writeLong(this.duration);
        dest.writeInt(this.success ? 1 : 0);
        dest.writeInt(this.errorCode);
    }

    public final String getBusinessName() {
        return this.businessName;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getModelInput() {
        return this.modelInput;
    }

    public final String getModelOutPut() {
        return this.modelOutPut;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public final boolean getPublishResult() {
        return this.publishResult;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public PublishPitayaResult() {
        this(false, null, null, null, null, null, 0L, false, 0);
    }

    public final void setBusinessName(String str) {
        this.businessName = str;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setModelInput(String str) {
        this.modelInput = str;
    }

    public final void setModelOutPut(String str) {
        this.modelOutPut = str;
    }

    public final void setModelVersion(String str) {
        this.modelVersion = str;
    }

    public final void setPublishResult(boolean z) {
        this.publishResult = z;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }

    public PublishPitayaResult(boolean z, String str, String str2, String str3, String str4, String str5, long j, boolean z2, int i) {
        this.publishResult = z;
        this.scene = str;
        this.businessName = str2;
        this.modelVersion = str3;
        this.modelInput = str4;
        this.modelOutPut = str5;
        this.duration = j;
        this.success = z2;
        this.errorCode = i;
    }
}
