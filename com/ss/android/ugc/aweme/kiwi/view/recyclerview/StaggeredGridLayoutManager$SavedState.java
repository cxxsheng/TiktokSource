package com.ss.android.ugc.aweme.kiwi.view.recyclerview;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.kiwi.view.recyclerview.StaggeredGridLayoutManager$SavedState;
import java.util.List;

/* loaded from: classes46.dex */
public class StaggeredGridLayoutManager$SavedState implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$SavedState> CREATOR = new Parcelable.Creator<StaggeredGridLayoutManager$SavedState>() { // from class: X.1DjS
        @Override // android.os.Parcelable.Creator
        public final StaggeredGridLayoutManager$SavedState[] newArray(int i) {
            return new StaggeredGridLayoutManager$SavedState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StaggeredGridLayoutManager$SavedState createFromParcel(Parcel parcel) {
            return new StaggeredGridLayoutManager$SavedState(parcel);
        }
    };
    public final int a;
    public final int b;
    public final int c;
    public final int[] d;
    public final int e;
    public final int[] f;
    public final List<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public StaggeredGridLayoutManager$SavedState() {
    }

    public StaggeredGridLayoutManager$SavedState(Parcel parcel) {
        boolean z;
        boolean z2;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        int i = parcel.readInt();
        this.c = i;
        if (i > 0) {
            int[] iArr = new int[i];
            this.d = iArr;
            parcel.readIntArray(iArr);
        }
        int i2 = parcel.readInt();
        this.e = i2;
        if (i2 > 0) {
            int[] iArr2 = new int[i2];
            this.f = iArr2;
            parcel.readIntArray(iArr2);
        }
        if (parcel.readInt() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (parcel.readInt() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.i = z2;
        this.j = parcel.readInt() == 1;
        this.g = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        if (this.c > 0) {
            parcel.writeIntArray(this.d);
        }
        parcel.writeInt(this.e);
        if (this.e > 0) {
            parcel.writeIntArray(this.f);
        }
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeList(this.g);
    }
}
