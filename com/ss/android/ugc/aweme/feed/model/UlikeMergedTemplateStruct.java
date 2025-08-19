package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UlikeMergedTemplateStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<UlikeMergedTemplateStruct> CREATOR = new C445510HSg(UlikeMergedTemplateStruct.class);

    @SerializedName("ulike_info")
    public final TemplateResponseItem cutsameInfo;

    @SerializedName("mv_data")
    public final MVStruct mvData;

    @SerializedName("template_id")
    public final long templateId;

    @SerializedName("template_type")
    public final int templateType;

    @SerializedName("url_prefix")
    public final List<String> urlPrefix;

    public final UlikeMergedTemplateStruct copy(long j, int i, TemplateResponseItem templateResponseItem, List<String> list, MVStruct mVStruct) {
        return new UlikeMergedTemplateStruct(j, i, templateResponseItem, list, mVStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UlikeMergedTemplateStruct)) {
            return false;
        }
        UlikeMergedTemplateStruct ulikeMergedTemplateStruct = (UlikeMergedTemplateStruct) obj;
        return this.templateId == ulikeMergedTemplateStruct.templateId && this.templateType == ulikeMergedTemplateStruct.templateType && Intrinsics.areEqual(this.cutsameInfo, ulikeMergedTemplateStruct.cutsameInfo) && Intrinsics.areEqual(this.urlPrefix, ulikeMergedTemplateStruct.urlPrefix) && Intrinsics.areEqual(this.mvData, ulikeMergedTemplateStruct.mvData);
    }

    public int hashCode() {
        long j = this.templateId;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.templateType) * 31;
        TemplateResponseItem templateResponseItem = this.cutsameInfo;
        int iHashCode = (i + (templateResponseItem == null ? 0 : templateResponseItem.hashCode())) * 31;
        List<String> list = this.urlPrefix;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        MVStruct mVStruct = this.mvData;
        return iHashCode2 + (mVStruct != null ? mVStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UlikeMergedTemplateStruct(templateId=");
        sb.append(this.templateId);
        sb.append(", templateType=");
        sb.append(this.templateType);
        sb.append(", cutsameInfo=");
        sb.append(this.cutsameInfo);
        sb.append(", urlPrefix=");
        sb.append(this.urlPrefix);
        sb.append(", mvData=");
        sb.append(this.mvData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.templateId);
        parcel.writeInt(this.templateType);
        parcel.writeParcelable(this.cutsameInfo, i);
        parcel.writeStringList(this.urlPrefix);
        parcel.writeParcelable(this.mvData, i);
    }

    public final TemplateResponseItem getCutsameInfo() {
        return this.cutsameInfo;
    }

    public final MVStruct getMvData() {
        return this.mvData;
    }

    public final long getTemplateId() {
        return this.templateId;
    }

    public final int getTemplateType() {
        return this.templateType;
    }

    public final List<String> getUrlPrefix() {
        return this.urlPrefix;
    }

    public UlikeMergedTemplateStruct() {
        this(-1L, -1, null, new ArrayList(), null);
    }

    public UlikeMergedTemplateStruct(Parcel parcel) {
        this(-1L, -1, null, new ArrayList(), null);
        this.templateId = parcel.readLong();
        this.templateType = parcel.readInt();
        this.cutsameInfo = (TemplateResponseItem) parcel.readParcelable(TemplateResponseItem.class.getClassLoader());
        this.urlPrefix = parcel.createStringArrayList();
        this.mvData = (MVStruct) parcel.readParcelable(MVStruct.class.getClassLoader());
    }

    public UlikeMergedTemplateStruct(long j, int i, TemplateResponseItem templateResponseItem, List<String> list, MVStruct mVStruct) {
        this.templateId = j;
        this.templateType = i;
        this.cutsameInfo = templateResponseItem;
        this.urlPrefix = list;
        this.mvData = mVStruct;
    }
}
