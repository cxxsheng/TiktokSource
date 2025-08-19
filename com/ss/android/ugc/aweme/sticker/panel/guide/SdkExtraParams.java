package com.ss.android.ugc.aweme.sticker.panel.guide;

import X.C702300RZx;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.panel.guide.SdkExtraParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SdkExtraParams implements Parcelable {
    public static final C702300RZx CREATOR = new Parcelable.Creator<SdkExtraParams>() { // from class: X.0RZx
        @Override // android.os.Parcelable.Creator
        public final SdkExtraParams[] newArray(int i) {
            return new SdkExtraParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SdkExtraParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SdkExtraParams(parcel);
        }
    };

    @SerializedName("guide_video_path")
    public String a;

    @SerializedName("guide_video_threshold_count")
    public int b;

    @SerializedName("isTC21RedEnvelope")
    public boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String LIZ() {
        return this.a;
    }

    public final int LIZIZ() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SdkExtraParams(Parcel parcel) {
        this(parcel.readString(), parcel.readInt(), parcel.readInt() == 1);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
    }

    public SdkExtraParams(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }
}
