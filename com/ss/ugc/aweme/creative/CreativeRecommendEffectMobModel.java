package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CreativeRecommendEffectMobModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreativeRecommendEffectMobModel> CREATOR = new Parcelable.Creator<CreativeRecommendEffectMobModel>() { // from class: X.0GfJ
        @Override // android.os.Parcelable.Creator
        public final CreativeRecommendEffectMobModel[] newArray(int i) {
            return new CreativeRecommendEffectMobModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreativeRecommendEffectMobModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreativeRecommendEffectMobModel(parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList());
        }
    };

    @SerializedName("edit_sticker_biz_list")
    public List<String> editStickerBizList;

    @SerializedName("edit_template_biz_list")
    public List<String> editTemplateBizList;

    @SerializedName("record_sticker_biz_list")
    public List<String> recordStickerBizList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.recordStickerBizList);
        dest.writeStringList(this.editStickerBizList);
        dest.writeStringList(this.editTemplateBizList);
    }

    public final List<String> getEditStickerBizList() {
        return this.editStickerBizList;
    }

    public final List<String> getEditTemplateBizList() {
        return this.editTemplateBizList;
    }

    public final List<String> getRecordStickerBizList() {
        return this.recordStickerBizList;
    }

    public CreativeRecommendEffectMobModel() {
        this(new ArrayList(), new ArrayList(), new ArrayList());
    }

    public final void setEditStickerBizList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.editStickerBizList = list;
    }

    public final void setEditTemplateBizList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.editTemplateBizList = list;
    }

    public final void setRecordStickerBizList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recordStickerBizList = list;
    }

    public CreativeRecommendEffectMobModel(List<String> recordStickerBizList, List<String> editStickerBizList, List<String> editTemplateBizList) {
        Intrinsics.checkNotNullParameter(recordStickerBizList, "recordStickerBizList");
        Intrinsics.checkNotNullParameter(editStickerBizList, "editStickerBizList");
        Intrinsics.checkNotNullParameter(editTemplateBizList, "editTemplateBizList");
        this.recordStickerBizList = recordStickerBizList;
        this.editStickerBizList = editStickerBizList;
        this.editTemplateBizList = editTemplateBizList;
    }
}
