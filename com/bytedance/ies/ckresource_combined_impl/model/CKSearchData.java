package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKSearchData;
import com.bytedance.ies.ckresource_combined_impl.model.Extra;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKSearchData implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgU
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Boolean boolValueOf;
            Boolean boolValueOf2 = null;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                while (i != 0) {
                    arrayList.add(CKGenericTemplateModel.CREATOR.createFromParcel(parcel));
                    i--;
                }
            } else {
                arrayList = null;
            }
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            } else {
                boolValueOf = null;
            }
            Integer numValueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            Integer numValueOf2 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            String string = parcel.readString();
            String string2 = parcel.readString();
            Extra extra = parcel.readInt() != 0 ? (Extra) Extra.CREATOR.createFromParcel(parcel) : null;
            if (parcel.readInt() != 0) {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new CKSearchData(arrayList, boolValueOf, numValueOf, numValueOf2, string, string2, extra, boolValueOf2);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKSearchData[i];
        }
    };
    public Integer cursor;
    public Extra extra;
    public Boolean fallback;
    public Boolean has_more;
    public String search_id;
    public String search_tips;
    public Integer sorting_position;
    public List<CKGenericTemplateModel> templates;

    private Object[] getObjects() {
        return new Object[]{this.templates, this.has_more, this.cursor, this.sorting_position, this.search_tips, this.search_id, this.extra, this.fallback};
    }

    public final CKSearchData copy(List<CKGenericTemplateModel> list, Boolean bool, Integer num, Integer num2, String str, String str2, Extra extra, Boolean bool2) {
        return new CKSearchData(list, bool, num, num2, str, str2, extra, bool2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKSearchData) {
            return CheckNpe.checkEqual(((CKSearchData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKSearchData:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List<CKGenericTemplateModel> list = this.templates;
        if (list != null) {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<CKGenericTemplateModel> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, 0);
            }
        } else {
            parcel.writeInt(0);
        }
        Boolean bool = this.has_more;
        if (bool != null) {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else {
            parcel.writeInt(0);
        }
        Integer num = this.cursor;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num2 = this.sorting_position;
        if (num2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.search_tips);
        parcel.writeString(this.search_id);
        Extra extra = this.extra;
        if (extra != null) {
            parcel.writeInt(1);
            extra.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        Boolean bool2 = this.fallback;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final Integer getCursor() {
        return this.cursor;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final Boolean getFallback() {
        return this.fallback;
    }

    public final Boolean getHas_more() {
        return this.has_more;
    }

    public final String getSearch_id() {
        return this.search_id;
    }

    public final String getSearch_tips() {
        return this.search_tips;
    }

    public final Integer getSorting_position() {
        return this.sorting_position;
    }

    public final List<CKGenericTemplateModel> getTemplates() {
        return this.templates;
    }

    public CKSearchData() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setCursor(Integer num) {
        this.cursor = num;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public final void setFallback(Boolean bool) {
        this.fallback = bool;
    }

    public final void setHas_more(Boolean bool) {
        this.has_more = bool;
    }

    public final void setSearch_id(String str) {
        this.search_id = str;
    }

    public final void setSearch_tips(String str) {
        this.search_tips = str;
    }

    public final void setSorting_position(Integer num) {
        this.sorting_position = num;
    }

    public final void setTemplates(List<CKGenericTemplateModel> list) {
        this.templates = list;
    }

    public CKSearchData(List<CKGenericTemplateModel> list, Boolean bool, Integer num, Integer num2, String str, String str2, Extra extra, Boolean bool2) {
        this.templates = list;
        this.has_more = bool;
        this.cursor = num;
        this.sorting_position = num2;
        this.search_tips = str;
        this.search_id = str2;
        this.extra = extra;
        this.fallback = bool2;
    }
}
