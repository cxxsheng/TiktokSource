package com.ss.android.ugc.aweme.filter;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes24.dex */
public class FilterBean implements Parcelable, Serializable {
    public static final Parcelable.Creator<FilterBean> CREATOR = new Parcelable.Creator<FilterBean>() { // from class: X.0lc7
        @Override // android.os.Parcelable.Creator
        public final FilterBean[] newArray(int i) {
            return new FilterBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FilterBean createFromParcel(Parcel parcel) {
            return new FilterBean(parcel);
        }
    };

    @SerializedName("resource")
    public transient ToolsUrlModel a;
    public transient Uri b;
    public transient String c;

    @SerializedName("category_extra")
    public FilterCategoryExtra categoryExtra;

    @SerializedName("filter_category")
    public String categoryKey;

    @SerializedName("compareKey")
    public String compareKey;
    public transient List<String> d;
    public transient String e;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("enter_method")
    public transient String f;
    public final transient float g;
    public transient boolean h;
    public transient boolean i;

    @SerializedName("en_name")
    public String mEnName;

    @SerializedName("filter_file_path")
    public String mFilterFilePath;

    @SerializedName("filter_folder")
    public String mFilterFolder;

    @SerializedName("id")
    public int mId;

    @SerializedName("name")
    public String mName;

    @SerializedName("resource_id")
    public String resId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void resetCompareKey() {
        this.compareKey = null;
    }

    public FilterCategoryExtra getCategoryExtra() {
        return this.categoryExtra;
    }

    public String getCategoryKey() {
        return this.categoryKey;
    }

    public String getCompareKey() {
        return this.compareKey;
    }

    public String getEnName() {
        return this.mEnName;
    }

    public String getEnterMethod() {
        return this.f;
    }

    public boolean getExecuteSetFilterFolder() {
        return this.h;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getFilterFilePath() {
        return this.mFilterFilePath;
    }

    public String getFilterFolder() {
        return this.mFilterFolder;
    }

    public int getId() {
        return this.mId;
    }

    public String getName() {
        return this.mName;
    }

    public String getResId() {
        return this.resId;
    }

    public ToolsUrlModel getResource() {
        return this.a;
    }

    public String getTagUpdateAt() {
        return this.e;
    }

    public String getThumbnailFilePath() {
        return this.c;
    }

    public Uri getThumbnailFileUri() {
        return this.b;
    }

    public boolean isSaveFilter2BeautySequence() {
        return this.i;
    }

    public FilterBean() {
        this.e = "";
        this.categoryKey = "";
        this.f = "";
        this.g = -1.0f;
        this.i = true;
        this.resId = "";
        this.extra = "";
        this.categoryExtra = new FilterCategoryExtra();
    }

    public List<String> getTags() {
        List<String> list = this.d;
        if (list != null && !list.isEmpty()) {
            return this.d;
        }
        return new ArrayList();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mId), getCompareKey());
    }

    public String toString() {
        String string;
        ToolsUrlModel toolsUrlModel = this.a;
        if (toolsUrlModel != null) {
            string = toolsUrlModel.toString();
        } else {
            string = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterBean{mId=");
        sb.append(this.mId);
        sb.append(", resId:");
        sb.append(this.resId);
        sb.append(", mName='");
        sb.append(this.mName);
        sb.append('\'');
        sb.append(", mEnName='");
        sb.append(this.mEnName);
        sb.append('\'');
        sb.append(", mCategory");
        sb.append(this.categoryKey);
        sb.append('\'');
        sb.append(", mResource=");
        sb.append(string);
        sb.append(", mIndex=");
        sb.append(0);
        sb.append(", mThumbnailFileUri=");
        sb.append(this.b);
        sb.append(", mThumbnailFilePath='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", mFilterFilePath='");
        sb.append(this.mFilterFilePath);
        sb.append('\'');
        sb.append(", mFilterFolder='");
        sb.append(this.mFilterFolder);
        sb.append('\'');
        sb.append(", tags=");
        sb.append(this.d);
        sb.append(", mTagUpdateAt=");
        sb.append(this.e);
        sb.append(", internalDefaultIntensity=");
        sb.append(this.g);
        sb.append(", executeSetFilterFolder=");
        sb.append(this.h);
        sb.append(", isSaveFilter2BeautySequence=");
        sb.append(this.i);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", categoryExtra");
        sb.append(this.categoryExtra);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCategoryExtra(FilterCategoryExtra filterCategoryExtra) {
        this.categoryExtra = filterCategoryExtra;
    }

    public void setCategoryKey(String str) {
        this.categoryKey = str;
    }

    public void setCompareKey(String str) {
        this.compareKey = str;
    }

    public void setEnName(String str) {
        this.mEnName = str;
    }

    public void setEnterMethod(String str) {
        this.f = str;
    }

    public void setExecuteSetFilterFolder(boolean z) {
        this.h = z;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setFilterFilePath(String str) {
        this.mFilterFilePath = str;
    }

    public void setFilterFolder(String str) {
        this.mFilterFolder = str;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setResId(String str) {
        this.resId = str;
    }

    public void setResource(ToolsUrlModel toolsUrlModel) {
        this.a = toolsUrlModel;
    }

    public void setSaveFilter2BeautySequence(boolean z) {
        this.i = z;
    }

    public void setTagUpdateAt(String str) {
        this.e = str;
    }

    public void setTags(List<String> list) {
        this.d = list;
    }

    public void setThumbnailFilePath(String str) {
        this.c = str;
    }

    public void setThumbnailFileUri(Uri uri) {
        this.b = uri;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterBean)) {
            return false;
        }
        FilterBean filterBean = (FilterBean) obj;
        if (this.mId == filterBean.mId && TextUtils.equals(this.categoryKey, filterBean.categoryKey) && TextUtils.equals(getCompareKey(), filterBean.getCompareKey())) {
            return true;
        }
        return false;
    }

    public FilterBean(Parcel parcel) {
        this.e = "";
        this.categoryKey = "";
        this.f = "";
        this.g = -1.0f;
        this.i = true;
        this.resId = "";
        this.extra = "";
        this.categoryExtra = new FilterCategoryExtra();
        this.mId = parcel.readInt();
        this.mName = parcel.readString();
        this.mEnName = parcel.readString();
        this.mFilterFilePath = parcel.readString();
        this.mFilterFolder = parcel.readString();
        this.resId = parcel.readString();
        this.extra = parcel.readString();
        this.d = parcel.createStringArrayList();
        this.categoryKey = parcel.readString();
        this.a = (ToolsUrlModel) parcel.readParcelable(ToolsUrlModel.class.getClassLoader());
        this.b = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.categoryExtra = (FilterCategoryExtra) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mId);
        parcel.writeString(this.mName);
        parcel.writeString(this.mEnName);
        parcel.writeString(this.mFilterFilePath);
        parcel.writeString(this.mFilterFolder);
        parcel.writeString(this.resId);
        parcel.writeString(this.extra);
        parcel.writeStringList(this.d);
        parcel.writeString(this.categoryKey);
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeSerializable(this.categoryExtra);
    }
}
