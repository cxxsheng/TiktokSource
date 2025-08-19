package com.ss.android.ugc.aweme.editSticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CoverPublishModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CoverPublishModel> CREATOR = new Parcelable.Creator<CoverPublishModel>() { // from class: X.0SgJ
        @Override // android.os.Parcelable.Creator
        public final CoverPublishModel[] newArray(int i) {
            return new CoverPublishModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoverPublishModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            ArrayList arrayList;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EffectTextModel effectTextModel = (EffectTextModel) parcel.readParcelable(CoverPublishModel.class.getClassLoader());
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            float f4 = parcel.readFloat();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(RecCoverTitleBean.CREATOR.createFromParcel(parcel));
                }
            }
            String string2 = parcel.readString();
            int i4 = parcel.readInt();
            float f5 = parcel.readFloat();
            float f6 = parcel.readFloat();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new CoverPublishModel(effectTextModel, f, f2, f3, string, z, f4, i, z2, arrayList, string2, i4, f5, f6, z3);
        }
    };

    @SerializedName("ai_cover_index")
    public int aiCoverIndex;

    @SerializedName("ai_cover_start_time")
    public float aiCoverStartTime;

    @SerializedName("effect_text_model")
    @DraftTransMark
    public final EffectTextModel effectTextModel;

    @SerializedName("image_cover_view_trans_x")
    public float imageCoverViewTransX;

    @SerializedName("image_cover_view_trans_y")
    public float imageCoverViewTransY;

    @SerializedName("image_current_index")
    public int imageCurrentIndex;

    @SerializedName("is_ai_recommend_cover")
    public boolean isAiRecommendCover;

    @SerializedName("is_from_reedit")
    public boolean isFromReedit;

    @SerializedName("need_expand_compiled_size")
    public boolean needExpandCompiledSize;

    @SerializedName("cover_recommend_title")
    public List<RecCoverTitleBean> recTitleList;

    @SerializedName("save_rec_title_id")
    public String saveTitleId;

    @SerializedName("video_cover_view_trans_x")
    public float videoCoverViewTransX;

    @SerializedName("video_cover_view_trans_y")
    public float videoCoverViewTransY;

    @SerializedName("video_cover_view_x")
    public float videoCoverViewX;

    @SerializedName("video_cover_crop_path")
    @DraftTransMark
    public String videoCropCoverPath;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.effectTextModel, i);
        dest.writeFloat(this.videoCoverViewX);
        dest.writeFloat(this.videoCoverViewTransX);
        dest.writeFloat(this.videoCoverViewTransY);
        dest.writeString(this.videoCropCoverPath);
        dest.writeInt(this.needExpandCompiledSize ? 1 : 0);
        dest.writeFloat(this.aiCoverStartTime);
        dest.writeInt(this.aiCoverIndex);
        dest.writeInt(this.isAiRecommendCover ? 1 : 0);
        List<RecCoverTitleBean> list = this.recTitleList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<RecCoverTitleBean> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeString(this.saveTitleId);
        dest.writeInt(this.imageCurrentIndex);
        dest.writeFloat(this.imageCoverViewTransX);
        dest.writeFloat(this.imageCoverViewTransY);
        dest.writeInt(this.isFromReedit ? 1 : 0);
    }

    public final int getAiCoverIndex() {
        return this.aiCoverIndex;
    }

    public final float getAiCoverStartTime() {
        return this.aiCoverStartTime;
    }

    public final EffectTextModel getEffectTextModel() {
        return this.effectTextModel;
    }

    public final float getImageCoverViewTransX() {
        return this.imageCoverViewTransX;
    }

    public final float getImageCoverViewTransY() {
        return this.imageCoverViewTransY;
    }

    public final int getImageCurrentIndex() {
        return this.imageCurrentIndex;
    }

    public final boolean getNeedExpandCompiledSize() {
        return this.needExpandCompiledSize;
    }

    public final List<RecCoverTitleBean> getRecTitleList() {
        return this.recTitleList;
    }

    public final String getSaveTitleId() {
        return this.saveTitleId;
    }

    public final float getVideoCoverViewTransX() {
        return this.videoCoverViewTransX;
    }

    public final float getVideoCoverViewTransY() {
        return this.videoCoverViewTransY;
    }

    public final float getVideoCoverViewX() {
        return this.videoCoverViewX;
    }

    public final String getVideoCropCoverPath() {
        return this.videoCropCoverPath;
    }

    public final boolean isAiRecommendCover() {
        return this.isAiRecommendCover;
    }

    public final boolean isFromReedit() {
        return this.isFromReedit;
    }

    public CoverPublishModel() {
        this(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false);
    }

    public final void setAiCoverIndex(int i) {
        this.aiCoverIndex = i;
    }

    public final void setAiCoverStartTime(float f) {
        this.aiCoverStartTime = f;
    }

    public final void setAiRecommendCover(boolean z) {
        this.isAiRecommendCover = z;
    }

    public final void setFromReedit(boolean z) {
        this.isFromReedit = z;
    }

    public final void setImageCoverViewTransX(float f) {
        this.imageCoverViewTransX = f;
    }

    public final void setImageCoverViewTransY(float f) {
        this.imageCoverViewTransY = f;
    }

    public final void setImageCurrentIndex(int i) {
        this.imageCurrentIndex = i;
    }

    public final void setNeedExpandCompiledSize(boolean z) {
        this.needExpandCompiledSize = z;
    }

    public final void setRecTitleList(List<RecCoverTitleBean> list) {
        this.recTitleList = list;
    }

    public final void setSaveTitleId(String str) {
        this.saveTitleId = str;
    }

    public final void setVideoCoverViewTransX(float f) {
        this.videoCoverViewTransX = f;
    }

    public final void setVideoCoverViewTransY(float f) {
        this.videoCoverViewTransY = f;
    }

    public final void setVideoCoverViewX(float f) {
        this.videoCoverViewX = f;
    }

    public final void setVideoCropCoverPath(String str) {
        this.videoCropCoverPath = str;
    }

    public CoverPublishModel(EffectTextModel effectTextModel, float f, float f2, float f3, String str, boolean z, float f4, int i, boolean z2, List<RecCoverTitleBean> list, String str2, int i2, float f5, float f6, boolean z3) {
        Intrinsics.checkNotNullParameter(effectTextModel, "effectTextModel");
        this.effectTextModel = effectTextModel;
        this.videoCoverViewX = f;
        this.videoCoverViewTransX = f2;
        this.videoCoverViewTransY = f3;
        this.videoCropCoverPath = str;
        this.needExpandCompiledSize = z;
        this.aiCoverStartTime = f4;
        this.aiCoverIndex = i;
        this.isAiRecommendCover = z2;
        this.recTitleList = list;
        this.saveTitleId = str2;
        this.imageCurrentIndex = i2;
        this.imageCoverViewTransX = f5;
        this.imageCoverViewTransY = f6;
        this.isFromReedit = z3;
    }
}
