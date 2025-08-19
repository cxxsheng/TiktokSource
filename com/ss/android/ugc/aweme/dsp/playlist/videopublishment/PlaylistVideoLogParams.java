package com.ss.android.ugc.aweme.dsp.playlist.videopublishment;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoLogParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PlaylistVideoLogParams implements Parcelable {
    public static final Parcelable.Creator<PlaylistVideoLogParams> CREATOR = new Parcelable.Creator<PlaylistVideoLogParams>() { // from class: X.0eaQ
        @Override // android.os.Parcelable.Creator
        public final PlaylistVideoLogParams[] newArray(int i) {
            return new PlaylistVideoLogParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PlaylistVideoLogParams createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new PlaylistVideoLogParams(string, string2, string3, string4, string5, numValueOf);
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;

    /* JADX WARN: Multi-variable type inference failed */
    public PlaylistVideoLogParams() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        Integer num = this.f;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public /* synthetic */ PlaylistVideoLogParams(String str, String str2, Integer num, int i) {
        this(null, null, null, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num);
    }

    public PlaylistVideoLogParams(String str, String str2, String str3, String str4, String str5, Integer num) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
    }
}
