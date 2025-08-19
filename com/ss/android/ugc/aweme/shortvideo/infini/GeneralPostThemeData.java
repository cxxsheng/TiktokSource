package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import com.ss.android.ugc.aweme.shortvideo.infini.GeneralPostThemeData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GeneralPostThemeData implements Parcelable, Serializable {
    public static final Parcelable.Creator<GeneralPostThemeData> CREATOR = new Parcelable.Creator<GeneralPostThemeData>() { // from class: X.0LKj
        @Override // android.os.Parcelable.Creator
        public final GeneralPostThemeData[] newArray(int i) {
            return new GeneralPostThemeData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GeneralPostThemeData createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(GeneralPostThemeData.class.getClassLoader()));
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new GeneralPostThemeData(arrayList, arrayListCreateStringArrayList, z, parcel.readString(), parcel.readString(), (GeneralPostMobData) parcel.readParcelable(GeneralPostThemeData.class.getClassLoader()));
        }
    };

    @SerializedName("apply_template_id")
    public boolean applyTemplateIng;

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("recommend_template_list")
    public final List<CKGenericTemplateModel> data;

    @SerializedName("mob_data")
    public GeneralPostMobData mobData;

    @SerializedName("recommend_id")
    public final List<String> recommendIds;

    @SerializedName("theme_id")
    public String themeId;

    public final GeneralPostThemeData copy(List<CKGenericTemplateModel> data, List<String> recommendIds, boolean z, String str, String str2, GeneralPostMobData generalPostMobData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(recommendIds, "recommendIds");
        return new GeneralPostThemeData(data, recommendIds, z, str, str2, generalPostMobData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneralPostThemeData)) {
            return false;
        }
        GeneralPostThemeData generalPostThemeData = (GeneralPostThemeData) obj;
        return Intrinsics.areEqual(this.data, generalPostThemeData.data) && Intrinsics.areEqual(this.recommendIds, generalPostThemeData.recommendIds) && this.applyTemplateIng == generalPostThemeData.applyTemplateIng && Intrinsics.areEqual(this.themeId, generalPostThemeData.themeId) && Intrinsics.areEqual(this.categoryId, generalPostThemeData.categoryId) && Intrinsics.areEqual(this.mobData, generalPostThemeData.mobData);
    }

    public int hashCode() {
        int iHashCode = ((((this.data.hashCode() * 31) + this.recommendIds.hashCode()) * 31) + (this.applyTemplateIng ? 1231 : 1237)) * 31;
        String str = this.themeId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.categoryId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GeneralPostMobData generalPostMobData = this.mobData;
        return iHashCode3 + (generalPostMobData != null ? generalPostMobData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralPostThemeData(data=");
        sb.append(this.data);
        sb.append(", recommendIds=");
        sb.append(this.recommendIds);
        sb.append(", applyTemplateIng=");
        sb.append(this.applyTemplateIng);
        sb.append(", themeId=");
        sb.append(this.themeId);
        sb.append(", categoryId=");
        sb.append(this.categoryId);
        sb.append(", mobData=");
        sb.append(this.mobData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<CKGenericTemplateModel> list = this.data;
        dest.writeInt(list.size());
        Iterator<CKGenericTemplateModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeStringList(this.recommendIds);
        dest.writeInt(this.applyTemplateIng ? 1 : 0);
        dest.writeString(this.themeId);
        dest.writeString(this.categoryId);
        dest.writeParcelable(this.mobData, i);
    }

    public final boolean getApplyTemplateIng() {
        return this.applyTemplateIng;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final List<CKGenericTemplateModel> getData() {
        return this.data;
    }

    public final GeneralPostMobData getMobData() {
        return this.mobData;
    }

    public final List<String> getRecommendIds() {
        return this.recommendIds;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public GeneralPostThemeData() {
        this(new ArrayList(), CollectionsKt__CollectionsKt.emptyList(), false, null, null, null);
    }

    public final void setApplyTemplateIng(boolean z) {
        this.applyTemplateIng = z;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setMobData(GeneralPostMobData generalPostMobData) {
        this.mobData = generalPostMobData;
    }

    public final void setThemeId(String str) {
        this.themeId = str;
    }

    public GeneralPostThemeData(List<CKGenericTemplateModel> data, List<String> recommendIds, boolean z, String str, String str2, GeneralPostMobData generalPostMobData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(recommendIds, "recommendIds");
        this.data = data;
        this.recommendIds = recommendIds;
        this.applyTemplateIng = z;
        this.themeId = str;
        this.categoryId = str2;
        this.mobData = generalPostMobData;
    }
}
