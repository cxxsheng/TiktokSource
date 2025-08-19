package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendCategory;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CKGenericTemplateRecommendData implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Fgh
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            HashMap map = null;
            if (parcel.readInt() != 0) {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                while (i2 != 0) {
                    arrayList.add(CKGenericTemplateRecommendCategory.CREATOR.createFromParcel(parcel));
                    i2--;
                }
            } else {
                arrayList = null;
            }
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                map = new HashMap(i3);
                while (i3 != 0) {
                    map.put(parcel.readString(), CKGenericTemplateRecommendList.CREATOR.createFromParcel(parcel));
                    i3--;
                }
            }
            return new CKGenericTemplateRecommendData(i, string, string2, string3, string4, string5, arrayList, map);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateRecommendData[i];
        }
    };
    public int app_id;
    public List<CKGenericTemplateRecommendCategory> categories;
    public HashMap<String, CKGenericTemplateRecommendList> data_map;
    public String icon_uri;
    public String name;
    public String panel_id;
    public String panel_key;
    public String region_key;

    public final CKGenericTemplateRecommendData copy(int i, String str, String str2, String str3, String str4, String str5, List<CKGenericTemplateRecommendCategory> list, HashMap<String, CKGenericTemplateRecommendList> map) {
        return new CKGenericTemplateRecommendData(i, str, str2, str3, str4, str5, list, map);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CKGenericTemplateRecommendData)) {
            return false;
        }
        CKGenericTemplateRecommendData cKGenericTemplateRecommendData = (CKGenericTemplateRecommendData) obj;
        return this.app_id == cKGenericTemplateRecommendData.app_id && Intrinsics.areEqual(this.region_key, cKGenericTemplateRecommendData.region_key) && Intrinsics.areEqual(this.panel_id, cKGenericTemplateRecommendData.panel_id) && Intrinsics.areEqual(this.panel_key, cKGenericTemplateRecommendData.panel_key) && Intrinsics.areEqual(this.name, cKGenericTemplateRecommendData.name) && Intrinsics.areEqual(this.icon_uri, cKGenericTemplateRecommendData.icon_uri) && Intrinsics.areEqual(this.categories, cKGenericTemplateRecommendData.categories) && Intrinsics.areEqual(this.data_map, cKGenericTemplateRecommendData.data_map);
    }

    public int hashCode() {
        int i = this.app_id * 31;
        String str = this.region_key;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.panel_id;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.panel_key;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.name;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.icon_uri;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<CKGenericTemplateRecommendCategory> list = this.categories;
        int iHashCode6 = (iHashCode5 + (list != null ? list.hashCode() : 0)) * 31;
        HashMap<String, CKGenericTemplateRecommendList> map = this.data_map;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.app_id);
        parcel.writeString(this.region_key);
        parcel.writeString(this.panel_id);
        parcel.writeString(this.panel_key);
        parcel.writeString(this.name);
        parcel.writeString(this.icon_uri);
        List<CKGenericTemplateRecommendCategory> list = this.categories;
        if (list != null) {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<CKGenericTemplateRecommendCategory> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, 0);
            }
        } else {
            parcel.writeInt(0);
        }
        HashMap<String, CKGenericTemplateRecommendList> map = this.data_map;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        for (Map.Entry<String, CKGenericTemplateRecommendList> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            entry.getValue().writeToParcel(parcel, 0);
        }
    }

    public final int getApp_id() {
        return this.app_id;
    }

    public final List<CKGenericTemplateRecommendCategory> getCategories() {
        return this.categories;
    }

    public final HashMap<String, CKGenericTemplateRecommendList> getData_map() {
        return this.data_map;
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

    public CKGenericTemplateRecommendData() {
        this(0, null, null, null, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(data_map: ");
        sb.append(this.data_map);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setApp_id(int i) {
        this.app_id = i;
    }

    public final void setCategories(List<CKGenericTemplateRecommendCategory> list) {
        this.categories = list;
    }

    public final void setData_map(HashMap<String, CKGenericTemplateRecommendList> map) {
        this.data_map = map;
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

    public CKGenericTemplateRecommendData(int i, String str, String str2, String str3, String str4, String str5, List<CKGenericTemplateRecommendCategory> list, HashMap<String, CKGenericTemplateRecommendList> map) {
        this.app_id = i;
        this.region_key = str;
        this.panel_id = str2;
        this.panel_key = str3;
        this.name = str4;
        this.icon_uri = str5;
        this.categories = list;
        this.data_map = map;
    }
}
