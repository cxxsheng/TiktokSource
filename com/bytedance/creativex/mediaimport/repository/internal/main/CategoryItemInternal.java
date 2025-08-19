package com.bytedance.creativex.mediaimport.repository.internal.main;

import X.C567780M8n;
import X.InterfaceC546960LQl;
import X.InterfaceC567750M8k;
import X.InterfaceC568000M9j;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.mediaimport.repository.api.ICategoryItem;
import com.bytedance.creativex.mediaimport.repository.internal.main.CategoryItemInternal;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CategoryItemInternal implements ICategoryItem {
    public static final Parcelable.Creator<CategoryItemInternal> CREATOR = new Parcelable.Creator<CategoryItemInternal>() { // from class: X.0M8g
        @Override // android.os.Parcelable.Creator
        public final CategoryItemInternal[] newArray(int i) {
            return new CategoryItemInternal[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CategoryItemInternal createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CategoryItemInternal(parcel.readString(), (InterfaceC546960LQl) parcel.readValue(CategoryItemInternal.class.getClassLoader()));
        }
    };
    public final String a;
    public final InterfaceC546960LQl b;
    public final Map<Class<? extends InterfaceC567750M8k>, Map<C567780M8n, GroupItemInternal>> c;
    public final List<InterfaceC568000M9j> d;
    public List<? extends InterfaceC568000M9j> e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeValue(this.b);
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.ICategoryItem
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryItemInternal(name='");
        sb.append(this.a);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ICategoryItem) && Intrinsics.areEqual(this.a, ((ICategoryItem) obj).getName())) {
            return true;
        }
        return false;
    }

    public CategoryItemInternal(String name, InterfaceC546960LQl categoryType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        this.a = name;
        this.b = categoryType;
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        this.e = CollectionsKt__CollectionsKt.emptyList();
    }
}
