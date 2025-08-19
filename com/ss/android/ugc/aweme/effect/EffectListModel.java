package com.ss.android.ugc.aweme.effect;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.effect.EffectListModel;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class EffectListModel implements Parcelable {
    public static final Parcelable.Creator<EffectListModel> CREATOR = new Parcelable.Creator<EffectListModel>() { // from class: X.0Td5
        @Override // android.os.Parcelable.Creator
        public final EffectListModel[] newArray(int i) {
            return new EffectListModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EffectListModel createFromParcel(Parcel parcel) {
            return new EffectListModel(parcel);
        }
    };
    public ArrayList<EffectPointModel> mEffectPointModels;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public EffectListModel() {
    }

    public final ArrayList<EffectPointModel> LIZ() {
        ArrayList<EffectPointModel> arrayList = this.mEffectPointModels;
        if (arrayList == null) {
            return new ArrayList<>();
        }
        return arrayList;
    }

    public final void LIZIZ(ArrayList<EffectPointModel> arrayList) {
        this.mEffectPointModels = arrayList;
    }

    public EffectListModel(Parcel parcel) {
        ArrayList<EffectPointModel> arrayList = new ArrayList<>();
        this.mEffectPointModels = arrayList;
        parcel.readList(arrayList, EffectPointModel.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.mEffectPointModels);
    }
}
