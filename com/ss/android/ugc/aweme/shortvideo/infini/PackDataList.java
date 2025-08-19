package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C767340Twf;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PackDataList extends CopyOnWriteArrayList<InfiniPackData> implements Parcelable {
    public static final C767340Twf CREATOR = new Parcelable.Creator<PackDataList>() { // from class: X.0Twf
        @Override // android.os.Parcelable.Creator
        public final PackDataList[] newArray(int i) {
            return new PackDataList[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PackDataList createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PackDataList(parcel);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PackDataList() {
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(InfiniPackData infiniPackData) {
        return super.contains((Object) infiniPackData);
    }

    public /* bridge */ int indexOf(InfiniPackData infiniPackData) {
        return super.indexOf((Object) infiniPackData);
    }

    public /* bridge */ int lastIndexOf(InfiniPackData infiniPackData) {
        return super.lastIndexOf((Object) infiniPackData);
    }

    public /* bridge */ boolean remove(InfiniPackData infiniPackData) {
        return super.remove((Object) infiniPackData);
    }

    public /* bridge */ InfiniPackData removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj != null && !(obj instanceof InfiniPackData)) {
            return false;
        }
        return contains((InfiniPackData) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj != null && !(obj instanceof InfiniPackData)) {
            return -1;
        }
        return indexOf((InfiniPackData) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj != null && !(obj instanceof InfiniPackData)) {
            return -1;
        }
        return lastIndexOf((InfiniPackData) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ InfiniPackData remove(int i) {
        return removeAt(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PackDataList(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i = parcel.readInt();
        ClassLoader classLoader = InfiniPackData.class.getClassLoader();
        for (int i2 = 0; i2 < i; i2++) {
            add(parcel.readParcelable(classLoader));
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj != null && !(obj instanceof InfiniPackData)) {
            return false;
        }
        return remove((InfiniPackData) obj);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(size());
        Iterator<InfiniPackData> it = iterator();
        while (it.hasNext()) {
            parcel.writeParcelable(it.next(), i);
        }
    }
}
