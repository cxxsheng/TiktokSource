package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class NearbyPoiCardRecommendText implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyPoiCardRecommendText> CREATOR = new C445510HSg(NearbyPoiCardRecommendText.class);
    public static final Companion Companion = new Companion();

    @SerializedName("text")
    public final String text;

    @SerializedName("text_type")
    public final int textType;

    public static final class Companion {
    }

    public final NearbyPoiCardRecommendText copy(int i, String str) {
        return new NearbyPoiCardRecommendText(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyPoiCardRecommendText)) {
            return false;
        }
        NearbyPoiCardRecommendText nearbyPoiCardRecommendText = (NearbyPoiCardRecommendText) obj;
        return this.textType == nearbyPoiCardRecommendText.textType && Intrinsics.areEqual(this.text, nearbyPoiCardRecommendText.text);
    }

    public int hashCode() {
        int i = this.textType * 31;
        String str = this.text;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPoiCardRecommendText(textType=");
        sb.append(this.textType);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.textType);
        parcel.writeString(this.text);
    }

    public final String getText() {
        return this.text;
    }

    public final int getTextType() {
        return this.textType;
    }

    public NearbyPoiCardRecommendText() {
        this(0, null);
    }

    public NearbyPoiCardRecommendText(Parcel parcel) {
        this(0, null);
        this.textType = parcel.readInt();
        this.text = parcel.readString();
    }

    public NearbyPoiCardRecommendText(int i, String str) {
        this.textType = i;
        this.text = str;
    }
}
