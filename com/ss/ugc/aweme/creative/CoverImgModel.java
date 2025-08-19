package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.AigcTemplateCoverImg;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.FusionCoverImgModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CoverImgModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CoverImgModel> CREATOR = new Parcelable.Creator<CoverImgModel>() { // from class: X.0GJ0
        @Override // android.os.Parcelable.Creator
        public final CoverImgModel[] newArray(int i) {
            return new CoverImgModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoverImgModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CoverImgModel((AigcTemplateCoverImg) parcel.readParcelable(CoverImgModel.class.getClassLoader()), (AigcLoraCoverImgModel) parcel.readParcelable(CoverImgModel.class.getClassLoader()), (FusionCoverImgModel) parcel.readParcelable(CoverImgModel.class.getClassLoader()), (AISearchCoverModel) parcel.readParcelable(CoverImgModel.class.getClassLoader()));
        }
    };

    @SerializedName("ai_search_cover_model")
    public AISearchCoverModel aiSearchCoverModel;

    @SerializedName("aigc_Lora_cover_img_model")
    public AigcLoraCoverImgModel aigcLoraCoverImgModel;

    @SerializedName("aigc_template_cover_img")
    public AigcTemplateCoverImg aigcTemplateCoverImg;

    @SerializedName("fusion_cover_img_info")
    public FusionCoverImgModel fusionCoverImgInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.aigcTemplateCoverImg, i);
        dest.writeParcelable(this.aigcLoraCoverImgModel, i);
        dest.writeParcelable(this.fusionCoverImgInfo, i);
        dest.writeParcelable(this.aiSearchCoverModel, i);
    }

    public final AISearchCoverModel getAiSearchCoverModel() {
        return this.aiSearchCoverModel;
    }

    public final AigcLoraCoverImgModel getAigcLoraCoverImgModel() {
        return this.aigcLoraCoverImgModel;
    }

    public final AigcTemplateCoverImg getAigcTemplateCoverImg() {
        return this.aigcTemplateCoverImg;
    }

    public final FusionCoverImgModel getFusionCoverImgInfo() {
        return this.fusionCoverImgInfo;
    }

    public CoverImgModel() {
        this(null, null, null, null);
    }

    public final void setAiSearchCoverModel(AISearchCoverModel aISearchCoverModel) {
        this.aiSearchCoverModel = aISearchCoverModel;
    }

    public final void setAigcLoraCoverImgModel(AigcLoraCoverImgModel aigcLoraCoverImgModel) {
        this.aigcLoraCoverImgModel = aigcLoraCoverImgModel;
    }

    public final void setAigcTemplateCoverImg(AigcTemplateCoverImg aigcTemplateCoverImg) {
        this.aigcTemplateCoverImg = aigcTemplateCoverImg;
    }

    public final void setFusionCoverImgInfo(FusionCoverImgModel fusionCoverImgModel) {
        this.fusionCoverImgInfo = fusionCoverImgModel;
    }

    public CoverImgModel(AigcTemplateCoverImg aigcTemplateCoverImg, AigcLoraCoverImgModel aigcLoraCoverImgModel, FusionCoverImgModel fusionCoverImgModel, AISearchCoverModel aISearchCoverModel) {
        this.aigcTemplateCoverImg = aigcTemplateCoverImg;
        this.aigcLoraCoverImgModel = aigcLoraCoverImgModel;
        this.fusionCoverImgInfo = fusionCoverImgModel;
        this.aiSearchCoverModel = aISearchCoverModel;
    }
}
