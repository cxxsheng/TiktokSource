package com.ss.android.ugc.aweme.kiwi.view.recyclerview;

import X.AbstractC2397271ImA;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;
import com.ss.android.ugc.aweme.kiwi.view.recyclerview.QRecyclerView$SavedState;

/* loaded from: classes46.dex */
public class QRecyclerView$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<QRecyclerView$SavedState> CREATOR = new Parcelable.ClassLoaderCreator<QRecyclerView$SavedState>() { // from class: X.1EKd
        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new QRecyclerView$SavedState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new QRecyclerView$SavedState(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final QRecyclerView$SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new QRecyclerView$SavedState(parcel, classLoader);
        }
    };
    public Parcelable a;

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.a, 0);
    }

    public QRecyclerView$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.a = parcel.readParcelable(classLoader == null ? AbstractC2397271ImA.class.getClassLoader() : classLoader);
    }
}
