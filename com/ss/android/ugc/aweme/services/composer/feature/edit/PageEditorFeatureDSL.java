package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraCustomStorageDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.AiEnhanceTemplate;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureAIImageExpand;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAICreation;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAIText;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAddImage;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAdvanceEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAutoAnchor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAutoCaption;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAutoPlay;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBackground;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBeauty;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBrush;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorClickForbidEnterTextPanel;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorDraft;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorEditVolume;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorEffect;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorFilter;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorHDR;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorImageAdjust;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorImagePreviewWindowSizeStrategy;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorMusic;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorPinch;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorPlayControl;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorProgressBar;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorPublishCover;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorQuickSave;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSettings;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorShare;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSocialText;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTag;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorThumbs;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolbar;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolsClientAI;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorUnifyTrimCrop;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorUserGuide;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorVideoClip;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorVoiceChange;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEraseSourceInfoTemplate;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureGenericTemplate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PageEditorFeatureDSL extends FeatureEditor implements Slab {
    public static final Parcelable.Creator<PageEditorFeatureDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PageEditorFeatureDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageEditorFeatureDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PageEditorFeatureDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageEditorFeatureDSL[] newArray(int i) {
            return new PageEditorFeatureDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PageEditorFeatureDSL() {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final FeatureEditorAddImage addImage(Function1<? super FeatureEditorAddImageDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorAddImageDSL featureEditorAddImageDSL = new FeatureEditorAddImageDSL();
        init.invoke(featureEditorAddImageDSL);
        setAddImage(featureEditorAddImageDSL);
        return featureEditorAddImageDSL;
    }

    public final FeatureEditorAdvanceEditor advanceEditor(Function1<? super FeatureEditorAdvanceEditorDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorAdvanceEditorDSL featureEditorAdvanceEditorDSL = new FeatureEditorAdvanceEditorDSL();
        init.invoke(featureEditorAdvanceEditorDSL);
        setAdvanceEditor(featureEditorAdvanceEditorDSL);
        return featureEditorAdvanceEditorDSL;
    }

    public final FeatureEditorAICreation aiCreation(Function1<? super FeatureEditorAICreationDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorAICreationDSL featureEditorAICreationDSL = new FeatureEditorAICreationDSL();
        init.invoke(featureEditorAICreationDSL);
        setAiCreation(featureEditorAICreationDSL);
        return featureEditorAICreationDSL;
    }

    public final AiEnhanceTemplate aiEnhance(Function1<? super FeatureAIEnhanceDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureAIEnhanceDSL featureAIEnhanceDSL = new FeatureAIEnhanceDSL();
        init.invoke(featureAIEnhanceDSL);
        setAiEnhance(featureAIEnhanceDSL);
        return featureAIEnhanceDSL;
    }

    public final FeatureAIImageExpand aiImageExpand(Function1<? super FeatureAIImageExpandDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureAIImageExpandDSL featureAIImageExpandDSL = new FeatureAIImageExpandDSL();
        init.invoke(featureAIImageExpandDSL);
        setAiImageExpand(featureAIImageExpandDSL);
        return featureAIImageExpandDSL;
    }

    public final FeatureEditorAIText aiText(Function1<? super FeatureEditorAITextDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorAITextDSL featureEditorAITextDSL = new FeatureEditorAITextDSL();
        init.invoke(featureEditorAITextDSL);
        setAiText(featureEditorAITextDSL);
        return featureEditorAITextDSL;
    }

    public final FeatureEditorAutoCaption autoCaption(Function1<? super FeatureEditorAutoCaptionDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorAutoCaptionDSL featureEditorAutoCaptionDSL = new FeatureEditorAutoCaptionDSL();
        init.invoke(featureEditorAutoCaptionDSL);
        setAutoCaption(featureEditorAutoCaptionDSL);
        return featureEditorAutoCaptionDSL;
    }

    public final FeatureEditorAutoPlay autoPlay(Function1<? super FeatureEditorAutoPlayDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorAutoPlayDSL featureEditorAutoPlayDSL = new FeatureEditorAutoPlayDSL();
        init.invoke(featureEditorAutoPlayDSL);
        setAutoPlay(featureEditorAutoPlayDSL);
        return featureEditorAutoPlayDSL;
    }

    public final FeatureEditorBackground background(Function1<? super FeatureEditorBackgroundDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorBackgroundDSL featureEditorBackgroundDSL = new FeatureEditorBackgroundDSL();
        init.invoke(featureEditorBackgroundDSL);
        setBackground(featureEditorBackgroundDSL);
        return featureEditorBackgroundDSL;
    }

    public final FeatureEditorBeauty beauty(Function1<? super FeatureEditorBeautyDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorBeautyDSL featureEditorBeautyDSL = new FeatureEditorBeautyDSL();
        init.invoke(featureEditorBeautyDSL);
        setBeauty(featureEditorBeautyDSL);
        return featureEditorBeautyDSL;
    }

    public final FeatureEditorBrush brush(Function1<? super FeatureEditorBrushDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorBrushDSL featureEditorBrushDSL = new FeatureEditorBrushDSL();
        init.invoke(featureEditorBrushDSL);
        setBrush(featureEditorBrushDSL);
        return featureEditorBrushDSL;
    }

    public final FeatureEditorClickForbidEnterTextPanel clickForbidEnterTextPanel(Function1<? super FeatureEditorClickForbidEnterTextPanelDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorClickForbidEnterTextPanelDSL featureEditorClickForbidEnterTextPanelDSL = new FeatureEditorClickForbidEnterTextPanelDSL();
        init.invoke(featureEditorClickForbidEnterTextPanelDSL);
        setClickForbidEnterTextPanel(featureEditorClickForbidEnterTextPanelDSL);
        return featureEditorClickForbidEnterTextPanelDSL;
    }

    public final FeatureCameraCustomStorageDSL customStorage(Function1<? super FeatureCameraCustomStorageDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraCustomStorageDSL featureCameraCustomStorageDSL = new FeatureCameraCustomStorageDSL();
        init.invoke(featureCameraCustomStorageDSL);
        setCustomStorage(featureCameraCustomStorageDSL);
        return featureCameraCustomStorageDSL;
    }

    public final FeatureEditorDraft draft(Function1<? super FeatureEditorDraftDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorDraftDSL featureEditorDraftDSL = new FeatureEditorDraftDSL();
        init.invoke(featureEditorDraftDSL);
        setDraft(featureEditorDraftDSL);
        return featureEditorDraftDSL;
    }

    public final FeatureEditorEditVolume editVolume(Function1<? super FeatureEditorEditVolumeDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorEditVolumeDSL featureEditorEditVolumeDSL = new FeatureEditorEditVolumeDSL();
        init.invoke(featureEditorEditVolumeDSL);
        setEditVolume(featureEditorEditVolumeDSL);
        return featureEditorEditVolumeDSL;
    }

    public final FeatureEditorAutoAnchor editorAutoAnchor(Function1<? super FeatureEditorAutoAnchorDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorAutoAnchorDSL featureEditorAutoAnchorDSL = new FeatureEditorAutoAnchorDSL();
        init.invoke(featureEditorAutoAnchorDSL);
        setEditorAutoAnchor(featureEditorAutoAnchorDSL);
        return featureEditorAutoAnchorDSL;
    }

    public final FeatureEditorDraft editorDraft(Function1<? super FeatureEditorDraftDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorDraftDSL featureEditorDraftDSL = new FeatureEditorDraftDSL();
        init.invoke(featureEditorDraftDSL);
        setDraft(featureEditorDraftDSL);
        return featureEditorDraftDSL;
    }

    public final FeatureEditorEffect effect(Function1<? super FeatureEditorEffectDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorEffectDSL featureEditorEffectDSL = new FeatureEditorEffectDSL();
        init.invoke(featureEditorEffectDSL);
        setEffect(featureEditorEffectDSL);
        return featureEditorEffectDSL;
    }

    public final FeatureEraseSourceInfoTemplate eraseSourceInfo(Function1<? super FeatureEraseSourceInfoTemplate, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEraseSourceInfoTemplate featureEraseSourceInfoTemplate = new FeatureEraseSourceInfoTemplate(null, null, null, null);
        init.invoke(featureEraseSourceInfoTemplate);
        setEraseSourceInfo(featureEraseSourceInfoTemplate);
        return featureEraseSourceInfoTemplate;
    }

    public final FeatureEditorFilter filter(Function1<? super FeatureEditorFilterDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorFilterDSL featureEditorFilterDSL = new FeatureEditorFilterDSL();
        init.invoke(featureEditorFilterDSL);
        setFilter(featureEditorFilterDSL);
        return featureEditorFilterDSL;
    }

    public final FeatureGenericTemplate genericTemplate(Function1<? super FeatureGenericTemplateDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureGenericTemplateDSL featureGenericTemplateDSL = new FeatureGenericTemplateDSL();
        init.invoke(featureGenericTemplateDSL);
        setGenericTemplate(featureGenericTemplateDSL);
        return featureGenericTemplateDSL;
    }

    public final FeatureEditorHDR hdr(Function1<? super FeatureEditorHDRDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorHDRDSL featureEditorHDRDSL = new FeatureEditorHDRDSL();
        init.invoke(featureEditorHDRDSL);
        setHdr(featureEditorHDRDSL);
        return featureEditorHDRDSL;
    }

    public final FeatureEditorImageAdjust imageAdjust(Function1<? super FeatureEditorImageAdjustDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorImageAdjustDSL featureEditorImageAdjustDSL = new FeatureEditorImageAdjustDSL();
        init.invoke(featureEditorImageAdjustDSL);
        setImageAdjust(featureEditorImageAdjustDSL);
        return featureEditorImageAdjustDSL;
    }

    public final FeatureEditorImagePreviewWindowSizeStrategy imagePreviewWindowSizeStrategy(Function1<? super FeatureEditorImagePreviewWindowSizeStrategy, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorImagePreviewWindowSizeStrategyDSL featureEditorImagePreviewWindowSizeStrategyDSL = new FeatureEditorImagePreviewWindowSizeStrategyDSL();
        init.invoke(featureEditorImagePreviewWindowSizeStrategyDSL);
        setImagePreviewWindowSizeStrategy(featureEditorImagePreviewWindowSizeStrategyDSL);
        return featureEditorImagePreviewWindowSizeStrategyDSL;
    }

    public final FeatureEditorMusic music(Function1<? super FeatureEditorMusicDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorMusicDSL featureEditorMusicDSL = new FeatureEditorMusicDSL();
        init.invoke(featureEditorMusicDSL);
        setMusic(featureEditorMusicDSL);
        return featureEditorMusicDSL;
    }

    public final FeatureEditorPinch pinch(Function1<? super FeatureEditorPinchDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorPinchDSL featureEditorPinchDSL = new FeatureEditorPinchDSL();
        init.invoke(featureEditorPinchDSL);
        setPinch(featureEditorPinchDSL);
        return featureEditorPinchDSL;
    }

    public final FeatureEditorPlayControl playControl(Function1<? super FeatureEditorPlayControlDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorPlayControlDSL featureEditorPlayControlDSL = new FeatureEditorPlayControlDSL();
        init.invoke(featureEditorPlayControlDSL);
        setPlayControl(featureEditorPlayControlDSL);
        return featureEditorPlayControlDSL;
    }

    public final FeatureEditorProgressBar progressBar(Function1<? super FeatureEditorProgressBarDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorProgressBarDSL featureEditorProgressBarDSL = new FeatureEditorProgressBarDSL();
        init.invoke(featureEditorProgressBarDSL);
        setProgressBar(featureEditorProgressBarDSL);
        return featureEditorProgressBarDSL;
    }

    public final FeatureEditorPublishCover publishCover(Function1<? super FeatureEditorPublishCoverDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorPublishCoverDSL featureEditorPublishCoverDSL = new FeatureEditorPublishCoverDSL();
        init.invoke(featureEditorPublishCoverDSL);
        setPublishCover(featureEditorPublishCoverDSL);
        return featureEditorPublishCoverDSL;
    }

    public final FeatureEditorQuickSave quickSave(Function1<? super FeatureEditorQuickSaveDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorQuickSaveDSL featureEditorQuickSaveDSL = new FeatureEditorQuickSaveDSL();
        init.invoke(featureEditorQuickSaveDSL);
        setQuickSave(featureEditorQuickSaveDSL);
        return featureEditorQuickSaveDSL;
    }

    public final FeatureEditorSettings settings(Function1<? super FeatureEditorSettingsDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorSettingsDSL featureEditorSettingsDSL = new FeatureEditorSettingsDSL();
        init.invoke(featureEditorSettingsDSL);
        setSettings(featureEditorSettingsDSL);
        return featureEditorSettingsDSL;
    }

    public final FeatureEditorShare share(Function1<? super FeatureEditorShareDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorShareDSL featureEditorShareDSL = new FeatureEditorShareDSL();
        init.invoke(featureEditorShareDSL);
        setShare(featureEditorShareDSL);
        return featureEditorShareDSL;
    }

    public final FeatureEditorSocialText socialText(Function1<? super FeatureEditorSocialTextDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorSocialTextDSL featureEditorSocialTextDSL = new FeatureEditorSocialTextDSL();
        init.invoke(featureEditorSocialTextDSL);
        setSocialText(featureEditorSocialTextDSL);
        return featureEditorSocialTextDSL;
    }

    public final FeatureEditorSticker sticker(Function1<? super FeatureEditorStickerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorStickerDSL featureEditorStickerDSL = new FeatureEditorStickerDSL();
        init.invoke(featureEditorStickerDSL);
        setSticker(featureEditorStickerDSL);
        return featureEditorStickerDSL;
    }

    public final FeatureEditorTag tag(Function1<? super FeatureEditorTagDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorTagDSL featureEditorTagDSL = new FeatureEditorTagDSL();
        init.invoke(featureEditorTagDSL);
        setTag(featureEditorTagDSL);
        return featureEditorTagDSL;
    }

    public final FeatureEditorThumbs thumbs(Function1<? super FeatureEditorThumbsDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorThumbsDSL featureEditorThumbsDSL = new FeatureEditorThumbsDSL();
        init.invoke(featureEditorThumbsDSL);
        setThumbs(featureEditorThumbsDSL);
        return featureEditorThumbsDSL;
    }

    public final FeatureEditorTitleBarDSL titleBar(Function1<? super FeatureEditorTitleBarDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorTitleBarDSL featureEditorTitleBarDSL = new FeatureEditorTitleBarDSL();
        init.invoke(featureEditorTitleBarDSL);
        setTitleBar(featureEditorTitleBarDSL);
        return featureEditorTitleBarDSL;
    }

    public final FeatureEditorToolbar toolbar(Function1<? super FeatureEditorToolbarDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorToolbarDSL featureEditorToolbarDSL = new FeatureEditorToolbarDSL();
        init.invoke(featureEditorToolbarDSL);
        setToolBar(featureEditorToolbarDSL);
        return featureEditorToolbarDSL;
    }

    public final FeatureEditorToolsClientAI toolsClientAi(Function1<? super FeatureEditorToolsClientAIDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorToolsClientAIDSL featureEditorToolsClientAIDSL = new FeatureEditorToolsClientAIDSL();
        init.invoke(featureEditorToolsClientAIDSL);
        setToolsClientAi(featureEditorToolsClientAIDSL);
        return featureEditorToolsClientAIDSL;
    }

    public final FeatureEditorUnifyTrimCrop unifyTrimCrop(Function1<? super FeatureEditorUnifyTrimCropDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorUnifyTrimCropDSL featureEditorUnifyTrimCropDSL = new FeatureEditorUnifyTrimCropDSL();
        init.invoke(featureEditorUnifyTrimCropDSL);
        setUnifyTrimCrop(featureEditorUnifyTrimCropDSL);
        return featureEditorUnifyTrimCropDSL;
    }

    public final FeatureEditorUserGuide userGuide(Function1<? super FeatureEditorUserGuideDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorUserGuideDSL featureEditorUserGuideDSL = new FeatureEditorUserGuideDSL();
        init.invoke(featureEditorUserGuideDSL);
        setUserGuide(featureEditorUserGuideDSL);
        return featureEditorUserGuideDSL;
    }

    public final FeatureEditorVideoClip videoClip(Function1<? super FeatureEditorVideoClipDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorVideoClipDSL featureEditorVideoClipDSL = new FeatureEditorVideoClipDSL();
        init.invoke(featureEditorVideoClipDSL);
        setVideoClip(featureEditorVideoClipDSL);
        return featureEditorVideoClipDSL;
    }

    public final FeatureEditorVoiceChange voiceChange(Function1<? super FeatureEditorVoiceChangeDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureEditorVoiceChangeDSL featureEditorVoiceChangeDSL = new FeatureEditorVoiceChangeDSL();
        init.invoke(featureEditorVoiceChangeDSL);
        setVoiceChange(featureEditorVoiceChangeDSL);
        return featureEditorVoiceChangeDSL;
    }
}
