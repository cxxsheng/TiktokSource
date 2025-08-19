package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class NleCoverEditDraftModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<NleCoverEditDraftModel> CREATOR = new Parcelable.Creator<NleCoverEditDraftModel>() { // from class: X.0LB8
        @Override // android.os.Parcelable.Creator
        public final NleCoverEditDraftModel[] newArray(int i) {
            return new NleCoverEditDraftModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NleCoverEditDraftModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            CoverClipParams coverClipParams = (CoverClipParams) parcel.readParcelable(NleCoverEditDraftModel.class.getClassLoader());
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(NleCoverEditDraftModel.class.getClassLoader()));
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new NleCoverEditDraftModel(string, string2, string3, string4, string5, string6, coverClipParams, arrayListCreateStringArrayList, arrayList, z, (NewCoverMobParams) parcel.readParcelable(NleCoverEditDraftModel.class.getClassLoader()), parcel.readString());
        }
    };

    @SerializedName("cover_clip_params")
    public CoverClipParams coverClipParams;

    @SerializedName("draft_cover_template_file_path")
    public String draftCoverTemplateFilePath;

    @SerializedName("draft_cover_template_id")
    public String draftCoverTemplateId;

    @SerializedName("draft_cover_template_res_file_path")
    public String draftCoverTemplateResFilePath;

    @SerializedName("draft_file_path")
    public String draftFilePath;

    @SerializedName("draft_nle_mob_layers")
    public List<NleDraftMobLayer> draftNleMobLayers;

    @SerializedName("edit_cover_path")
    public String editCoverPath;

    @SerializedName("has_showed_force_dialog")
    public boolean hasShowedForceDialog;

    @SerializedName("new_cover_mob_params")
    public NewCoverMobParams newCoverMobParams;

    @SerializedName("recommend_cover_path")
    public String recommendCoverPath;

    @SerializedName("text_sticker_review")
    public List<String> textStickerReview;

    @SerializedName("video_cover_source")
    public String videoCoverSource;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.draftFilePath);
        dest.writeString(this.draftCoverTemplateResFilePath);
        dest.writeString(this.draftCoverTemplateFilePath);
        dest.writeString(this.draftCoverTemplateId);
        dest.writeString(this.editCoverPath);
        dest.writeString(this.videoCoverSource);
        dest.writeParcelable(this.coverClipParams, i);
        dest.writeStringList(this.textStickerReview);
        List<NleDraftMobLayer> list = this.draftNleMobLayers;
        dest.writeInt(list.size());
        Iterator<NleDraftMobLayer> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeInt(this.hasShowedForceDialog ? 1 : 0);
        dest.writeParcelable(this.newCoverMobParams, i);
        dest.writeString(this.recommendCoverPath);
    }

    public final CoverClipParams getCoverClipParams() {
        return this.coverClipParams;
    }

    public final String getDraftCoverTemplateFilePath() {
        return this.draftCoverTemplateFilePath;
    }

    public final String getDraftCoverTemplateId() {
        return this.draftCoverTemplateId;
    }

    public final String getDraftCoverTemplateResFilePath() {
        return this.draftCoverTemplateResFilePath;
    }

    public final String getDraftFilePath() {
        return this.draftFilePath;
    }

    public final List<NleDraftMobLayer> getDraftNleMobLayers() {
        return this.draftNleMobLayers;
    }

    public final String getEditCoverPath() {
        return this.editCoverPath;
    }

    public final boolean getHasShowedForceDialog() {
        return this.hasShowedForceDialog;
    }

    public final NewCoverMobParams getNewCoverMobParams() {
        return this.newCoverMobParams;
    }

    public final String getRecommendCoverPath() {
        return this.recommendCoverPath;
    }

    public final List<String> getTextStickerReview() {
        return this.textStickerReview;
    }

    public final String getVideoCoverSource() {
        return this.videoCoverSource;
    }

    public NleCoverEditDraftModel() {
        this(null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), false, null, null);
    }

    public final void setCoverClipParams(CoverClipParams coverClipParams) {
        this.coverClipParams = coverClipParams;
    }

    public final void setDraftCoverTemplateFilePath(String str) {
        this.draftCoverTemplateFilePath = str;
    }

    public final void setDraftCoverTemplateId(String str) {
        this.draftCoverTemplateId = str;
    }

    public final void setDraftCoverTemplateResFilePath(String str) {
        this.draftCoverTemplateResFilePath = str;
    }

    public final void setDraftFilePath(String str) {
        this.draftFilePath = str;
    }

    public final void setEditCoverPath(String str) {
        this.editCoverPath = str;
    }

    public final void setHasShowedForceDialog(boolean z) {
        this.hasShowedForceDialog = z;
    }

    public final void setNewCoverMobParams(NewCoverMobParams newCoverMobParams) {
        this.newCoverMobParams = newCoverMobParams;
    }

    public final void setRecommendCoverPath(String str) {
        this.recommendCoverPath = str;
    }

    public final void setVideoCoverSource(String str) {
        this.videoCoverSource = str;
    }

    public final void setDraftNleMobLayers(List<NleDraftMobLayer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.draftNleMobLayers = list;
    }

    public final void setTextStickerReview(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textStickerReview = list;
    }

    public NleCoverEditDraftModel(String str, String str2, String str3, String str4, String str5, String str6, CoverClipParams coverClipParams, List<String> textStickerReview, List<NleDraftMobLayer> draftNleMobLayers, boolean z, NewCoverMobParams newCoverMobParams, String str7) {
        Intrinsics.checkNotNullParameter(textStickerReview, "textStickerReview");
        Intrinsics.checkNotNullParameter(draftNleMobLayers, "draftNleMobLayers");
        this.draftFilePath = str;
        this.draftCoverTemplateResFilePath = str2;
        this.draftCoverTemplateFilePath = str3;
        this.draftCoverTemplateId = str4;
        this.editCoverPath = str5;
        this.videoCoverSource = str6;
        this.coverClipParams = coverClipParams;
        this.textStickerReview = textStickerReview;
        this.draftNleMobLayers = draftNleMobLayers;
        this.hasShowedForceDialog = z;
        this.newCoverMobParams = newCoverMobParams;
        this.recommendCoverPath = str7;
    }
}
