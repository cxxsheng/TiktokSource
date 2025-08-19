package com.ss.android.ugc.aweme.kiwi.view.viewpager;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.view.viewpager.QViewPager$SavedState;

/* loaded from: classes46.dex */
public class QViewPager$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<QViewPager$SavedState> CREATOR = new Parcelable.ClassLoaderCreator<QViewPager$SavedState>() { // from class: X.1EAv
        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new QViewPager$SavedState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            if (Build.VERSION.SDK_INT >= 24) {
                return new QViewPager$SavedState(parcel, null);
            }
            return new QViewPager$SavedState(parcel);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final QViewPager$SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (Build.VERSION.SDK_INT >= 24) {
                return new QViewPager$SavedState(parcel, classLoader);
            }
            return new QViewPager$SavedState(parcel);
        }
    };
    public int a;
    public int b;
    public Parcelable c;

    public QViewPager$SavedState(Parcel parcel) {
        super(parcel);
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readParcelable(null);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeParcelable(this.c, i);
    }

    public QViewPager$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readParcelable(classLoader);
    }
}
