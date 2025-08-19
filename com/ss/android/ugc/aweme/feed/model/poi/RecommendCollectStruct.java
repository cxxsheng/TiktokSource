package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecommendCollectStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<RecommendCollectStruct> CREATOR = new C445510HSg(RecommendCollectStruct.class);

    @SerializedName("expose_seconds")
    public Long exposeSeconds;

    @SerializedName("icon_url")
    public UrlModel icon;

    @SerializedName("text")
    public String text;

    public final RecommendCollectStruct copy(UrlModel urlModel, String str, Long l) {
        return new RecommendCollectStruct(urlModel, str, l);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendCollectStruct)) {
            return false;
        }
        RecommendCollectStruct recommendCollectStruct = (RecommendCollectStruct) obj;
        return Intrinsics.areEqual(this.icon, recommendCollectStruct.icon) && Intrinsics.areEqual(this.text, recommendCollectStruct.text) && Intrinsics.areEqual(this.exposeSeconds, recommendCollectStruct.exposeSeconds);
    }

    public int hashCode() {
        UrlModel urlModel = this.icon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.exposeSeconds;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendCollectStruct(icon=");
        sb.append(this.icon);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", exposeSeconds=");
        sb.append(this.exposeSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.text);
        if (this.exposeSeconds == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.exposeSeconds.longValue());
        }
    }

    public final Long getExposeSeconds() {
        return this.exposeSeconds;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    public RecommendCollectStruct() {
        this(null, null, null);
    }

    public final void setExposeSeconds(Long l) {
        this.exposeSeconds = l;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public RecommendCollectStruct(Parcel parcel) {
        Long lValueOf;
        this(null, null, null);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.text = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.exposeSeconds = lValueOf;
    }

    public RecommendCollectStruct(UrlModel urlModel, String str, Long l) {
        this.icon = urlModel;
        this.text = str;
        this.exposeSeconds = l;
    }
}
