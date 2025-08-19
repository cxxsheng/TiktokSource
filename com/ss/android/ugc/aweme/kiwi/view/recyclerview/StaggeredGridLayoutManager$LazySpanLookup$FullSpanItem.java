package com.ss.android.ugc.aweme.kiwi.view.recyclerview;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.view.recyclerview.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
import java.util.Arrays;

/* loaded from: classes46.dex */
public class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem>() { // from class: X.1DjT
        @Override // android.os.Parcelable.Creator
        public final StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[] newArray(int i) {
            return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem createFromParcel(Parcel parcel) {
            return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem(parcel);
        }
    };
    public final int a;
    public final int b;
    public final int[] c;
    public final boolean d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullSpanItem{mPosition=");
        sb.append(this.a);
        sb.append(", mGapDir=");
        sb.append(this.b);
        sb.append(", mHasUnwantedGapAfter=");
        sb.append(this.d);
        sb.append(", mGapPerSpan=");
        sb.append(Arrays.toString(this.c));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.d = parcel.readInt() == 1;
        int i = parcel.readInt();
        if (i > 0) {
            int[] iArr = new int[i];
            this.c = iArr;
            parcel.readIntArray(iArr);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.d ? 1 : 0);
        int[] iArr = this.c;
        if (iArr != null && iArr.length > 0) {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.c);
        } else {
            parcel.writeInt(0);
        }
    }
}
