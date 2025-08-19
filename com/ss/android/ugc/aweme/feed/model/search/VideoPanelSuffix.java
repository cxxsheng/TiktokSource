package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class VideoPanelSuffix implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoPanelSuffix> CREATOR = new C445510HSg(VideoPanelSuffix.class);

    @SerializedName("panel_icon_url")
    public String panelIconUrl;

    @SerializedName("panel_icon_url_dark")
    public String panelIconUrlDark;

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
        parcel.writeString(this.panelIconUrlDark);
    }

    public VideoPanelSuffix() {
    }

    public final String getPanelIconUrl() {
        return this.panelIconUrl;
    }

    public final String getPanelIconUrlDark() {
        return this.panelIconUrlDark;
    }

    public final String getText() {
        return this.text;
    }

    public final void setPanelIconUrl(String str) {
        this.panelIconUrl = str;
    }

    public final void setPanelIconUrlDark(String str) {
        this.panelIconUrlDark = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public VideoPanelSuffix(Parcel parcel) {
        this.text = parcel.readString();
        this.panelIconUrl = parcel.readString();
        this.panelIconUrlDark = parcel.readString();
    }
}
