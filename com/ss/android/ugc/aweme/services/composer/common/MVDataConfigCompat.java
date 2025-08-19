package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class MVDataConfigCompat extends MVDataConfig {
    public static final Parcelable.Creator<MVDataConfigCompat> CREATOR = new Creator();

    @SerializedName("album_prev_page")
    public String albumPrevPage;
    public Map<String, ? extends Object> commenParams;
    public Map<String, ? extends Object> featuresParams;

    @SerializedName("from_mv_source")
    public PixelPlasticEnterFrom fromMvSource;

    @SerializedName("mv_detail_type")
    public String mvDetailType;

    @SerializedName("mv_source")
    public PixelPlasticEnterFrom mvSource;

    public static final class Creator implements Parcelable.Creator<MVDataConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MVDataConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new MVDataConfigCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MVDataConfigCompat[] newArray(int i) {
            return new MVDataConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.MVDataConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getAlbumPrevPage() {
        return this.albumPrevPage;
    }

    public final Map<String, Object> getCommenParams() {
        return this.commenParams;
    }

    public final Map<String, Object> getFeaturesParams() {
        return this.featuresParams;
    }

    public final PixelPlasticEnterFrom getFromMvSource() {
        return this.fromMvSource;
    }

    public final String getMvDetailType() {
        return this.mvDetailType;
    }

    public final PixelPlasticEnterFrom getMvSource() {
        return this.mvSource;
    }

    public MVDataConfigCompat() {
        super(null, null, null, new ArrayList(), null, null);
    }

    public final void setAlbumPrevPage(String str) {
        this.albumPrevPage = str;
    }

    public final void setCommenParams(Map<String, ? extends Object> map) {
        this.commenParams = map;
    }

    public final void setFeaturesParams(Map<String, ? extends Object> map) {
        this.featuresParams = map;
    }

    public final void setFromMvSource(PixelPlasticEnterFrom pixelPlasticEnterFrom) {
        this.fromMvSource = pixelPlasticEnterFrom;
    }

    public final void setMvDetailType(String str) {
        this.mvDetailType = str;
    }

    public final void setMvSource(PixelPlasticEnterFrom pixelPlasticEnterFrom) {
        this.mvSource = pixelPlasticEnterFrom;
    }
}
