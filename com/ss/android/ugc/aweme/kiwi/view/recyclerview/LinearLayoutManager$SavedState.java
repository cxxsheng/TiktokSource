package com.ss.android.ugc.aweme.kiwi.view.recyclerview;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.kiwi.view.recyclerview.LinearLayoutManager$SavedState;

/* loaded from: classes46.dex */
public class LinearLayoutManager$SavedState implements Parcelable {
    public static final Parcelable.Creator<LinearLayoutManager$SavedState> CREATOR = new Parcelable.Creator<LinearLayoutManager$SavedState>() { // from class: X.1Dig
        @Override // android.os.Parcelable.Creator
        public final LinearLayoutManager$SavedState[] newArray(int i) {
            return new LinearLayoutManager$SavedState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LinearLayoutManager$SavedState createFromParcel(Parcel parcel) {
            return new LinearLayoutManager$SavedState(parcel);
        }
    };
    public final int a;
    public final int b;
    public final boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public LinearLayoutManager$SavedState() {
    }

    public LinearLayoutManager$SavedState(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c ? 1 : 0);
    }
}
