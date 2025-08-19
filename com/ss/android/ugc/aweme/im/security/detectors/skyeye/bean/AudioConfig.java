package com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.AudioConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AudioConfig implements Parcelable {
    public static final Parcelable.Creator<AudioConfig> CREATOR = new Parcelable.Creator<AudioConfig>() { // from class: X.0FnA
        @Override // android.os.Parcelable.Creator
        public final AudioConfig[] newArray(int i) {
            return new AudioConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AudioConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Long lValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new AudioConfig(numValueOf, string, lValueOf);
        }
    };

    @SerializedName("audio_play_text")
    public final Integer a;

    @SerializedName("audio_url")
    public final String b;

    @SerializedName("audio_dura_ms")
    public final Long c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.a;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.b);
        Long l = this.c;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
    }

    public final Long LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public AudioConfig() {
        this(null, null, null);
    }

    public AudioConfig(Integer num, String str, Long l) {
        this.a = num;
        this.b = str;
        this.c = l;
    }
}
