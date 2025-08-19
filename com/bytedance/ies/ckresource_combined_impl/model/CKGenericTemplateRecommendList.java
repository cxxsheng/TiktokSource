package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateRecommendList implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Fgg
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            long j = parcel.readLong();
            boolean z = parcel.readInt() != 0;
            String string7 = parcel.readString();
            ArrayList arrayList2 = null;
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
                    arrayList2.add(CKGenericTemplateModel.CREATOR.createFromParcel(parcel));
                    i2--;
                }
            }
            return new CKGenericTemplateRecommendList(string, string2, string3, string4, string5, string6, j, z, string7, arrayList, arrayList2);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateRecommendList[i];
        }
    };
    public String app_id;
    public long cursor;
    public boolean has_next;
    public String icon_uri;
    public String name;
    public String panel_id;
    public String panel_key;
    public String region_key;
    public String req_id;
    public List<CKGenericTemplateModel> template;
    public List<CKGenericTemplateModel> template_list;

    private Object[] getObjects() {
        return new Object[]{this.app_id, this.region_key, this.panel_id, this.panel_key, this.name, this.icon_uri, Long.valueOf(this.cursor), Boolean.valueOf(this.has_next), this.req_id, this.template, this.template_list};
    }

    public final CKGenericTemplateRecommendList copy(String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z, String str7, List<CKGenericTemplateModel> list, List<CKGenericTemplateModel> list2) {
        return new CKGenericTemplateRecommendList(str, str2, str3, str4, str5, str6, j, z, str7, list, list2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateRecommendList) {
            return CheckNpe.checkEqual(((CKGenericTemplateRecommendList) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateRecommendList:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.app_id);
        parcel.writeString(this.region_key);
        parcel.writeString(this.panel_id);
        parcel.writeString(this.panel_key);
        parcel.writeString(this.name);
        parcel.writeString(this.icon_uri);
        parcel.writeLong(this.cursor);
        parcel.writeInt(this.has_next ? 1 : 0);
        parcel.writeString(this.req_id);
        List<CKGenericTemplateModel> list = this.template;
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
        List<CKGenericTemplateModel> list2 = this.template_list;
        if (list2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list2.size());
        Iterator<CKGenericTemplateModel> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(parcel, 0);
        }
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final boolean getHas_next() {
        return this.has_next;
    }

    public final String getIcon_uri() {
        return this.icon_uri;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPanel_id() {
        return this.panel_id;
    }

    public final String getPanel_key() {
        return this.panel_key;
    }

    public final String getRegion_key() {
        return this.region_key;
    }

    public final String getReq_id() {
        return this.req_id;
    }

    public final List<CKGenericTemplateModel> getTemplate() {
        return this.template;
    }

    public final List<CKGenericTemplateModel> getTemplate_list() {
        return this.template_list;
    }

    public CKGenericTemplateRecommendList() {
        this(null, null, null, null, null, null, 0L, false, null, null, null);
    }

    public final void setApp_id(String str) {
        this.app_id = str;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHas_next(boolean z) {
        this.has_next = z;
    }

    public final void setIcon_uri(String str) {
        this.icon_uri = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPanel_id(String str) {
        this.panel_id = str;
    }

    public final void setPanel_key(String str) {
        this.panel_key = str;
    }

    public final void setRegion_key(String str) {
        this.region_key = str;
    }

    public final void setReq_id(String str) {
        this.req_id = str;
    }

    public final void setTemplate(List<CKGenericTemplateModel> list) {
        this.template = list;
    }

    public final void setTemplate_list(List<CKGenericTemplateModel> list) {
        this.template_list = list;
    }

    public CKGenericTemplateRecommendList(String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z, String str7, List<CKGenericTemplateModel> list, List<CKGenericTemplateModel> list2) {
        this.app_id = str;
        this.region_key = str2;
        this.panel_id = str3;
        this.panel_key = str4;
        this.name = str5;
        this.icon_uri = str6;
        this.cursor = j;
        this.has_next = z;
        this.req_id = str7;
        this.template = list;
        this.template_list = list2;
    }
}
