package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C0S6T;
import X.C1G59;
import X.C2276561Dwx;
import X.C706770RhA;
import X.C715310Ruw;
import X.C733600SjL;
import X.C738060SqX;
import X.C767190TwQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.property.CoverEditRenderInfoByResource;
import com.ss.android.ugc.aweme.property.CoverEditUpgradeForImage;
import com.ss.android.ugc.aweme.property.CoverEditUpgradeForNote;
import com.ss.android.ugc.aweme.property.CoverEditUpgradeForSingleImage;
import com.ss.android.ugc.aweme.property.ReplaceNLEByPreset;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS87S1300000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes10.dex */
public final class CoverExtKt {
    public static final InfiniPackData LIZLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().getCoverPackData();
    }

    public static final int LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        CoverPublishModel coverPublishModel = creationData.getPublishModel().getCoverPublishModel();
        if (coverPublishModel != null) {
            return coverPublishModel.getImageCurrentIndex();
        }
        return 0;
    }

    public static final String LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String coverImagePath = creationData.getPublishModel().getCoverImagePath();
        if (!FileUtils.LIZ(coverImagePath)) {
            return null;
        }
        return coverImagePath;
    }

    public static final boolean LJIIJJI(CreationData creationData) {
        if (creationData == null) {
            return false;
        }
        Integer requestCode = creationData.getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode == null || requestCode.intValue() != uniqueCode) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIL(C733600SjL c733600SjL) {
        Intrinsics.checkNotNullParameter(c733600SjL, "<this>");
        if (!c733600SjL.L.LIZIZ.getInPixelTemplate() && c733600SjL.L.LIZIZ.isTextSticker()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJJ(CreationData creationData) {
        if (creationData == null || !creationData.isCoverEditPage()) {
            return false;
        }
        Lazy lazy = CoverEditRenderInfoByResource.LIZ;
        if (!((Boolean) CoverEditRenderInfoByResource.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (CreationReviewerExtKt.H0(creationData)) {
            return true;
        }
        if ((CoverEditUpgradeForNote.LIZ() && CreationReviewerExtKt.LLLZ(creationData)) || ((CoverEditUpgradeForImage.LIZ() && CreationReviewerExtKt.LLLLLJIL(creationData) && !CreationReviewerExtKt.LLLZ(creationData)) || (((Boolean) CoverEditUpgradeForSingleImage.LIZ.getValue()).booleanValue() && CreationReviewerExtKt.S(creationData) && !CreationReviewerExtKt.LLLZ(creationData)))) {
            return true;
        }
        return false;
    }

    public static final void LJIILIIL(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateThumbnailData [printCover]: coverInfo ");
        CoverClipParams pickFrameInfo = infiniPackData.getCoverModel().getPickFrameInfo();
        String draftClipImageFilePath = null;
        if (pickFrameInfo != null) {
            draftClipImageFilePath = pickFrameInfo.getDraftClipImageFilePath();
        }
        sb.append(draftClipImageFilePath);
        StringBuilderCache.release(sb);
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList());
        if (infiniClipOriginalData != null && infiniClipOriginalData.getType() == InfiniResourceMode.IMAGE) {
            infiniClipOriginalData.getDraftDirFilePath();
        }
        InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList());
        if (infiniClipOriginalData2 != null && infiniClipOriginalData2.getType() == InfiniResourceMode.IMAGE) {
            infiniClipOriginalData2.getOriginResourcePath();
        }
    }

    public static final String LJIIIZ(InfiniPackData infiniPackData) {
        InfiniPackLivePhotoData livePhotoData;
        String imageSource;
        List<InfiniClipOriginalData> originDataList;
        Object next;
        String draftDirFilePath;
        String originResourcePath;
        String draftDirFilePath2;
        String draftClipImageFilePath;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        CoverClipParams pickFrameInfo = infiniPackData.getCoverModel().getPickFrameInfo();
        if (pickFrameInfo != null && (draftClipImageFilePath = pickFrameInfo.getDraftClipImageFilePath()) != null && FileUtils.LIZ(draftClipImageFilePath)) {
            return draftClipImageFilePath;
        }
        String coverUrl = infiniPackData.getCoverUrl();
        if (coverUrl != null && FileUtils.LIZ(coverUrl)) {
            return coverUrl;
        }
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList());
        if (infiniClipOriginalData != null && infiniClipOriginalData.getType() == InfiniResourceMode.IMAGE && (draftDirFilePath2 = infiniClipOriginalData.getDraftDirFilePath()) != null && FileUtils.LIZ(draftDirFilePath2)) {
            return draftDirFilePath2;
        }
        InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList());
        if (infiniClipOriginalData2 != null && infiniClipOriginalData2.getType() == InfiniResourceMode.IMAGE && (originResourcePath = infiniClipOriginalData2.getOriginResourcePath()) != null && FileUtils.LIZ(originResourcePath)) {
            return originResourcePath;
        }
        if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) && (originDataList = infiniPackData.getOriginDataList()) != null) {
            Iterator<T> it = originDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InfiniClipOriginalData) next).getType() == InfiniResourceMode.IMAGE) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InfiniClipOriginalData infiniClipOriginalData3 = (InfiniClipOriginalData) next;
            if (infiniClipOriginalData3 != null && (draftDirFilePath = infiniClipOriginalData3.getDraftDirFilePath()) != null && FileUtils.LIZ(draftDirFilePath)) {
                return draftDirFilePath;
            }
        }
        if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) && (livePhotoData = infiniPackData.getLivePhotoData()) != null && (imageSource = livePhotoData.getImageSource()) != null && FileUtils.LIZ(imageSource)) {
            return imageSource;
        }
        return "";
    }

    public static final void LJIIZILJ(CreationData creationData, InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        creationData.getEditorData().saveCoverPackData(infiniPackData);
    }

    public static final void LJIJI(CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        creationData.getPublishModel().setCoverImagePath(str);
    }

    public static final int LJI(Context context, C738060SqX c738060SqX) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJFF(context, c738060SqX) + ((int) UIUtils.dip2Px(context, 47.0f));
    }

    public static final int LJII(Context context, boolean z) {
        float fDip2Px;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            fDip2Px = UIUtils.dip2Px(context, 44.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(context, 33.0f);
        }
        return (int) fDip2Px;
    }

    public static final int LJIIIIZZ(CreationData creationData, Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        boolean zLJIIJJI = LJIIJJI(creationData);
        if (VideoCoverEditUsePixelTemplateAB.LIZ() && zLJIIJJI) {
            z = true;
        } else {
            z = false;
        }
        return LJII(context, z);
    }

    public static final int LJFF(Context context, C738060SqX c738060SqX) {
        float fDip2Px;
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            fDip2Px = UIUtils.dip2Px(context, 280.0f);
        } else {
            int iDip2Px = (int) UIUtils.dip2Px(context, 312.0f);
            if (c738060SqX != null && (iLIZLLL = c738060SqX.LIZLLL()) > 0 && iLIZLLL < iDip2Px) {
                return iLIZLLL + ((int) UIUtils.dip2Px(context, 68.0f)) + 15;
            }
            fDip2Px = UIUtils.dip2Px(context, 380.0f);
        }
        return ((int) fDip2Px) + 15;
    }

    public static final void LJIILL(InfiniWindowsPreviewApi infiniWindowsPreviewApi, String str) {
        C0S6T c0s6t = C0S6T.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceNlePathByClientRenderImmediately path = ");
        sb.append(str);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
        Iterator<T> it = infiniWindowsPreviewApi.r5().getEditor().LJIIJ().LLJ().iterator();
        while (it.hasNext()) {
            ((InterfaceC732090Sgu) it.next()).LJIJJLI(str);
        }
    }

    public static final void LJIJ(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        PublishModel publishModel = creationData.getPublishModel();
        CoverPublishModel coverPublishModel = creationData.getPublishModel().getCoverPublishModel();
        if (coverPublishModel == null) {
            coverPublishModel = new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false);
        }
        coverPublishModel.setImageCurrentIndex(i);
        publishModel.setCoverPublishModel(coverPublishModel);
    }

    public static final String LJIIJ(InfiniPackData infiniPackData, boolean z) {
        String draftClipImageFilePath;
        String draftClipImageFilePath2;
        InfiniPackLivePhotoData livePhotoData;
        String imageSource;
        List<InfiniClipOriginalData> originDataList;
        Object next;
        String draftDirFilePath;
        String originResourcePath;
        String draftDirFilePath2;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateThumbnailData]: uuid = ");
        sb.append(infiniPackData.getUuid());
        sb.append(" isCoverIndex = ");
        sb.append(z);
        sb.append(" draftClipImageFilePath = ");
        CoverClipParams pickFrameInfo = infiniPackData.getCoverModel().getPickFrameInfo();
        if (pickFrameInfo != null) {
            draftClipImageFilePath = pickFrameInfo.getDraftClipImageFilePath();
        } else {
            draftClipImageFilePath = null;
        }
        sb.append(draftClipImageFilePath);
        StringBuilderCache.release(sb);
        if (z) {
            CoverClipParams pickFrameInfo2 = infiniPackData.getCoverModel().getPickFrameInfo();
            if (pickFrameInfo2 != null) {
                draftClipImageFilePath2 = pickFrameInfo2.getDraftClipImageFilePath();
                if (draftClipImageFilePath2 != null && FileUtils.LIZ(draftClipImageFilePath2)) {
                    return draftClipImageFilePath2;
                }
            }
        } else {
            CoverClipParams pickFrameInfo3 = infiniPackData.getCoverModel().getPickFrameInfo();
            if (pickFrameInfo3 != null && pickFrameInfo3.getPreviewCoverFromAlbum()) {
                infiniPackData.getCoverModel().setPickFrameInfo(null);
                draftClipImageFilePath2 = infiniPackData.getCoverOriginUrl();
            } else {
                CoverClipParams pickFrameInfo4 = infiniPackData.getCoverModel().getPickFrameInfo();
                if (pickFrameInfo4 != null) {
                    draftClipImageFilePath2 = pickFrameInfo4.getDraftClipImageFilePath();
                }
            }
            if (draftClipImageFilePath2 != null) {
                return draftClipImageFilePath2;
            }
        }
        String coverUrl = infiniPackData.getCoverUrl();
        if (coverUrl != null && FileUtils.LIZ(coverUrl)) {
            return coverUrl;
        }
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList());
        if (infiniClipOriginalData != null && infiniClipOriginalData.getType() == InfiniResourceMode.IMAGE && (draftDirFilePath2 = infiniClipOriginalData.getDraftDirFilePath()) != null && FileUtils.LIZ(draftDirFilePath2)) {
            return draftDirFilePath2;
        }
        InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList());
        if (infiniClipOriginalData2 != null && infiniClipOriginalData2.getType() == InfiniResourceMode.IMAGE && (originResourcePath = infiniClipOriginalData2.getOriginResourcePath()) != null && FileUtils.LIZ(originResourcePath)) {
            return originResourcePath;
        }
        if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) && (originDataList = infiniPackData.getOriginDataList()) != null) {
            Iterator<T> it = originDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InfiniClipOriginalData) next).getType() == InfiniResourceMode.IMAGE) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InfiniClipOriginalData infiniClipOriginalData3 = (InfiniClipOriginalData) next;
            if (infiniClipOriginalData3 != null && (draftDirFilePath = infiniClipOriginalData3.getDraftDirFilePath()) != null && FileUtils.LIZ(draftDirFilePath)) {
                return draftDirFilePath;
            }
        }
        if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) && (livePhotoData = infiniPackData.getLivePhotoData()) != null && (imageSource = livePhotoData.getImageSource()) != null && FileUtils.LIZ(imageSource)) {
            return imageSource;
        }
        return "";
    }

    public static final void LJIILJJIL(NLEEditor nLEEditor, InfiniPackData data, String path) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        String genericTemplateStr;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(path, "path");
        if (((Boolean) ReplaceNLEByPreset.LIZ.getValue()).booleanValue()) {
            InfiniEditEffectData editPageEffectData = data.getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (genericTemplateStr = slideGenericTemplateModel.getGenericTemplateStr()) != null) {
                CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) GsonUtil.fromJson(genericTemplateStr, CKGenericTemplateModel.class);
                if (cKGenericTemplateModel == null) {
                    C715310Ruw.LJ("", new ALambdaS146S1200000_17(nLEEditor, data, path, 11));
                    return;
                }
                GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel);
                C1G59.LJIILIIL(C0S6T.LIZIZ, "replaceNlePath");
                C715310Ruw.LJ("", new ALambdaS87S1300000_18(nLEEditor, data, genericTemplate, path, 1));
                return;
            }
            C715310Ruw.LJ("", new ALambdaS146S1200000_17(nLEEditor, data, path, 11));
            return;
        }
        C715310Ruw.LJ("", new ALambdaS146S1200000_17(nLEEditor, data, path, 11));
    }

    public static final void LJIILLIIL(InfiniWindowsPreviewApi previewApi, InfiniPackData coverPackData, String path) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(coverPackData, "coverPackData");
        Intrinsics.checkNotNullParameter(path, "path");
        if (((Boolean) ReplaceNLEByPreset.LIZ.getValue()).booleanValue()) {
            InfiniEditEffectData editPageEffectData = coverPackData.getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getGenericTemplateStr() != null) {
                C1G59.LJIILIIL(C0S6T.LIZIZ, "replaceNleRenderImmediately");
                previewApi.RC(InfiniWindowsPreviewApi.PackFrom.COVER_CHANGE, new ALambdaS143S1100000_18(previewApi, path, 46));
                return;
            } else {
                LJIILL(previewApi, path);
                return;
            }
        }
        LJIILL(previewApi, path);
    }

    public static final C767190TwQ LIZIZ(Context context, CreationData creationData, InterfaceC741680SwN interfaceC741680SwN, C738060SqX c738060SqX) {
        int originWidthOnSurface;
        int originalHeightOnSurface;
        int iIntValue;
        int iIntValue2;
        boolean z;
        float f;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (interfaceC741680SwN == null) {
            return null;
        }
        boolean zLIZ = TextTemplateStickerTransformOpt.LIZ();
        PreviewRenderInfo previewInfo = interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo();
        Pair pairLIZIZ = C2276561Dwx.LIZIZ(creationData);
        if (InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwN.getData())) {
            iIntValue = interfaceC741680SwN.getData().getSyntheticData().getCanvasWidthOnSurface();
            originalHeightOnSurface = interfaceC741680SwN.getData().getSyntheticData().getCanvasHeightOnSurface();
            originWidthOnSurface = iIntValue;
        } else {
            originWidthOnSurface = previewInfo.getOriginWidthOnSurface();
            originalHeightOnSurface = previewInfo.getOriginalHeightOnSurface();
            if (zLIZ) {
                iIntValue = previewInfo.getCanvasWidthOnSurface();
            } else {
                iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
            }
        }
        Integer requestCode = creationData.getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode != null && requestCode.intValue() == uniqueCode) {
            iIntValue2 = ((Number) pairLIZIZ.getFirst()).intValue() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iIntValue2 = ((Number) pairLIZIZ.getFirst()).intValue();
        }
        int iLIZJ = C706770RhA.LIZJ(context);
        int iLJIILIIL = C706770RhA.LJIILIIL(context);
        int iLJFF = C706770RhA.LJFF(context);
        int iLJIIIIZZ = LJIIIIZZ(creationData, context);
        int iDip2Px = (int) UIUtils.dip2Px(context, 47.0f);
        int iLJFF2 = LJFF(context, c738060SqX);
        C0S6T c0s6t = C0S6T.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreviewHeightPx:fullScreenHeight:");
        sb.append(iLIZJ);
        sb.append(":statusBarHeight:");
        sb.append(iLJIILIIL);
        sb.append(":operationTopHeight:");
        sb.append(iLJIIIIZZ);
        sb.append(":operationBottomHeight:");
        sb.append(iDip2Px);
        sb.append(":panelHeight:");
        sb.append(iLJFF2);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
        int i4 = ((((iLIZJ - iLJIILIIL) - iLJIIIIZZ) - iDip2Px) - iLJFF2) - iLJFF;
        int iLJIIIIZZ2 = LJIIIIZZ(creationData, context);
        int iLJI = LJI(context, c738060SqX);
        int iIntValue3 = ((Number) pairLIZIZ.getSecond()).intValue();
        float f2 = iIntValue3;
        float fLJIILJJIL = (((iIntValue3 - iLJIIIIZZ2) - iLJI) + AVScreenAdaptPresenter.LIZ.LJIILJJIL(null)) / f2;
        float f3 = i4;
        float f4 = originalHeightOnSurface;
        float f5 = f3 / f4;
        float f6 = iIntValue2;
        float f7 = originWidthOnSurface;
        float f8 = f6 / f7;
        float f9 = f7 / f4;
        float f10 = f6 / f3;
        if (f9 > f10) {
            f5 = f8;
        }
        if (LJIJJ(creationData)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("surfaceViewHeight:");
            sb2.append(iIntValue3);
            sb2.append(":transY1:");
            i2 = 0;
            sb2.append(0);
            sb2.append(":transY2:");
            sb2.append((iIntValue3 - originalHeightOnSurface) / 2);
            sb2.append(":transY3:");
            sb2.append((i4 - originalHeightOnSurface) / 2);
            sb2.append(":targetTransY:");
            sb2.append(0);
            C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb2));
            z = false;
            i = 0;
            f = 1.0f;
            i3 = 0;
        } else {
            z = false;
            if (f5 < 1.0f) {
                if (fLJIILJJIL >= f5) {
                    f = fLJIILJJIL;
                } else {
                    f = f5;
                }
            } else {
                f = 1.0f;
            }
            float f11 = 1.0f - f;
            float f12 = 2;
            float f13 = (f2 * f11) / f12;
            float f14 = ((iIntValue3 - originalHeightOnSurface) * f) / f12;
            float f15 = (f3 - (f4 * f)) / f12;
            float f16 = iLJIIIIZZ2;
            i = (int) (((f13 + f14) - f16) - f15);
            i2 = (int) ((f16 + f15) - f14);
            i3 = (int) ((iIntValue * f11) / f12);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("surfaceViewHeight:");
            sb3.append(iIntValue3);
            sb3.append(":transY1:");
            sb3.append(f13);
            sb3.append(":transY2:");
            sb3.append(f14);
            sb3.append(":transY3:");
            sb3.append(f15);
            sb3.append(":targetTransY:");
            sb3.append(i);
            C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb3));
        }
        C1G59.LJIILIIL(c0s6t, "sourceWidth:" + originWidthOnSurface + ":sourceHeight:" + originalHeightOnSurface);
        C1G59.LJIILIIL(c0s6t, "previewWidth:" + iIntValue2 + ":previewHeight:" + i4);
        C1G59.LJIILIIL(c0s6t, "contentRatio:" + f9 + ":previewRatio:" + f10);
        C1G59.LJIILIIL(c0s6t, "previewTopMargin:" + iLJIIIIZZ2 + ":previewBottomMargin:" + iLJI);
        C1G59.LJIILIIL(c0s6t, "scaleW:" + f8 + ":scaleH:" + f5 + ":realScale:" + f5 + ":defaultScale:" + fLJIILJJIL + ":targetScale:" + f);
        StringBuilder sb4 = new StringBuilder("realTopMargin:");
        sb4.append(i2);
        sb4.append(":realLeftMargin=");
        sb4.append(i3);
        C1G59.LJIILIIL(c0s6t, sb4.toString());
        if (!StickerHelpBoxBtnOpt.LIZ() && f != 1.0f && f != 0.0f) {
            BaseSticker.I = (1 / f) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return new C767190TwQ(z, i2, iLJI, 0L, UIAreaManagerReason.CoverEdit, true, f, i, i3, z, z, z, z ? 1 : 0, z, z, null, 261632);
    }
}
