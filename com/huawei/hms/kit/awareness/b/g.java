package com.huawei.hms.kit.awareness.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.status.TimeCategories;
import java.util.Collections;

/* loaded from: classes43.dex */
public final class g implements Parcelable, TimeCategories {
    public static final Parcelable.Creator<g> CREATOR = new Parcelable.Creator<g>() { // from class: com.huawei.hms.kit.awareness.b.g.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            int i = parcel.readInt();
            if (i < 0 || i > 10) {
                return new g(new int[0]);
            }
            int[] iArr = new int[i];
            parcel.readIntArray(iArr);
            return new g(iArr);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i) {
            return new g[i];
        }
    };
    public final int[] a;

    public g(int[] iArr) {
        this.a = (int[]) iArr.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.status.TimeCategories
    public int[] getTimeCategories() {
        return (int[]) this.a.clone();
    }

    @Override // com.huawei.hms.kit.awareness.status.TimeCategories
    public boolean isTimeCategory(int i) {
        for (int i2 : this.a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.a.length > 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("timeIntervalArray.length is bigger than INVALID_ARR_LENGTH: ");
            sb.append(Collections.singletonList(this.a));
            com.huawei.hms.kit.awareness.b.a.c.c("TimeCategoriesImpl", StringBuilderCache.release(sb), new Object[0]);
        }
        parcel.writeInt(this.a.length);
        parcel.writeIntArray(this.a);
    }
}
