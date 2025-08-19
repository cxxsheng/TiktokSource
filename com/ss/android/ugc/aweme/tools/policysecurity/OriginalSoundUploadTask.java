package com.ss.android.ugc.aweme.tools.policysecurity;

import X.C0TVU;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadTask;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class OriginalSoundUploadTask implements Parcelable {
    public static final C0TVU CREATOR = new Parcelable.Creator<OriginalSoundUploadTask>() { // from class: X.0TVU
        @Override // android.os.Parcelable.Creator
        public final OriginalSoundUploadTask[] newArray(int i) {
            return new OriginalSoundUploadTask[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OriginalSoundUploadTask createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Intrinsics.checkNotNull(string);
            String string2 = parcel.readString();
            Intrinsics.checkNotNull(string2);
            String string3 = parcel.readString();
            Intrinsics.checkNotNull(string3);
            String string4 = parcel.readString();
            Intrinsics.checkNotNull(string4);
            OriginalSoundUploadTask originalSoundUploadTask = new OriginalSoundUploadTask(string, string2, string3, string4, parcel.readLong());
            originalSoundUploadTask.f = parcel.readString();
            return originalSoundUploadTask;
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public String f;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, this.d, Long.valueOf(this.e)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OriginalSoundUploadTask) {
            return CheckNpe.checkEqual(((OriginalSoundUploadTask) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OriginalSoundUploadTask:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeLong(this.e);
        parcel.writeString(this.f);
    }

    public OriginalSoundUploadTask(String awemeId, String vid, String awemeDraftId, String originalSoundPath, long j) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(awemeDraftId, "awemeDraftId");
        Intrinsics.checkNotNullParameter(originalSoundPath, "originalSoundPath");
        this.a = awemeId;
        this.b = vid;
        this.c = awemeDraftId;
        this.d = originalSoundPath;
        this.e = j;
    }
}
