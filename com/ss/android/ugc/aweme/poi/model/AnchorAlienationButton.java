package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AnchorAlienationButton implements Serializable, Parcelable {
    public static final Parcelable.Creator<AnchorAlienationButton> CREATOR = new C445510HSg(AnchorAlienationButton.class);

    @SerializedName("icon")
    public final com.ss.android.ugc.aweme.share.command.UrlStruct icon;

    @SerializedName("poi_detail_modal_view")
    public final PoiDetailModalView modalView;

    @SerializedName("text")
    public final String text;

    public final AnchorAlienationButton copy(String str, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, PoiDetailModalView poiDetailModalView) {
        return new AnchorAlienationButton(str, urlStruct, poiDetailModalView);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorAlienationButton)) {
            return false;
        }
        AnchorAlienationButton anchorAlienationButton = (AnchorAlienationButton) obj;
        return Intrinsics.areEqual(this.text, anchorAlienationButton.text) && Intrinsics.areEqual(this.icon, anchorAlienationButton.icon) && Intrinsics.areEqual(this.modalView, anchorAlienationButton.modalView);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct = this.icon;
        int iHashCode2 = (iHashCode + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        PoiDetailModalView poiDetailModalView = this.modalView;
        return iHashCode2 + (poiDetailModalView != null ? poiDetailModalView.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorAlienationButton(text=");
        sb.append(this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", modalView=");
        sb.append(this.modalView);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeParcelable(this.icon, i);
        parcel.writeParcelable(this.modalView, i);
    }

    public final com.ss.android.ugc.aweme.share.command.UrlStruct getIcon() {
        return this.icon;
    }

    public final PoiDetailModalView getModalView() {
        return this.modalView;
    }

    public final String getText() {
        return this.text;
    }

    public AnchorAlienationButton() {
        this("", null, null);
    }

    public AnchorAlienationButton(Parcel parcel) {
        this("", null, null);
        this.text = parcel.readString();
        this.icon = (com.ss.android.ugc.aweme.share.command.UrlStruct) parcel.readParcelable(com.ss.android.ugc.aweme.share.command.UrlStruct.class.getClassLoader());
        this.modalView = (PoiDetailModalView) parcel.readParcelable(PoiDetailModalView.class.getClassLoader());
    }

    public AnchorAlienationButton(String str, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, PoiDetailModalView poiDetailModalView) {
        this.text = str;
        this.icon = urlStruct;
        this.modalView = poiDetailModalView;
    }
}
