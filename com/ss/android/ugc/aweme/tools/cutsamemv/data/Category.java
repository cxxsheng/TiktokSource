package com.ss.android.ugc.aweme.tools.cutsamemv.data;

import X.C423260Gbx;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.Category;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Category implements Parcelable {
    public static final C423260Gbx CREATOR = new Parcelable.Creator<Category>() { // from class: X.0Gbx
        @Override // android.os.Parcelable.Creator
        public final Category[] newArray(int i) {
            return new Category[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Category createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Category(parcel);
        }
    };

    @SerializedName("category_id")
    public final int a;

    @SerializedName("category_name")
    public final String b;

    @SerializedName("category_type")
    public final int c;

    @SerializedName("default_selected")
    public final Boolean d;

    @SerializedName("is_choose_template")
    public final Boolean e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Category(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", isSelected=");
        sb.append(this.d);
        sb.append(", isChooseTemplate=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.b;
    }

    public Category() {
        this(-1, "no_set", -1, Boolean.FALSE, Boolean.FALSE);
    }

    public final int hashCode() {
        String str = this.b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Category(Parcel parcel) {
        boolean z;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i = parcel.readInt();
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        int i2 = parcel.readInt();
        if (parcel.readInt() != 0) {
            z = true;
        } else {
            z = false;
        }
        this(i, string, i2, Boolean.valueOf(z), Boolean.FALSE);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Category)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        Category category = (Category) obj;
        if (this.a != category.a || !Intrinsics.areEqual(this.b, category.b) || this.c != category.c) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeString(this.b);
        dest.writeInt(this.c);
        dest.writeInt(Intrinsics.areEqual(this.d, Boolean.TRUE) ? 1 : 0);
    }

    public Category(int i, String str, int i2, Boolean bool, Boolean bool2) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = bool;
        this.e = bool2;
    }
}
