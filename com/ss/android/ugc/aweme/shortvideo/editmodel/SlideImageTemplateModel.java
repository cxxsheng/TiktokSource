package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SlideImageTemplateModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<SlideImageTemplateModel> CREATOR = new Parcelable.Creator<SlideImageTemplateModel>() { // from class: X.0Gm5
        @Override // android.os.Parcelable.Creator
        public final SlideImageTemplateModel[] newArray(int i) {
            return new SlideImageTemplateModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SlideImageTemplateModel createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            boolean z;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new SlideImageTemplateModel(string, string2, linkedHashMap, z, string3, string4, numValueOf, numValueOf2, parcel.readString());
        }
    };

    @SerializedName("image_height")
    public Integer imageOriginHeight;

    @SerializedName("image_width")
    public Integer imageOriginWidth;

    @SerializedName("model_Str")
    public String modelStr;

    @SerializedName("preview_path")
    public String previewPath;

    @SerializedName("resource_map")
    public Map<String, String> resourceMap;

    @SerializedName("dir")
    public String tempDir;

    @SerializedName("image_template_id")
    public String templateId;

    @SerializedName("image_template_str")
    public String templateStr;

    @SerializedName("use_image_template")
    public boolean useImageTemplate;

    public final SlideImageTemplateModel copy(String str, String str2, Map<String, String> map, boolean z, String str3, String str4, Integer num, Integer num2, String str5) {
        return new SlideImageTemplateModel(str, str2, map, z, str3, str4, num, num2, str5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlideImageTemplateModel)) {
            return false;
        }
        SlideImageTemplateModel slideImageTemplateModel = (SlideImageTemplateModel) obj;
        return Intrinsics.areEqual(this.modelStr, slideImageTemplateModel.modelStr) && Intrinsics.areEqual(this.tempDir, slideImageTemplateModel.tempDir) && Intrinsics.areEqual(this.resourceMap, slideImageTemplateModel.resourceMap) && this.useImageTemplate == slideImageTemplateModel.useImageTemplate && Intrinsics.areEqual(this.templateStr, slideImageTemplateModel.templateStr) && Intrinsics.areEqual(this.templateId, slideImageTemplateModel.templateId) && Intrinsics.areEqual(this.imageOriginWidth, slideImageTemplateModel.imageOriginWidth) && Intrinsics.areEqual(this.imageOriginHeight, slideImageTemplateModel.imageOriginHeight) && Intrinsics.areEqual(this.previewPath, slideImageTemplateModel.previewPath);
    }

    public int hashCode() {
        String str = this.modelStr;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tempDir;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.resourceMap;
        int iHashCode3 = (((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + (this.useImageTemplate ? 1231 : 1237)) * 31;
        String str3 = this.templateStr;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.templateId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.imageOriginWidth;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.imageOriginHeight;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.previewPath;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideImageTemplateModel(modelStr=");
        sb.append(this.modelStr);
        sb.append(", tempDir=");
        sb.append(this.tempDir);
        sb.append(", resourceMap=");
        sb.append(this.resourceMap);
        sb.append(", useImageTemplate=");
        sb.append(this.useImageTemplate);
        sb.append(", templateStr=");
        sb.append(this.templateStr);
        sb.append(", templateId=");
        sb.append(this.templateId);
        sb.append(", imageOriginWidth=");
        sb.append(this.imageOriginWidth);
        sb.append(", imageOriginHeight=");
        sb.append(this.imageOriginHeight);
        sb.append(", previewPath=");
        sb.append(this.previewPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.modelStr);
        dest.writeString(this.tempDir);
        Map<String, String> map = this.resourceMap;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeInt(this.useImageTemplate ? 1 : 0);
        dest.writeString(this.templateStr);
        dest.writeString(this.templateId);
        Integer num = this.imageOriginWidth;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.imageOriginHeight;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.previewPath);
    }

    public final Integer getImageOriginHeight() {
        return this.imageOriginHeight;
    }

    public final Integer getImageOriginWidth() {
        return this.imageOriginWidth;
    }

    public final String getModelStr() {
        return this.modelStr;
    }

    public final String getPreviewPath() {
        return this.previewPath;
    }

    public final Map<String, String> getResourceMap() {
        return this.resourceMap;
    }

    public final String getTempDir() {
        return this.tempDir;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTemplateStr() {
        return this.templateStr;
    }

    public final boolean getUseImageTemplate() {
        return this.useImageTemplate;
    }

    public SlideImageTemplateModel() {
        this(null, null, null, false, null, null, null, null, null);
    }

    public final void setImageOriginHeight(Integer num) {
        this.imageOriginHeight = num;
    }

    public final void setImageOriginWidth(Integer num) {
        this.imageOriginWidth = num;
    }

    public final void setModelStr(String str) {
        this.modelStr = str;
    }

    public final void setPreviewPath(String str) {
        this.previewPath = str;
    }

    public final void setResourceMap(Map<String, String> map) {
        this.resourceMap = map;
    }

    public final void setTempDir(String str) {
        this.tempDir = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setTemplateStr(String str) {
        this.templateStr = str;
    }

    public final void setUseImageTemplate(boolean z) {
        this.useImageTemplate = z;
    }

    public SlideImageTemplateModel(String str, String str2, Map<String, String> map, boolean z, String str3, String str4, Integer num, Integer num2, String str5) {
        this.modelStr = str;
        this.tempDir = str2;
        this.resourceMap = map;
        this.useImageTemplate = z;
        this.templateStr = str3;
        this.templateId = str4;
        this.imageOriginWidth = num;
        this.imageOriginHeight = num2;
        this.previewPath = str5;
    }
}
