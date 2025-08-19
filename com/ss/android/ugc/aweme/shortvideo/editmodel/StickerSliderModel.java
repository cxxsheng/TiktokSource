package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.editmodel.StickerSliderModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class StickerSliderModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<StickerSliderModel> CREATOR = new Parcelable.Creator<StickerSliderModel>() { // from class: X.0zyA
        @Override // android.os.Parcelable.Creator
        public final StickerSliderModel[] newArray(int i) {
            return new StickerSliderModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StickerSliderModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new StickerSliderModel();
        }
    };
    public String effectId;
    public Integer sliderFilterDefaultValue;
    public Integer sliderFilterValue;
    public Integer sliderMakeupDefaultValue;
    public Integer sliderMakeupValue;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final Integer getSliderFilterDefaultValue() {
        return this.sliderFilterDefaultValue;
    }

    public final Integer getSliderFilterValue() {
        return this.sliderFilterValue;
    }

    public final Integer getSliderMakeupDefaultValue() {
        return this.sliderMakeupDefaultValue;
    }

    public final Integer getSliderMakeupValue() {
        return this.sliderMakeupValue;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setSliderFilterDefaultValue(Integer num) {
        this.sliderFilterDefaultValue = num;
    }

    public final void setSliderFilterValue(Integer num) {
        this.sliderFilterValue = num;
    }

    public final void setSliderMakeupDefaultValue(Integer num) {
        this.sliderMakeupDefaultValue = num;
    }

    public final void setSliderMakeupValue(Integer num) {
        this.sliderMakeupValue = num;
    }
}
