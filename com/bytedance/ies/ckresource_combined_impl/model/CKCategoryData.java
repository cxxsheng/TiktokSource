package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKCategoryData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CategoryInfo;
import com.bytedance.ies.ckresource_combined_impl.model.Extra;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKCategoryData implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgY
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            ArrayList arrayList;
            ArrayList arrayList2;
            Boolean boolValueOf2;
            long j = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            } else {
                boolValueOf = null;
            }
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
                int i2 = parcel.readInt();
                arrayList2 = new ArrayList(i2);
                while (i2 != 0) {
                    arrayList2.add(CategoryInfo.CREATOR.createFromParcel(parcel));
                    i2--;
                }
            } else {
                arrayList2 = null;
            }
            if (parcel.readInt() != 0) {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            } else {
                boolValueOf2 = null;
            }
            return new CKCategoryData(j, string, string2, boolValueOf, arrayList, arrayList2, boolValueOf2, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0 ? (Extra) Extra.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKCategoryData[i];
        }
    };
    public List<CategoryInfo> children_categories;
    public Integer cursor;
    public Extra extra;
    public Boolean has_more;
    public String icon_uri;
    public long id;
    public Boolean is_default;
    public String name;
    public Integer sorting_position;
    public List<CKGenericTemplateModel> templates;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.id), this.name, this.icon_uri, this.is_default, this.templates, this.children_categories, this.has_more, this.cursor, this.sorting_position, this.extra};
    }

    public final CKCategoryData copy(long j, String str, String str2, Boolean bool, List<CKGenericTemplateModel> list, List<CategoryInfo> list2, Boolean bool2, Integer num, Integer num2, Extra extra) {
        return new CKCategoryData(j, str, str2, bool, list, list2, bool2, num, num2, extra);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKCategoryData) {
            return CheckNpe.checkEqual(((CKCategoryData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKCategoryData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.icon_uri);
        Boolean bool = this.is_default;
        if (bool != null) {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else {
            parcel.writeInt(0);
        }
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
        List<CategoryInfo> list2 = this.children_categories;
        if (list2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<CategoryInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(parcel, 0);
            }
        } else {
            parcel.writeInt(0);
        }
        Boolean bool2 = this.has_more;
        if (bool2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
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
        Extra extra = this.extra;
        if (extra == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            extra.writeToParcel(parcel, 0);
        }
    }

    public final List<CategoryInfo> getChildren_categories() {
        return this.children_categories;
    }

    public final Integer getCursor() {
        return this.cursor;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final Boolean getHas_more() {
        return this.has_more;
    }

    public final String getIcon_uri() {
        return this.icon_uri;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSorting_position() {
        return this.sorting_position;
    }

    public final List<CKGenericTemplateModel> getTemplates() {
        return this.templates;
    }

    public final Boolean is_default() {
        return this.is_default;
    }

    public final void setChildren_categories(List<CategoryInfo> list) {
        this.children_categories = list;
    }

    public final void setCursor(Integer num) {
        this.cursor = num;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public final void setHas_more(Boolean bool) {
        this.has_more = bool;
    }

    public final void setIcon_uri(String str) {
        this.icon_uri = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSorting_position(Integer num) {
        this.sorting_position = num;
    }

    public final void setTemplates(List<CKGenericTemplateModel> list) {
        this.templates = list;
    }

    public final void set_default(Boolean bool) {
        this.is_default = bool;
    }

    public CKCategoryData(long j, String str, String str2, Boolean bool, List<CKGenericTemplateModel> list, List<CategoryInfo> list2, Boolean bool2, Integer num, Integer num2, Extra extra) {
        this.id = j;
        this.name = str;
        this.icon_uri = str2;
        this.is_default = bool;
        this.templates = list;
        this.children_categories = list2;
        this.has_more = bool2;
        this.cursor = num;
        this.sorting_position = num2;
        this.extra = extra;
    }
}
