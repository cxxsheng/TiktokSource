package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public final class LinkerDetail implements Serializable, Parcelable {
    public static final Parcelable.Creator<LinkerDetail> CREATOR = new C445510HSg(LinkerDetail.class);

    @SerializedName("linker_play_modes")
    public List<Long> playModes;

    @SerializedName("linker_ui_layout")
    public int uiLayout;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.playModes);
        parcel.writeInt(this.uiLayout);
    }

    public LinkerDetail() {
    }

    public final List<Long> getPlayModes() {
        return this.playModes;
    }

    public final int getUiLayout() {
        return this.uiLayout;
    }

    public final void setPlayModes(List<Long> list) {
        this.playModes = list;
    }

    public final void setUiLayout(int i) {
        this.uiLayout = i;
    }

    public LinkerDetail(Parcel parcel) {
        this.playModes = parcel.readArrayList(LinkerDetail.class.getClassLoader());
        this.uiLayout = parcel.readInt();
    }
}
