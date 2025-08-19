package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRecordParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcRecordParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcRecordParams> CREATOR = new Parcelable.Creator<AigcRecordParams>() { // from class: X.0GKj
        @Override // android.os.Parcelable.Creator
        public final AigcRecordParams[] newArray(int i) {
            return new AigcRecordParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcRecordParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new AigcRecordParams(string, z, string2, z2, z3);
        }
    };

    @SerializedName("effect_param")
    public final String effectParam;

    @SerializedName("from_record")
    public final boolean fromRecord;

    @SerializedName("needMediaExtra")
    public final boolean needMediaExtra;

    @SerializedName("needOutput")
    public final boolean needOutput;

    @SerializedName("record_effect_id")
    public final String recordEffectId;

    public final AigcRecordParams copy(String str, boolean z, String str2, boolean z2, boolean z3) {
        return new AigcRecordParams(str, z, str2, z2, z3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcRecordParams)) {
            return false;
        }
        AigcRecordParams aigcRecordParams = (AigcRecordParams) obj;
        return Intrinsics.areEqual(this.recordEffectId, aigcRecordParams.recordEffectId) && this.fromRecord == aigcRecordParams.fromRecord && Intrinsics.areEqual(this.effectParam, aigcRecordParams.effectParam) && this.needOutput == aigcRecordParams.needOutput && this.needMediaExtra == aigcRecordParams.needMediaExtra;
    }

    public int hashCode() {
        String str = this.recordEffectId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.fromRecord ? 1231 : 1237)) * 31;
        String str2 = this.effectParam;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.needOutput ? 1231 : 1237)) * 31) + (this.needMediaExtra ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcRecordParams(recordEffectId=");
        sb.append(this.recordEffectId);
        sb.append(", fromRecord=");
        sb.append(this.fromRecord);
        sb.append(", effectParam=");
        sb.append(this.effectParam);
        sb.append(", needOutput=");
        sb.append(this.needOutput);
        sb.append(", needMediaExtra=");
        sb.append(this.needMediaExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.recordEffectId);
        dest.writeInt(this.fromRecord ? 1 : 0);
        dest.writeString(this.effectParam);
        dest.writeInt(this.needOutput ? 1 : 0);
        dest.writeInt(this.needMediaExtra ? 1 : 0);
    }

    public final String getEffectParam() {
        return this.effectParam;
    }

    public final boolean getFromRecord() {
        return this.fromRecord;
    }

    public final boolean getNeedMediaExtra() {
        return this.needMediaExtra;
    }

    public final boolean getNeedOutput() {
        return this.needOutput;
    }

    public final String getRecordEffectId() {
        return this.recordEffectId;
    }

    public AigcRecordParams() {
        this(null, false, null, false, false);
    }

    public AigcRecordParams(String str, boolean z, String str2, boolean z2, boolean z3) {
        this.recordEffectId = str;
        this.fromRecord = z;
        this.effectParam = str2;
        this.needOutput = z2;
        this.needMediaExtra = z3;
    }
}
