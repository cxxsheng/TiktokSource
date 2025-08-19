package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.common.LocationInfoEntry;
import com.ss.ugc.aweme.common.StyleInfoEntry;
import com.ss.ugc.aweme.creative.CaptionModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class CaptionModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CaptionModel> CREATOR = new Parcelable.Creator<CaptionModel>() { // from class: X.0RwY
        @Override // android.os.Parcelable.Creator
        public final CaptionModel[] newArray(int i) {
            return new CaptionModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CaptionModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            StyleInfoEntry styleInfoEntry = (StyleInfoEntry) parcel.readParcelable(CaptionModel.class.getClassLoader());
            LocationInfoEntry locationInfoEntry = (LocationInfoEntry) parcel.readParcelable(CaptionModel.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            boolean z2 = false;
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(CaptionModel.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z2 = true;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            return new CaptionModel(numValueOf, styleInfoEntry, locationInfoEntry, arrayList, boolValueOf, boolValueOf2, parcel.readString());
        }
    };

    @SerializedName("captions")
    public List<TextModel> captions;

    @SerializedName("enable_mandarin_translation")
    public Boolean enableMandarinTranslation;

    @SerializedName("is_mandarin_translation")
    public Boolean isMandarinTranslation;

    @SerializedName("location_info")
    public LocationInfoEntry locationInfo;

    @SerializedName("style_info")
    public StyleInfoEntry styleInfo;

    @SerializedName("translation_language")
    public String translationLanguage;

    @SerializedName("type")
    public Integer type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.type;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeParcelable(this.styleInfo, i);
        dest.writeParcelable(this.locationInfo, i);
        List<TextModel> list = this.captions;
        dest.writeInt(list.size());
        Iterator<TextModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        Boolean bool = this.enableMandarinTranslation;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isMandarinTranslation;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.translationLanguage);
    }

    public final List<TextModel> getCaptions() {
        return this.captions;
    }

    public final Boolean getEnableMandarinTranslation() {
        return this.enableMandarinTranslation;
    }

    public final LocationInfoEntry getLocationInfo() {
        return this.locationInfo;
    }

    public final StyleInfoEntry getStyleInfo() {
        return this.styleInfo;
    }

    public final String getTranslationLanguage() {
        return this.translationLanguage;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Boolean isMandarinTranslation() {
        return this.isMandarinTranslation;
    }

    public CaptionModel() {
        this(null, null, null, new ArrayList(), null, null, null);
    }

    public final void setEnableMandarinTranslation(Boolean bool) {
        this.enableMandarinTranslation = bool;
    }

    public final void setLocationInfo(LocationInfoEntry locationInfoEntry) {
        this.locationInfo = locationInfoEntry;
    }

    public final void setMandarinTranslation(Boolean bool) {
        this.isMandarinTranslation = bool;
    }

    public final void setStyleInfo(StyleInfoEntry styleInfoEntry) {
        this.styleInfo = styleInfoEntry;
    }

    public final void setTranslationLanguage(String str) {
        this.translationLanguage = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setCaptions(List<TextModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.captions = list;
    }

    public CaptionModel(Integer num, StyleInfoEntry styleInfoEntry, LocationInfoEntry locationInfoEntry, List<TextModel> captions, Boolean bool, Boolean bool2, String str) {
        Intrinsics.checkNotNullParameter(captions, "captions");
        this.type = num;
        this.styleInfo = styleInfoEntry;
        this.locationInfo = locationInfoEntry;
        this.captions = captions;
        this.enableMandarinTranslation = bool;
        this.isMandarinTranslation = bool2;
        this.translationLanguage = str;
    }
}
