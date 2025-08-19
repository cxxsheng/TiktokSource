package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.ugc.aweme.common.BindAwemeModel;
import com.ss.ugc.aweme.common.CommentSocialModel;
import com.ss.ugc.aweme.common.WorkSyncModel;
import com.ss.ugc.aweme.creative.AddCompilationModel;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.CoverTextInfo;
import com.ss.ugc.aweme.creative.InterestGroupModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.NonCompileShareInfo;
import com.ss.ugc.aweme.creative.PublishDeclareItem;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import com.ss.ugc.aweme.creative.PublishVideoSyncModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.ss.ugc.aweme.creative.VideoTransNoteModel;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishModel> CREATOR = new Parcelable.Creator<PublishModel>() { // from class: X.0L8V
        @Override // android.os.Parcelable.Creator
        public final PublishModel[] newArray(int i) {
            return new PublishModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Integer numValueOf;
            ArrayList arrayList;
            boolean z5;
            boolean z6;
            boolean z7;
            Integer numValueOf2;
            boolean z8;
            Boolean boolValueOf;
            Integer numValueOf3;
            Integer numValueOf4;
            boolean z9;
            Boolean boolValueOf2;
            boolean z10;
            Integer numValueOf5;
            boolean z11;
            Boolean boolValueOf3;
            Long lValueOf;
            Integer numValueOf6;
            Integer numValueOf7;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            float f = parcel.readFloat();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string5 = parcel.readString();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            CoverTextInfo coverTextInfo = (CoverTextInfo) parcel.readParcelable(PublishModel.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList2.add(parcel.readParcelable(PublishModel.class.getClassLoader()));
            }
            UploadSaveModel uploadSaveModel = (UploadSaveModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            CoverPublishModel coverPublishModel = (CoverPublishModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            UnModifyPublishParams unModifyPublishParams = (UnModifyPublishParams) parcel.readParcelable(PublishModel.class.getClassLoader());
            String string6 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i5 = parcel.readInt();
                arrayList = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList.add(CoCreatorModel.CREATOR.createFromParcel(parcel));
                }
            }
            AddCompilationModel addCompilationModel = (AddCompilationModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            NleCoverEditDraftModel nleCoverEditDraftModel = (NleCoverEditDraftModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolValueOf = Boolean.valueOf(z8);
            }
            Chapter chapter = (Chapter) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            InterestGroupModel interestGroupModel = (InterestGroupModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolValueOf2 = Boolean.valueOf(z9);
            }
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            PublishSafeModel publishSafeModel = (PublishSafeModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            int i7 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList3.add(parcel.readParcelable(PublishModel.class.getClassLoader()));
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            PublishDeclareItem publishDeclareItem = (PublishDeclareItem) parcel.readParcelable(PublishModel.class.getClassLoader());
            ChargeContentModel chargeContentModel = (ChargeContentModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            WorkSyncModel workSyncModel = (WorkSyncModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            BindAwemeModel bindAwemeModel = (BindAwemeModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf5 = null;
            } else {
                numValueOf5 = Integer.valueOf(parcel.readInt());
            }
            CommentSocialModel commentSocialModel = (CommentSocialModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolValueOf3 = Boolean.valueOf(z11);
            }
            PublishVideoSyncModel publishVideoSyncModel = (PublishVideoSyncModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            VideoTransNoteModel videoTransNoteModel = (VideoTransNoteModel) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf6 = null;
            } else {
                numValueOf6 = Integer.valueOf(parcel.readInt());
            }
            NonCompileShareInfo nonCompileShareInfo = (NonCompileShareInfo) parcel.readParcelable(PublishModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf7 = null;
            } else {
                numValueOf7 = Integer.valueOf(parcel.readInt());
            }
            return new PublishModel(string, f, string2, string3, string4, z, string5, f2, f3, coverTextInfo, arrayList2, uploadSaveModel, coverPublishModel, z2, z3, i3, i4, unModifyPublishParams, string6, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, z4, string7, string8, numValueOf, string9, arrayList, addCompilationModel, z5, z6, nleCoverEditDraftModel, z7, numValueOf2, boolValueOf, chapter, numValueOf3, interestGroupModel, numValueOf4, boolValueOf2, string10, string11, string12, publishSafeModel, arrayList3, z10, publishDeclareItem, chargeContentModel, workSyncModel, bindAwemeModel, numValueOf5, commentSocialModel, boolValueOf3, publishVideoSyncModel, lValueOf, videoTransNoteModel, numValueOf6, nonCompileShareInfo, numValueOf7, (CoverImgModel) parcel.readParcelable(PublishModel.class.getClassLoader()));
        }
    };

    @SerializedName("add_compilation_model")
    public AddCompilationModel addCompilationModel;

    @SerializedName("bind_aweme_model")
    public BindAwemeModel bindAwemeModel;

    @SerializedName("category_da")
    public int categoryDa;

    @SerializedName("chapter")
    public Chapter chapter;

    @SerializedName("chapter_recommend_source")
    public Integer chapterRecommendSource;

    @SerializedName("charge_info")
    public ChargeContentModel chargeInfo;

    @SerializedName("co_creator_model")
    public List<CoCreatorModel> coCreatorModel;

    @SerializedName("comment_social_model")
    public CommentSocialModel commentSocialModel;

    @SerializedName("cover_ai_frame_type")
    public Integer coverAiFrameType;

    @SerializedName("cover_crop_offset_x")
    public float coverCropOffsetX;

    @SerializedName("cover_crop_offset_y")
    public float coverCropOffsetY;

    @SerializedName("cover_image_path")
    public String coverImagePath;

    @SerializedName("cover_img_model")
    public CoverImgModel coverImgModel;

    @SerializedName("cover_publish_model")
    public CoverPublishModel coverPublishModel;

    @SerializedName("cover_text_info")
    public CoverTextInfo coverTextInfo;

    @SerializedName("cover_tools_info")
    public String coverToolsInfo;

    @SerializedName("cover_tsp")
    public float coverTsp;

    @SerializedName("disable_delete_title_chain")
    public boolean disableDeleteTitleChain;

    @SerializedName("familiar")
    public Boolean familiar;

    @SerializedName("first_image_path")
    public String firstImagePath;

    @SerializedName("fix_chain")
    public String fixChain;

    @SerializedName("flash_mob_text_extra")
    public List<TextExtraStruct> flashMobTextExtra;

    @SerializedName("hashtag_text_list")
    public List<String> hashtagTextList;

    @SerializedName("hot_spot_word")
    public String hotSpotWord;

    @SerializedName("interest_group_model")
    public InterestGroupModel interestGroupModel;

    @SerializedName("is_co_creator_edited")
    public Boolean isCoCreatorEdited;

    @SerializedName("is_cover_changed")
    public boolean isCoverChanged;

    @SerializedName("is_cover_image_edited")
    public boolean isCoverImageEdited;

    @SerializedName("is_dual_camera")
    public boolean isDualCamera;

    @SerializedName("is_edit_page_save_local")
    public boolean isEditPageSaveLocal;

    @SerializedName("is_first_post")
    public boolean isFirstPost;

    @SerializedName("is_from_short_cut_publish")
    public boolean isFromShortCutPublish;

    @SerializedName("mention_text_list")
    public List<String> mentionTextList;

    @SerializedName("nle_cover_edit_draft_model")
    public NleCoverEditDraftModel nleCoverEditDraftModel;

    @SerializedName("non_compile_share_info")
    public NonCompileShareInfo nonCompileShareInfo;

    @SerializedName("now_post_type")
    public Integer nowPostType;

    @SerializedName("open_publication_examine_token")
    public String openPublicationExamineToken;

    @SerializedName("open_publication_examine_type")
    public Integer openPublicationExamineType;

    @SerializedName("public_time")
    public Long publicTime;

    @SerializedName("publish_declare")
    public String publishDeclare;

    @SerializedName("publish_declare_item")
    public PublishDeclareItem publishDeclareItem;

    @SerializedName("publish_declare_select_from")
    public String publishDeclareSelectFrom;

    @SerializedName("publish_phase_is_after_synthesis")
    public boolean publishPhaseIsAfterSynthesis;

    @SerializedName("publish_safe_model")
    public PublishSafeModel publishSafeModel;

    @SerializedName("publish_video_sync_model")
    public PublishVideoSyncModel publishVideoSyncModel;

    @SerializedName("recommend_chapter_apply_status")
    public Integer recommendChapterApplyStatus;

    @SerializedName("relation_tag")
    public Integer relationTag;

    @SerializedName("save_model")
    public UploadSaveModel saveModel;

    @SerializedName("shoot_camera_source")
    public Integer shootCameraSource;

    @SerializedName("social_express_type")
    public int socialExpressType;

    @SerializedName("synthesis_product_hash")
    public String synthesisProductHash;

    @SerializedName("text")
    public String text;

    @SerializedName("text_extra")
    public List<TextExtraStruct> textExtra;

    @SerializedName("text_image_path")
    public String textImagePath;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("unmodifiable_publish_params")
    public UnModifyPublishParams unmodifiablePublishParams;

    @SerializedName("use_cover_nle_editor")
    public Boolean useCoverNleEditor;

    @SerializedName("video_trans_note_model")
    public VideoTransNoteModel videoTransNoteModel;

    @SerializedName("work_sync_model")
    public WorkSyncModel workSyncModel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeFloat(this.coverTsp);
        dest.writeString(this.coverImagePath);
        dest.writeString(this.firstImagePath);
        dest.writeString(this.textImagePath);
        dest.writeInt(this.isFirstPost ? 1 : 0);
        dest.writeString(this.hotSpotWord);
        dest.writeFloat(this.coverCropOffsetX);
        dest.writeFloat(this.coverCropOffsetY);
        dest.writeParcelable(this.coverTextInfo, i);
        List<TextExtraStruct> list = this.textExtra;
        dest.writeInt(list.size());
        Iterator<TextExtraStruct> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeParcelable(this.saveModel, i);
        dest.writeParcelable(this.coverPublishModel, i);
        dest.writeInt(this.disableDeleteTitleChain ? 1 : 0);
        dest.writeInt(this.isFromShortCutPublish ? 1 : 0);
        dest.writeInt(this.socialExpressType);
        dest.writeInt(this.categoryDa);
        dest.writeParcelable(this.unmodifiablePublishParams, i);
        dest.writeString(this.fixChain);
        dest.writeStringList(this.mentionTextList);
        dest.writeStringList(this.hashtagTextList);
        dest.writeInt(this.publishPhaseIsAfterSynthesis ? 1 : 0);
        dest.writeString(this.synthesisProductHash);
        dest.writeString(this.title);
        Integer num = this.openPublicationExamineType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.openPublicationExamineToken);
        List<CoCreatorModel> list2 = this.coCreatorModel;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<CoCreatorModel> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i);
            }
        }
        dest.writeParcelable(this.addCompilationModel, i);
        dest.writeInt(this.isCoverImageEdited ? 1 : 0);
        dest.writeInt(this.isDualCamera ? 1 : 0);
        dest.writeParcelable(this.nleCoverEditDraftModel, i);
        dest.writeInt(this.isCoverChanged ? 1 : 0);
        Integer num2 = this.relationTag;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool = this.familiar;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.chapter, i);
        Integer num3 = this.nowPostType;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeParcelable(this.interestGroupModel, i);
        Integer num4 = this.shootCameraSource;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Boolean bool2 = this.isCoCreatorEdited;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.coverToolsInfo);
        dest.writeString(this.publishDeclare);
        dest.writeString(this.publishDeclareSelectFrom);
        dest.writeParcelable(this.publishSafeModel, i);
        List<TextExtraStruct> list3 = this.flashMobTextExtra;
        dest.writeInt(list3.size());
        Iterator<TextExtraStruct> it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeParcelable(it3.next(), i);
        }
        dest.writeInt(this.isEditPageSaveLocal ? 1 : 0);
        dest.writeParcelable(this.publishDeclareItem, i);
        dest.writeParcelable(this.chargeInfo, i);
        dest.writeParcelable(this.workSyncModel, i);
        dest.writeParcelable(this.bindAwemeModel, i);
        Integer num5 = this.chapterRecommendSource;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        dest.writeParcelable(this.commentSocialModel, i);
        Boolean bool3 = this.useCoverNleEditor;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.publishVideoSyncModel, i);
        Long l = this.publicTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeParcelable(this.videoTransNoteModel, i);
        Integer num6 = this.recommendChapterApplyStatus;
        if (num6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
        }
        dest.writeParcelable(this.nonCompileShareInfo, i);
        Integer num7 = this.coverAiFrameType;
        if (num7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num7.intValue());
        }
        dest.writeParcelable(this.coverImgModel, i);
    }

    public final AddCompilationModel getAddCompilationModel() {
        return this.addCompilationModel;
    }

    public final BindAwemeModel getBindAwemeModel() {
        return this.bindAwemeModel;
    }

    public final int getCategoryDa() {
        return this.categoryDa;
    }

    public final Chapter getChapter() {
        return this.chapter;
    }

    public final Integer getChapterRecommendSource() {
        return this.chapterRecommendSource;
    }

    public final ChargeContentModel getChargeInfo() {
        return this.chargeInfo;
    }

    public final List<CoCreatorModel> getCoCreatorModel() {
        return this.coCreatorModel;
    }

    public final CommentSocialModel getCommentSocialModel() {
        return this.commentSocialModel;
    }

    public final Integer getCoverAiFrameType() {
        return this.coverAiFrameType;
    }

    public final float getCoverCropOffsetX() {
        return this.coverCropOffsetX;
    }

    public final float getCoverCropOffsetY() {
        return this.coverCropOffsetY;
    }

    public final String getCoverImagePath() {
        return this.coverImagePath;
    }

    public final CoverImgModel getCoverImgModel() {
        return this.coverImgModel;
    }

    public final CoverPublishModel getCoverPublishModel() {
        return this.coverPublishModel;
    }

    public final CoverTextInfo getCoverTextInfo() {
        return this.coverTextInfo;
    }

    public final String getCoverToolsInfo() {
        return this.coverToolsInfo;
    }

    public final float getCoverTsp() {
        return this.coverTsp;
    }

    public final boolean getDisableDeleteTitleChain() {
        return this.disableDeleteTitleChain;
    }

    public final Boolean getFamiliar() {
        return this.familiar;
    }

    public final String getFirstImagePath() {
        return this.firstImagePath;
    }

    public final String getFixChain() {
        return this.fixChain;
    }

    public final List<TextExtraStruct> getFlashMobTextExtra() {
        return this.flashMobTextExtra;
    }

    public final List<String> getHashtagTextList() {
        return this.hashtagTextList;
    }

    public final String getHotSpotWord() {
        return this.hotSpotWord;
    }

    public final InterestGroupModel getInterestGroupModel() {
        return this.interestGroupModel;
    }

    public final List<String> getMentionTextList() {
        return this.mentionTextList;
    }

    public final NleCoverEditDraftModel getNleCoverEditDraftModel() {
        return this.nleCoverEditDraftModel;
    }

    public final NonCompileShareInfo getNonCompileShareInfo() {
        return this.nonCompileShareInfo;
    }

    public final Integer getNowPostType() {
        return this.nowPostType;
    }

    public final String getOpenPublicationExamineToken() {
        return this.openPublicationExamineToken;
    }

    public final Integer getOpenPublicationExamineType() {
        return this.openPublicationExamineType;
    }

    public final Long getPublicTime() {
        return this.publicTime;
    }

    public final String getPublishDeclare() {
        return this.publishDeclare;
    }

    public final PublishDeclareItem getPublishDeclareItem() {
        return this.publishDeclareItem;
    }

    public final String getPublishDeclareSelectFrom() {
        return this.publishDeclareSelectFrom;
    }

    public final boolean getPublishPhaseIsAfterSynthesis() {
        return this.publishPhaseIsAfterSynthesis;
    }

    public final PublishSafeModel getPublishSafeModel() {
        return this.publishSafeModel;
    }

    public final PublishVideoSyncModel getPublishVideoSyncModel() {
        return this.publishVideoSyncModel;
    }

    public final Integer getRecommendChapterApplyStatus() {
        return this.recommendChapterApplyStatus;
    }

    public final Integer getRelationTag() {
        return this.relationTag;
    }

    public final UploadSaveModel getSaveModel() {
        return this.saveModel;
    }

    public final Integer getShootCameraSource() {
        return this.shootCameraSource;
    }

    public final int getSocialExpressType() {
        return this.socialExpressType;
    }

    public final String getSynthesisProductHash() {
        return this.synthesisProductHash;
    }

    public final String getText() {
        return this.text;
    }

    public final List<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public final String getTextImagePath() {
        return this.textImagePath;
    }

    public final String getTitle() {
        return this.title;
    }

    public final UnModifyPublishParams getUnmodifiablePublishParams() {
        return this.unmodifiablePublishParams;
    }

    public final Boolean getUseCoverNleEditor() {
        return this.useCoverNleEditor;
    }

    public final VideoTransNoteModel getVideoTransNoteModel() {
        return this.videoTransNoteModel;
    }

    public final WorkSyncModel getWorkSyncModel() {
        return this.workSyncModel;
    }

    public final Boolean isCoCreatorEdited() {
        return this.isCoCreatorEdited;
    }

    public final boolean isCoverChanged() {
        return this.isCoverChanged;
    }

    public final boolean isCoverImageEdited() {
        return this.isCoverImageEdited;
    }

    public final boolean isDualCamera() {
        return this.isDualCamera;
    }

    public final boolean isEditPageSaveLocal() {
        return this.isEditPageSaveLocal;
    }

    public final boolean isFirstPost() {
        return this.isFirstPost;
    }

    public final boolean isFromShortCutPublish() {
        return this.isFromShortCutPublish;
    }

    public PublishModel() {
        this(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, null, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAddCompilationModel(AddCompilationModel addCompilationModel) {
        this.addCompilationModel = addCompilationModel;
    }

    public final void setBindAwemeModel(BindAwemeModel bindAwemeModel) {
        this.bindAwemeModel = bindAwemeModel;
    }

    public final void setCategoryDa(int i) {
        this.categoryDa = i;
    }

    public final void setChapter(Chapter chapter) {
        this.chapter = chapter;
    }

    public final void setChapterRecommendSource(Integer num) {
        this.chapterRecommendSource = num;
    }

    public final void setChargeInfo(ChargeContentModel chargeContentModel) {
        this.chargeInfo = chargeContentModel;
    }

    public final void setCoCreatorEdited(Boolean bool) {
        this.isCoCreatorEdited = bool;
    }

    public final void setCoCreatorModel(List<CoCreatorModel> list) {
        this.coCreatorModel = list;
    }

    public final void setCommentSocialModel(CommentSocialModel commentSocialModel) {
        this.commentSocialModel = commentSocialModel;
    }

    public final void setCoverAiFrameType(Integer num) {
        this.coverAiFrameType = num;
    }

    public final void setCoverChanged(boolean z) {
        this.isCoverChanged = z;
    }

    public final void setCoverCropOffsetX(float f) {
        this.coverCropOffsetX = f;
    }

    public final void setCoverCropOffsetY(float f) {
        this.coverCropOffsetY = f;
    }

    public final void setCoverImageEdited(boolean z) {
        this.isCoverImageEdited = z;
    }

    public final void setCoverImagePath(String str) {
        this.coverImagePath = str;
    }

    public final void setCoverImgModel(CoverImgModel coverImgModel) {
        this.coverImgModel = coverImgModel;
    }

    public final void setCoverPublishModel(CoverPublishModel coverPublishModel) {
        this.coverPublishModel = coverPublishModel;
    }

    public final void setCoverTextInfo(CoverTextInfo coverTextInfo) {
        this.coverTextInfo = coverTextInfo;
    }

    public final void setCoverToolsInfo(String str) {
        this.coverToolsInfo = str;
    }

    public final void setCoverTsp(float f) {
        this.coverTsp = f;
    }

    public final void setDisableDeleteTitleChain(boolean z) {
        this.disableDeleteTitleChain = z;
    }

    public final void setDualCamera(boolean z) {
        this.isDualCamera = z;
    }

    public final void setEditPageSaveLocal(boolean z) {
        this.isEditPageSaveLocal = z;
    }

    public final void setFamiliar(Boolean bool) {
        this.familiar = bool;
    }

    public final void setFirstImagePath(String str) {
        this.firstImagePath = str;
    }

    public final void setFirstPost(boolean z) {
        this.isFirstPost = z;
    }

    public final void setFixChain(String str) {
        this.fixChain = str;
    }

    public final void setFromShortCutPublish(boolean z) {
        this.isFromShortCutPublish = z;
    }

    public final void setHotSpotWord(String str) {
        this.hotSpotWord = str;
    }

    public final void setInterestGroupModel(InterestGroupModel interestGroupModel) {
        this.interestGroupModel = interestGroupModel;
    }

    public final void setNleCoverEditDraftModel(NleCoverEditDraftModel nleCoverEditDraftModel) {
        this.nleCoverEditDraftModel = nleCoverEditDraftModel;
    }

    public final void setNonCompileShareInfo(NonCompileShareInfo nonCompileShareInfo) {
        this.nonCompileShareInfo = nonCompileShareInfo;
    }

    public final void setNowPostType(Integer num) {
        this.nowPostType = num;
    }

    public final void setOpenPublicationExamineToken(String str) {
        this.openPublicationExamineToken = str;
    }

    public final void setOpenPublicationExamineType(Integer num) {
        this.openPublicationExamineType = num;
    }

    public final void setPublicTime(Long l) {
        this.publicTime = l;
    }

    public final void setPublishDeclare(String str) {
        this.publishDeclare = str;
    }

    public final void setPublishDeclareItem(PublishDeclareItem publishDeclareItem) {
        this.publishDeclareItem = publishDeclareItem;
    }

    public final void setPublishDeclareSelectFrom(String str) {
        this.publishDeclareSelectFrom = str;
    }

    public final void setPublishPhaseIsAfterSynthesis(boolean z) {
        this.publishPhaseIsAfterSynthesis = z;
    }

    public final void setPublishSafeModel(PublishSafeModel publishSafeModel) {
        this.publishSafeModel = publishSafeModel;
    }

    public final void setPublishVideoSyncModel(PublishVideoSyncModel publishVideoSyncModel) {
        this.publishVideoSyncModel = publishVideoSyncModel;
    }

    public final void setRecommendChapterApplyStatus(Integer num) {
        this.recommendChapterApplyStatus = num;
    }

    public final void setRelationTag(Integer num) {
        this.relationTag = num;
    }

    public final void setSaveModel(UploadSaveModel uploadSaveModel) {
        this.saveModel = uploadSaveModel;
    }

    public final void setShootCameraSource(Integer num) {
        this.shootCameraSource = num;
    }

    public final void setSocialExpressType(int i) {
        this.socialExpressType = i;
    }

    public final void setSynthesisProductHash(String str) {
        this.synthesisProductHash = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextImagePath(String str) {
        this.textImagePath = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUnmodifiablePublishParams(UnModifyPublishParams unModifyPublishParams) {
        this.unmodifiablePublishParams = unModifyPublishParams;
    }

    public final void setUseCoverNleEditor(Boolean bool) {
        this.useCoverNleEditor = bool;
    }

    public final void setVideoTransNoteModel(VideoTransNoteModel videoTransNoteModel) {
        this.videoTransNoteModel = videoTransNoteModel;
    }

    public final void setWorkSyncModel(WorkSyncModel workSyncModel) {
        this.workSyncModel = workSyncModel;
    }

    public final void setFlashMobTextExtra(List<TextExtraStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.flashMobTextExtra = list;
    }

    public final void setHashtagTextList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hashtagTextList = list;
    }

    public final void setMentionTextList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mentionTextList = list;
    }

    public final void setTextExtra(List<TextExtraStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textExtra = list;
    }

    public PublishModel(String str, float f, String str2, String str3, String str4, boolean z, String str5, float f2, float f3, CoverTextInfo coverTextInfo, List<TextExtraStruct> textExtra, UploadSaveModel uploadSaveModel, CoverPublishModel coverPublishModel, boolean z2, boolean z3, int i, int i2, UnModifyPublishParams unModifyPublishParams, String str6, List<String> mentionTextList, List<String> hashtagTextList, boolean z4, String str7, String str8, Integer num, String str9, List<CoCreatorModel> list, AddCompilationModel addCompilationModel, boolean z5, boolean z6, NleCoverEditDraftModel nleCoverEditDraftModel, boolean z7, Integer num2, Boolean bool, Chapter chapter, Integer num3, InterestGroupModel interestGroupModel, Integer num4, Boolean bool2, String str10, String str11, String str12, PublishSafeModel publishSafeModel, List<TextExtraStruct> flashMobTextExtra, boolean z8, PublishDeclareItem publishDeclareItem, ChargeContentModel chargeContentModel, WorkSyncModel workSyncModel, BindAwemeModel bindAwemeModel, Integer num5, CommentSocialModel commentSocialModel, Boolean bool3, PublishVideoSyncModel publishVideoSyncModel, Long l, VideoTransNoteModel videoTransNoteModel, Integer num6, NonCompileShareInfo nonCompileShareInfo, Integer num7, CoverImgModel coverImgModel) {
        Intrinsics.checkNotNullParameter(textExtra, "textExtra");
        Intrinsics.checkNotNullParameter(mentionTextList, "mentionTextList");
        Intrinsics.checkNotNullParameter(hashtagTextList, "hashtagTextList");
        Intrinsics.checkNotNullParameter(flashMobTextExtra, "flashMobTextExtra");
        this.text = str;
        this.coverTsp = f;
        this.coverImagePath = str2;
        this.firstImagePath = str3;
        this.textImagePath = str4;
        this.isFirstPost = z;
        this.hotSpotWord = str5;
        this.coverCropOffsetX = f2;
        this.coverCropOffsetY = f3;
        this.coverTextInfo = coverTextInfo;
        this.textExtra = textExtra;
        this.saveModel = uploadSaveModel;
        this.coverPublishModel = coverPublishModel;
        this.disableDeleteTitleChain = z2;
        this.isFromShortCutPublish = z3;
        this.socialExpressType = i;
        this.categoryDa = i2;
        this.unmodifiablePublishParams = unModifyPublishParams;
        this.fixChain = str6;
        this.mentionTextList = mentionTextList;
        this.hashtagTextList = hashtagTextList;
        this.publishPhaseIsAfterSynthesis = z4;
        this.synthesisProductHash = str7;
        this.title = str8;
        this.openPublicationExamineType = num;
        this.openPublicationExamineToken = str9;
        this.coCreatorModel = list;
        this.addCompilationModel = addCompilationModel;
        this.isCoverImageEdited = z5;
        this.isDualCamera = z6;
        this.nleCoverEditDraftModel = nleCoverEditDraftModel;
        this.isCoverChanged = z7;
        this.relationTag = num2;
        this.familiar = bool;
        this.chapter = chapter;
        this.nowPostType = num3;
        this.interestGroupModel = interestGroupModel;
        this.shootCameraSource = num4;
        this.isCoCreatorEdited = bool2;
        this.coverToolsInfo = str10;
        this.publishDeclare = str11;
        this.publishDeclareSelectFrom = str12;
        this.publishSafeModel = publishSafeModel;
        this.flashMobTextExtra = flashMobTextExtra;
        this.isEditPageSaveLocal = z8;
        this.publishDeclareItem = publishDeclareItem;
        this.chargeInfo = chargeContentModel;
        this.workSyncModel = workSyncModel;
        this.bindAwemeModel = bindAwemeModel;
        this.chapterRecommendSource = num5;
        this.commentSocialModel = commentSocialModel;
        this.useCoverNleEditor = bool3;
        this.publishVideoSyncModel = publishVideoSyncModel;
        this.publicTime = l;
        this.videoTransNoteModel = videoTransNoteModel;
        this.recommendChapterApplyStatus = num6;
        this.nonCompileShareInfo = nonCompileShareInfo;
        this.coverAiFrameType = num7;
        this.coverImgModel = coverImgModel;
    }
}
