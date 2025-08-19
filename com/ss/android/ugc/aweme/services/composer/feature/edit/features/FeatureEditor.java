package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.settings.FeatureCameraCustomStorage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditor implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditor> CREATOR = new Creator();

    @SerializedName("add_image")
    public FeatureEditorAddImage addImage;

    @SerializedName("advance_editor")
    public FeatureEditorAdvanceEditor advanceEditor;

    @SerializedName("ai_creation")
    public FeatureEditorAICreation aiCreation;

    @SerializedName("ai_enhance")
    public AiEnhanceTemplate aiEnhance;

    @SerializedName("aiImageExpand")
    public FeatureAIImageExpand aiImageExpand;

    @SerializedName("aiText")
    public FeatureEditorAIText aiText;

    @SerializedName("auto_caption")
    public FeatureEditorAutoCaption autoCaption;

    @SerializedName("auto_play")
    public FeatureEditorAutoPlay autoPlay;

    @SerializedName("background")
    public FeatureEditorBackground background;

    @SerializedName("beauty")
    public FeatureEditorBeauty beauty;

    @SerializedName("brush")
    public FeatureEditorBrush brush;

    @SerializedName("clear_first_frame_ultra_bmp")
    public Boolean clearFirstFrameUltraBmp;

    @SerializedName("click_forbid_enter_text_panel")
    public FeatureEditorClickForbidEnterTextPanel clickForbidEnterTextPanel;

    @SerializedName("commerce")
    public FeatureEditorCommerce commerce;

    @SerializedName("custom_storage")
    public FeatureCameraCustomStorage customStorage;

    @SerializedName("draft")
    public FeatureEditorDraft draft;

    @SerializedName("edit_volume")
    public FeatureEditorEditVolume editVolume;

    @SerializedName("editor_auto_anchor")
    public FeatureEditorAutoAnchor editorAutoAnchor;

    @SerializedName("effect")
    public FeatureEditorEffect effect;

    @SerializedName("erase_source_info")
    public FeatureEraseSourceInfoTemplate eraseSourceInfo;

    @SerializedName("filter")
    public FeatureEditorFilter filter;

    @SerializedName("force_click_forbid_enter_text_panel")
    public FeatureEditorClickForbidEnterTextPanel forceClickForbidEnterTextPanel;

    @SerializedName("generic_template")
    public FeatureGenericTemplate genericTemplate;

    @SerializedName("hdr")
    public FeatureEditorHDR hdr;

    @SerializedName("image_adjust")
    public FeatureEditorImageAdjust imageAdjust;

    @SerializedName("window_custom_size_strategy")
    public FeatureEditorImagePreviewWindowSizeStrategy imagePreviewWindowSizeStrategy;

    @SerializedName("live_photo_init_volume")
    public Float livePhotoInitVolume;

    @SerializedName("loading")
    public FeatureEditorLoading loading;

    @SerializedName("memories_anniversary")
    public FeatureEditorMemoriesAnniversary memoriesAnniversary;

    @SerializedName("more_settings")
    public FeatureEditorMoreSettings moreSettings;

    @SerializedName("music")
    public FeatureEditorMusic music;

    @SerializedName("pinch")
    public FeatureEditorPinch pinch;

    @SerializedName("play_control")
    public FeatureEditorPlayControl playControl;

    @SerializedName("poi_frame")
    public FeatureEditorPoiFrame poiFrame;

    @SerializedName("progress_bar")
    public FeatureEditorProgressBar progressBar;

    @SerializedName("publish_cover")
    public FeatureEditorPublishCover publishCover;

    @SerializedName("quick_save")
    public FeatureEditorQuickSave quickSave;

    @SerializedName("red_packet")
    public FeatureEditorRedPacket redPacket;

    @SerializedName("select_frame_video_download")
    public FeatureEditorSelectVideoFrame selectFrameVideoDownload;

    @SerializedName("settings")
    public FeatureEditorSettings settings;

    @SerializedName("")
    public FeatureEditorShare share;

    @SerializedName("社交文字")
    public FeatureEditorSocialText socialText;

    @SerializedName("sticker")
    public FeatureEditorSticker sticker;

    @SerializedName("tag")
    public FeatureEditorTag tag;

    @SerializedName("thumbs")
    public FeatureEditorThumbs thumbs;

    @SerializedName("title_bar")
    public FeatureEditorTitleBar titleBar;

    @SerializedName("tool_bar")
    public FeatureEditorToolbar toolBar;

    @SerializedName("tools_clientAi")
    public FeatureEditorToolsClientAI toolsClientAi;

    @SerializedName("unify_trim_crop")
    public FeatureEditorUnifyTrimCrop unifyTrimCrop;

    @SerializedName("user_guide")
    public FeatureEditorUserGuide userGuide;

    @SerializedName("video_clip")
    public FeatureEditorVideoClip videoClip;

    @SerializedName("voice_change")
    public FeatureEditorVoiceChange voiceChange;

    public static final class Creator implements Parcelable.Creator<FeatureEditor> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditor createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            FeatureEditorMusic featureEditorMusic = (FeatureEditorMusic) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorSticker featureEditorSticker = (FeatureEditorSticker) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorFilter featureEditorFilter = (FeatureEditorFilter) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorQuickSave featureEditorQuickSave = (FeatureEditorQuickSave) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorImageAdjust featureEditorImageAdjust = (FeatureEditorImageAdjust) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorTag featureEditorTag = (FeatureEditorTag) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorHDR featureEditorHDR = (FeatureEditorHDR) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorEffect featureEditorEffect = (FeatureEditorEffect) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorAutoCaption featureEditorAutoCaption = (FeatureEditorAutoCaption) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorVoiceChange featureEditorVoiceChange = (FeatureEditorVoiceChange) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorSettings featureEditorSettings = (FeatureEditorSettings) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorShare featureEditorShare = (FeatureEditorShare) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorUnifyTrimCrop featureEditorUnifyTrimCrop = (FeatureEditorUnifyTrimCrop) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorDraft featureEditorDraft = (FeatureEditorDraft) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorPinch featureEditorPinch = (FeatureEditorPinch) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorBackground featureEditorBackground = (FeatureEditorBackground) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorThumbs featureEditorThumbs = (FeatureEditorThumbs) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorProgressBar featureEditorProgressBar = (FeatureEditorProgressBar) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorAddImage featureEditorAddImage = (FeatureEditorAddImage) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorAutoPlay featureEditorAutoPlay = (FeatureEditorAutoPlay) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorToolbar featureEditorToolbar = (FeatureEditorToolbar) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorSocialText featureEditorSocialText = (FeatureEditorSocialText) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorBrush featureEditorBrush = (FeatureEditorBrush) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorAIText featureEditorAIText = (FeatureEditorAIText) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureAIImageExpand featureAIImageExpand = (FeatureAIImageExpand) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorVideoClip featureEditorVideoClip = (FeatureEditorVideoClip) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureCameraCustomStorage featureCameraCustomStorage = (FeatureCameraCustomStorage) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureGenericTemplate featureGenericTemplate = (FeatureGenericTemplate) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEraseSourceInfoTemplate featureEraseSourceInfoTemplate = (FeatureEraseSourceInfoTemplate) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            AiEnhanceTemplate aiEnhanceTemplate = (AiEnhanceTemplate) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorBeauty featureEditorBeauty = (FeatureEditorBeauty) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorCommerce featureEditorCommerce = (FeatureEditorCommerce) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorPlayControl featureEditorPlayControl = (FeatureEditorPlayControl) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorLoading featureEditorLoading = (FeatureEditorLoading) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorMoreSettings featureEditorMoreSettings = (FeatureEditorMoreSettings) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorTitleBar featureEditorTitleBar = (FeatureEditorTitleBar) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorSelectVideoFrame featureEditorSelectVideoFrame = (FeatureEditorSelectVideoFrame) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorAdvanceEditor featureEditorAdvanceEditor = (FeatureEditorAdvanceEditor) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorPublishCover featureEditorPublishCover = (FeatureEditorPublishCover) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorAICreation featureEditorAICreation = (FeatureEditorAICreation) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorEditVolume featureEditorEditVolume = (FeatureEditorEditVolume) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorUserGuide featureEditorUserGuide = (FeatureEditorUserGuide) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorPoiFrame featureEditorPoiFrame = (FeatureEditorPoiFrame) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorRedPacket featureEditorRedPacket = (FeatureEditorRedPacket) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorToolsClientAI featureEditorToolsClientAI = (FeatureEditorToolsClientAI) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorMemoriesAnniversary featureEditorMemoriesAnniversary = (FeatureEditorMemoriesAnniversary) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorClickForbidEnterTextPanel featureEditorClickForbidEnterTextPanel = (FeatureEditorClickForbidEnterTextPanel) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorClickForbidEnterTextPanel featureEditorClickForbidEnterTextPanel2 = (FeatureEditorClickForbidEnterTextPanel) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorAutoAnchor featureEditorAutoAnchor = (FeatureEditorAutoAnchor) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            FeatureEditorImagePreviewWindowSizeStrategy featureEditorImagePreviewWindowSizeStrategy = (FeatureEditorImagePreviewWindowSizeStrategy) parcel.readParcelable(FeatureEditor.class.getClassLoader());
            Boolean boolValueOf = null;
            Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditor(featureEditorMusic, featureEditorSticker, featureEditorFilter, featureEditorQuickSave, featureEditorImageAdjust, featureEditorTag, featureEditorHDR, featureEditorEffect, featureEditorAutoCaption, featureEditorVoiceChange, featureEditorSettings, featureEditorShare, featureEditorUnifyTrimCrop, featureEditorDraft, featureEditorPinch, featureEditorBackground, featureEditorThumbs, featureEditorProgressBar, featureEditorAddImage, featureEditorAutoPlay, featureEditorToolbar, featureEditorSocialText, featureEditorBrush, featureEditorAIText, featureAIImageExpand, featureEditorVideoClip, featureCameraCustomStorage, featureGenericTemplate, featureEraseSourceInfoTemplate, aiEnhanceTemplate, featureEditorBeauty, featureEditorCommerce, featureEditorPlayControl, featureEditorLoading, featureEditorMoreSettings, featureEditorTitleBar, featureEditorSelectVideoFrame, featureEditorAdvanceEditor, featureEditorPublishCover, featureEditorAICreation, featureEditorEditVolume, featureEditorUserGuide, featureEditorPoiFrame, featureEditorRedPacket, featureEditorToolsClientAI, featureEditorMemoriesAnniversary, featureEditorClickForbidEnterTextPanel, featureEditorClickForbidEnterTextPanel2, featureEditorAutoAnchor, featureEditorImagePreviewWindowSizeStrategy, fValueOf, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditor[] newArray(int i) {
            return new FeatureEditor[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.music, i);
        dest.writeParcelable(this.sticker, i);
        dest.writeParcelable(this.filter, i);
        dest.writeParcelable(this.quickSave, i);
        dest.writeParcelable(this.imageAdjust, i);
        dest.writeParcelable(this.tag, i);
        dest.writeParcelable(this.hdr, i);
        dest.writeParcelable(this.effect, i);
        dest.writeParcelable(this.autoCaption, i);
        dest.writeParcelable(this.voiceChange, i);
        dest.writeParcelable(this.settings, i);
        dest.writeParcelable(this.share, i);
        dest.writeParcelable(this.unifyTrimCrop, i);
        dest.writeParcelable(this.draft, i);
        dest.writeParcelable(this.pinch, i);
        dest.writeParcelable(this.background, i);
        dest.writeParcelable(this.thumbs, i);
        dest.writeParcelable(this.progressBar, i);
        dest.writeParcelable(this.addImage, i);
        dest.writeParcelable(this.autoPlay, i);
        dest.writeParcelable(this.toolBar, i);
        dest.writeParcelable(this.socialText, i);
        dest.writeParcelable(this.brush, i);
        dest.writeParcelable(this.aiText, i);
        dest.writeParcelable(this.aiImageExpand, i);
        dest.writeParcelable(this.videoClip, i);
        dest.writeParcelable(this.customStorage, i);
        dest.writeParcelable(this.genericTemplate, i);
        dest.writeParcelable(this.eraseSourceInfo, i);
        dest.writeParcelable(this.aiEnhance, i);
        dest.writeParcelable(this.beauty, i);
        dest.writeParcelable(this.commerce, i);
        dest.writeParcelable(this.playControl, i);
        dest.writeParcelable(this.loading, i);
        dest.writeParcelable(this.moreSettings, i);
        dest.writeParcelable(this.titleBar, i);
        dest.writeParcelable(this.selectFrameVideoDownload, i);
        dest.writeParcelable(this.advanceEditor, i);
        dest.writeParcelable(this.publishCover, i);
        dest.writeParcelable(this.aiCreation, i);
        dest.writeParcelable(this.editVolume, i);
        dest.writeParcelable(this.userGuide, i);
        dest.writeParcelable(this.poiFrame, i);
        dest.writeParcelable(this.redPacket, i);
        dest.writeParcelable(this.toolsClientAi, i);
        dest.writeParcelable(this.memoriesAnniversary, i);
        dest.writeParcelable(this.clickForbidEnterTextPanel, i);
        dest.writeParcelable(this.forceClickForbidEnterTextPanel, i);
        dest.writeParcelable(this.editorAutoAnchor, i);
        dest.writeParcelable(this.imagePreviewWindowSizeStrategy, i);
        Float f = this.livePhotoInitVolume;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Boolean bool = this.clearFirstFrameUltraBmp;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final FeatureEditorAddImage getAddImage() {
        return this.addImage;
    }

    public final FeatureEditorAdvanceEditor getAdvanceEditor() {
        return this.advanceEditor;
    }

    public final FeatureEditorAICreation getAiCreation() {
        return this.aiCreation;
    }

    public final AiEnhanceTemplate getAiEnhance() {
        return this.aiEnhance;
    }

    public final FeatureAIImageExpand getAiImageExpand() {
        return this.aiImageExpand;
    }

    public final FeatureEditorAIText getAiText() {
        return this.aiText;
    }

    public final FeatureEditorAutoCaption getAutoCaption() {
        return this.autoCaption;
    }

    public final FeatureEditorAutoPlay getAutoPlay() {
        return this.autoPlay;
    }

    public final FeatureEditorBackground getBackground() {
        return this.background;
    }

    public final FeatureEditorBeauty getBeauty() {
        return this.beauty;
    }

    public final FeatureEditorBrush getBrush() {
        return this.brush;
    }

    public final Boolean getClearFirstFrameUltraBmp() {
        return this.clearFirstFrameUltraBmp;
    }

    public final FeatureEditorClickForbidEnterTextPanel getClickForbidEnterTextPanel() {
        return this.clickForbidEnterTextPanel;
    }

    public final FeatureEditorCommerce getCommerce() {
        return this.commerce;
    }

    public final FeatureCameraCustomStorage getCustomStorage() {
        return this.customStorage;
    }

    public final FeatureEditorDraft getDraft() {
        return this.draft;
    }

    public final FeatureEditorEditVolume getEditVolume() {
        return this.editVolume;
    }

    public final FeatureEditorAutoAnchor getEditorAutoAnchor() {
        return this.editorAutoAnchor;
    }

    public final FeatureEditorEffect getEffect() {
        return this.effect;
    }

    public final FeatureEraseSourceInfoTemplate getEraseSourceInfo() {
        return this.eraseSourceInfo;
    }

    public final FeatureEditorFilter getFilter() {
        return this.filter;
    }

    public final FeatureEditorClickForbidEnterTextPanel getForceClickForbidEnterTextPanel() {
        return this.forceClickForbidEnterTextPanel;
    }

    public final FeatureGenericTemplate getGenericTemplate() {
        return this.genericTemplate;
    }

    public final FeatureEditorHDR getHdr() {
        return this.hdr;
    }

    public final FeatureEditorImageAdjust getImageAdjust() {
        return this.imageAdjust;
    }

    public final FeatureEditorImagePreviewWindowSizeStrategy getImagePreviewWindowSizeStrategy() {
        return this.imagePreviewWindowSizeStrategy;
    }

    public final Float getLivePhotoInitVolume() {
        return this.livePhotoInitVolume;
    }

    public final FeatureEditorLoading getLoading() {
        return this.loading;
    }

    public final FeatureEditorMemoriesAnniversary getMemoriesAnniversary() {
        return this.memoriesAnniversary;
    }

    public final FeatureEditorMoreSettings getMoreSettings() {
        return this.moreSettings;
    }

    public final FeatureEditorMusic getMusic() {
        return this.music;
    }

    public final FeatureEditorPinch getPinch() {
        return this.pinch;
    }

    public final FeatureEditorPlayControl getPlayControl() {
        return this.playControl;
    }

    public final FeatureEditorPoiFrame getPoiFrame() {
        return this.poiFrame;
    }

    public final FeatureEditorProgressBar getProgressBar() {
        return this.progressBar;
    }

    public final FeatureEditorPublishCover getPublishCover() {
        return this.publishCover;
    }

    public final FeatureEditorQuickSave getQuickSave() {
        return this.quickSave;
    }

    public final FeatureEditorRedPacket getRedPacket() {
        return this.redPacket;
    }

    public final FeatureEditorSelectVideoFrame getSelectFrameVideoDownload() {
        return this.selectFrameVideoDownload;
    }

    public final FeatureEditorSettings getSettings() {
        return this.settings;
    }

    public final FeatureEditorShare getShare() {
        return this.share;
    }

    public final FeatureEditorSocialText getSocialText() {
        return this.socialText;
    }

    public final FeatureEditorSticker getSticker() {
        return this.sticker;
    }

    public final FeatureEditorTag getTag() {
        return this.tag;
    }

    public final FeatureEditorThumbs getThumbs() {
        return this.thumbs;
    }

    public final FeatureEditorTitleBar getTitleBar() {
        return this.titleBar;
    }

    public final FeatureEditorToolbar getToolBar() {
        return this.toolBar;
    }

    public final FeatureEditorToolsClientAI getToolsClientAi() {
        return this.toolsClientAi;
    }

    public final FeatureEditorUnifyTrimCrop getUnifyTrimCrop() {
        return this.unifyTrimCrop;
    }

    public final FeatureEditorUserGuide getUserGuide() {
        return this.userGuide;
    }

    public final FeatureEditorVideoClip getVideoClip() {
        return this.videoClip;
    }

    public final FeatureEditorVoiceChange getVoiceChange() {
        return this.voiceChange;
    }

    public FeatureEditor() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAddImage(FeatureEditorAddImage featureEditorAddImage) {
        this.addImage = featureEditorAddImage;
    }

    public final void setAdvanceEditor(FeatureEditorAdvanceEditor featureEditorAdvanceEditor) {
        this.advanceEditor = featureEditorAdvanceEditor;
    }

    public final void setAiCreation(FeatureEditorAICreation featureEditorAICreation) {
        this.aiCreation = featureEditorAICreation;
    }

    public final void setAiEnhance(AiEnhanceTemplate aiEnhanceTemplate) {
        this.aiEnhance = aiEnhanceTemplate;
    }

    public final void setAiImageExpand(FeatureAIImageExpand featureAIImageExpand) {
        this.aiImageExpand = featureAIImageExpand;
    }

    public final void setAiText(FeatureEditorAIText featureEditorAIText) {
        this.aiText = featureEditorAIText;
    }

    public final void setAutoCaption(FeatureEditorAutoCaption featureEditorAutoCaption) {
        this.autoCaption = featureEditorAutoCaption;
    }

    public final void setAutoPlay(FeatureEditorAutoPlay featureEditorAutoPlay) {
        this.autoPlay = featureEditorAutoPlay;
    }

    public final void setBackground(FeatureEditorBackground featureEditorBackground) {
        this.background = featureEditorBackground;
    }

    public final void setBeauty(FeatureEditorBeauty featureEditorBeauty) {
        this.beauty = featureEditorBeauty;
    }

    public final void setBrush(FeatureEditorBrush featureEditorBrush) {
        this.brush = featureEditorBrush;
    }

    public final void setClearFirstFrameUltraBmp(Boolean bool) {
        this.clearFirstFrameUltraBmp = bool;
    }

    public final void setClickForbidEnterTextPanel(FeatureEditorClickForbidEnterTextPanel featureEditorClickForbidEnterTextPanel) {
        this.clickForbidEnterTextPanel = featureEditorClickForbidEnterTextPanel;
    }

    public final void setCommerce(FeatureEditorCommerce featureEditorCommerce) {
        this.commerce = featureEditorCommerce;
    }

    public final void setCustomStorage(FeatureCameraCustomStorage featureCameraCustomStorage) {
        this.customStorage = featureCameraCustomStorage;
    }

    public final void setDraft(FeatureEditorDraft featureEditorDraft) {
        this.draft = featureEditorDraft;
    }

    public final void setEditVolume(FeatureEditorEditVolume featureEditorEditVolume) {
        this.editVolume = featureEditorEditVolume;
    }

    public final void setEditorAutoAnchor(FeatureEditorAutoAnchor featureEditorAutoAnchor) {
        this.editorAutoAnchor = featureEditorAutoAnchor;
    }

    public final void setEffect(FeatureEditorEffect featureEditorEffect) {
        this.effect = featureEditorEffect;
    }

    public final void setEraseSourceInfo(FeatureEraseSourceInfoTemplate featureEraseSourceInfoTemplate) {
        this.eraseSourceInfo = featureEraseSourceInfoTemplate;
    }

    public final void setFilter(FeatureEditorFilter featureEditorFilter) {
        this.filter = featureEditorFilter;
    }

    public final void setForceClickForbidEnterTextPanel(FeatureEditorClickForbidEnterTextPanel featureEditorClickForbidEnterTextPanel) {
        this.forceClickForbidEnterTextPanel = featureEditorClickForbidEnterTextPanel;
    }

    public final void setGenericTemplate(FeatureGenericTemplate featureGenericTemplate) {
        this.genericTemplate = featureGenericTemplate;
    }

    public final void setHdr(FeatureEditorHDR featureEditorHDR) {
        this.hdr = featureEditorHDR;
    }

    public final void setImageAdjust(FeatureEditorImageAdjust featureEditorImageAdjust) {
        this.imageAdjust = featureEditorImageAdjust;
    }

    public final void setImagePreviewWindowSizeStrategy(FeatureEditorImagePreviewWindowSizeStrategy featureEditorImagePreviewWindowSizeStrategy) {
        this.imagePreviewWindowSizeStrategy = featureEditorImagePreviewWindowSizeStrategy;
    }

    public final void setLivePhotoInitVolume(Float f) {
        this.livePhotoInitVolume = f;
    }

    public final void setLoading(FeatureEditorLoading featureEditorLoading) {
        this.loading = featureEditorLoading;
    }

    public final void setMemoriesAnniversary(FeatureEditorMemoriesAnniversary featureEditorMemoriesAnniversary) {
        this.memoriesAnniversary = featureEditorMemoriesAnniversary;
    }

    public final void setMoreSettings(FeatureEditorMoreSettings featureEditorMoreSettings) {
        this.moreSettings = featureEditorMoreSettings;
    }

    public final void setMusic(FeatureEditorMusic featureEditorMusic) {
        this.music = featureEditorMusic;
    }

    public final void setPinch(FeatureEditorPinch featureEditorPinch) {
        this.pinch = featureEditorPinch;
    }

    public final void setPlayControl(FeatureEditorPlayControl featureEditorPlayControl) {
        this.playControl = featureEditorPlayControl;
    }

    public final void setPoiFrame(FeatureEditorPoiFrame featureEditorPoiFrame) {
        this.poiFrame = featureEditorPoiFrame;
    }

    public final void setProgressBar(FeatureEditorProgressBar featureEditorProgressBar) {
        this.progressBar = featureEditorProgressBar;
    }

    public final void setPublishCover(FeatureEditorPublishCover featureEditorPublishCover) {
        this.publishCover = featureEditorPublishCover;
    }

    public final void setQuickSave(FeatureEditorQuickSave featureEditorQuickSave) {
        this.quickSave = featureEditorQuickSave;
    }

    public final void setRedPacket(FeatureEditorRedPacket featureEditorRedPacket) {
        this.redPacket = featureEditorRedPacket;
    }

    public final void setSelectFrameVideoDownload(FeatureEditorSelectVideoFrame featureEditorSelectVideoFrame) {
        this.selectFrameVideoDownload = featureEditorSelectVideoFrame;
    }

    public final void setSettings(FeatureEditorSettings featureEditorSettings) {
        this.settings = featureEditorSettings;
    }

    public final void setShare(FeatureEditorShare featureEditorShare) {
        this.share = featureEditorShare;
    }

    public final void setSocialText(FeatureEditorSocialText featureEditorSocialText) {
        this.socialText = featureEditorSocialText;
    }

    public final void setSticker(FeatureEditorSticker featureEditorSticker) {
        this.sticker = featureEditorSticker;
    }

    public final void setTag(FeatureEditorTag featureEditorTag) {
        this.tag = featureEditorTag;
    }

    public final void setThumbs(FeatureEditorThumbs featureEditorThumbs) {
        this.thumbs = featureEditorThumbs;
    }

    public final void setTitleBar(FeatureEditorTitleBar featureEditorTitleBar) {
        this.titleBar = featureEditorTitleBar;
    }

    public final void setToolBar(FeatureEditorToolbar featureEditorToolbar) {
        this.toolBar = featureEditorToolbar;
    }

    public final void setToolsClientAi(FeatureEditorToolsClientAI featureEditorToolsClientAI) {
        this.toolsClientAi = featureEditorToolsClientAI;
    }

    public final void setUnifyTrimCrop(FeatureEditorUnifyTrimCrop featureEditorUnifyTrimCrop) {
        this.unifyTrimCrop = featureEditorUnifyTrimCrop;
    }

    public final void setUserGuide(FeatureEditorUserGuide featureEditorUserGuide) {
        this.userGuide = featureEditorUserGuide;
    }

    public final void setVideoClip(FeatureEditorVideoClip featureEditorVideoClip) {
        this.videoClip = featureEditorVideoClip;
    }

    public final void setVoiceChange(FeatureEditorVoiceChange featureEditorVoiceChange) {
        this.voiceChange = featureEditorVoiceChange;
    }

    public FeatureEditor(FeatureEditorMusic featureEditorMusic, FeatureEditorSticker featureEditorSticker, FeatureEditorFilter featureEditorFilter, FeatureEditorQuickSave featureEditorQuickSave, FeatureEditorImageAdjust featureEditorImageAdjust, FeatureEditorTag featureEditorTag, FeatureEditorHDR featureEditorHDR, FeatureEditorEffect featureEditorEffect, FeatureEditorAutoCaption featureEditorAutoCaption, FeatureEditorVoiceChange featureEditorVoiceChange, FeatureEditorSettings featureEditorSettings, FeatureEditorShare featureEditorShare, FeatureEditorUnifyTrimCrop featureEditorUnifyTrimCrop, FeatureEditorDraft featureEditorDraft, FeatureEditorPinch featureEditorPinch, FeatureEditorBackground featureEditorBackground, FeatureEditorThumbs featureEditorThumbs, FeatureEditorProgressBar featureEditorProgressBar, FeatureEditorAddImage featureEditorAddImage, FeatureEditorAutoPlay featureEditorAutoPlay, FeatureEditorToolbar featureEditorToolbar, FeatureEditorSocialText featureEditorSocialText, FeatureEditorBrush featureEditorBrush, FeatureEditorAIText featureEditorAIText, FeatureAIImageExpand featureAIImageExpand, FeatureEditorVideoClip featureEditorVideoClip, FeatureCameraCustomStorage featureCameraCustomStorage, FeatureGenericTemplate featureGenericTemplate, FeatureEraseSourceInfoTemplate featureEraseSourceInfoTemplate, AiEnhanceTemplate aiEnhanceTemplate, FeatureEditorBeauty featureEditorBeauty, FeatureEditorCommerce featureEditorCommerce, FeatureEditorPlayControl featureEditorPlayControl, FeatureEditorLoading featureEditorLoading, FeatureEditorMoreSettings featureEditorMoreSettings, FeatureEditorTitleBar featureEditorTitleBar, FeatureEditorSelectVideoFrame featureEditorSelectVideoFrame, FeatureEditorAdvanceEditor featureEditorAdvanceEditor, FeatureEditorPublishCover featureEditorPublishCover, FeatureEditorAICreation featureEditorAICreation, FeatureEditorEditVolume featureEditorEditVolume, FeatureEditorUserGuide featureEditorUserGuide, FeatureEditorPoiFrame featureEditorPoiFrame, FeatureEditorRedPacket featureEditorRedPacket, FeatureEditorToolsClientAI featureEditorToolsClientAI, FeatureEditorMemoriesAnniversary featureEditorMemoriesAnniversary, FeatureEditorClickForbidEnterTextPanel featureEditorClickForbidEnterTextPanel, FeatureEditorClickForbidEnterTextPanel featureEditorClickForbidEnterTextPanel2, FeatureEditorAutoAnchor featureEditorAutoAnchor, FeatureEditorImagePreviewWindowSizeStrategy featureEditorImagePreviewWindowSizeStrategy, Float f, Boolean bool) {
        this.music = featureEditorMusic;
        this.sticker = featureEditorSticker;
        this.filter = featureEditorFilter;
        this.quickSave = featureEditorQuickSave;
        this.imageAdjust = featureEditorImageAdjust;
        this.tag = featureEditorTag;
        this.hdr = featureEditorHDR;
        this.effect = featureEditorEffect;
        this.autoCaption = featureEditorAutoCaption;
        this.voiceChange = featureEditorVoiceChange;
        this.settings = featureEditorSettings;
        this.share = featureEditorShare;
        this.unifyTrimCrop = featureEditorUnifyTrimCrop;
        this.draft = featureEditorDraft;
        this.pinch = featureEditorPinch;
        this.background = featureEditorBackground;
        this.thumbs = featureEditorThumbs;
        this.progressBar = featureEditorProgressBar;
        this.addImage = featureEditorAddImage;
        this.autoPlay = featureEditorAutoPlay;
        this.toolBar = featureEditorToolbar;
        this.socialText = featureEditorSocialText;
        this.brush = featureEditorBrush;
        this.aiText = featureEditorAIText;
        this.aiImageExpand = featureAIImageExpand;
        this.videoClip = featureEditorVideoClip;
        this.customStorage = featureCameraCustomStorage;
        this.genericTemplate = featureGenericTemplate;
        this.eraseSourceInfo = featureEraseSourceInfoTemplate;
        this.aiEnhance = aiEnhanceTemplate;
        this.beauty = featureEditorBeauty;
        this.commerce = featureEditorCommerce;
        this.playControl = featureEditorPlayControl;
        this.loading = featureEditorLoading;
        this.moreSettings = featureEditorMoreSettings;
        this.titleBar = featureEditorTitleBar;
        this.selectFrameVideoDownload = featureEditorSelectVideoFrame;
        this.advanceEditor = featureEditorAdvanceEditor;
        this.publishCover = featureEditorPublishCover;
        this.aiCreation = featureEditorAICreation;
        this.editVolume = featureEditorEditVolume;
        this.userGuide = featureEditorUserGuide;
        this.poiFrame = featureEditorPoiFrame;
        this.redPacket = featureEditorRedPacket;
        this.toolsClientAi = featureEditorToolsClientAI;
        this.memoriesAnniversary = featureEditorMemoriesAnniversary;
        this.clickForbidEnterTextPanel = featureEditorClickForbidEnterTextPanel;
        this.forceClickForbidEnterTextPanel = featureEditorClickForbidEnterTextPanel2;
        this.editorAutoAnchor = featureEditorAutoAnchor;
        this.imagePreviewWindowSizeStrategy = featureEditorImagePreviewWindowSizeStrategy;
        this.livePhotoInitVolume = f;
        this.clearFirstFrameUltraBmp = bool;
    }
}
