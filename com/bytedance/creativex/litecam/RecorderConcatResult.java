package com.bytedance.creativex.litecam;

import X.C412700G0b;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.litecam.RecorderConcatResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecorderConcatResult implements Parcelable {
    public static final C412700G0b CREATOR = new Parcelable.Creator<RecorderConcatResult>() { // from class: X.0G0b
        @Override // android.os.Parcelable.Creator
        public final RecorderConcatResult[] newArray(int i) {
            return new RecorderConcatResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecorderConcatResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RecorderConcatResult(parcel);
        }
    };
    public final int a;
    public final String b;
    public final String c;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), this.b, this.c};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecorderConcatResult) {
            return CheckNpe.checkEqual(((RecorderConcatResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecorderConcatResult:%s,%s,%s", LIZ());
    }

    public RecorderConcatResult(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i = parcel.readInt();
        String videoPath = parcel.readString();
        Intrinsics.checkNotNull(videoPath);
        String audioPath = parcel.readString();
        Intrinsics.checkNotNull(audioPath);
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        this.a = i;
        this.b = videoPath;
        this.c = audioPath;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }
}
