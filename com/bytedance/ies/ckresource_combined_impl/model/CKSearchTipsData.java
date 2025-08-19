package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKSearchTipsData;
import com.bytedance.ies.ckresource_combined_impl.model.SearchItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKSearchTipsData implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgR
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                while (i != 0) {
                    arrayList.add(SearchItem.CREATOR.createFromParcel(parcel));
                    i--;
                }
            } else {
                arrayList = null;
            }
            return new CKSearchTipsData(arrayList, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKSearchTipsData[i];
        }
    };
    public String impr_id;
    public String search_tips;
    public List<SearchItem> words;

    private Object[] getObjects() {
        return new Object[]{this.words, this.search_tips, this.impr_id};
    }

    public final CKSearchTipsData copy(List<SearchItem> list, String str, String str2) {
        return new CKSearchTipsData(list, str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKSearchTipsData) {
            return CheckNpe.checkEqual(((CKSearchTipsData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKSearchTipsData:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List<SearchItem> list = this.words;
        if (list != null) {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<SearchItem> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, 0);
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.search_tips);
        parcel.writeString(this.impr_id);
    }

    public final String getImpr_id() {
        return this.impr_id;
    }

    public final String getSearch_tips() {
        return this.search_tips;
    }

    public final List<SearchItem> getWords() {
        return this.words;
    }

    public CKSearchTipsData() {
        this(null, null, null);
    }

    public final void setImpr_id(String str) {
        this.impr_id = str;
    }

    public final void setSearch_tips(String str) {
        this.search_tips = str;
    }

    public final void setWords(List<SearchItem> list) {
        this.words = list;
    }

    public CKSearchTipsData(List<SearchItem> list, String str, String str2) {
        this.words = list;
        this.search_tips = str;
        this.impr_id = str2;
    }
}
