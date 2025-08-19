package com.bytedance.android.livesdk.vs.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.vs.model.SearchPanelParam;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SearchPanelParam implements Parcelable {
    public static final Parcelable.Creator<SearchPanelParam> CREATOR = new Parcelable.Creator<SearchPanelParam>() { // from class: X.0s5v
        @Override // android.os.Parcelable.Creator
        public final SearchPanelParam[] newArray(int i) {
            return new SearchPanelParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SearchPanelParam createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(CollectionItem.CREATOR.createFromParcel(parcel));
                }
            }
            return new SearchPanelParam(i, arrayList);
        }
    };
    public final int a;
    public final List<CollectionItem> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchPanelParam)) {
            return false;
        }
        SearchPanelParam searchPanelParam = (SearchPanelParam) obj;
        return this.a == searchPanelParam.a && Intrinsics.areEqual(this.b, searchPanelParam.b);
    }

    public final int hashCode() {
        int i = this.a * 31;
        List<CollectionItem> list = this.b;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPanelParam(index=");
        sb.append(this.a);
        sb.append(", CollectionPreloadData=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        List<CollectionItem> list = this.b;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<CollectionItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public SearchPanelParam() {
        this(0, new ArrayList());
    }

    public SearchPanelParam(int i, List<CollectionItem> list) {
        this.a = i;
        this.b = list;
    }
}
