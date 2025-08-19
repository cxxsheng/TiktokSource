package com.ss.android.ugc.aweme.mediachoose.helper;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaAudio;

/* loaded from: classes9.dex */
public class MediaAudio implements Parcelable {
    public static final Parcelable.Creator<MediaAudio> CREATOR = new Parcelable.Creator<MediaAudio>() { // from class: X.0Rc2
        @Override // android.os.Parcelable.Creator
        public final MediaAudio[] newArray(int i) {
            return new MediaAudio[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaAudio createFromParcel(Parcel parcel) {
            return new MediaAudio(parcel);
        }
    };
    public String a;
    public String b;
    public String c;
    public long d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public MediaAudio() {
    }

    public MediaAudio(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeLong(this.d);
    }
}
