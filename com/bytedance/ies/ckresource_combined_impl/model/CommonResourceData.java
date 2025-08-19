package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CommonResourceData;
import com.bytedance.ies.ckresource_combined_impl.model.CommonResourceItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CommonResourceData implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgQ
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            Boolean boolValueOf = null;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                while (i != 0) {
                    arrayList.add(CommonResourceItem.CREATOR.createFromParcel(parcel));
                    i--;
                }
            } else {
                arrayList = null;
            }
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new CommonResourceData(string, arrayListCreateStringArrayList, arrayList, boolValueOf);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CommonResourceData[i];
        }
    };
    public List<CommonResourceItem> item_list;
    public Boolean updated;
    public List<String> url_prefix;
    public String version;

    private Object[] getObjects() {
        return new Object[]{this.version, this.url_prefix, this.item_list, this.updated};
    }

    public final CommonResourceData copy(String str, List<String> list, List<CommonResourceItem> list2, Boolean bool) {
        return new CommonResourceData(str, list, list2, bool);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonResourceData) {
            return CheckNpe.checkEqual(((CommonResourceData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonResourceData:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.version);
        parcel.writeStringList(this.url_prefix);
        List<CommonResourceItem> list = this.item_list;
        if (list != null) {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<CommonResourceItem> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, 0);
            }
        } else {
            parcel.writeInt(0);
        }
        Boolean bool = this.updated;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final List<CommonResourceItem> getItem_list() {
        return this.item_list;
    }

    public final Boolean getUpdated() {
        return this.updated;
    }

    public final List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setItem_list(List<CommonResourceItem> list) {
        this.item_list = list;
    }

    public final void setUpdated(Boolean bool) {
        this.updated = bool;
    }

    public final void setUrl_prefix(List<String> list) {
        this.url_prefix = list;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public CommonResourceData(String str, List<String> list, List<CommonResourceItem> list2, Boolean bool) {
        this.version = str;
        this.url_prefix = list;
        this.item_list = list2;
        this.updated = bool;
    }
}
