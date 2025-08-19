package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.PoiStickerConfig;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class PoiStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<PoiStickerConfig> CREATOR = new Parcelable.Creator<PoiStickerConfig>() { // from class: X.0LAD
        @Override // android.os.Parcelable.Creator
        public final PoiStickerConfig[] newArray(int i) {
            return new PoiStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PoiStickerConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PoiStickerConfig((BasicConfig) parcel.readParcelable(PoiStickerConfig.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }
    };

    @SerializedName("basic")
    public BasicConfig basic;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("style_effect_ids")
    public List<String> styleEffectIds;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeString(this.poiId);
        dest.writeString(this.poiName);
        dest.writeStringList(this.styleEffectIds);
    }

    public final BasicConfig getBasic() {
        return this.basic;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final List<String> getStyleEffectIds() {
        return this.styleEffectIds;
    }

    public final void setBasic(BasicConfig basicConfig) {
        Intrinsics.checkNotNullParameter(basicConfig, "<set-?>");
        this.basic = basicConfig;
    }

    public final void setPoiId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiName = str;
    }

    public final void setStyleEffectIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.styleEffectIds = list;
    }

    public PoiStickerConfig(BasicConfig basic, String poiId, String poiName, List<String> styleEffectIds) {
        Intrinsics.checkNotNullParameter(basic, "basic");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(poiName, "poiName");
        Intrinsics.checkNotNullParameter(styleEffectIds, "styleEffectIds");
        this.basic = basic;
        this.poiId = poiId;
        this.poiName = poiName;
        this.styleEffectIds = styleEffectIds;
    }
}
