package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C711530Roq;
import X.C731250SfY;
import X.C748230TGo;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAutoEnhanceInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniHDRLensNightInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.infini.recommend.RecommendFrameResult;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes11.dex */
public final class InfiniProjectData implements InfiniProjectDraftData, Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniProjectData> CREATOR = new Parcelable.Creator<InfiniProjectData>() { // from class: X.0TNB
        @Override // android.os.Parcelable.Creator
        public final InfiniProjectData[] newArray(int i) {
            return new InfiniProjectData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniProjectData createFromParcel(Parcel parcel) {
            InfiniAutoEnhanceInfo infiniAutoEnhanceInfoCreateFromParcel;
            InfiniProjectStickerData infiniProjectStickerDataCreateFromParcel;
            boolean z;
            InfiniProjectDataBackup infiniProjectDataBackupCreateFromParcel;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            PackDataList packDataList = (PackDataList) parcel.readParcelable(InfiniProjectData.class.getClassLoader());
            InfiniTimeStampData infiniTimeStampData = (InfiniTimeStampData) parcel.readSerializable();
            InfiniAudioModel infiniAudioModel = (InfiniAudioModel) parcel.readSerializable();
            InfiniPackData infiniPackDataCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                infiniAutoEnhanceInfoCreateFromParcel = null;
            } else {
                infiniAutoEnhanceInfoCreateFromParcel = InfiniAutoEnhanceInfo.CREATOR.createFromParcel(parcel);
            }
            InfiniAutoEnhanceInfo infiniAutoEnhanceInfo = infiniAutoEnhanceInfoCreateFromParcel;
            RecommendFrameResult recommendFrameResult = (RecommendFrameResult) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                infiniProjectStickerDataCreateFromParcel = null;
            } else {
                infiniProjectStickerDataCreateFromParcel = InfiniProjectStickerData.CREATOR.createFromParcel(parcel);
            }
            InfiniProjectStickerData infiniProjectStickerData = infiniProjectStickerDataCreateFromParcel;
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                infiniProjectDataBackupCreateFromParcel = null;
            } else {
                infiniProjectDataBackupCreateFromParcel = InfiniProjectDataBackup.CREATOR.createFromParcel(parcel);
            }
            InfiniProjectDataBackup infiniProjectDataBackup = infiniProjectDataBackupCreateFromParcel;
            if (parcel.readInt() != 0) {
                infiniPackDataCreateFromParcel = InfiniPackData.CREATOR.createFromParcel(parcel);
            }
            InfiniPackData infiniPackData = infiniPackDataCreateFromParcel;
            InfiniAdjustmentData infiniAdjustmentDataCreateFromParcel = InfiniAdjustmentData.CREATOR.createFromParcel(parcel);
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
            return new InfiniProjectData(packDataList, infiniTimeStampData, infiniAudioModel, infiniAutoEnhanceInfo, recommendFrameResult, infiniProjectStickerData, string, string2, z, infiniProjectDataBackup, infiniPackData, infiniAdjustmentDataCreateFromParcel, z2, z3, parcel.readString());
        }
    };

    @CCG(draftName = "adjustment_data", owner = "fanxiafei")
    public InfiniAdjustmentData adjustmentData;

    @SerializedName("audio_data")
    public InfiniAudioModel audioData;

    @SerializedName("auto_enhance_info")
    public InfiniAutoEnhanceInfo autoEnhanceInfo;

    @SuppressSaveToDraft
    public String capCutAfterCutCoverPath;

    @CCG(draftName = "cover_pack_data", owner = "xiongcen")
    public InfiniPackData coverPackData;

    @CCG(draftName = "data_backup", owner = "oujunli")
    public InfiniProjectDataBackup dataBackup;

    @SuppressSaveToDraft
    public String editorPrePage;

    @SuppressSaveToDraft
    public String enterFrom;

    @CCG(draftName = "is_cover_used_auto_cut", owner = "ouyangyuxiang")
    public boolean isCoverUsedAutoCut;

    @CCG(draftName = "is_user_click_auto_cut", owner = "ouyangyuxiang")
    public boolean isUserClickAutoCut;

    @CCG(draftName = "pack_data", owner = "zhaoleihe")
    public PackDataList packData;

    @SerializedName("project_sticker")
    public InfiniProjectStickerData projectStickerData;

    @SerializedName("recommend_cover_task_id")
    public String recommendCoverTaskId;

    @SerializedName("recommend_frame_result")
    public RecommendFrameResult recommendFrameResult;

    @CCG(draftName = "save_draft_from_hit_slides_cover", owner = "fanxiafei")
    public boolean saveDraftFromHitSlidesBigCoverAb;

    @SuppressSaveToDraft
    public String targetPackUUID;

    @SuppressSaveToDraft
    public InfiniTimeStampData timeStamp;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.packData, i);
        dest.writeSerializable(this.timeStamp);
        dest.writeSerializable(this.audioData);
        InfiniAutoEnhanceInfo infiniAutoEnhanceInfo = this.autoEnhanceInfo;
        if (infiniAutoEnhanceInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniAutoEnhanceInfo.writeToParcel(dest, i);
        }
        dest.writeSerializable(this.recommendFrameResult);
        InfiniProjectStickerData infiniProjectStickerData = this.projectStickerData;
        if (infiniProjectStickerData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniProjectStickerData.writeToParcel(dest, i);
        }
        dest.writeString(this.enterFrom);
        dest.writeString(this.targetPackUUID);
        dest.writeInt(this.saveDraftFromHitSlidesBigCoverAb ? 1 : 0);
        InfiniProjectDataBackup infiniProjectDataBackup = this.dataBackup;
        if (infiniProjectDataBackup == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniProjectDataBackup.writeToParcel(dest, i);
        }
        InfiniPackData infiniPackData = this.coverPackData;
        if (infiniPackData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniPackData.writeToParcel(dest, i);
        }
        this.adjustmentData.writeToParcel(dest, i);
        dest.writeInt(this.isCoverUsedAutoCut ? 1 : 0);
        dest.writeInt(this.isUserClickAutoCut ? 1 : 0);
        dest.writeString(this.capCutAfterCutCoverPath);
    }

    public final InfiniAdjustmentData getAdjustmentData() {
        return this.adjustmentData;
    }

    public final String getCapCutAfterCutCoverPath() {
        return this.capCutAfterCutCoverPath;
    }

    public final InfiniPackData getCoverPackData() {
        return this.coverPackData;
    }

    public final String getEditorPrePage() {
        return this.editorPrePage;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final List<InfiniPackData> getPackData() {
        return this.packData;
    }

    public final InfiniProjectDataBackup getProjectDataBackup() {
        return this.dataBackup;
    }

    public final String getRecommendCoverTaskId() {
        return this.recommendCoverTaskId;
    }

    public final RecommendFrameResult getRecommendFrameResult() {
        return this.recommendFrameResult;
    }

    public final boolean getSaveDraftFromHitSlidesBigCoverAb() {
        return this.saveDraftFromHitSlidesBigCoverAb;
    }

    public final String getTargetPackUUID() {
        return this.targetPackUUID;
    }

    public final InfiniTimeStampData getTimeStamp() {
        return this.timeStamp;
    }

    public final boolean isCoverUsedAutoCut() {
        return this.isCoverUsedAutoCut;
    }

    public final boolean isUserClickAutoCut() {
        return this.isUserClickAutoCut;
    }

    public final void clearProjectDataBackup() {
        InfiniProjectDataBackup infiniProjectDataBackup = this.dataBackup;
        if (infiniProjectDataBackup != null) {
            infiniProjectDataBackup.clearData();
        }
    }

    public final boolean isImageMode() {
        if (!isMultiImage() && !isSingleImage()) {
            return false;
        }
        return true;
    }

    public final boolean isOnePhoto() {
        if (!isSingleImage() && !isSingleImageAsVideo()) {
            return false;
        }
        return true;
    }

    public final boolean isSingleImage() {
        return isSingle(this.packData, AFLambdaS365S0000000_12.get$arr$(692));
    }

    public final boolean isSingleImageAsVideo() {
        return isSingle(this.packData, AFLambdaS362S0000000_9.get$arr$(355));
    }

    public final boolean isSingleVideo() {
        return isSingle(this.packData, AFLambdaS362S0000000_9.get$arr$(356));
    }

    public final boolean isSingleVideoWithMultiMaterials() {
        return isSingle(this.packData, AFLambdaS375S0000000_18.get$arr$(59));
    }

    public final boolean originDataTypeIsSingleImage() {
        return isSingle(this.packData, AFLambdaS375S0000000_18.get$arr$(60));
    }

    public final AigcInfoModel getAIGCInfoModel() {
        InfiniEditEffectData editPageEffectData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.packData);
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getAigcInfoModel();
        }
        return null;
    }

    public final AigcLivePhotoInfo getAILivePhotoInfo() {
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.packData);
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null) {
            return aigcInfoModel.getAigcLivePhotoInfo();
        }
        return null;
    }

    public final InfiniAudioModel getAudioData() {
        if (this.audioData == null) {
            this.audioData = new InfiniAudioModel();
        }
        InfiniAudioModel infiniAudioModel = this.audioData;
        Intrinsics.checkNotNull(infiniAudioModel);
        return infiniAudioModel;
    }

    public final void saveProjectData() {
        InfiniProjectDataBackup infiniProjectDataBackup = this.dataBackup;
        if (infiniProjectDataBackup != null) {
            infiniProjectDataBackup.updatePackData(this.packData);
        }
        InfiniProjectDataBackup infiniProjectDataBackup2 = this.dataBackup;
        if (infiniProjectDataBackup2 != null) {
            infiniProjectDataBackup2.updateAudioData(this.audioData);
        }
        this.audioData = new InfiniAudioModel();
    }

    public final InfiniAutoEnhanceInfo getAutoEnhanceInfo() {
        if (this.autoEnhanceInfo == null) {
            this.autoEnhanceInfo = new InfiniAutoEnhanceInfo(false, 0, true, "", new InfiniHDRLensNightInfo("", false, "", false, false, 0, 0));
        }
        InfiniAutoEnhanceInfo infiniAutoEnhanceInfo = this.autoEnhanceInfo;
        Intrinsics.checkNotNull(infiniAutoEnhanceInfo);
        return infiniAutoEnhanceInfo;
    }

    public final InfiniProjectStickerData getProjectStickerData() {
        InfiniProjectStickerData infiniProjectStickerData = this.projectStickerData;
        if (infiniProjectStickerData == null) {
            InfiniProjectStickerData infiniProjectStickerData2 = new InfiniProjectStickerData(null, false, "", null, null, CollectionsKt__CollectionsKt.emptyList(), "", null, null, null, null, null, null, null, null, null, null, new LinkedHashSet(), new LinkedHashSet());
            this.projectStickerData = infiniProjectStickerData2;
            return infiniProjectStickerData2;
        }
        return infiniProjectStickerData;
    }

    public final String getRecommendFrameZipUri() {
        String serverAlgorithmUri;
        String localAlgorithmUri;
        RecommendFrameResult recommendFrameResult = this.recommendFrameResult;
        if (recommendFrameResult == null || (serverAlgorithmUri = recommendFrameResult.getServerAlgorithmUri()) == null) {
            serverAlgorithmUri = "";
        }
        RecommendFrameResult recommendFrameResult2 = this.recommendFrameResult;
        if (recommendFrameResult2 == null || (localAlgorithmUri = recommendFrameResult2.getLocalAlgorithmUri()) == null) {
            localAlgorithmUri = "";
        }
        if (StringExtKt.isNotNullOrEmpty(serverAlgorithmUri)) {
            return serverAlgorithmUri;
        }
        if (!StringExtKt.isNotNullOrEmpty(localAlgorithmUri)) {
            return "";
        }
        return localAlgorithmUri;
    }

    public final boolean isMultiImage() {
        if (this.packData.size() <= 1) {
            return false;
        }
        PackDataList packDataList = this.packData;
        if (!(packDataList instanceof Collection) || !packDataList.isEmpty()) {
            Iterator<InfiniPackData> it = packDataList.iterator();
            while (it.hasNext()) {
                InfiniPackData next = it.next();
                Intrinsics.checkNotNull(next);
                if (!InfiniPackDataReviewerExtKt.LJJLIIIIJ(next)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean isSinglePackAndOriginDataTypeIsSingleVideo() {
        if (this.packData.size() == 1 && ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.packData)).getOriginDataList().size() == 1 && ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.packData)).getOriginDataList())).getType() == InfiniResourceMode.VIDEO) {
            return true;
        }
        return false;
    }

    public final boolean originDataHasAlbumSearchRecommend() {
        PackDataList packDataList = this.packData;
        if (!(packDataList instanceof Collection) || !packDataList.isEmpty()) {
            Iterator<InfiniPackData> it = packDataList.iterator();
            while (it.hasNext()) {
                if (it.next().originDataHasAlbumSearchRecommend()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean originDataTypeIsMultiPhoto() {
        PackDataList packDataList = this.packData;
        if (!(packDataList instanceof Collection) || !packDataList.isEmpty()) {
            Iterator<InfiniPackData> it = packDataList.iterator();
            while (it.hasNext()) {
                InfiniPackData next = it.next();
                Intrinsics.checkNotNull(next);
                if (!InfiniPackDataReviewerExtKt.LJJLIIIIJ(next)) {
                    return false;
                }
            }
        }
        return true;
    }

    public InfiniProjectData() {
        this(new PackDataList(), new InfiniTimeStampData(), new InfiniAudioModel(), new InfiniAutoEnhanceInfo(false, 0, true, "", new InfiniHDRLensNightInfo("", false, "", false, false, 0, 0)), null, new InfiniProjectStickerData(null, false, "", null, null, CollectionsKt__CollectionsKt.emptyList(), "", null, null, null, null, null, null, null, null, null, null, new LinkedHashSet(), new LinkedHashSet()), "", null, false, new InfiniProjectDataBackup(null, null), null, new InfiniAdjustmentData(false, false), false, false, null);
    }

    public final boolean isSingleVideoOriginDataIsMultiMaterials() {
        if (this.packData.size() == 1 && ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.packData)).getOriginDataList().size() > 1) {
            List<InfiniClipOriginalData> originDataList = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.packData)).getOriginDataList();
            if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                Iterator<T> it = originDataList.iterator();
                while (it.hasNext()) {
                    if (((InfiniClipOriginalData) it.next()).getType() == InfiniResourceMode.VIDEO) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isSlides() {
        if (this.packData.size() > 1) {
            PackDataList packDataList = this.packData;
            if (!(packDataList instanceof Collection) || !packDataList.isEmpty()) {
                Iterator<InfiniPackData> it = packDataList.iterator();
                while (it.hasNext()) {
                    List<InfiniClipOriginalData> originDataList = it.next().getOriginDataList();
                    if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                        Iterator<T> it2 = originDataList.iterator();
                        while (it2.hasNext()) {
                            if (((InfiniClipOriginalData) it2.next()).getType() == InfiniResourceMode.VIDEO) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final C711530Roq getMediaCount() {
        int i = 0;
        if (this.packData.size() == 1 && ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.packData)).getMobCutSameData() != null) {
            MobCutsameDataDraft mobCutSameData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.packData)).getMobCutSameData();
            Intrinsics.checkNotNull(mobCutSameData);
            return new C711530Roq(mobCutSameData.getVideoCnt(), mobCutSameData.getPicCnt(), 0);
        }
        Iterator<InfiniPackData> it = this.packData.iterator();
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            InfiniPackData next = it.next();
            Intrinsics.checkNotNull(next);
            if (InfiniPackDataReviewerExtKt.LJJJJLL(next)) {
                i3++;
            } else {
                int i4 = C748230TGo.LIZIZ[next.getMode().ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        i++;
                    } else {
                        Iterator<T> it2 = next.getOriginDataList().iterator();
                        while (it2.hasNext()) {
                            if (C748230TGo.LIZ[((InfiniClipOriginalData) it2.next()).getType().ordinal()] == 1) {
                                i2++;
                            } else {
                                i++;
                            }
                        }
                    }
                } else {
                    i2++;
                }
            }
        }
        return new C711530Roq(i, i2, i3);
    }

    public final void saveCoverPackData(InfiniPackData infiniPackData) {
        this.coverPackData = infiniPackData;
    }

    public final void setCapCutAfterCutCoverPath(String str) {
        this.capCutAfterCutCoverPath = str;
    }

    public final void setCoverUsedAutoCut(boolean z) {
        this.isCoverUsedAutoCut = z;
    }

    public final void setRecommendCoverTaskId(String str) {
        this.recommendCoverTaskId = str;
    }

    public final void setRecommendFrameResult(RecommendFrameResult recommendFrameResult) {
        this.recommendFrameResult = recommendFrameResult;
    }

    public final void setSaveDraftFromHitSlidesBigCoverAb(boolean z) {
        this.saveDraftFromHitSlidesBigCoverAb = z;
    }

    public final void setTargetPackUUID(String str) {
        this.targetPackUUID = str;
    }

    public final void setUserClickAutoCut(boolean z) {
        this.isUserClickAutoCut = z;
    }

    public final void syncAudioData(InfiniAudioModel infiniAudioModel) {
        this.audioData = infiniAudioModel;
    }

    public final void setAdjustmentData(InfiniAdjustmentData infiniAdjustmentData) {
        Intrinsics.checkNotNullParameter(infiniAdjustmentData, "<set-?>");
        this.adjustmentData = infiniAdjustmentData;
    }

    public final void setEditorPrePage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.editorPrePage = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setTimeStamp(InfiniTimeStampData infiniTimeStampData) {
        Intrinsics.checkNotNullParameter(infiniTimeStampData, "<set-?>");
        this.timeStamp = infiniTimeStampData;
    }

    /* renamed from: com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData$isSingle$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends Lambda implements Function1<InfiniPackData, Boolean> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(InfiniPackData infiniPackData) {
            InfiniPackData it = infiniPackData;
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.TRUE;
        }
    }

    public final void syncPackData(List<InfiniPackData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.packData.clear();
        this.packData.addAll(data);
    }

    public final void addOrReplaceLocalFeature(String str) {
        if (this.recommendFrameResult == null) {
            this.recommendFrameResult = new RecommendFrameResult();
        }
        RecommendFrameResult recommendFrameResult = this.recommendFrameResult;
        if (recommendFrameResult != null) {
            recommendFrameResult.setLocalFeature(str);
        }
    }

    public final RecommendFrameResult setRecommendFrameResult(C731250SfY c731250SfY) {
        String str;
        if (this.recommendFrameResult == null) {
            this.recommendFrameResult = new RecommendFrameResult();
        }
        RecommendFrameResult recommendFrameResult = this.recommendFrameResult;
        if (recommendFrameResult != null) {
            String str2 = null;
            if (c731250SfY != null) {
                str = c731250SfY.LIZ;
            } else {
                str = null;
            }
            recommendFrameResult.setServerAlgorithmUri(str);
            if (c731250SfY != null) {
                str2 = c731250SfY.LIZIZ;
            }
            recommendFrameResult.setLocalAlgorithmUri(str2);
        }
        return this.recommendFrameResult;
    }

    public final void updatePackData(InfiniPackData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<InfiniPackData> it = this.packData.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getUuid(), data.getUuid())) {
                if (i != -1) {
                    this.packData.set(i, data);
                    return;
                }
                return;
            }
            i++;
        }
    }

    public final void setAIGCLivePhotoInfo(Function1<? super AigcLivePhotoInfo, Unit> builder) {
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        AigcLivePhotoInfo aigcLivePhotoInfoCopy;
        InfiniEditEffectData editPageEffectData2;
        AigcInfoModel aigcInfoModel2;
        AigcLivePhotoInfo aigcLivePhotoInfo;
        Intrinsics.checkNotNullParameter(builder, "builder");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.packData);
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null) {
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.packData);
            if (infiniPackData2 != null && (editPageEffectData2 = infiniPackData2.getEditPageEffectData()) != null && (aigcInfoModel2 = editPageEffectData2.getAigcInfoModel()) != null && (aigcLivePhotoInfo = aigcInfoModel2.getAigcLivePhotoInfo()) != null && (aigcLivePhotoInfoCopy = aigcLivePhotoInfo.copy(aigcLivePhotoInfo.mode, aigcLivePhotoInfo.fromTaskId, aigcLivePhotoInfo.taskId, aigcLivePhotoInfo.taskStatus, aigcLivePhotoInfo.effect, aigcLivePhotoInfo.taskProgress, aigcLivePhotoInfo.estimatedMinutes, aigcLivePhotoInfo.isSyncToAsync, aigcLivePhotoInfo.originalImage, aigcLivePhotoInfo.livePhotoResult, aigcLivePhotoInfo.aiType, aigcLivePhotoInfo.scene, aigcLivePhotoInfo.draftIsAutoUpdate, aigcLivePhotoInfo.isAigcRequestingUseExpand, aigcLivePhotoInfo.isAigcRequestingUseErase, aigcLivePhotoInfo.loraAigcInfoExtra, aigcLivePhotoInfo.extra)) != null) {
                builder.invoke(aigcLivePhotoInfoCopy);
            } else {
                aigcLivePhotoInfoCopy = null;
            }
            aigcInfoModel.setAigcLivePhotoInfo(aigcLivePhotoInfoCopy);
        }
    }

    private final boolean isSingle(CopyOnWriteArrayList<InfiniPackData> copyOnWriteArrayList, Function1<? super InfiniPackData, Boolean> function1) {
        InfiniPackData next;
        if (copyOnWriteArrayList.size() != 1) {
            return false;
        }
        Iterator<InfiniPackData> it = copyOnWriteArrayList.iterator();
        if (!it.hasNext() || (next = it.next()) == null || !function1.invoke(next).booleanValue()) {
            return false;
        }
        return true;
    }

    public InfiniProjectData(PackDataList packData, InfiniTimeStampData timeStamp, InfiniAudioModel infiniAudioModel, InfiniAutoEnhanceInfo infiniAutoEnhanceInfo, RecommendFrameResult recommendFrameResult, InfiniProjectStickerData infiniProjectStickerData, String enterFrom, String str, boolean z, InfiniProjectDataBackup infiniProjectDataBackup, InfiniPackData infiniPackData, InfiniAdjustmentData adjustmentData, boolean z2, boolean z3, String str2) {
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(adjustmentData, "adjustmentData");
        this.packData = packData;
        this.timeStamp = timeStamp;
        this.audioData = infiniAudioModel;
        this.autoEnhanceInfo = infiniAutoEnhanceInfo;
        this.recommendFrameResult = recommendFrameResult;
        this.projectStickerData = infiniProjectStickerData;
        this.enterFrom = enterFrom;
        this.targetPackUUID = str;
        this.saveDraftFromHitSlidesBigCoverAb = z;
        this.dataBackup = infiniProjectDataBackup;
        this.coverPackData = infiniPackData;
        this.adjustmentData = adjustmentData;
        this.isCoverUsedAutoCut = z2;
        this.isUserClickAutoCut = z3;
        this.capCutAfterCutCoverPath = str2;
        this.editorPrePage = "unknown";
        this.recommendCoverTaskId = "";
    }
}
