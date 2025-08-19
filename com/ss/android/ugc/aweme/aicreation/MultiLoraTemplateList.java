package com.ss.android.ugc.aweme.aicreation;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateList;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MultiLoraTemplateList implements Parcelable {
    public static final Parcelable.Creator<MultiLoraTemplateList> CREATOR = new Parcelable.Creator<MultiLoraTemplateList>() { // from class: X.0GM3
        @Override // android.os.Parcelable.Creator
        public final MultiLoraTemplateList[] newArray(int i) {
            return new MultiLoraTemplateList[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MultiLoraTemplateList createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(MultiLoraTemplateItem.CREATOR.createFromParcel(parcel));
            }
            return new MultiLoraTemplateList(arrayList, parcel.readInt(), parcel.readInt());
        }
    };
    public final List<MultiLoraTemplateItem> a;
    public final int b;
    public final int c;

    public final Object[] LIZ() {
        return new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MultiLoraTemplateList) {
            return CheckNpe.checkEqual(((MultiLoraTemplateList) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiLoraTemplateList:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<MultiLoraTemplateItem> list = this.a;
        dest.writeInt(list.size());
        Iterator<MultiLoraTemplateItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
        dest.writeInt(this.b);
        dest.writeInt(this.c);
    }

    public MultiLoraTemplateList(List<MultiLoraTemplateItem> list, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = list;
        this.b = i;
        this.c = i2;
    }
}
