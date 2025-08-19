package com.ss.android.ugc.asve.recorder;

import X.C695280R8x;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.asve.recorder.RecorderConcatResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecorderConcatResult implements Parcelable {
    public static final C695280R8x CREATOR = new Parcelable.Creator<RecorderConcatResult>() { // from class: X.0R8x
        @Override // android.os.Parcelable.Creator
        public final RecorderConcatResult[] newArray(int i) {
            return new RecorderConcatResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecorderConcatResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            Intrinsics.checkNotNull(string);
            String string2 = parcel.readString();
            Intrinsics.checkNotNull(string2);
            return new RecorderConcatResult(i, string, string2);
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

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }

    public RecorderConcatResult(int i, String videoPath, String audioPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        this.a = i;
        this.b = videoPath;
        this.c = audioPath;
    }
}
