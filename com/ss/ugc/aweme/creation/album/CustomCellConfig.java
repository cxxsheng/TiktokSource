package com.ss.ugc.aweme.creation.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.album.CustomCellConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CustomCellConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<CustomCellConfig> CREATOR = new Parcelable.Creator<CustomCellConfig>() { // from class: X.0Gf9
        @Override // android.os.Parcelable.Creator
        public final CustomCellConfig[] newArray(int i) {
            return new CustomCellConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CustomCellConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CustomCellConfig(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("custom_cell_image_url")
    public String customCellImageUrl;

    @SerializedName("custom_cell_schema")
    public String customCellSchema;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.customCellSchema);
        dest.writeString(this.customCellImageUrl);
    }

    public final String getCustomCellImageUrl() {
        return this.customCellImageUrl;
    }

    public final String getCustomCellSchema() {
        return this.customCellSchema;
    }

    public CustomCellConfig() {
        this(null, null);
    }

    public final void setCustomCellImageUrl(String str) {
        this.customCellImageUrl = str;
    }

    public final void setCustomCellSchema(String str) {
        this.customCellSchema = str;
    }

    public CustomCellConfig(String str, String str2) {
        this.customCellSchema = str;
        this.customCellImageUrl = str2;
    }
}
