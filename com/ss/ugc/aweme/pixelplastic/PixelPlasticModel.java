package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.ApplyTemplateVeDiffInfo;
import com.ss.ugc.aweme.pixelplastic.PixelMaterialGCC;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticAigcInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PixelPlasticModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PixelPlasticModel> CREATOR = new Parcelable.Creator<PixelPlasticModel>() { // from class: X.0GbU
        @Override // android.os.Parcelable.Creator
        public final PixelPlasticModel[] newArray(int i) {
            return new PixelPlasticModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PixelPlasticModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            PixelPlasticAigcInfo pixelPlasticAigcInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            PixelPlasticContextModel pixelPlasticContextModelCreateFromParcel = PixelPlasticContextModel.CREATOR.createFromParcel(parcel);
            String string2 = parcel.readString();
            ArrayList arrayList3 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(PixelMaterialGCC.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(PixelRequireMaterial.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                pixelPlasticAigcInfoCreateFromParcel = null;
            } else {
                pixelPlasticAigcInfoCreateFromParcel = PixelPlasticAigcInfo.CREATOR.createFromParcel(parcel);
            }
            PixelPlasticAigcInfo pixelPlasticAigcInfo = pixelPlasticAigcInfoCreateFromParcel;
            if (parcel.readInt() != 0) {
                int i5 = parcel.readInt();
                arrayList3 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList3.add(ApplyTemplateVeDiffInfo.CREATOR.createFromParcel(parcel));
                }
            }
            return new PixelPlasticModel(string, pixelPlasticContextModelCreateFromParcel, string2, arrayList, arrayList2, pixelPlasticAigcInfo, arrayList3);
        }
    };

    @SerializedName("request_id")
    public List<ApplyTemplateVeDiffInfo> applyTemplateVeDiffInfos;

    @SerializedName("context")
    public final PixelPlasticContextModel contextModel;

    @SerializedName("mv_id")
    public final String mvId;

    @SerializedName("pixel_material_edit_info")
    public List<PixelRequireMaterial> pixelMaterialEditInfo;

    @SerializedName("pixel_material")
    public List<PixelMaterialGCC> pixelMaterialGCC;

    @SerializedName("pixel_plastic_aigc_info")
    public PixelPlasticAigcInfo pixelPlasticAigcInfo;

    @SerializedName("sdk_model")
    public final String sdkModel;

    public final PixelPlasticModel copy(String str, PixelPlasticContextModel contextModel, String mvId, List<PixelMaterialGCC> list, List<PixelRequireMaterial> list2, PixelPlasticAigcInfo pixelPlasticAigcInfo, List<ApplyTemplateVeDiffInfo> list3) {
        Intrinsics.checkNotNullParameter(contextModel, "contextModel");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        return new PixelPlasticModel(str, contextModel, mvId, list, list2, pixelPlasticAigcInfo, list3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PixelPlasticModel)) {
            return false;
        }
        PixelPlasticModel pixelPlasticModel = (PixelPlasticModel) obj;
        return Intrinsics.areEqual(this.sdkModel, pixelPlasticModel.sdkModel) && Intrinsics.areEqual(this.contextModel, pixelPlasticModel.contextModel) && Intrinsics.areEqual(this.mvId, pixelPlasticModel.mvId) && Intrinsics.areEqual(this.pixelMaterialGCC, pixelPlasticModel.pixelMaterialGCC) && Intrinsics.areEqual(this.pixelMaterialEditInfo, pixelPlasticModel.pixelMaterialEditInfo) && Intrinsics.areEqual(this.pixelPlasticAigcInfo, pixelPlasticModel.pixelPlasticAigcInfo) && Intrinsics.areEqual(this.applyTemplateVeDiffInfos, pixelPlasticModel.applyTemplateVeDiffInfos);
    }

    public int hashCode() {
        String str = this.sdkModel;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.contextModel.hashCode()) * 31) + this.mvId.hashCode()) * 31;
        List<PixelMaterialGCC> list = this.pixelMaterialGCC;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PixelRequireMaterial> list2 = this.pixelMaterialEditInfo;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PixelPlasticAigcInfo pixelPlasticAigcInfo = this.pixelPlasticAigcInfo;
        int iHashCode4 = (iHashCode3 + (pixelPlasticAigcInfo == null ? 0 : pixelPlasticAigcInfo.hashCode())) * 31;
        List<ApplyTemplateVeDiffInfo> list3 = this.applyTemplateVeDiffInfos;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PixelPlasticModel(sdkModel=");
        sb.append(this.sdkModel);
        sb.append(", contextModel=");
        sb.append(this.contextModel);
        sb.append(", mvId=");
        sb.append(this.mvId);
        sb.append(", pixelMaterialGCC=");
        sb.append(this.pixelMaterialGCC);
        sb.append(", pixelMaterialEditInfo=");
        sb.append(this.pixelMaterialEditInfo);
        sb.append(", pixelPlasticAigcInfo=");
        sb.append(this.pixelPlasticAigcInfo);
        sb.append(", applyTemplateVeDiffInfos=");
        sb.append(this.applyTemplateVeDiffInfos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.sdkModel);
        this.contextModel.writeToParcel(dest, i);
        dest.writeString(this.mvId);
        List<PixelMaterialGCC> list = this.pixelMaterialGCC;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<PixelMaterialGCC> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        List<PixelRequireMaterial> list2 = this.pixelMaterialEditInfo;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<PixelRequireMaterial> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i);
            }
        }
        PixelPlasticAigcInfo pixelPlasticAigcInfo = this.pixelPlasticAigcInfo;
        if (pixelPlasticAigcInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            pixelPlasticAigcInfo.writeToParcel(dest, i);
        }
        List<ApplyTemplateVeDiffInfo> list3 = this.applyTemplateVeDiffInfos;
        if (list3 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list3.size());
        Iterator<ApplyTemplateVeDiffInfo> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, i);
        }
    }

    public final List<ApplyTemplateVeDiffInfo> getApplyTemplateVeDiffInfos() {
        return this.applyTemplateVeDiffInfos;
    }

    public final PixelPlasticContextModel getContextModel() {
        return this.contextModel;
    }

    public final String getMvId() {
        return this.mvId;
    }

    public final List<PixelRequireMaterial> getPixelMaterialEditInfo() {
        return this.pixelMaterialEditInfo;
    }

    public final List<PixelMaterialGCC> getPixelMaterialGCC() {
        return this.pixelMaterialGCC;
    }

    public final PixelPlasticAigcInfo getPixelPlasticAigcInfo() {
        return this.pixelPlasticAigcInfo;
    }

    public final String getSdkModel() {
        return this.sdkModel;
    }

    public final void setApplyTemplateVeDiffInfos(List<ApplyTemplateVeDiffInfo> list) {
        this.applyTemplateVeDiffInfos = list;
    }

    public final void setPixelMaterialEditInfo(List<PixelRequireMaterial> list) {
        this.pixelMaterialEditInfo = list;
    }

    public final void setPixelMaterialGCC(List<PixelMaterialGCC> list) {
        this.pixelMaterialGCC = list;
    }

    public final void setPixelPlasticAigcInfo(PixelPlasticAigcInfo pixelPlasticAigcInfo) {
        this.pixelPlasticAigcInfo = pixelPlasticAigcInfo;
    }

    public PixelPlasticModel(String str, PixelPlasticContextModel contextModel, String mvId, List<PixelMaterialGCC> list, List<PixelRequireMaterial> list2, PixelPlasticAigcInfo pixelPlasticAigcInfo, List<ApplyTemplateVeDiffInfo> list3) {
        Intrinsics.checkNotNullParameter(contextModel, "contextModel");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        this.sdkModel = str;
        this.contextModel = contextModel;
        this.mvId = mvId;
        this.pixelMaterialGCC = list;
        this.pixelMaterialEditInfo = list2;
        this.pixelPlasticAigcInfo = pixelPlasticAigcInfo;
        this.applyTemplateVeDiffInfos = list3;
    }
}
