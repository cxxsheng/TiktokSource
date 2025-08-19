package com.ss.android.ugc.aweme.feed.settings;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tablandback.BackComponentConfig;

/* loaded from: classes36.dex */
public final class TabLandSettingConfig implements Parcelable {
    public static final Parcelable.Creator<TabLandSettingConfig> CREATOR = new C445510HSg(TabLandSettingConfig.class);

    @SerializedName("show_internal_hours")
    public int a;

    @SerializedName("show_frequency_per_internal_hours")
    public int b;

    @SerializedName("strategy_array")
    public TabLandItemConfig[] c;

    @SerializedName("roll_back_config")
    public BackComponentConfig d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final BackComponentConfig LIZ() {
        return this.d;
    }

    public final int LIZIZ() {
        return this.b;
    }

    public final int LIZJ() {
        return this.a;
    }

    public final TabLandItemConfig[] LIZLLL() {
        return this.c;
    }

    public TabLandSettingConfig() {
        this.a = 24;
        this.b = 2;
    }

    public TabLandSettingConfig(Parcel parcel) {
        this.a = 24;
        this.b = 2;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = (TabLandItemConfig[]) parcel.createTypedArray(TabLandItemConfig.CREATOR);
        this.d = (BackComponentConfig) parcel.readParcelable(BackComponentConfig.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeTypedArray(this.c, i);
        parcel.writeParcelable(this.d, i);
    }
}
