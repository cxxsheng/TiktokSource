package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCarBrandAladdin implements Serializable {

    @SerializedName("car_info")
    public List<Car> carInfo;

    @SerializedName("card_icon")
    public UrlModel cardIcon;

    @SerializedName("doc_id")
    public String docId;

    @SerializedName("hot_tag")
    public String hotTag;

    @SerializedName("micro_app_schema_model_list")
    public String microAppSchemaModelList;

    @SerializedName("name")
    public String name;

    @SerializedName("src")
    public String src;

    public final List<Car> getCarInfo() {
        return this.carInfo;
    }

    public final UrlModel getCardIcon() {
        return this.cardIcon;
    }

    public final String getDocId() {
        return this.docId;
    }

    public final String getHotTag() {
        return this.hotTag;
    }

    public final String getMicroAppSchemaModelList() {
        return this.microAppSchemaModelList;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSrc() {
        return this.src;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String str = this.name;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.hotTag;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.src;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        List<Car> list = this.carInfo;
        if (list != null) {
            iHashCode4 = list.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str4 = this.microAppSchemaModelList;
        if (str4 != null) {
            iHashCode5 = str4.hashCode();
        }
        return i4 + iHashCode5;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchCarBrandAladdin(name=");
        sb.append(this.name);
        sb.append(", hotTag=");
        sb.append(this.hotTag);
        sb.append(", src=");
        sb.append(this.src);
        sb.append(", carInfo=");
        sb.append(this.carInfo);
        sb.append(", microAppSchemaModelList=");
        sb.append(this.microAppSchemaModelList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCarInfo(List<Car> list) {
        this.carInfo = list;
    }

    public final void setCardIcon(UrlModel urlModel) {
        this.cardIcon = urlModel;
    }

    public final void setDocId(String str) {
        this.docId = str;
    }

    public final void setHotTag(String str) {
        this.hotTag = str;
    }

    public final void setMicroAppSchemaModelList(String str) {
        this.microAppSchemaModelList = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSrc(String str) {
        this.src = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchCarBrandAladdin)) {
            return false;
        }
        SearchCarBrandAladdin searchCarBrandAladdin = (SearchCarBrandAladdin) obj;
        if (Intrinsics.areEqual(this.name, searchCarBrandAladdin.name) && Intrinsics.areEqual(this.hotTag, searchCarBrandAladdin.hotTag) && Intrinsics.areEqual(this.src, searchCarBrandAladdin.src) && Intrinsics.areEqual(this.carInfo, searchCarBrandAladdin.carInfo) && Intrinsics.areEqual(this.microAppSchemaModelList, searchCarBrandAladdin.microAppSchemaModelList)) {
            return true;
        }
        return false;
    }
}
