package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SpliceLabel implements Serializable, Parcelable {
    public static final Parcelable.Creator<SpliceLabel> CREATOR = new C445510HSg(SpliceLabel.class);

    @SerializedName("background_image")
    public final LiveImageModel background;

    @SerializedName("icon_image")
    public final LiveImageModel icon;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    public final SpliceLabel copy(String str, String str2, LiveImageModel liveImageModel, LiveImageModel liveImageModel2) {
        return new SpliceLabel(str, str2, liveImageModel, liveImageModel2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpliceLabel)) {
            return false;
        }
        SpliceLabel spliceLabel = (SpliceLabel) obj;
        return Intrinsics.areEqual(this.text, spliceLabel.text) && Intrinsics.areEqual(this.textColor, spliceLabel.textColor) && Intrinsics.areEqual(this.background, spliceLabel.background) && Intrinsics.areEqual(this.icon, spliceLabel.icon);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LiveImageModel liveImageModel = this.background;
        int iHashCode3 = (iHashCode2 + (liveImageModel == null ? 0 : liveImageModel.hashCode())) * 31;
        LiveImageModel liveImageModel2 = this.icon;
        return iHashCode3 + (liveImageModel2 != null ? liveImageModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpliceLabel(text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.textColor);
        parcel.writeParcelable(this.background, i);
        parcel.writeParcelable(this.icon, i);
    }

    public final LiveImageModel getBackground() {
        return this.background;
    }

    public final LiveImageModel getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public SpliceLabel() {
        this("", "", null, null);
    }

    public SpliceLabel(Parcel parcel) {
        this("", "", null, null);
        this.text = parcel.readString();
        this.textColor = parcel.readString();
        this.background = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.icon = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
    }

    public SpliceLabel(String str, String str2, LiveImageModel liveImageModel, LiveImageModel liveImageModel2) {
        this.text = str;
        this.textColor = str2;
        this.background = liveImageModel;
        this.icon = liveImageModel2;
    }
}
