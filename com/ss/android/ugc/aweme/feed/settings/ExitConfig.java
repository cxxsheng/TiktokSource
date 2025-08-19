package com.ss.android.ugc.aweme.feed.settings;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.settings.ExitConfig;
import com.ss.android.ugc.aweme.utils.AbstractParcelableAdapter;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ExitConfig extends AbstractParcelableAdapter {
    public static final Parcelable.Creator<ExitConfig> CREATOR = new Parcelable.Creator<ExitConfig>() { // from class: X.13Jz
        @Override // android.os.Parcelable.Creator
        public final ExitConfig[] newArray(int i) {
            return new ExitConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ExitConfig createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new ExitConfig(source);
        }
    };

    @SerializedName("exit_internal_day")
    public int a;

    @SerializedName("exit_trigger_limit")
    public int b;

    @SerializedName("exit_days")
    public int c;

    @SerializedName("exit_internal_hours")
    public int d;

    @SerializedName("exit_hours_trigger_limit")
    public int e;

    @SerializedName("exit_hours")
    public int f;

    @Override // com.ss.android.ugc.aweme.utils.AbstractParcelableAdapter, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    public ExitConfig() {
    }

    public final Triple<Integer, Integer, Integer> LIZ() {
        int i = this.a;
        if (i != 0 && this.b != 0 && this.c != 0) {
            return new Triple<>(Integer.valueOf(i), Integer.valueOf(this.b), Integer.valueOf(this.c));
        }
        return null;
    }

    public final Triple<Integer, Integer, Integer> LIZIZ() {
        int i = this.d;
        if (i != 0 && this.e != 0 && this.f != 0) {
            return new Triple<>(Integer.valueOf(i), Integer.valueOf(this.e), Integer.valueOf(this.f));
        }
        return null;
    }

    public ExitConfig(Parcel parcel) {
        this();
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
    }

    @Override // com.ss.android.ugc.aweme.utils.AbstractParcelableAdapter, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e);
        dest.writeInt(this.f);
    }
}
