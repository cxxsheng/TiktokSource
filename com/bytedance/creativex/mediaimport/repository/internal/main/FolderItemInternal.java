package com.bytedance.creativex.mediaimport.repository.internal.main;

import X.InterfaceC546960LQl;
import X.InterfaceC567750M8k;
import X.InterfaceC568000M9j;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import com.bytedance.creativex.mediaimport.repository.internal.main.FolderItemInternal;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FolderItemInternal implements IFolderItem {
    public static final Parcelable.Creator<FolderItemInternal> CREATOR = new Parcelable.Creator<FolderItemInternal>() { // from class: X.0M8i
        @Override // android.os.Parcelable.Creator
        public final FolderItemInternal[] newArray(int i) {
            return new FolderItemInternal[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FolderItemInternal createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FolderItemInternal(parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;
    public final List<InterfaceC568000M9j> c;
    public final Map<InterfaceC546960LQl, CategoryItemInternal> d;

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

    @Override // com.bytedance.creativex.mediaimport.repository.api.IFolderItem
    public final String getId() {
        return this.b;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IFolderItem
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IFolderItem
    public final int getSize() {
        return ((ArrayList) this.c).size();
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FolderItemInternal(name='");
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
        if (!(obj instanceof IFolderItem)) {
            return false;
        }
        IFolderItem iFolderItem = (IFolderItem) obj;
        if (Intrinsics.areEqual(this.a, iFolderItem.getName()) && Intrinsics.areEqual(this.b, iFolderItem.getId())) {
            return true;
        }
        return false;
    }

    public FolderItemInternal(String name, String id) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id, "id");
        this.a = name;
        this.b = id;
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IFolderItem
    public final List<IGroupItem> B4(InterfaceC546960LQl interfaceC546960LQl, Class<? extends InterfaceC567750M8k> cls) {
        CategoryItemInternal categoryItemInternal;
        Map mapEmptyMap;
        Collection collectionValues;
        List<IGroupItem> list;
        if ((interfaceC546960LQl != null && (categoryItemInternal = (CategoryItemInternal) ((LinkedHashMap) this.d).get(interfaceC546960LQl)) != null) || (categoryItemInternal = (CategoryItemInternal) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) this.d).values())) != null) {
            if (((cls == null || ((mapEmptyMap = (Map) ((LinkedHashMap) categoryItemInternal.c).get(cls)) == null && (mapEmptyMap = MapsKt__MapsKt.emptyMap()) == null)) && (mapEmptyMap = (Map) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) categoryItemInternal.c).values())) == null) || (collectionValues = mapEmptyMap.values()) == null || (list = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
                List<IGroupItem> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (listEmptyList != null) {
                    return listEmptyList;
                }
            } else {
                return list;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
