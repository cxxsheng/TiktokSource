package com.ss.android.ugc.aweme.pitaya;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.pitaya.PitayaBaseResult;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class PitayaBaseResult implements Serializable, Parcelable {
    public static final Parcelable.Creator<PitayaBaseResult> CREATOR = new Parcelable.Creator<PitayaBaseResult>() { // from class: X.0eXq
        @Override // android.os.Parcelable.Creator
        public final PitayaBaseResult[] newArray(int i) {
            return new PitayaBaseResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PitayaBaseResult createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new PitayaBaseResult(string, string2, string3, string4, j, z, parcel.readInt());
        }
    };
    public String businessName;
    public long duration;
    public int errorCode;
    public String modelInput;
    public String modelOutPut;
    public String modelVersion;
    public boolean success;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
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

    public final boolean getSuccess() {
        return this.success;
    }

    public PitayaBaseResult() {
        this(null, null, null, null, 0L, false, 0);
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

    public final void setSuccess(boolean z) {
        this.success = z;
    }

    public PitayaBaseResult(String str, String str2, String str3, String str4, long j, boolean z, int i) {
        this.businessName = str;
        this.modelVersion = str2;
        this.modelInput = str3;
        this.modelOutPut = str4;
        this.duration = j;
        this.success = z;
        this.errorCode = i;
    }
}
