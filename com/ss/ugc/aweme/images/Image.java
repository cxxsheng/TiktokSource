package com.ss.ugc.aweme.images;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.filter.FilterConfig;
import com.ss.ugc.aweme.images.Image;
import com.ss.ugc.aweme.sticker.StickersConfig;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Image implements Parcelable, Serializable {
    public static final Parcelable.Creator<Image> CREATOR = new Parcelable.Creator<Image>() { // from class: X.0L7K
        @Override // android.os.Parcelable.Creator
        public final Image[] newArray(int i) {
            return new Image[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Image createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Image(parcel.readString(), (StickersConfig) parcel.readParcelable(Image.class.getClassLoader()), (FilterConfig) parcel.readParcelable(Image.class.getClassLoader()), parcel.readString());
        }
    };

    @SerializedName("filter_config")
    public FilterConfig filterConfig;

    @SerializedName("originPath")
    public String originpath;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("sticker_config")
    public StickersConfig stickerConfig;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.path);
        dest.writeParcelable(this.stickerConfig, i);
        dest.writeParcelable(this.filterConfig, i);
        dest.writeString(this.originpath);
    }

    public final FilterConfig getFilterConfig() {
        return this.filterConfig;
    }

    public final String getOriginpath() {
        return this.originpath;
    }

    public final String getPath() {
        return this.path;
    }

    public final StickersConfig getStickerConfig() {
        return this.stickerConfig;
    }

    public Image() {
        this("", null, null, null);
    }

    public final void setFilterConfig(FilterConfig filterConfig) {
        this.filterConfig = filterConfig;
    }

    public final void setOriginpath(String str) {
        this.originpath = str;
    }

    public final void setStickerConfig(StickersConfig stickersConfig) {
        this.stickerConfig = stickersConfig;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public Image(String path, StickersConfig stickersConfig, FilterConfig filterConfig, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.stickerConfig = stickersConfig;
        this.filterConfig = filterConfig;
        this.originpath = str;
    }
}
