package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C0SRG;
import X.C1368150lb8;
import X.C1G59;
import X.C418110GKw;
import X.C418540GMn;
import X.C699860RQn;
import X.C759160TjT;
import X.C760300TlJ;
import android.text.TextUtils;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.album.settings.AlbumLivePhotoDurationLimit;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.infini.LivePhotoSaveLocalSwitch;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;
import com.ss.android.ugc.aweme.property.AICreationLoraSupportLivePhoto;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.search.api.absettings.SearchAISceneVideoGenerationConfig;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingEffectBlackList;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPacType;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.FilterModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniPackDataReviewerExtKt {
    public static final boolean LJIILJJIL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        return infiniPackData.getEditedData().getHasEdited();
    }

    public static final boolean LJIILL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        return LJIILIIL(infiniPackData);
    }

    public static final boolean LJJIIJZLJL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        return infiniPackData.getEditedData().isTransformed();
    }

    public static final boolean LJJJJZI(InfiniPackData infiniPackData) {
        if (infiniPackData == null || infiniPackData.getPackType() != InfiniPacType.MEMORIES_MUSIC_BEAT) {
            return false;
        }
        return true;
    }

    public static final boolean LJJLIIIJ(InfiniPackData infiniPackData) {
        if (infiniPackData == null || infiniPackData.getPackType() != InfiniPacType.MULTI_PIXEL_TEMPLATE) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF(InfiniPackData infiniPackData) {
        if (infiniPackData == null || !infiniPackData.getEraseData().isEraseUsed() || TextUtils.isEmpty(infiniPackData.getEraseData().getEraseFilePath())) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (!infiniPackData.getAdjustData().hasAdjust() && !infiniPackData.getEditedData().isCropped()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILLIIL(InfiniPackData infiniPackData) {
        SlideEffectMusicModel slideEffectMusicModel;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        if (editPageEffectData == null || (slideEffectMusicModel = editPageEffectData.getSlideEffectMusicModel()) == null || !slideEffectMusicModel.getHasEffectMusic()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJI(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null) {
            return false;
        }
        return slideGenericTemplateModel.getUseGenericTemplate();
    }

    public static final boolean LJIJJ(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideImageTemplateModel slideImageTemplateModel;
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideImageTemplateModel = editPageEffectData.getSlideImageTemplateModel()) == null) {
            return false;
        }
        return slideImageTemplateModel.getUseImageTemplate();
    }

    public static final boolean LJIJJLI(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniBeautyData infiniBeautyData = infiniPackData.getInfiniBeautyData();
        if (infiniBeautyData == null || !infiniBeautyData.getHasApplyBeauty()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJII(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (!LJIL(infiniPackData) && !LJJ(infiniPackData)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIII(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfoStickerModel infoStickerModel = infiniPackData.getStickerData().getInfoStickerModel();
        if (infoStickerModel != null) {
            return infoStickerModel.hasSubtitle();
        }
        return false;
    }

    public static final boolean LJJIJIIJI(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        EditImageTemplateModel imageTemplateModel;
        if (infiniPackData == null || LJJIJIL(infiniPackData) || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (imageTemplateModel = editPageEffectData.getImageTemplateModel()) == null || imageTemplateModel.getEffect() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIL(InfiniPackData infiniPackData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        if (editPageEffectData == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || !editPageSlideEffectMobModel.isAICreationProp()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (infiniPackData.getAiEnhanceData().getIntensity() > 0.0f) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJJIZL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        return !((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getNeedTranscode();
    }

    public static final boolean LJJJJJL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (infiniPackData.getMode() == InfiniPackMode.SINGLE_IMAGE) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJJLL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniPackLivePhotoData livePhotoData = infiniPackData.getLivePhotoData();
        if (livePhotoData == null) {
            return false;
        }
        return livePhotoData.checkValid();
    }

    public static final boolean LJJJLIIL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (LJJJLZIJ(infiniPackData) && !LJJLI(infiniPackData) && StudioLivePhotoCompileSwitch.LIZ().getImageImprovedQuality()) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJLL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (LJJJJLI(infiniPackData) && LJJJLZIJ(infiniPackData)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (LJJJJZ(infiniPackData) && LJJJLZIJ(infiniPackData)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJLI(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (LJJLIIIJJI(infiniPackData) && LJJJLZIJ(infiniPackData)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJLIIIJILLIZJL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (infiniPackData.getOriginDataList().size() == 1) {
            return true;
        }
        return false;
    }

    public static final int LIZJ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        Iterator<T> it = infiniPackData.getOriginDataList().iterator();
        int playDuration = 0;
        while (it.hasNext()) {
            playDuration += (int) ((InfiniClipOriginalData) it.next()).getPlayDuration();
        }
        return playDuration;
    }

    public static final int LIZLLL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        int duration = 0;
        if (infiniPackData.getMode() == InfiniPackMode.SINGLE_IMAGE) {
            return 0;
        }
        Iterator<T> it = infiniPackData.getOriginDataList().iterator();
        while (it.hasNext()) {
            duration += ((InfiniClipOriginalData) it.next()).getDuration();
        }
        return duration;
    }

    public static final boolean LJII(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        List<EditPageAdvanceEditEffectMobModel> advanceEditEffectList = infiniPackData.getAdvanceEditEffectData().getAdvanceEditEffectList();
        if (!(advanceEditEffectList instanceof Collection) || !advanceEditEffectList.isEmpty()) {
            Iterator<T> it = advanceEditEffectList.iterator();
            while (it.hasNext()) {
                if (!TextUtils.isEmpty(((EditPageAdvanceEditEffectMobModel) it.next()).getEffectId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIIIZZ(InfiniPackData infiniPackData) {
        Boolean boolValueOf;
        String effectPath;
        boolean z;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (infiniPackData.getAudioEffectData() == null) {
            return false;
        }
        InfiniAudioEffectData audioEffectData = infiniPackData.getAudioEffectData();
        if (audioEffectData != null && (effectPath = audioEffectData.getEffectPath()) != null) {
            if (effectPath.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (infiniPackData.getCanvasBgData() == null) {
            return false;
        }
        InfiniCanvasBackgroundData canvasBgData = infiniPackData.getCanvasBgData();
        Intrinsics.checkNotNull(canvasBgData);
        if (canvasBgData.getList() == null || !(!r0.isEmpty())) {
            return false;
        }
        InfiniCanvasBackgroundData canvasBgData2 = infiniPackData.getCanvasBgData();
        Intrinsics.checkNotNull(canvasBgData2);
        if (canvasBgData2.getCurIndex() < 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIL(InfiniPackData infiniPackData) {
        GenericTemplateSubType templateSubType;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        if (LJIJI(infiniPackData)) {
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                templateSubType = slideGenericTemplateModel.getTemplateSubType();
            } else {
                templateSubType = null;
            }
            if (templateSubType == GenericTemplateSubType.MusicBeat) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIZILJ(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Long type;
        if (!LJIJI(infiniPackData) || infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || (type = slideGenericTemplateModel.getType()) == null || !GenericTemplateExtKt.isEffectTypeOfGenericTemplate((int) type.longValue())) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJ(InfiniPackData infiniPackData) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        List<FilterModel> filterList = infiniPackData.getFilterList();
        FilterModel filterModel = infiniPackData.getFilterModel();
        if (filterModel != null) {
            numValueOf = Integer.valueOf(filterModel.getFilter());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null || infiniPackData.getSmartBeautyData().isSmartBeauty() || (!filterList.isEmpty())) {
            return true;
        }
        return false;
    }

    public static final boolean LJIL(InfiniPackData infiniPackData) {
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (infiniPackData.getStickerData().getInfoStickerModel() != null) {
            InfoStickerModel infoStickerModel = infiniPackData.getStickerData().getInfoStickerModel();
            if (infoStickerModel != null) {
                list = infoStickerModel.stickers;
            } else {
                list = null;
            }
            if (Lists.notEmpty(list)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJIFFI(InfiniPackData infiniPackData) {
        String original_effect_id;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        String strLJFF = SearchAISceneVideoGenerationConfig.LIZ().LJFF();
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (effect = editPageSlideEffectMobModel.getEffect()) != null) {
            original_effect_id = effect.getOriginal_effect_id();
        } else {
            original_effect_id = null;
        }
        return Intrinsics.areEqual(strLJFF, original_effect_id);
    }

    public static final boolean LJJIIJ(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Long type;
        if (!LJIJI(infiniPackData) || infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || (type = slideGenericTemplateModel.getType()) == null || !GenericTemplateExtKt.LIZIZ(Integer.valueOf((int) type.longValue()))) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIZI(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Integer numValueOf;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        Long type;
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || !slideGenericTemplateModel.getUseGenericTemplate()) {
            return false;
        }
        InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
        if (editPageEffectData2 != null && (slideGenericTemplateModel2 = editPageEffectData2.getSlideGenericTemplateModel()) != null && (type = slideGenericTemplateModel2.getType()) != null) {
            numValueOf = Integer.valueOf((int) type.longValue());
        } else {
            numValueOf = null;
        }
        if (!GenericTemplateExtKt.isEffectTypeOfGenericTemplate(numValueOf)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJ(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Integer numValueOf;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        Long type;
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || !slideGenericTemplateModel.getUseGenericTemplate()) {
            return false;
        }
        InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
        if (editPageEffectData2 != null && (slideGenericTemplateModel2 = editPageEffectData2.getSlideGenericTemplateModel()) != null && (type = slideGenericTemplateModel2.getType()) != null) {
            numValueOf = Integer.valueOf((int) type.longValue());
        } else {
            numValueOf = null;
        }
        if (!GenericTemplateExtKt.LIZIZ(numValueOf)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJIL(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Integer numValueOf;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        Long type;
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || !slideGenericTemplateModel.getUseGenericTemplate()) {
            return false;
        }
        InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
        if (editPageEffectData2 != null && (slideGenericTemplateModel2 = editPageEffectData2.getSlideGenericTemplateModel()) != null && (type = slideGenericTemplateModel2.getType()) != null) {
            numValueOf = Integer.valueOf((int) type.longValue());
        } else {
            numValueOf = null;
        }
        if (!GenericTemplateExtKt.isPixelImageTypeOfGenericTemplate(numValueOf)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJL(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        if (infiniPackData == null || !LJJIJIL(infiniPackData) || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null) {
            return false;
        }
        return Intrinsics.areEqual(slideGenericTemplateModel.getMulti_template(), Boolean.TRUE);
    }

    public static final boolean LJJJI(InfiniPackData infiniPackData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        if (editPageEffectData == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || aiCreationEditModel.getAigcType() != 4) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJIL(InfiniPackData infiniPackData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null) {
            return Intrinsics.areEqual(ugcLoraData.isLoraUGC(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean LJJJJ(InfiniPackData infiniPackData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (effect = editPageSlideEffectMobModel.getEffect()) != null && C418540GMn.LJJJI(effect)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJJJ(InfiniPackData infiniPackData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        if (editPageEffectData == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (effect = editPageSlideEffectMobModel.getEffect()) == null || !C699860RQn.LJIILJJIL(effect.getSdk_extra(), "is_full_screen")) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        List<InfiniClipOriginalData> originDataList = infiniPackData.getOriginDataList();
        if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
            Iterator<T> it = originDataList.iterator();
            while (it.hasNext()) {
                if (VEUtils.checkAudioFile(((InfiniClipOriginalData) it.next()).getDraftDirFilePath()) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJJJJLI(InfiniPackData infiniPackData) {
        Boolean boolValueOf;
        InfiniPackLivePhotoData livePhotoData;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniPackLivePhotoData livePhotoData2 = infiniPackData.getLivePhotoData();
        if (livePhotoData2 != null) {
            boolValueOf = Boolean.valueOf(livePhotoData2.checkValid());
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf) || (livePhotoData = infiniPackData.getLivePhotoData()) == null || livePhotoData.getMode() != LivePhotoMode.LIVE.getModeValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJZ(InfiniPackData infiniPackData) {
        Boolean boolValueOf;
        InfiniPackLivePhotoData livePhotoData;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniPackLivePhotoData livePhotoData2 = infiniPackData.getLivePhotoData();
        if (livePhotoData2 != null) {
            boolValueOf = Boolean.valueOf(livePhotoData2.checkValid());
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf) || (livePhotoData = infiniPackData.getLivePhotoData()) == null || livePhotoData.getMode() != LivePhotoMode.LOOP.getModeValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJLZIJ(InfiniPackData infiniPackData) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniPackLivePhotoData livePhotoData = infiniPackData.getLivePhotoData();
        if (livePhotoData != null) {
            boolValueOf = Boolean.valueOf(livePhotoData.isNewSingleLive());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf) && LJJJJLL(infiniPackData)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJLIIIIJ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        List<InfiniClipOriginalData> originDataList = infiniPackData.getOriginDataList();
        if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
            Iterator<T> it = originDataList.iterator();
            while (it.hasNext()) {
                if (((InfiniClipOriginalData) it.next()).getType() != InfiniResourceMode.IMAGE) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean LJJLIIIJJI(InfiniPackData infiniPackData) {
        Boolean boolValueOf;
        InfiniPackLivePhotoData livePhotoData;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniPackLivePhotoData livePhotoData2 = infiniPackData.getLivePhotoData();
        if (livePhotoData2 != null) {
            boolValueOf = Boolean.valueOf(livePhotoData2.checkValid());
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf) || (livePhotoData = infiniPackData.getLivePhotoData()) == null || livePhotoData.getMode() != LivePhotoMode.STATIC.getModeValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJLIIIJJIZ(InfiniPackData infiniPackData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (effect = editPageSlideEffectMobModel.getEffect()) != null && C418540GMn.LJJJJJL(effect)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJLIIJ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (infiniPackData.getOriginDataList().size() != 1 || infiniPackData.getOriginDataList().get(0).getType() != InfiniResourceMode.IMAGE) {
            return false;
        }
        return true;
    }

    public static final boolean LJJLJLI(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String genericTemplateStr;
        if (!LJJIJIL(infiniPackData)) {
            return false;
        }
        Boolean boolValueOf = null;
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (genericTemplateStr = slideGenericTemplateModel.getGenericTemplateStr()) != null) {
            boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) genericTemplateStr, (CharSequence) "TEMPLATE_PRE_AIGC", false, 2, (Object) null));
        }
        if (!C759160TjT.LIZLLL(boolValueOf)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (!LJJJLZIJ(infiniPackData) || !LJJJLZIJ(infiniPackData) || LJJLIIIJLJLI(infiniPackData) || LJJLIIIJJI(infiniPackData) || ((StudioLivePhotoCompileSwitch.LIZ().getCropX() != null && !Intrinsics.areEqual(StudioLivePhotoCompileSwitch.LIZ().getCropX(), 0.0f)) || ((StudioLivePhotoCompileSwitch.LIZ().getCropY() != null && !Intrinsics.areEqual(StudioLivePhotoCompileSwitch.LIZ().getCropY(), 0.0f)) || (LivePhotoSaveLocalSwitch.LIZ() & 8) == 0))) {
            return false;
        }
        return true;
    }

    public static final long LJ(InfiniPackData infiniPackData) {
        List<StickerItemModel> listEmptyList;
        int iCoerceAtLeast;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfoStickerModel infoStickerModel = infiniPackData.getStickerData().getInfoStickerModel();
        if (infoStickerModel == null || (listEmptyList = infoStickerModel.stickers) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = AFLambdaS373S0000000_17.get$arr$(45);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listEmptyList.iterator();
        while (true) {
            iCoerceAtLeast = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            StickerItemModel stickerItemModel = (StickerItemModel) next;
            if (stickerItemModel != null && (stickerItemModel.isNormalTextSticker() || stickerItemModel.isTextTemplateSticker())) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Intrinsics.checkNotNull(next2);
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((Number) aFLambdaS373S0000000_17.invoke(next2)).intValue(), iCoerceAtLeast);
        }
        return iCoerceAtLeast;
    }

    public static final boolean LJI(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        List<SlotAdjustment> slotAdjustment = infiniPackData.getSlotAdjustment();
        if (!(slotAdjustment instanceof Collection) || !slotAdjustment.isEmpty()) {
            Iterator<T> it = slotAdjustment.iterator();
            while (it.hasNext()) {
                List<AdjustmentData> adjustmentDataList = ((SlotAdjustment) it.next()).getAdjustmentDataList();
                if (!(adjustmentDataList instanceof Collection) || !adjustmentDataList.isEmpty()) {
                    Iterator<T> it2 = adjustmentDataList.iterator();
                    while (it2.hasNext()) {
                        if (C1368150lb8.LIZJ((AdjustmentData) it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LJIIIZ(InfiniPackData infiniPackData) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        String nleString = infiniPackData.getNleString();
        if (nleString == null || nleString.length() == 0) {
            return false;
        }
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(nleString);
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        if (nLEModelLJIIIZ == null || (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) == null) {
            return false;
        }
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, 0);
            if (nLETrackSlot != null) {
                nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
            } else {
                nLESegmentLJJLIIIJILLIZJL = null;
            }
            if (NLESegmentBrushSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL) != null) {
                if (next == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean LJIILIIL(InfiniPackData infiniPackData) {
        String mStickerID;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        if (editPageEffectData != null) {
            mStickerID = editPageEffectData.getMStickerID();
        } else {
            mStickerID = null;
        }
        if ((mStickerID != null && mStickerID.length() != 0) || LJIIZILJ(infiniPackData)) {
            return true;
        }
        InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
        if ((editPageEffectData2 != null && (editPageSlideEffectMobModel = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null && Intrinsics.areEqual(ugcLoraData.getHasAppliedPostProcessEffect(), Boolean.TRUE)) || LJJIZ(infiniPackData)) {
            return true;
        }
        if ((LJJIL(infiniPackData) && AigcRefactorMultiModeEnable.LIZ()) || LJJIFFI(infiniPackData)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJJ(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData r0 = r6.getStickerData()
            com.ss.android.ugc.aweme.sticker.model.InteractStickerData r0 = r0.getInteractStickerData()
            r6 = 0
            if (r0 == 0) goto L46
            java.util.List r0 = r0.getPluginStickerStructs()
            if (r0 == 0) goto L46
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r0.iterator()
        L1f:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r2 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r2
            int r1 = r2.getType()
            r0 = 15
            if (r1 == r0) goto L1f
            int r1 = r2.getType()
            r0 = 23
            if (r1 == r0) goto L1f
            r5.add(r3)
            goto L1f
        L40:
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L47
        L46:
            r6 = 1
        L47:
            r0 = r6 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJ(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData):boolean");
    }

    public static final boolean LJJI(InfiniPackData infiniPackData) {
        List<StickerItemModel> listEmptyList;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfoStickerModel infoStickerModel = infiniPackData.getStickerData().getInfoStickerModel();
        if (infoStickerModel == null || (listEmptyList = infoStickerModel.stickers) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = AFLambdaS373S0000000_17.get$arr$(46);
        if (!(listEmptyList instanceof Collection) || !listEmptyList.isEmpty()) {
            for (StickerItemModel stickerItemModel : listEmptyList) {
                if (stickerItemModel != null && (!stickerItemModel.isTextSticker() || !stickerItemModel.isTextTemplateSticker())) {
                    if (((Boolean) aFLambdaS373S0000000_17.invoke(stickerItemModel)).booleanValue()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LJJIIZ(InfiniPackData infiniPackData) {
        NLETrack nLETrackLJJJLL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        String nleString = infiniPackData.getNleString();
        if (nleString == null || nleString.length() == 0) {
            return false;
        }
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(nleString);
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        if (nLEModelLJIIIZ == null || (nLETrackLJJJLL = nLEModelLJIIIZ.LJJJLL()) == null || (arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJLL.LJJLIIIJLLLLLLLZ()) == null) {
            return false;
        }
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            if (next.LJJJLL() != null) {
                if (next == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean LJJIJIIJIL(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Integer numValueOf;
        Effect effect;
        Effect effect2;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        SlideGenericTemplateModel slideGenericTemplateModel3;
        SlideGenericTemplateModel slideGenericTemplateModel4;
        Long type;
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || !slideGenericTemplateModel.getUseGenericTemplate()) {
            return false;
        }
        InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
        Boolean boolValueOf = null;
        if (editPageEffectData2 != null && (slideGenericTemplateModel4 = editPageEffectData2.getSlideGenericTemplateModel()) != null && (type = slideGenericTemplateModel4.getType()) != null) {
            numValueOf = Integer.valueOf((int) type.longValue());
        } else {
            numValueOf = null;
        }
        if (!GenericTemplateExtKt.LIZIZ(numValueOf)) {
            return false;
        }
        InfiniEditEffectData editPageEffectData3 = infiniPackData.getEditPageEffectData();
        if (editPageEffectData3 != null && (slideGenericTemplateModel3 = editPageEffectData3.getSlideGenericTemplateModel()) != null) {
            effect = slideGenericTemplateModel3.getEffect();
        } else {
            effect = null;
        }
        if (!(effect instanceof GenericTemplate)) {
            return false;
        }
        InfiniEditEffectData editPageEffectData4 = infiniPackData.getEditPageEffectData();
        if (editPageEffectData4 != null && (slideGenericTemplateModel2 = editPageEffectData4.getSlideGenericTemplateModel()) != null) {
            effect2 = slideGenericTemplateModel2.getEffect();
        } else {
            effect2 = null;
        }
        Intrinsics.checkNotNull(effect2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.template.GenericTemplate");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) effect2).getGenericTemplateModel();
        if (genericTemplateModel != null) {
            boolValueOf = Boolean.valueOf(ExtensionKt.LIZJ(genericTemplateModel));
        }
        if (!C759160TjT.LIZLLL(boolValueOf)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJLIJ(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        InfiniEditEffectData editPageEffectData2;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        Long type;
        SlideGenericTemplateModel slideGenericTemplateModel3;
        Long type2;
        if (!ToolsVideoTemplateMainRatio.LIZ() || infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || !slideGenericTemplateModel.getUseGenericTemplate()) {
            return false;
        }
        InfiniEditEffectData editPageEffectData3 = infiniPackData.getEditPageEffectData();
        if ((editPageEffectData3 == null || (slideGenericTemplateModel3 = editPageEffectData3.getSlideGenericTemplateModel()) == null || (type2 = slideGenericTemplateModel3.getType()) == null || ((int) type2.longValue()) != GenericTemplateType.Vimo.getIndex()) && ((editPageEffectData2 = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel2 = editPageEffectData2.getSlideGenericTemplateModel()) == null || (type = slideGenericTemplateModel2.getType()) == null || ((int) type.longValue()) != GenericTemplateType.PixelPlastic.getIndex())) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIZ(InfiniPackData infiniPackData) {
        String strLJJIIJZLJL;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        Effect effect2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
        Effect effect3;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel4;
        Effect effect4;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniEditEffectData editPageEffectData3 = infiniPackData.getEditPageEffectData();
        String effectId = null;
        if (editPageEffectData3 != null && (editPageSlideEffectMobModel4 = editPageEffectData3.getEditPageSlideEffectMobModel()) != null && (effect4 = editPageSlideEffectMobModel4.getEffect()) != null) {
            strLJJIIJZLJL = C418540GMn.LJJIIJZLJL(effect4);
        } else {
            strLJJIIJZLJL = null;
        }
        if (!Intrinsics.areEqual(strLJJIIJZLJL, UGCMonitor.TYPE_VIDEO)) {
            List<String> list = SupportUnifyAIGCEditLoadingEffectBlackList.INSTANCE.getList();
            InfiniEditEffectData editPageEffectData4 = infiniPackData.getEditPageEffectData();
            if (editPageEffectData4 != null && (editPageSlideEffectMobModel3 = editPageEffectData4.getEditPageSlideEffectMobModel()) != null && (effect3 = editPageSlideEffectMobModel3.getEffect()) != null) {
                effectId = effect3.getEffectId();
            }
            if (CollectionsKt___CollectionsKt.contains(list, effectId) || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (effect = editPageSlideEffectMobModel.getEffect()) == null || !C418540GMn.LJJIJL(effect) || (editPageEffectData2 = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) == null || (effect2 = editPageSlideEffectMobModel2.getEffect()) == null || !C418540GMn.LJJJJIZL(effect2)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LJJJZ(InfiniPackData infiniPackData) {
        String aigcGenerateResourceType;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (LJJJLZIJ(infiniPackData) && StudioLivePhotoCompileSwitch.LIZ().getMoveUpArouseThumbnailPanel()) {
            if (AICreationLoraSupportLivePhoto.LIZ()) {
                InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
                    aigcGenerateResourceType = aiCreationEditModel.getAigcGenerateResourceType();
                } else {
                    aigcGenerateResourceType = null;
                }
                if (!Intrinsics.areEqual(aigcGenerateResourceType, AigcMediaEnum.LivePhoto.getValue())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final boolean LJJLIIIJLJLI(InfiniPackData infiniPackData) {
        if (infiniPackData == null || !LJJJJLL(infiniPackData)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniPackLivePhotoData livePhotoData = infiniPackData.getLivePhotoData();
        if (livePhotoData != null) {
            long videoDuration = livePhotoData.getVideoDuration();
            C418110GKw c418110GKw = C418110GKw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[checkLivePhotoDuration] single duration:");
            sb.append(videoDuration);
            sb.append("ms config:");
            sb.append(((Number) AlbumLivePhotoDurationLimit.LIZJ.getValue()).intValue());
            sb.append("ms");
            C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
            if (videoDuration <= ((Number) r1.getValue()).intValue()) {
                if (LJJJLZIJ(infiniPackData) && LJJIJ(infiniPackData)) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static final IMetadataCacheManager$MediaType LJJLIIIJLLLLLLLZ(InfiniPackData infiniPackData) {
        if (infiniPackData == null) {
            return IMetadataCacheManager$MediaType.UNKNOWN;
        }
        if (LJJJJLI(infiniPackData)) {
            return IMetadataCacheManager$MediaType.LIVEPHOTO;
        }
        if (infiniPackData.getMode() == InfiniPackMode.SINGLE_IMAGE || ((LJJLIIJ(infiniPackData) && infiniPackData.getMode() == InfiniPackMode.SINGLE_VIDEO) || (LJJJJLL(infiniPackData) && LJJLIIIJJI(infiniPackData) && infiniPackData.getMode() == InfiniPackMode.SINGLE_VIDEO))) {
            return IMetadataCacheManager$MediaType.IMAGE;
        }
        if ((infiniPackData.getMode() == InfiniPackMode.SINGLE_VIDEO && !LJJLIIJ(infiniPackData)) || (LJJJJLL(infiniPackData) && LJJJJZ(infiniPackData))) {
            return IMetadataCacheManager$MediaType.VIDEO;
        }
        return IMetadataCacheManager$MediaType.UNKNOWN;
    }

    public static final boolean LJJLJ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (!LJJII(infiniPackData) && !LJIIJJI(infiniPackData) && !LJJIIJZLJL(infiniPackData) && !LJIILIIL(infiniPackData) && !LJIJJ(infiniPackData) && !LJIJI(infiniPackData) && !LJIIIZ(infiniPackData) && !LJIILLIIL(infiniPackData) && !LJJIIZ(infiniPackData) && !LJFF(infiniPackData) && !LJIJJLI(infiniPackData) && !LJII(infiniPackData) && !C760300TlJ.LIZIZ(infiniPackData)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJLL(InfiniPackData infiniPackData) {
        String preprocessingImageTemplate;
        Effect effect;
        Effect effect2;
        SlideGenericTemplateModel slideGenericTemplateModel;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        SlideGenericTemplateModel slideGenericTemplateModel3;
        if (infiniPackData == null) {
            return false;
        }
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        Effect effect3 = null;
        if (editPageEffectData != null) {
            preprocessingImageTemplate = editPageEffectData.getPreprocessingImageTemplate();
        } else {
            preprocessingImageTemplate = null;
        }
        if (preprocessingImageTemplate == null) {
            if (!LJIJI(infiniPackData)) {
                return false;
            }
            InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
            if (editPageEffectData2 != null && (slideGenericTemplateModel3 = editPageEffectData2.getSlideGenericTemplateModel()) != null) {
                effect = slideGenericTemplateModel3.getEffect();
            } else {
                effect = null;
            }
            if (!(effect instanceof GenericTemplate)) {
                return false;
            }
            InfiniEditEffectData editPageEffectData3 = infiniPackData.getEditPageEffectData();
            if (editPageEffectData3 != null && (slideGenericTemplateModel2 = editPageEffectData3.getSlideGenericTemplateModel()) != null) {
                effect2 = slideGenericTemplateModel2.getEffect();
            } else {
                effect2 = null;
            }
            Intrinsics.checkNotNull(effect2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.template.GenericTemplate");
            if (!GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(effect2)) {
                return false;
            }
            InfiniEditEffectData editPageEffectData4 = infiniPackData.getEditPageEffectData();
            if (editPageEffectData4 != null && (slideGenericTemplateModel = editPageEffectData4.getSlideGenericTemplateModel()) != null) {
                effect3 = slideGenericTemplateModel.getEffect();
            }
            Intrinsics.checkNotNull(effect3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.template.GenericTemplate");
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) effect3).getGenericTemplateModel();
            if (genericTemplateModel == null || !ExtensionKt.LJI(genericTemplateModel)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00da A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJJLIIIJL(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r5.getEditPageEffectData()
            r3 = 0
            if (r0 == 0) goto Ld7
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r4 = r0.getEditPageSlideEffectMobModel()
        L10:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r5.getEditPageEffectData()
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r1 = r0.getAigcInfoModel()
            if (r1 == 0) goto Ld4
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo r0 = r1.getAigcAsyncTemplateInfo()
        L20:
            r2 = 1
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo r0 = r1.getAigcAsyncTemplateInfo()
            if (r0 == 0) goto L2d
            java.lang.String r3 = r0.getTaskId()
        L2d:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto Ld0
            r3 = 1
        L34:
            if (r4 == 0) goto Lda
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r4.getAiCreationEditModel()
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData r0 = r0.getNewPipelineData()
            if (r0 == 0) goto L50
            java.lang.Boolean r1 = r0.getCurrentNewPipeLine()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5c
            if (r4 == 0) goto Lda
        L50:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r4.getEffect()
            if (r0 == 0) goto L5f
            boolean r0 = X.C418540GMn.LJJJJIZL(r0)
            if (r0 != r2) goto L5f
        L5c:
            if (r3 != 0) goto Lda
            return r2
        L5f:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r4.getEffect()
            if (r0 == 0) goto L78
            boolean r0 = X.C418540GMn.LJJIJLIJ(r0)
            if (r0 != r2) goto L78
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r4.getEffect()
            if (r0 == 0) goto L78
            boolean r0 = X.C418540GMn.LJJIIJ(r0)
            if (r0 != r2) goto L78
            goto L5c
        L78:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r4.getAiCreationEditModel()
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r0 = r0.getUgcLoraData()
            if (r0 == 0) goto Lae
            java.lang.Boolean r1 = r0.isLoraUGC()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r4.getAiCreationEditModel()
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r0 = r0.getUgcLoraData()
            if (r0 == 0) goto Lae
            java.lang.Boolean r1 = r0.getNeedGenerateSticker()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lae
            boolean r0 = com.ss.android.ugc.aweme.property.AigcLoraEnableAiProcess.LIZ()
            if (r0 != 0) goto L5c
        Lae:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r4.getEffect()
            if (r0 == 0) goto Lda
            boolean r0 = X.C418540GMn.LJJJIL(r0)
            if (r0 != r2) goto Lda
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r4.getEffect()
            if (r0 == 0) goto Lda
            boolean r0 = X.C418540GMn.LJJIIJ(r0)
            if (r0 != r2) goto Lda
            boolean r0 = com.ss.android.ugc.aweme.property.AigcLoraEnableAiProcess.LIZ()
            if (r0 == 0) goto Lda
            goto L5c
        Lcd:
            if (r4 == 0) goto Lda
            goto Lae
        Ld0:
            r3 = 0
            goto L34
        Ld3:
            r1 = r3
        Ld4:
            r0 = r3
            goto L20
        Ld7:
            r4 = r3
            goto L10
        Lda:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJLIIIJL(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData):boolean");
    }

    public static final boolean LJJLIL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (!LJIL(infiniPackData) && !LJIIJJI(infiniPackData) && !LJJIIJZLJL(infiniPackData) && !infiniPackData.getEditedData().isTrimmed() && !infiniPackData.getEditedData().isMirrored() && !LJIILIIL(infiniPackData) && !LJIJJ(infiniPackData) && !LJJIJIL(infiniPackData) && !LJIJI(infiniPackData) && !LJIIIZ(infiniPackData) && !LJIILLIIL(infiniPackData)) {
            if ((!LJJIIZ(infiniPackData) || LJJJJLL(infiniPackData)) && !LJFF(infiniPackData) && !LJIJJLI(infiniPackData) && !C760300TlJ.LJ(infiniPackData) && !LJJIII(infiniPackData) && !LJIJ(infiniPackData) && !LJIIIIZZ(infiniPackData) && !LJIIJ(infiniPackData) && !LJJJIL(infiniPackData) && !LJJJI(infiniPackData) && !LJI(infiniPackData)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final boolean LJJJJI(InfiniPackData infiniPackData) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        List<SlotAdjustment> slotAdjustment = infiniPackData.getSlotAdjustment();
        if (!(slotAdjustment instanceof Collection) || !slotAdjustment.isEmpty()) {
            for (SlotAdjustment slotAdjustment2 : slotAdjustment) {
                if (slotAdjustment2.getAdjustmentDataList().size() != 0) {
                    List<AdjustmentData> adjustmentDataList = slotAdjustment2.getAdjustmentDataList();
                    if (!(adjustmentDataList instanceof Collection) || !adjustmentDataList.isEmpty()) {
                        Iterator<T> it = adjustmentDataList.iterator();
                        while (it.hasNext()) {
                            if (!(!C1368150lb8.LIZJ((AdjustmentData) it.next()))) {
                                Iterator<SlotAdjustment> it2 = infiniPackData.getSlotAdjustment().iterator();
                                int i = 0;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    SlotAdjustment next = it2.next();
                                    if (!next.getAdjustmentDataList().isEmpty()) {
                                        List<AdjustmentData> adjustmentDataList2 = next.getAdjustmentDataList();
                                        if (!(adjustmentDataList2 instanceof Collection) || !adjustmentDataList2.isEmpty()) {
                                            Iterator<T> it3 = adjustmentDataList2.iterator();
                                            while (it3.hasNext()) {
                                                if (C1368150lb8.LIZJ((AdjustmentData) it3.next())) {
                                                    if (i != -1) {
                                                        if (i != 0) {
                                                            return true;
                                                        }
                                                        List<AdjustmentData> adjustmentDataList3 = infiniPackData.getSlotAdjustment().get(i).getAdjustmentDataList();
                                                        ArrayList arrayList = new ArrayList();
                                                        for (Object obj : adjustmentDataList3) {
                                                            if (C1368150lb8.LIZJ((AdjustmentData) obj)) {
                                                                arrayList.add(obj);
                                                            }
                                                        }
                                                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                                                        Iterator it4 = arrayList.iterator();
                                                        while (true) {
                                                            Integer numValueOf2 = null;
                                                            if (!it4.hasNext()) {
                                                                break;
                                                            }
                                                            Object next2 = it4.next();
                                                            FilterBean filterBean = ((AdjustmentData) next2).getFilterBean();
                                                            if (filterBean != null) {
                                                                numValueOf2 = Integer.valueOf(filterBean.getId());
                                                            }
                                                            linkedHashMap.put(numValueOf2, next2);
                                                        }
                                                        int i2 = 0;
                                                        for (Object obj2 : infiniPackData.getSlotAdjustment().subList(1, infiniPackData.getSlotAdjustment().size())) {
                                                            int i3 = i2 + 1;
                                                            if (i2 < 0) {
                                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                            }
                                                            List<AdjustmentData> adjustmentDataList4 = ((SlotAdjustment) obj2).getAdjustmentDataList();
                                                            ArrayList arrayList2 = new ArrayList();
                                                            for (Object obj3 : adjustmentDataList4) {
                                                                if (C1368150lb8.LIZJ((AdjustmentData) obj3)) {
                                                                    arrayList2.add(obj3);
                                                                }
                                                            }
                                                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
                                                            Iterator it5 = arrayList2.iterator();
                                                            while (it5.hasNext()) {
                                                                Object next3 = it5.next();
                                                                FilterBean filterBean2 = ((AdjustmentData) next3).getFilterBean();
                                                                if (filterBean2 != null) {
                                                                    numValueOf = Integer.valueOf(filterBean2.getId());
                                                                } else {
                                                                    numValueOf = null;
                                                                }
                                                                linkedHashMap2.put(numValueOf, next3);
                                                            }
                                                            if (linkedHashMap.size() != linkedHashMap2.size()) {
                                                                return true;
                                                            }
                                                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                                Object key = entry.getKey();
                                                                AdjustmentData adjustmentData = (AdjustmentData) entry.getValue();
                                                                AdjustmentData adjustmentData2 = (AdjustmentData) linkedHashMap2.get(key);
                                                                if (adjustmentData2 == null || adjustmentData.getIntensity() != adjustmentData2.getIntensity()) {
                                                                    return true;
                                                                }
                                                            }
                                                            i2 = i3;
                                                        }
                                                        return false;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i++;
                                }
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final Integer LIZ(InfiniPackData infiniPackData, Integer num) {
        Boolean boolValueOf;
        int modeValue;
        Boolean boolValueOf2 = null;
        if (num == null || num.intValue() != 5) {
            return null;
        }
        if (infiniPackData != null) {
            boolValueOf = Boolean.valueOf(LJJJLL(infiniPackData));
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            modeValue = LivePhotoMode.LIVE.getModeValue();
        } else {
            if (infiniPackData != null) {
                boolValueOf2 = Boolean.valueOf(LJJL(infiniPackData));
            }
            if (C759160TjT.LIZLLL(boolValueOf2)) {
                modeValue = LivePhotoMode.LOOP.getModeValue();
            } else {
                modeValue = 0;
            }
        }
        return Integer.valueOf(modeValue);
    }
}
