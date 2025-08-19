package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiAnchorStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiAnchorStruct> CREATOR = new C445510HSg(PoiAnchorStruct.class);

    @SerializedName("minor_tags")
    public final List<PoiAnchorContentStruct> minorTags;

    @SerializedName("primary_tags")
    public final List<PoiAnchorContentStruct> primaryTags;

    public final PoiAnchorStruct copy(List<PoiAnchorContentStruct> list, List<PoiAnchorContentStruct> list2) {
        return new PoiAnchorStruct(list, list2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAnchorStruct)) {
            return false;
        }
        PoiAnchorStruct poiAnchorStruct = (PoiAnchorStruct) obj;
        return Intrinsics.areEqual(this.primaryTags, poiAnchorStruct.primaryTags) && Intrinsics.areEqual(this.minorTags, poiAnchorStruct.minorTags);
    }

    public int hashCode() {
        List<PoiAnchorContentStruct> list = this.primaryTags;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PoiAnchorContentStruct> list2 = this.minorTags;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorStruct(primaryTags=");
        sb.append(this.primaryTags);
        sb.append(", minorTags=");
        sb.append(this.minorTags);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.primaryTags);
        parcel.writeTypedList(this.minorTags);
    }

    public final List<PoiAnchorContentStruct> getMinorTags() {
        return this.minorTags;
    }

    public final List<PoiAnchorContentStruct> getPrimaryTags() {
        return this.primaryTags;
    }

    public PoiAnchorStruct() {
        this(null, null);
    }

    public final String getMinorTagsString() {
        List<PoiAnchorContentStruct> list = this.minorTags;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((PoiAnchorContentStruct) it.next()).getType()));
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    public PoiAnchorStruct(Parcel parcel) {
        this(null, null);
        Parcelable.Creator<PoiAnchorContentStruct> creator = PoiAnchorContentStruct.CREATOR;
        this.primaryTags = parcel.createTypedArrayList(creator);
        this.minorTags = parcel.createTypedArrayList(creator);
    }

    public PoiAnchorStruct(List<PoiAnchorContentStruct> list, List<PoiAnchorContentStruct> list2) {
        this.primaryTags = list;
        this.minorTags = list2;
    }
}
