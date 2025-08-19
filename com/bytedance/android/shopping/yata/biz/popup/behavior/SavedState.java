package com.bytedance.android.shopping.yata.biz.popup.behavior;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.bytedance.android.shopping.yata.biz.popup.behavior.SavedState;

/* loaded from: classes46.dex */
public class SavedState extends AbsSavedState {
    public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EBM
        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new SavedState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new SavedState(parcel);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new SavedState(parcel);
        }
    };
    public final int a;

    public SavedState(Parcel parcel) {
        super(parcel);
        this.a = parcel.readInt();
    }

    public SavedState(Parcelable parcelable, int i) {
        super(parcelable);
        this.a = i;
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
    }
}
