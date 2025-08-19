package com.ss.android.ugc.aweme.im.sdk.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class AutoEmojiIntervene implements Serializable, Parcelable {
    public static final Parcelable.Creator<AutoEmojiIntervene> CREATOR = new C445510HSg(AutoEmojiIntervene.class);

    @SerializedName("cache_clear")
    public ClearCacheStrategy cacheClear;

    @SerializedName("checksum")
    public String checksum;

    @SerializedName("disable_cache")
    public boolean disableCache;

    @SerializedName("query_filter")
    public List<String> queryFilter;

    @SerializedName("sticker_id_filter")
    public List<String> stickerIdFilter;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.queryFilter);
        parcel.writeStringList(this.stickerIdFilter);
        parcel.writeString(this.checksum);
        parcel.writeByte(this.disableCache ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.cacheClear, i);
    }

    public AutoEmojiIntervene() {
    }

    public final ClearCacheStrategy getCacheClear() {
        return this.cacheClear;
    }

    public final String getChecksum() {
        return this.checksum;
    }

    public final boolean getDisableCache() {
        return this.disableCache;
    }

    public final List<String> getQueryFilter() {
        return this.queryFilter;
    }

    public final List<String> getStickerIdFilter() {
        return this.stickerIdFilter;
    }

    public final void setCacheClear(ClearCacheStrategy clearCacheStrategy) {
        this.cacheClear = clearCacheStrategy;
    }

    public final void setChecksum(String str) {
        this.checksum = str;
    }

    public final void setDisableCache(boolean z) {
        this.disableCache = z;
    }

    public final void setQueryFilter(List<String> list) {
        this.queryFilter = list;
    }

    public final void setStickerIdFilter(List<String> list) {
        this.stickerIdFilter = list;
    }

    public AutoEmojiIntervene(Parcel parcel) {
        boolean z;
        this.queryFilter = parcel.createStringArrayList();
        this.stickerIdFilter = parcel.createStringArrayList();
        this.checksum = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableCache = z;
        this.cacheClear = (ClearCacheStrategy) parcel.readParcelable(ClearCacheStrategy.class.getClassLoader());
    }
}
