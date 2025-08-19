package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class VideoPanelOuter implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoPanelOuter> CREATOR = new C445510HSg(VideoPanelOuter.class);

    @SerializedName("panel_icon_url")
    public String panelIconUrl;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.panelIconUrl);
    }

    public VideoPanelOuter() {
    }

    public final String getPanelIconUrl() {
        return this.panelIconUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final void setPanelIconUrl(String str) {
        this.panelIconUrl = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public VideoPanelOuter(Parcel parcel) {
        this.text = parcel.readString();
        this.panelIconUrl = parcel.readString();
    }
}
