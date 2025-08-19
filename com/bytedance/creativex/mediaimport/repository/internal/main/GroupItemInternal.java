package com.bytedance.creativex.mediaimport.repository.internal.main;

import X.InterfaceC568000M9j;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import com.bytedance.creativex.mediaimport.repository.internal.main.GroupItemInternal;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupItemInternal implements IGroupItem {
    public static final Parcelable.Creator<GroupItemInternal> CREATOR = new Parcelable.Creator<GroupItemInternal>() { // from class: X.0M8j
        @Override // android.os.Parcelable.Creator
        public final GroupItemInternal[] newArray(int i) {
            return new GroupItemInternal[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GroupItemInternal createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GroupItemInternal(parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;
    public final List<InterfaceC568000M9j> c;
    public List<? extends InterfaceC568000M9j> d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IGroupItem
    public final String getId() {
        return this.b;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IGroupItem
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IGroupItem
    public final List<InterfaceC568000M9j> nw() {
        return this.d;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupItemInternal(name='");
        sb.append(this.a);
        sb.append("', id='");
        sb.append(this.b);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IGroupItem)) {
            return false;
        }
        IGroupItem iGroupItem = (IGroupItem) obj;
        if (Intrinsics.areEqual(this.a, iGroupItem.getName()) && Intrinsics.areEqual(this.b, iGroupItem.getId())) {
            return true;
        }
        return false;
    }

    public GroupItemInternal(String name, String id) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id, "id");
        this.a = name;
        this.b = id;
        this.c = new ArrayList();
        this.d = CollectionsKt__CollectionsKt.emptyList();
    }
}
