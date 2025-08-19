package com.ss.android.ugc.aweme.shortvideo.infini;

import O.O;
import X.C1G59;
import X.C417770GJo;
import X.C767430Two;
import X.InterfaceC760420TlV;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackgroundData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditStateData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEraseData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniExternalTrackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackBrushData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSecurityData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniSmartBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniTranscodingData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniVideoTransNoteData;
import com.ss.android.ugc.aweme.shortvideo.infini.MobCutsameDataDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiCommonData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitleData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPacType;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackFrameMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPackData implements InterfaceC760420TlV, Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniPackData> CREATOR = new Parcelable.Creator<InfiniPackData>() { // from class: X.0TlC
        @Override // android.os.Parcelable.Creator
        public final InfiniPackData[] newArray(int i) {
            return new InfiniPackData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniPackData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            InfiniEditEffectData infiniEditEffectDataCreateFromParcel;
            InfiniSubtitlesTemplateData infiniSubtitlesTemplateDataCreateFromParcel;
            InfiniCanvasBackgroundData infiniCanvasBackgroundDataCreateFromParcel;
            MobCutsameDataDraft mobCutsameDataDraftCreateFromParcel;
            InfiniPackLivePhotoData infiniPackLivePhotoDataCreateFromParcel;
            boolean z2;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) parcel.readSerializable();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readSerializable());
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(InfiniExternalTrackData.CREATOR.createFromParcel(parcel));
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            InfiniPackCoverModel infiniPackCoverModelCreateFromParcel = InfiniPackCoverModel.CREATOR.createFromParcel(parcel);
            FilterModel filterModel = (FilterModel) parcel.readParcelable(InfiniPackData.class.getClassLoader());
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList3.add(parcel.readParcelable(InfiniPackData.class.getClassLoader()));
            }
            InfiniFilterData infiniFilterData = (InfiniFilterData) parcel.readParcelable(InfiniPackData.class.getClassLoader());
            InfiniAdvanceEditEffectData infiniAdvanceEditEffectDataCreateFromParcel = InfiniAdvanceEditEffectData.CREATOR.createFromParcel(parcel);
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            int i7 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList4.add(SlotAdjustment.CREATOR.createFromParcel(parcel));
            }
            InfiniPackSyntheticData infiniPackSyntheticDataCreateFromParcel = InfiniPackSyntheticData.CREATOR.createFromParcel(parcel);
            InfiniResourceMode infiniResourceModeValueOf = InfiniResourceMode.valueOf(parcel.readString());
            InfiniPackMode infiniPackModeValueOf = InfiniPackMode.valueOf(parcel.readString());
            InfiniPackFrameMode infiniPackFrameModeValueOf = InfiniPackFrameMode.valueOf(parcel.readString());
            InfiniPackStickerData infiniPackStickerDataCreateFromParcel = InfiniPackStickerData.CREATOR.createFromParcel(parcel);
            InfiniAdvanceEditorData infiniAdvanceEditorData = (InfiniAdvanceEditorData) parcel.readSerializable();
            InfiniNativeTextData infiniNativeTextData = (InfiniNativeTextData) parcel.readSerializable();
            InfiniTranscodingData infiniTranscodingData = (InfiniTranscodingData) parcel.readSerializable();
            InfiniAdjustData infiniAdjustData = (InfiniAdjustData) parcel.readSerializable();
            GestureSupport gestureSupport = (GestureSupport) parcel.readParcelable(InfiniPackData.class.getClassLoader());
            InfiniEditStateData infiniEditStateData = (InfiniEditStateData) parcel.readSerializable();
            InfiniAudioEffectData infiniAudioEffectData = (InfiniAudioEffectData) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                infiniEditEffectDataCreateFromParcel = null;
            } else {
                infiniEditEffectDataCreateFromParcel = InfiniEditEffectData.CREATOR.createFromParcel(parcel);
            }
            InfiniEditEffectData infiniEditEffectData = infiniEditEffectDataCreateFromParcel;
            InfiniBeautyData infiniBeautyDataCreateFromParcel = InfiniBeautyData.CREATOR.createFromParcel(parcel);
            InfiniSubtitleData infiniSubtitleData = (InfiniSubtitleData) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                infiniSubtitlesTemplateDataCreateFromParcel = null;
            } else {
                infiniSubtitlesTemplateDataCreateFromParcel = InfiniSubtitlesTemplateData.CREATOR.createFromParcel(parcel);
            }
            InfiniSubtitlesTemplateData infiniSubtitlesTemplateData = infiniSubtitlesTemplateDataCreateFromParcel;
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                infiniCanvasBackgroundDataCreateFromParcel = null;
            } else {
                infiniCanvasBackgroundDataCreateFromParcel = InfiniCanvasBackgroundData.CREATOR.createFromParcel(parcel);
            }
            InfiniCanvasBackgroundData infiniCanvasBackgroundData = infiniCanvasBackgroundDataCreateFromParcel;
            InfiniPackSecurityData infiniPackSecurityData = (InfiniPackSecurityData) parcel.readSerializable();
            InfiniPackBrushData infiniPackBrushData = (InfiniPackBrushData) parcel.readSerializable();
            InfiniSmartBeautyData infiniSmartBeautyData = (InfiniSmartBeautyData) parcel.readSerializable();
            AIImageExpandData aIImageExpandData = (AIImageExpandData) parcel.readSerializable();
            InfiniPacType infiniPacTypeValueOf = InfiniPacType.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                mobCutsameDataDraftCreateFromParcel = null;
            } else {
                mobCutsameDataDraftCreateFromParcel = MobCutsameDataDraft.CREATOR.createFromParcel(parcel);
            }
            MobCutsameDataDraft mobCutsameDataDraft = mobCutsameDataDraftCreateFromParcel;
            if (parcel.readInt() == 0) {
                infiniPackLivePhotoDataCreateFromParcel = null;
            } else {
                infiniPackLivePhotoDataCreateFromParcel = InfiniPackLivePhotoData.CREATOR.createFromParcel(parcel);
            }
            InfiniPackLivePhotoData infiniPackLivePhotoData = infiniPackLivePhotoDataCreateFromParcel;
            InfiniEraseData infiniEraseData = (InfiniEraseData) parcel.readSerializable();
            InfiniAiEnhanceData infiniAiEnhanceDataCreateFromParcel = InfiniAiEnhanceData.CREATOR.createFromParcel(parcel);
            InfiniAiCommonData infiniAiCommonDataCreateFromParcel = InfiniAiCommonData.CREATOR.createFromParcel(parcel);
            InfiniVideoTransNoteData infiniVideoTransNoteData = (InfiniVideoTransNoteData) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new InfiniPackData(string, infiniClipOriginalData, arrayList, arrayList2, string2, string3, string4, infiniPackCoverModelCreateFromParcel, filterModel, arrayList3, infiniFilterData, infiniAdvanceEditEffectDataCreateFromParcel, boolValueOf, arrayList4, infiniPackSyntheticDataCreateFromParcel, infiniResourceModeValueOf, infiniPackModeValueOf, infiniPackFrameModeValueOf, infiniPackStickerDataCreateFromParcel, infiniAdvanceEditorData, infiniNativeTextData, infiniTranscodingData, infiniAdjustData, gestureSupport, infiniEditStateData, infiniAudioEffectData, infiniEditEffectData, infiniBeautyDataCreateFromParcel, infiniSubtitleData, infiniSubtitlesTemplateData, string5, infiniCanvasBackgroundData, infiniPackSecurityData, infiniPackBrushData, infiniSmartBeautyData, aIImageExpandData, infiniPacTypeValueOf, mobCutsameDataDraft, infiniPackLivePhotoData, infiniEraseData, infiniAiEnhanceDataCreateFromParcel, infiniAiCommonDataCreateFromParcel, infiniVideoTransNoteData, boolValueOf2, numValueOf);
        }
    };

    @CCG(draftName = "nle_string", owner = "zhaoleihe")
    public String _nleString;

    @CCG(draftName = "adjust_data", owner = "hongchen.swl")
    public InfiniAdjustData adjustData;

    @CCG(draftName = "advance_edit_effect_data", owner = "huangmingfeng.ashen")
    public InfiniAdvanceEditEffectData advanceEditEffectData;

    @CCG(draftName = "infini_advance_editor_data", owner = "zhangdaoyi")
    public InfiniAdvanceEditorData advanceEditorData;

    @CCG(draftName = "ai_common", owner = "cuibohan")
    public InfiniAiCommonData aiCommonData;

    @CCG(draftName = "ai_enhance", owner = "niudongkai")
    public InfiniAiEnhanceData aiEnhanceData;

    @CCG(draftName = "ai_image_expand_data", owner = "pengzipei")
    public AIImageExpandData aiImageExpandData;

    @CCG(draftName = "aigc_set_cover_by_self", owner = "zhaiwenhao.24")
    public Boolean aigcSetCoverBySelf;

    @CCG(draftName = "audio_effect_data", owner = "zhangjianfeng")
    public InfiniAudioEffectData audioEffectData;

    @CCG(draftName = "brush_data", owner = "zhangdaoyi")
    public InfiniPackBrushData brushData;

    @CCG(draftName = "canvas_bg_data", owner = "zhaoleihe")
    public InfiniCanvasBackgroundData canvasBgData;

    @CCG(draftName = "pack_cover", owner = "fanxiafei")
    public InfiniPackCoverModel coverModel;

    @CCG(draftName = "cover_origin_url", owner = "daiyiming")
    public String coverOriginUrl;

    @CCG(draftName = "cover_url", owner = "daiyiming")
    public String coverUrl;

    @CCG(draftName = "edit_page_slide_effect_data", owner = "hongchen.swl")
    public InfiniEditEffectData editPageEffectData;

    @CCG(draftName = "edited_data", owner = "pengzipei")
    public InfiniEditStateData editedData;

    @CCG(draftName = "erase_data", owner = "oujunli")
    public InfiniEraseData eraseData;

    @CCG(draftName = "external_tracks", owner = "liuhao.65537")
    public List<InfiniExternalTrackData> externalTracks;

    @CCG(draftName = "filter_data", owner = "zachary.gao")
    public InfiniFilterData filterData;

    @CCG(draftName = "filter_model_list", owner = "zhaodajun")
    public List<FilterModel> filterList;

    @CCG(draftName = "filter_model", owner = "pengzipei")
    public FilterModel filterModel;

    @CCG(draftName = "gesture_support", owner = "wangzheng.hz")
    public GestureSupport gestureSupport;

    @CCG(draftName = "infini_beauty_data", owner = "penggongwei")
    public InfiniBeautyData infiniBeautyData;

    @CCG(draftName = "is_black_frame", owner = "zhaiwenhao.24")
    public Integer isBlackFrame;

    @CCG(draftName = "is_use_advanced_edit_audio", owner = "liujinglin.0102")
    public Boolean isUseAdvancedEditAudio;

    @CCG(draftName = "live_photo_data", owner = "huangmingfeng.ashen")
    public InfiniPackLivePhotoData livePhotoData;

    @CCG(draftName = "cut_same_album_auto_film_mob_new", owner = "chenqian.io")
    public MobCutsameDataDraft mobCutSameData;

    @CCG(draftName = "infini_native_text_data", owner = "zhangdaoyi")
    public InfiniNativeTextData nativeTextData;

    @CCG(draftName = "original_data_list", owner = "pengzipei")
    public List<InfiniClipOriginalData> originDataList;

    @CCG(draftName = "original_data", owner = "hongchen.swl")
    public InfiniClipOriginalData originalData;

    @CCG(draftName = "pack_composer_id", owner = "wangzheng")
    public String packComposerId;

    @CCG(draftName = "pack_frame_mode", owner = "zhaoleihe")
    public InfiniPackFrameMode packFrameMode;

    @CCG(draftName = "pack_mode", owner = "hongchen.swl")
    public InfiniPackMode packMode;

    @CCG(draftName = "pack_type", owner = "zhangjianfeng.0525")
    public InfiniPacType packType;

    @CCG(draftName = "mode", owner = "hongchen.swl")
    public InfiniResourceMode resourceMode;

    @CCG(draftName = "security_data", owner = "pengzipei")
    public InfiniPackSecurityData securityData;

    @CCG(draftName = "adjustment_list", owner = "fanxiafei")
    public List<SlotAdjustment> slotAdjustment;

    @CCG(draftName = "smart_beauty_data", owner = "oujunli")
    public InfiniSmartBeautyData smartBeautyData;

    @CCG(draftName = "sticker_data", owner = "zhaoleihe")
    public InfiniPackStickerData stickerData;

    @CCG(draftName = "subtitle_data", owner = "zhangjianfeng")
    public InfiniSubtitleData subtitleData;

    @CCG(draftName = "subtitles_template", owner = "wangzheng")
    public InfiniSubtitlesTemplateData subtitlesTemplate;

    @CCG(draftName = "synthetic_data", owner = "zhaoleihe")
    public volatile InfiniPackSyntheticData syntheticData;

    @CCG(draftName = "transcoding_data", owner = "hongchen.swl")
    public InfiniTranscodingData transcodingData;

    @CCG(draftName = UserBox.TYPE, owner = "zhaoleihe")
    public String uuid;

    @CCG(draftName = "video_trans_note_data", owner = "litao.o")
    public InfiniVideoTransNoteData videoTransNoteData;

    private final InfiniClipOriginalData component2() {
        return this.originalData;
    }

    private final List<InfiniExternalTrackData> component4() {
        return this.externalTracks;
    }

    public static /* synthetic */ void getFilterData$annotations() {
    }

    @Deprecated(message = "废弃, 使用filterData")
    public static /* synthetic */ void getFilterList$annotations() {
    }

    @Deprecated(message = "废弃, 使用filterData")
    public static /* synthetic */ void getFilterModel$annotations() {
    }

    @Deprecated(message = "一期没考虑多段的情况，应该是个list，二期后已废弃")
    public static /* synthetic */ void getOriginalData$annotations() {
    }

    @Deprecated(message = "一期没考虑多段的情况，这里只是针对clip的，二期已废弃")
    public static /* synthetic */ void getResourceMode$annotations() {
    }

    public final InfiniPackData copy(String uuid, InfiniClipOriginalData originalData, List<InfiniClipOriginalData> originDataList, List<InfiniExternalTrackData> externalTracks, String str, String str2, String str3, InfiniPackCoverModel coverModel, FilterModel filterModel, List<FilterModel> filterList, InfiniFilterData filterData, InfiniAdvanceEditEffectData advanceEditEffectData, Boolean bool, List<SlotAdjustment> slotAdjustment, InfiniPackSyntheticData syntheticData, InfiniResourceMode resourceMode, InfiniPackMode packMode, InfiniPackFrameMode packFrameMode, InfiniPackStickerData stickerData, InfiniAdvanceEditorData advanceEditorData, InfiniNativeTextData infiniNativeTextData, InfiniTranscodingData infiniTranscodingData, InfiniAdjustData adjustData, GestureSupport gestureSupport, InfiniEditStateData editedData, InfiniAudioEffectData infiniAudioEffectData, InfiniEditEffectData infiniEditEffectData, InfiniBeautyData infiniBeautyData, InfiniSubtitleData infiniSubtitleData, InfiniSubtitlesTemplateData infiniSubtitlesTemplateData, String str4, InfiniCanvasBackgroundData infiniCanvasBackgroundData, InfiniPackSecurityData securityData, InfiniPackBrushData brushData, InfiniSmartBeautyData smartBeautyData, AIImageExpandData aiImageExpandData, InfiniPacType packType, MobCutsameDataDraft mobCutsameDataDraft, InfiniPackLivePhotoData infiniPackLivePhotoData, InfiniEraseData eraseData, InfiniAiEnhanceData aiEnhanceData, InfiniAiCommonData aiCommonData, InfiniVideoTransNoteData infiniVideoTransNoteData, Boolean bool2, Integer num) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(originalData, "originalData");
        Intrinsics.checkNotNullParameter(originDataList, "originDataList");
        Intrinsics.checkNotNullParameter(externalTracks, "externalTracks");
        Intrinsics.checkNotNullParameter(coverModel, "coverModel");
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        Intrinsics.checkNotNullParameter(filterData, "filterData");
        Intrinsics.checkNotNullParameter(advanceEditEffectData, "advanceEditEffectData");
        Intrinsics.checkNotNullParameter(slotAdjustment, "slotAdjustment");
        Intrinsics.checkNotNullParameter(syntheticData, "syntheticData");
        Intrinsics.checkNotNullParameter(resourceMode, "resourceMode");
        Intrinsics.checkNotNullParameter(packMode, "packMode");
        Intrinsics.checkNotNullParameter(packFrameMode, "packFrameMode");
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        Intrinsics.checkNotNullParameter(advanceEditorData, "advanceEditorData");
        Intrinsics.checkNotNullParameter(adjustData, "adjustData");
        Intrinsics.checkNotNullParameter(editedData, "editedData");
        Intrinsics.checkNotNullParameter(infiniBeautyData, "infiniBeautyData");
        Intrinsics.checkNotNullParameter(securityData, "securityData");
        Intrinsics.checkNotNullParameter(brushData, "brushData");
        Intrinsics.checkNotNullParameter(smartBeautyData, "smartBeautyData");
        Intrinsics.checkNotNullParameter(aiImageExpandData, "aiImageExpandData");
        Intrinsics.checkNotNullParameter(packType, "packType");
        Intrinsics.checkNotNullParameter(eraseData, "eraseData");
        Intrinsics.checkNotNullParameter(aiEnhanceData, "aiEnhanceData");
        Intrinsics.checkNotNullParameter(aiCommonData, "aiCommonData");
        return new InfiniPackData(uuid, originalData, originDataList, externalTracks, str, str2, str3, coverModel, filterModel, filterList, filterData, advanceEditEffectData, bool, slotAdjustment, syntheticData, resourceMode, packMode, packFrameMode, stickerData, advanceEditorData, infiniNativeTextData, infiniTranscodingData, adjustData, gestureSupport, editedData, infiniAudioEffectData, infiniEditEffectData, infiniBeautyData, infiniSubtitleData, infiniSubtitlesTemplateData, str4, infiniCanvasBackgroundData, securityData, brushData, smartBeautyData, aiImageExpandData, packType, mobCutsameDataDraft, infiniPackLivePhotoData, eraseData, aiEnhanceData, aiCommonData, infiniVideoTransNoteData, bool2, num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniPackData)) {
            return false;
        }
        InfiniPackData infiniPackData = (InfiniPackData) obj;
        return Intrinsics.areEqual(this.uuid, infiniPackData.uuid) && Intrinsics.areEqual(this.originalData, infiniPackData.originalData) && Intrinsics.areEqual(this.originDataList, infiniPackData.originDataList) && Intrinsics.areEqual(this.externalTracks, infiniPackData.externalTracks) && Intrinsics.areEqual(this._nleString, infiniPackData._nleString) && Intrinsics.areEqual(this.coverUrl, infiniPackData.coverUrl) && Intrinsics.areEqual(this.coverOriginUrl, infiniPackData.coverOriginUrl) && Intrinsics.areEqual(this.coverModel, infiniPackData.coverModel) && Intrinsics.areEqual(this.filterModel, infiniPackData.filterModel) && Intrinsics.areEqual(this.filterList, infiniPackData.filterList) && Intrinsics.areEqual(this.filterData, infiniPackData.filterData) && Intrinsics.areEqual(this.advanceEditEffectData, infiniPackData.advanceEditEffectData) && Intrinsics.areEqual(this.isUseAdvancedEditAudio, infiniPackData.isUseAdvancedEditAudio) && Intrinsics.areEqual(this.slotAdjustment, infiniPackData.slotAdjustment) && Intrinsics.areEqual(this.syntheticData, infiniPackData.syntheticData) && this.resourceMode == infiniPackData.resourceMode && this.packMode == infiniPackData.packMode && this.packFrameMode == infiniPackData.packFrameMode && Intrinsics.areEqual(this.stickerData, infiniPackData.stickerData) && Intrinsics.areEqual(this.advanceEditorData, infiniPackData.advanceEditorData) && Intrinsics.areEqual(this.nativeTextData, infiniPackData.nativeTextData) && Intrinsics.areEqual(this.transcodingData, infiniPackData.transcodingData) && Intrinsics.areEqual(this.adjustData, infiniPackData.adjustData) && Intrinsics.areEqual(this.gestureSupport, infiniPackData.gestureSupport) && Intrinsics.areEqual(this.editedData, infiniPackData.editedData) && Intrinsics.areEqual(this.audioEffectData, infiniPackData.audioEffectData) && Intrinsics.areEqual(this.editPageEffectData, infiniPackData.editPageEffectData) && Intrinsics.areEqual(this.infiniBeautyData, infiniPackData.infiniBeautyData) && Intrinsics.areEqual(this.subtitleData, infiniPackData.subtitleData) && Intrinsics.areEqual(this.subtitlesTemplate, infiniPackData.subtitlesTemplate) && Intrinsics.areEqual(this.packComposerId, infiniPackData.packComposerId) && Intrinsics.areEqual(this.canvasBgData, infiniPackData.canvasBgData) && Intrinsics.areEqual(this.securityData, infiniPackData.securityData) && Intrinsics.areEqual(this.brushData, infiniPackData.brushData) && Intrinsics.areEqual(this.smartBeautyData, infiniPackData.smartBeautyData) && Intrinsics.areEqual(this.aiImageExpandData, infiniPackData.aiImageExpandData) && this.packType == infiniPackData.packType && Intrinsics.areEqual(this.mobCutSameData, infiniPackData.mobCutSameData) && Intrinsics.areEqual(this.livePhotoData, infiniPackData.livePhotoData) && Intrinsics.areEqual(this.eraseData, infiniPackData.eraseData) && Intrinsics.areEqual(this.aiEnhanceData, infiniPackData.aiEnhanceData) && Intrinsics.areEqual(this.aiCommonData, infiniPackData.aiCommonData) && Intrinsics.areEqual(this.videoTransNoteData, infiniPackData.videoTransNoteData) && Intrinsics.areEqual(this.aigcSetCoverBySelf, infiniPackData.aigcSetCoverBySelf) && Intrinsics.areEqual(this.isBlackFrame, infiniPackData.isBlackFrame);
    }

    public int hashCode() {
        int iHashCode = ((((((this.uuid.hashCode() * 31) + this.originalData.hashCode()) * 31) + this.originDataList.hashCode()) * 31) + this.externalTracks.hashCode()) * 31;
        String str = this._nleString;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.coverUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverOriginUrl;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.coverModel.hashCode()) * 31;
        FilterModel filterModel = this.filterModel;
        int iHashCode5 = (((((((iHashCode4 + (filterModel == null ? 0 : filterModel.hashCode())) * 31) + this.filterList.hashCode()) * 31) + this.filterData.hashCode()) * 31) + this.advanceEditEffectData.hashCode()) * 31;
        Boolean bool = this.isUseAdvancedEditAudio;
        int iHashCode6 = (((((((((((((((iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31) + this.slotAdjustment.hashCode()) * 31) + this.syntheticData.hashCode()) * 31) + this.resourceMode.hashCode()) * 31) + this.packMode.hashCode()) * 31) + this.packFrameMode.hashCode()) * 31) + this.stickerData.hashCode()) * 31) + this.advanceEditorData.hashCode()) * 31;
        InfiniNativeTextData infiniNativeTextData = this.nativeTextData;
        int iHashCode7 = (iHashCode6 + (infiniNativeTextData == null ? 0 : infiniNativeTextData.hashCode())) * 31;
        InfiniTranscodingData infiniTranscodingData = this.transcodingData;
        int iHashCode8 = (((iHashCode7 + (infiniTranscodingData == null ? 0 : infiniTranscodingData.hashCode())) * 31) + this.adjustData.hashCode()) * 31;
        GestureSupport gestureSupport = this.gestureSupport;
        int iHashCode9 = (((iHashCode8 + (gestureSupport == null ? 0 : gestureSupport.hashCode())) * 31) + this.editedData.hashCode()) * 31;
        InfiniAudioEffectData infiniAudioEffectData = this.audioEffectData;
        int iHashCode10 = (iHashCode9 + (infiniAudioEffectData == null ? 0 : infiniAudioEffectData.hashCode())) * 31;
        InfiniEditEffectData infiniEditEffectData = this.editPageEffectData;
        int iHashCode11 = (((iHashCode10 + (infiniEditEffectData == null ? 0 : infiniEditEffectData.hashCode())) * 31) + this.infiniBeautyData.hashCode()) * 31;
        InfiniSubtitleData infiniSubtitleData = this.subtitleData;
        int iHashCode12 = (iHashCode11 + (infiniSubtitleData == null ? 0 : infiniSubtitleData.hashCode())) * 31;
        InfiniSubtitlesTemplateData infiniSubtitlesTemplateData = this.subtitlesTemplate;
        int iHashCode13 = (iHashCode12 + (infiniSubtitlesTemplateData == null ? 0 : infiniSubtitlesTemplateData.hashCode())) * 31;
        String str4 = this.packComposerId;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        InfiniCanvasBackgroundData infiniCanvasBackgroundData = this.canvasBgData;
        int iHashCode15 = (((((((((((iHashCode14 + (infiniCanvasBackgroundData == null ? 0 : infiniCanvasBackgroundData.hashCode())) * 31) + this.securityData.hashCode()) * 31) + this.brushData.hashCode()) * 31) + this.smartBeautyData.hashCode()) * 31) + this.aiImageExpandData.hashCode()) * 31) + this.packType.hashCode()) * 31;
        MobCutsameDataDraft mobCutsameDataDraft = this.mobCutSameData;
        int iHashCode16 = (iHashCode15 + (mobCutsameDataDraft == null ? 0 : mobCutsameDataDraft.hashCode())) * 31;
        InfiniPackLivePhotoData infiniPackLivePhotoData = this.livePhotoData;
        int iHashCode17 = (((((((iHashCode16 + (infiniPackLivePhotoData == null ? 0 : infiniPackLivePhotoData.hashCode())) * 31) + this.eraseData.hashCode()) * 31) + this.aiEnhanceData.hashCode()) * 31) + this.aiCommonData.hashCode()) * 31;
        InfiniVideoTransNoteData infiniVideoTransNoteData = this.videoTransNoteData;
        int iHashCode18 = (iHashCode17 + (infiniVideoTransNoteData == null ? 0 : infiniVideoTransNoteData.hashCode())) * 31;
        Boolean bool2 = this.aigcSetCoverBySelf;
        int iHashCode19 = (iHashCode18 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.isBlackFrame;
        return iHashCode19 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "InfiniPackData(uuid=" + this.uuid + ", originalData=" + this.originalData + ", originDataList=" + this.originDataList + ", externalTracks=" + this.externalTracks + ", _nleString=" + this._nleString + ", coverUrl=" + this.coverUrl + ", coverOriginUrl=" + this.coverOriginUrl + ", coverModel=" + this.coverModel + ", filterModel=" + this.filterModel + ", filterList=" + this.filterList + ", filterData=" + this.filterData + ", advanceEditEffectData=" + this.advanceEditEffectData + ", isUseAdvancedEditAudio=" + this.isUseAdvancedEditAudio + ", slotAdjustment=" + this.slotAdjustment + ", syntheticData=" + this.syntheticData + ", resourceMode=" + this.resourceMode + ", packMode=" + this.packMode + ", packFrameMode=" + this.packFrameMode + ", stickerData=" + this.stickerData + ", advanceEditorData=" + this.advanceEditorData + ", nativeTextData=" + this.nativeTextData + ", transcodingData=" + this.transcodingData + ", adjustData=" + this.adjustData + ", gestureSupport=" + this.gestureSupport + ", editedData=" + this.editedData + ", audioEffectData=" + this.audioEffectData + ", editPageEffectData=" + this.editPageEffectData + ", infiniBeautyData=" + this.infiniBeautyData + ", subtitleData=" + this.subtitleData + ", subtitlesTemplate=" + this.subtitlesTemplate + ", packComposerId=" + this.packComposerId + ", canvasBgData=" + this.canvasBgData + ", securityData=" + this.securityData + ", brushData=" + this.brushData + ", smartBeautyData=" + this.smartBeautyData + ", aiImageExpandData=" + this.aiImageExpandData + ", packType=" + this.packType + ", mobCutSameData=" + this.mobCutSameData + ", livePhotoData=" + this.livePhotoData + ", eraseData=" + this.eraseData + ", aiEnhanceData=" + this.aiEnhanceData + ", aiCommonData=" + this.aiCommonData + ", videoTransNoteData=" + this.videoTransNoteData + ", aigcSetCoverBySelf=" + this.aigcSetCoverBySelf + ", isBlackFrame=" + this.isBlackFrame + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.uuid);
        dest.writeSerializable(this.originalData);
        List<InfiniClipOriginalData> list = this.originDataList;
        dest.writeInt(list.size());
        Iterator<InfiniClipOriginalData> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        List<InfiniExternalTrackData> list2 = this.externalTracks;
        dest.writeInt(list2.size());
        Iterator<InfiniExternalTrackData> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, i);
        }
        dest.writeString(this._nleString);
        dest.writeString(this.coverUrl);
        dest.writeString(this.coverOriginUrl);
        this.coverModel.writeToParcel(dest, i);
        dest.writeParcelable(this.filterModel, i);
        List<FilterModel> list3 = this.filterList;
        dest.writeInt(list3.size());
        Iterator<FilterModel> it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeParcelable(it3.next(), i);
        }
        dest.writeParcelable(this.filterData, i);
        this.advanceEditEffectData.writeToParcel(dest, i);
        Boolean bool = this.isUseAdvancedEditAudio;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<SlotAdjustment> list4 = this.slotAdjustment;
        dest.writeInt(list4.size());
        Iterator<SlotAdjustment> it4 = list4.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(dest, i);
        }
        this.syntheticData.writeToParcel(dest, i);
        dest.writeString(this.resourceMode.name());
        dest.writeString(this.packMode.name());
        dest.writeString(this.packFrameMode.name());
        this.stickerData.writeToParcel(dest, i);
        dest.writeSerializable(this.advanceEditorData);
        dest.writeSerializable(this.nativeTextData);
        dest.writeSerializable(this.transcodingData);
        dest.writeSerializable(this.adjustData);
        dest.writeParcelable(this.gestureSupport, i);
        dest.writeSerializable(this.editedData);
        dest.writeSerializable(this.audioEffectData);
        InfiniEditEffectData infiniEditEffectData = this.editPageEffectData;
        if (infiniEditEffectData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniEditEffectData.writeToParcel(dest, i);
        }
        this.infiniBeautyData.writeToParcel(dest, i);
        dest.writeSerializable(this.subtitleData);
        InfiniSubtitlesTemplateData infiniSubtitlesTemplateData = this.subtitlesTemplate;
        if (infiniSubtitlesTemplateData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniSubtitlesTemplateData.writeToParcel(dest, i);
        }
        dest.writeString(this.packComposerId);
        InfiniCanvasBackgroundData infiniCanvasBackgroundData = this.canvasBgData;
        if (infiniCanvasBackgroundData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniCanvasBackgroundData.writeToParcel(dest, i);
        }
        dest.writeSerializable(this.securityData);
        dest.writeSerializable(this.brushData);
        dest.writeSerializable(this.smartBeautyData);
        dest.writeSerializable(this.aiImageExpandData);
        dest.writeString(this.packType.name());
        MobCutsameDataDraft mobCutsameDataDraft = this.mobCutSameData;
        if (mobCutsameDataDraft == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mobCutsameDataDraft.writeToParcel(dest, i);
        }
        InfiniPackLivePhotoData infiniPackLivePhotoData = this.livePhotoData;
        if (infiniPackLivePhotoData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniPackLivePhotoData.writeToParcel(dest, i);
        }
        dest.writeSerializable(this.eraseData);
        this.aiEnhanceData.writeToParcel(dest, i);
        this.aiCommonData.writeToParcel(dest, i);
        dest.writeSerializable(this.videoTransNoteData);
        Boolean bool2 = this.aigcSetCoverBySelf;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num = this.isBlackFrame;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final InfiniAdjustData getAdjustData() {
        return this.adjustData;
    }

    public final InfiniAdvanceEditEffectData getAdvanceEditEffectData() {
        return this.advanceEditEffectData;
    }

    public final InfiniAdvanceEditorData getAdvanceEditorData() {
        return this.advanceEditorData;
    }

    public final InfiniAiCommonData getAiCommonData() {
        return this.aiCommonData;
    }

    public final InfiniAiEnhanceData getAiEnhanceData() {
        return this.aiEnhanceData;
    }

    public final AIImageExpandData getAiImageExpandData() {
        return this.aiImageExpandData;
    }

    public final Boolean getAigcSetCoverBySelf() {
        return this.aigcSetCoverBySelf;
    }

    public final InfiniAudioEffectData getAudioEffectData() {
        return this.audioEffectData;
    }

    public final InfiniPackBrushData getBrushData() {
        return this.brushData;
    }

    public final InfiniCanvasBackgroundData getCanvasBgData() {
        return this.canvasBgData;
    }

    public final InfiniPackCoverModel getCoverModel() {
        return this.coverModel;
    }

    public final String getCoverOriginUrl() {
        return this.coverOriginUrl;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final InfiniEditEffectData getEditPageEffectData() {
        return this.editPageEffectData;
    }

    public final InfiniEditStateData getEditedData() {
        return this.editedData;
    }

    public final InfiniEraseData getEraseData() {
        return this.eraseData;
    }

    public final InfiniFilterData getFilterData() {
        return this.filterData;
    }

    public final FilterModel getFilterModel() {
        return this.filterModel;
    }

    public final GestureSupport getGestureSupport() {
        return this.gestureSupport;
    }

    public final InfiniBeautyData getInfiniBeautyData() {
        return this.infiniBeautyData;
    }

    public final InfiniPackLivePhotoData getLivePhotoData() {
        return this.livePhotoData;
    }

    public final MobCutsameDataDraft getMobCutSameData() {
        return this.mobCutSameData;
    }

    public final InfiniNativeTextData getNativeTextData() {
        return this.nativeTextData;
    }

    public final String getNleString() {
        return this._nleString;
    }

    @Deprecated(message = "CreationModel渐进式迁移期间使用，会删除")
    public final List<FilterModel> getOldFilterList() {
        return this.filterList;
    }

    public final String getPackComposerId() {
        return this.packComposerId;
    }

    public final InfiniPacType getPackType() {
        return this.packType;
    }

    public final InfiniResourceMode getResourceMode() {
        return this.resourceMode;
    }

    public final InfiniPackSecurityData getSecurityData() {
        return this.securityData;
    }

    public final List<SlotAdjustment> getSlotAdjustment() {
        return this.slotAdjustment;
    }

    public final InfiniSmartBeautyData getSmartBeautyData() {
        return this.smartBeautyData;
    }

    public final InfiniPackStickerData getStickerData() {
        return this.stickerData;
    }

    public final InfiniSubtitleData getSubtitleData() {
        return this.subtitleData;
    }

    public final InfiniSubtitlesTemplateData getSubtitlesTemplate() {
        return this.subtitlesTemplate;
    }

    public final InfiniPackSyntheticData getSyntheticData() {
        return this.syntheticData;
    }

    public final InfiniTranscodingData getTranscodingData() {
        return this.transcodingData;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final InfiniVideoTransNoteData getVideoTransNoteData() {
        return this.videoTransNoteData;
    }

    public final Integer isBlackFrame() {
        return this.isBlackFrame;
    }

    public final Boolean isUseAdvancedEditAudio() {
        return this.isUseAdvancedEditAudio;
    }

    @Deprecated(message = "CreationModel渐进式迁移期间使用，会删除")
    public final List<FilterModel> getFilterList() {
        if (CreationModelRefactor.LIZ()) {
            return this.filterData.getFilters();
        }
        return this.filterList;
    }

    @Deprecated(message = "CreationModel渐进式迁移期间使用，会删除")
    public final void clearFilterList() {
        this.filterList.clear();
        if (CreationModelRefactor.LIZ()) {
            this.filterData = this.filterData.copy(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    public final int getOriginFps() {
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) getOriginDataList());
        if (infiniClipOriginalData == null) {
            return 0;
        }
        return infiniClipOriginalData.getOriginFps();
    }

    public final InfiniPackFrameMode getFrameMode() {
        InfiniPackFrameMode infiniPackFrameMode;
        if (InfiniPackDataReviewerExtKt.LJJIJIL(this)) {
            this.packFrameMode = InfiniPackFrameMode.FIT_WIDTH;
        } else if (this.packFrameMode == InfiniPackFrameMode.NONE) {
            if (RatioUtils.INSTANCE.is9to16(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) getOriginDataList())).getRotatedWidth(), ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) getOriginDataList())).getRotatedHeight())) {
                infiniPackFrameMode = InfiniPackFrameMode.FIT_HEIGHT;
            } else {
                infiniPackFrameMode = InfiniPackFrameMode.FIT_WIDTH;
            }
            this.packFrameMode = infiniPackFrameMode;
        }
        return this.packFrameMode;
    }

    public final String getOriginResolution() {
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) getOriginDataList());
        if (infiniClipOriginalData == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(infiniClipOriginalData.getOriginWidth());
        sb.append('*');
        sb.append(infiniClipOriginalData.getOriginHeight());
        return StringBuilderCache.release(sb);
    }

    public final boolean originDataHasAlbumSearchRecommend() {
        List<InfiniClipOriginalData> list = this.originDataList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                AlbumData albumData = ((InfiniClipOriginalData) it.next()).getAlbumData();
                if (albumData != null && Intrinsics.areEqual(albumData.isCategoryTagRecommended(), Boolean.TRUE)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final InfiniPackMode getMode() {
        InfiniPackMode infiniPackMode;
        if (this.packMode == InfiniPackMode.NONE) {
            List<InfiniClipOriginalData> originDataList = getOriginDataList();
            if ((originDataList instanceof Collection) && originDataList.isEmpty()) {
                infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
                this.packMode = infiniPackMode;
            } else {
                Iterator<T> it = originDataList.iterator();
                while (it.hasNext()) {
                    if (!((InfiniClipOriginalData) it.next()).getLivePhoto()) {
                        if (getOriginDataList().size() != 1) {
                            infiniPackMode = InfiniPackMode.MULTI;
                        } else {
                            int i = C417770GJo.LIZ[getOriginDataList().get(0).getType().ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    infiniPackMode = InfiniPackMode.NONE;
                                } else {
                                    infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
                                }
                            } else {
                                infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
                            }
                        }
                        this.packMode = infiniPackMode;
                    }
                }
                infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
                this.packMode = infiniPackMode;
            }
        }
        return this.packMode;
    }

    public final List<InfiniClipOriginalData> getOriginDataList() {
        if (this.originDataList.size() == 0 && this.originalData.getType() != InfiniResourceMode.NONE) {
            this.originDataList.add(this.originalData);
            this.originalData = new InfiniClipOriginalData(InfiniResourceMode.NONE, InfiniResourceFrom.NONE, 1.0f, 10000, -1, -1, 0L, null, null, 0, -1, -1, -1, -1, "", false, false, false, -1, "", "", false, null, -1, -1, null, null, -1L, null, null, false, 0L, null, null, null, new ArrayList(), null, false);
        }
        return this.originDataList;
    }

    public final String getOriginalResolutionMulti() {
        StringBuilder sb = new StringBuilder();
        for (InfiniClipOriginalData infiniClipOriginalData : getOriginDataList()) {
            if (sb.length() > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(infiniClipOriginalData.getOriginWidth());
            sb2.append('*');
            sb2.append(infiniClipOriginalData.getOriginHeight());
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean hasOriginalSoundFile() {
        for (InfiniClipOriginalData infiniClipOriginalData : this.originDataList) {
            if (StringUtilsKt.isNonNullOrEmpty(infiniClipOriginalData.getOriginSoundPath())) {
                try {
                    return FileUtils.LIZJ(infiniClipOriginalData.getOriginSoundPath());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.inf68", "haori1soufi", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJI(C767430Two.LIZIZ, O.C("hasOriginalSound checkFile error: ", e.getMessage()));
                    return true;
                }
            }
        }
        return false;
    }

    public final void setAigcSetCoverBySelf(Boolean bool) {
        this.aigcSetCoverBySelf = bool;
    }

    public final void setAudioEffectData(InfiniAudioEffectData infiniAudioEffectData) {
        this.audioEffectData = infiniAudioEffectData;
    }

    public final void setBlackFrame(Integer num) {
        this.isBlackFrame = num;
    }

    public final void setCanvasBgData(InfiniCanvasBackgroundData infiniCanvasBackgroundData) {
        this.canvasBgData = infiniCanvasBackgroundData;
    }

    public final void setCoverOriginUrl(String str) {
        this.coverOriginUrl = str;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setEditPageEffectData(InfiniEditEffectData infiniEditEffectData) {
        this.editPageEffectData = infiniEditEffectData;
    }

    public final void setFilterModel(FilterModel filterModel) {
        this.filterModel = filterModel;
    }

    public final void setGestureSupport(GestureSupport gestureSupport) {
        this.gestureSupport = gestureSupport;
    }

    public final void setLivePhotoData(InfiniPackLivePhotoData infiniPackLivePhotoData) {
        this.livePhotoData = infiniPackLivePhotoData;
    }

    public final void setMobCutSameData(MobCutsameDataDraft mobCutsameDataDraft) {
        this.mobCutSameData = mobCutsameDataDraft;
    }

    public final void setNativeTextData(InfiniNativeTextData infiniNativeTextData) {
        this.nativeTextData = infiniNativeTextData;
    }

    public final void setPackComposerId(String str) {
        this.packComposerId = str;
    }

    public final void setSubtitleData(InfiniSubtitleData infiniSubtitleData) {
        this.subtitleData = infiniSubtitleData;
    }

    public final void setSubtitlesTemplate(InfiniSubtitlesTemplateData infiniSubtitlesTemplateData) {
        this.subtitlesTemplate = infiniSubtitlesTemplateData;
    }

    public final void setTranscodingData(InfiniTranscodingData infiniTranscodingData) {
        this.transcodingData = infiniTranscodingData;
    }

    public final void setUseAdvancedEditAudio(Boolean bool) {
        this.isUseAdvancedEditAudio = bool;
    }

    public final void setVideoTransNoteData(InfiniVideoTransNoteData infiniVideoTransNoteData) {
        this.videoTransNoteData = infiniVideoTransNoteData;
    }

    public final void setAdjustData(InfiniAdjustData infiniAdjustData) {
        Intrinsics.checkNotNullParameter(infiniAdjustData, "<set-?>");
        this.adjustData = infiniAdjustData;
    }

    public final void setAdvanceEditEffectData(InfiniAdvanceEditEffectData infiniAdvanceEditEffectData) {
        Intrinsics.checkNotNullParameter(infiniAdvanceEditEffectData, "<set-?>");
        this.advanceEditEffectData = infiniAdvanceEditEffectData;
    }

    public final void setAdvanceEditorData(InfiniAdvanceEditorData infiniAdvanceEditorData) {
        Intrinsics.checkNotNullParameter(infiniAdvanceEditorData, "<set-?>");
        this.advanceEditorData = infiniAdvanceEditorData;
    }

    public final void setAiCommonData(InfiniAiCommonData infiniAiCommonData) {
        Intrinsics.checkNotNullParameter(infiniAiCommonData, "<set-?>");
        this.aiCommonData = infiniAiCommonData;
    }

    public final void setAiEnhanceData(InfiniAiEnhanceData infiniAiEnhanceData) {
        Intrinsics.checkNotNullParameter(infiniAiEnhanceData, "<set-?>");
        this.aiEnhanceData = infiniAiEnhanceData;
    }

    public final void setAiImageExpandData(AIImageExpandData aIImageExpandData) {
        Intrinsics.checkNotNullParameter(aIImageExpandData, "<set-?>");
        this.aiImageExpandData = aIImageExpandData;
    }

    public final void setBrushData(InfiniPackBrushData infiniPackBrushData) {
        Intrinsics.checkNotNullParameter(infiniPackBrushData, "<set-?>");
        this.brushData = infiniPackBrushData;
    }

    public final void setCoverModel(InfiniPackCoverModel infiniPackCoverModel) {
        Intrinsics.checkNotNullParameter(infiniPackCoverModel, "<set-?>");
        this.coverModel = infiniPackCoverModel;
    }

    public final void setEditedData(InfiniEditStateData infiniEditStateData) {
        Intrinsics.checkNotNullParameter(infiniEditStateData, "<set-?>");
        this.editedData = infiniEditStateData;
    }

    public final void setEraseData(InfiniEraseData infiniEraseData) {
        Intrinsics.checkNotNullParameter(infiniEraseData, "<set-?>");
        this.eraseData = infiniEraseData;
    }

    public final void setFilterData(InfiniFilterData infiniFilterData) {
        Intrinsics.checkNotNullParameter(infiniFilterData, "<set-?>");
        this.filterData = infiniFilterData;
    }

    public final void setFrameMode(InfiniPackFrameMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.packFrameMode = value;
    }

    public final void setInfiniBeautyData(InfiniBeautyData infiniBeautyData) {
        Intrinsics.checkNotNullParameter(infiniBeautyData, "<set-?>");
        this.infiniBeautyData = infiniBeautyData;
    }

    public final void setMode(InfiniPackMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.packMode = value;
    }

    public final void setPackType(InfiniPacType infiniPacType) {
        Intrinsics.checkNotNullParameter(infiniPacType, "<set-?>");
        this.packType = infiniPacType;
    }

    public final void setResourceMode(InfiniResourceMode infiniResourceMode) {
        Intrinsics.checkNotNullParameter(infiniResourceMode, "<set-?>");
        this.resourceMode = infiniResourceMode;
    }

    public final void setSecurityData(InfiniPackSecurityData infiniPackSecurityData) {
        Intrinsics.checkNotNullParameter(infiniPackSecurityData, "<set-?>");
        this.securityData = infiniPackSecurityData;
    }

    public final void setSlotAdjustment(List<SlotAdjustment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.slotAdjustment = list;
    }

    public final void setSmartBeautyData(InfiniSmartBeautyData infiniSmartBeautyData) {
        Intrinsics.checkNotNullParameter(infiniSmartBeautyData, "<set-?>");
        this.smartBeautyData = infiniSmartBeautyData;
    }

    public final void setStickerData(InfiniPackStickerData infiniPackStickerData) {
        Intrinsics.checkNotNullParameter(infiniPackStickerData, "<set-?>");
        this.stickerData = infiniPackStickerData;
    }

    public final void setSyntheticData(InfiniPackSyntheticData infiniPackSyntheticData) {
        Intrinsics.checkNotNullParameter(infiniPackSyntheticData, "<set-?>");
        this.syntheticData = infiniPackSyntheticData;
    }

    public final void setUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    public final void replaceOriginDataList(List<InfiniClipOriginalData> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.originDataList.clear();
        this.originDataList.addAll(newList);
    }

    @Deprecated(message = "CreationModel渐进式迁移期间使用，会删除")
    public final void updateFilterList(List<FilterModel> filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.filterList = filters;
        if (CreationModelRefactor.LIZ()) {
            this.filterData = this.filterData.copy(filters);
        }
    }

    @Deprecated(message = "CreationModel渐进式迁移期间使用，会删除")
    public final void addFilter(FilterModel filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.filterList.add(filter);
        if (CreationModelRefactor.LIZ()) {
            List<FilterModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.filterData.getFilters());
            mutableList.add(filter);
            this.filterData = this.filterData.copy(mutableList);
        }
    }

    @Deprecated(message = "CreationModel渐进式迁移期间使用，会删除")
    public final void removeFilter(FilterModel filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.filterList.remove(filter);
        if (CreationModelRefactor.LIZ()) {
            List<FilterModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.filterData.getFilters());
            mutableList.remove(filter);
            this.filterData = this.filterData.copy(mutableList);
        }
    }

    public final void replaceFilter(FilterModel filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        int iIndexOf = this.filterList.indexOf(filter);
        if (iIndexOf != -1) {
            this.filterList.set(iIndexOf, filter);
        }
        if (CreationModelRefactor.LIZ()) {
            List<FilterModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.filterData.getFilters());
            int iIndexOf2 = mutableList.indexOf(filter);
            if (iIndexOf2 != -1) {
                mutableList.set(iIndexOf2, filter);
            }
            this.filterData = this.filterData.copy(mutableList);
        }
    }

    public final void setNleString(String str) {
        if (!TextUtils.isEmpty(str) || TextUtils.isEmpty(this._nleString)) {
            this._nleString = str;
        }
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set nleString invalid! value:");
            sb.append(str);
            RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb));
            C1G59.LJIIIZ(C767430Two.LIZIZ, runtimeException);
            ThreadExtensionKt.LIZIZ(new ALambdaS541S0200000_16(this, runtimeException, 51));
        }
    }

    public final void copyFrom(InfiniPackData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.uuid = data.uuid;
        this.originalData = data.originalData;
        this.originDataList = data.originDataList;
        this.externalTracks = data.externalTracks;
        this._nleString = data._nleString;
        this.coverUrl = data.coverUrl;
        this.coverOriginUrl = data.coverOriginUrl;
        this.coverModel = data.coverModel;
        this.filterModel = data.filterModel;
        this.filterList = data.filterList;
        this.filterData = data.filterData;
        this.advanceEditEffectData = data.advanceEditEffectData;
        this.slotAdjustment = data.slotAdjustment;
        this.syntheticData = data.syntheticData;
        this.resourceMode = data.resourceMode;
        this.packMode = data.packMode;
        this.packFrameMode = data.packFrameMode;
        this.stickerData = data.stickerData;
        this.advanceEditorData = data.advanceEditorData;
        this.transcodingData = data.transcodingData;
        this.adjustData = data.adjustData;
        this.gestureSupport = data.gestureSupport;
        this.editedData = data.editedData;
        this.audioEffectData = data.audioEffectData;
        this.editPageEffectData = data.editPageEffectData;
        this.infiniBeautyData = data.infiniBeautyData;
        this.subtitleData = data.subtitleData;
        this.subtitlesTemplate = data.subtitlesTemplate;
        this.canvasBgData = data.canvasBgData;
        this.securityData = data.securityData;
        this.brushData = data.brushData;
        this.smartBeautyData = data.smartBeautyData;
        this.aiImageExpandData = data.aiImageExpandData;
        this.packType = data.packType;
        this.mobCutSameData = data.mobCutSameData;
        this.livePhotoData = data.livePhotoData;
        this.eraseData = data.eraseData;
        this.aiEnhanceData = data.aiEnhanceData;
        this.aiCommonData = data.aiCommonData;
        this.videoTransNoteData = data.videoTransNoteData;
        this.aigcSetCoverBySelf = data.aigcSetCoverBySelf;
        this.isBlackFrame = data.isBlackFrame;
    }

    public final void swapOriginData(int i, int i2) {
        InfiniClipOriginalData infiniClipOriginalData = this.originDataList.get(i);
        this.originDataList.remove(i);
        this.originDataList.add(i2, infiniClipOriginalData);
    }

    public InfiniPackData(String uuid, InfiniClipOriginalData originalData, List<InfiniClipOriginalData> originDataList, List<InfiniExternalTrackData> externalTracks, String str, String str2, String str3, InfiniPackCoverModel coverModel, FilterModel filterModel, List<FilterModel> filterList, InfiniFilterData filterData, InfiniAdvanceEditEffectData advanceEditEffectData, Boolean bool, List<SlotAdjustment> slotAdjustment, InfiniPackSyntheticData syntheticData, InfiniResourceMode resourceMode, InfiniPackMode packMode, InfiniPackFrameMode packFrameMode, InfiniPackStickerData stickerData, InfiniAdvanceEditorData advanceEditorData, InfiniNativeTextData infiniNativeTextData, InfiniTranscodingData infiniTranscodingData, InfiniAdjustData adjustData, GestureSupport gestureSupport, InfiniEditStateData editedData, InfiniAudioEffectData infiniAudioEffectData, InfiniEditEffectData infiniEditEffectData, InfiniBeautyData infiniBeautyData, InfiniSubtitleData infiniSubtitleData, InfiniSubtitlesTemplateData infiniSubtitlesTemplateData, String str4, InfiniCanvasBackgroundData infiniCanvasBackgroundData, InfiniPackSecurityData securityData, InfiniPackBrushData brushData, InfiniSmartBeautyData smartBeautyData, AIImageExpandData aiImageExpandData, InfiniPacType packType, MobCutsameDataDraft mobCutsameDataDraft, InfiniPackLivePhotoData infiniPackLivePhotoData, InfiniEraseData eraseData, InfiniAiEnhanceData aiEnhanceData, InfiniAiCommonData aiCommonData, InfiniVideoTransNoteData infiniVideoTransNoteData, Boolean bool2, Integer num) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(originalData, "originalData");
        Intrinsics.checkNotNullParameter(originDataList, "originDataList");
        Intrinsics.checkNotNullParameter(externalTracks, "externalTracks");
        Intrinsics.checkNotNullParameter(coverModel, "coverModel");
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        Intrinsics.checkNotNullParameter(filterData, "filterData");
        Intrinsics.checkNotNullParameter(advanceEditEffectData, "advanceEditEffectData");
        Intrinsics.checkNotNullParameter(slotAdjustment, "slotAdjustment");
        Intrinsics.checkNotNullParameter(syntheticData, "syntheticData");
        Intrinsics.checkNotNullParameter(resourceMode, "resourceMode");
        Intrinsics.checkNotNullParameter(packMode, "packMode");
        Intrinsics.checkNotNullParameter(packFrameMode, "packFrameMode");
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        Intrinsics.checkNotNullParameter(advanceEditorData, "advanceEditorData");
        Intrinsics.checkNotNullParameter(adjustData, "adjustData");
        Intrinsics.checkNotNullParameter(editedData, "editedData");
        Intrinsics.checkNotNullParameter(infiniBeautyData, "infiniBeautyData");
        Intrinsics.checkNotNullParameter(securityData, "securityData");
        Intrinsics.checkNotNullParameter(brushData, "brushData");
        Intrinsics.checkNotNullParameter(smartBeautyData, "smartBeautyData");
        Intrinsics.checkNotNullParameter(aiImageExpandData, "aiImageExpandData");
        Intrinsics.checkNotNullParameter(packType, "packType");
        Intrinsics.checkNotNullParameter(eraseData, "eraseData");
        Intrinsics.checkNotNullParameter(aiEnhanceData, "aiEnhanceData");
        Intrinsics.checkNotNullParameter(aiCommonData, "aiCommonData");
        this.uuid = uuid;
        this.originalData = originalData;
        this.originDataList = originDataList;
        this.externalTracks = externalTracks;
        this._nleString = str;
        this.coverUrl = str2;
        this.coverOriginUrl = str3;
        this.coverModel = coverModel;
        this.filterModel = filterModel;
        this.filterList = filterList;
        this.filterData = filterData;
        this.advanceEditEffectData = advanceEditEffectData;
        this.isUseAdvancedEditAudio = bool;
        this.slotAdjustment = slotAdjustment;
        this.syntheticData = syntheticData;
        this.resourceMode = resourceMode;
        this.packMode = packMode;
        this.packFrameMode = packFrameMode;
        this.stickerData = stickerData;
        this.advanceEditorData = advanceEditorData;
        this.nativeTextData = infiniNativeTextData;
        this.transcodingData = infiniTranscodingData;
        this.adjustData = adjustData;
        this.gestureSupport = gestureSupport;
        this.editedData = editedData;
        this.audioEffectData = infiniAudioEffectData;
        this.editPageEffectData = infiniEditEffectData;
        this.infiniBeautyData = infiniBeautyData;
        this.subtitleData = infiniSubtitleData;
        this.subtitlesTemplate = infiniSubtitlesTemplateData;
        this.packComposerId = str4;
        this.canvasBgData = infiniCanvasBackgroundData;
        this.securityData = securityData;
        this.brushData = brushData;
        this.smartBeautyData = smartBeautyData;
        this.aiImageExpandData = aiImageExpandData;
        this.packType = packType;
        this.mobCutSameData = mobCutsameDataDraft;
        this.livePhotoData = infiniPackLivePhotoData;
        this.eraseData = eraseData;
        this.aiEnhanceData = aiEnhanceData;
        this.aiCommonData = aiCommonData;
        this.videoTransNoteData = infiniVideoTransNoteData;
        this.aigcSetCoverBySelf = bool2;
        this.isBlackFrame = num;
    }
}
