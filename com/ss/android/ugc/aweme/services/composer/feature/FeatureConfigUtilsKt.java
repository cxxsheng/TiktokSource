package com.ss.android.ugc.aweme.services.composer.feature;

import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.AiEnhanceTemplate;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureAIImageExpand;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAIText;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAddImage;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAdvanceEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAutoCaption;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBackground;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBeauty;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBrush;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorCustomSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorEffect;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorFilter;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorHDR;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorImageAdjust;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorInfoSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorMusic;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorPinch;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorQuickSave;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSettings;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorShare;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorStickerCommon;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTag;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorThumbs;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorUnifyTrimCrop;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorVideoClip;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorVoiceChange;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEraseSourceInfoTemplate;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureGenericTemplate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeatureConfigUtilsKt {
    public static final FeatureEditorSticker ensureSticker(FeatureConfig featureConfig) {
        FeatureEditor feature;
        PageEditor pageEditorEnsurePageEditor = ensurePageEditor(featureConfig);
        FeatureEditor feature2 = pageEditorEnsurePageEditor.getFeature();
        if ((feature2 == null || feature2.getSticker() == null) && (feature = pageEditorEnsurePageEditor.getFeature()) != null) {
            feature.setSticker(new FeatureEditorSticker(null, null, null, null, null, null, null, null, null, null, null, null));
        }
        FeatureEditor feature3 = pageEditorEnsurePageEditor.getFeature();
        Intrinsics.checkNotNull(feature3);
        FeatureEditorSticker sticker = feature3.getSticker();
        Intrinsics.checkNotNull(sticker);
        return sticker;
    }

    public static final EnableMode forceCloseEditorAutoCaption(FeatureConfig featureConfig) {
        FeatureEditor feature;
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        PageEditor pageEditorEnsurePageEditor = ensurePageEditor(featureConfig);
        FeatureEditor feature2 = pageEditorEnsurePageEditor.getFeature();
        if ((feature2 == null || feature2.getAutoCaption() == null) && (feature = pageEditorEnsurePageEditor.getFeature()) != null) {
            feature.setAutoCaption(new FeatureEditorAutoCaption(null));
        }
        FeatureEditor feature3 = pageEditorEnsurePageEditor.getFeature();
        Intrinsics.checkNotNull(feature3);
        FeatureEditorAutoCaption autoCaption = feature3.getAutoCaption();
        Intrinsics.checkNotNull(autoCaption);
        EnableMode enable = autoCaption.getEnable();
        autoCaption.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return enable;
    }

    public static final EnableMode forceCloseEditorCustomSticker(FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        FeatureEditorSticker featureEditorStickerEnsureSticker = ensureSticker(featureConfig);
        if (featureEditorStickerEnsureSticker.getCustomSticker() == null) {
            featureEditorStickerEnsureSticker.setCustomSticker(new FeatureEditorCustomSticker(null));
        }
        FeatureEditorCustomSticker customSticker = featureEditorStickerEnsureSticker.getCustomSticker();
        Intrinsics.checkNotNull(customSticker);
        EnableMode enable = customSticker.getEnable();
        customSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return enable;
    }

    public static final Boolean forceCloseEditorDynamicSticker(FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        FeatureEditorSticker featureEditorStickerEnsureSticker = ensureSticker(featureConfig);
        if (featureEditorStickerEnsureSticker.getInfoSticker() == null) {
            featureEditorStickerEnsureSticker.setInfoSticker(new FeatureEditorInfoSticker(null, null));
        }
        FeatureEditorInfoSticker infoSticker = featureEditorStickerEnsureSticker.getInfoSticker();
        Intrinsics.checkNotNull(infoSticker);
        Boolean enableDynamicSticker = infoSticker.getEnableDynamicSticker();
        infoSticker.setEnableDynamicSticker(Boolean.FALSE);
        return enableDynamicSticker;
    }

    public static final Boolean forceCloseEditorStickerSetDuration(FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        FeatureEditorSticker featureEditorStickerEnsureSticker = ensureSticker(featureConfig);
        if (featureEditorStickerEnsureSticker.getStickerCommon() == null) {
            featureEditorStickerEnsureSticker.setStickerCommon(new FeatureEditorStickerCommon(null, null, null, null));
        }
        FeatureEditorStickerCommon stickerCommon = featureEditorStickerEnsureSticker.getStickerCommon();
        Intrinsics.checkNotNull(stickerCommon);
        Boolean enableSetDuration = stickerCommon.getEnableSetDuration();
        stickerCommon.setEnableSetDuration(Boolean.FALSE);
        return enableSetDuration;
    }

    public static final EnableMode forceCloseEditorEffect(FeatureConfig featureConfig) {
        FeatureEditor feature;
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        PageEditor pageEditorEnsurePageEditor = ensurePageEditor(featureConfig);
        FeatureEditor feature2 = pageEditorEnsurePageEditor.getFeature();
        if ((feature2 == null || feature2.getEffect() == null) && (feature = pageEditorEnsurePageEditor.getFeature()) != null) {
            feature.setEffect(new FeatureEditorEffect(null, null, null, null, null, null));
        }
        FeatureEditor feature3 = pageEditorEnsurePageEditor.getFeature();
        Intrinsics.checkNotNull(feature3);
        FeatureEditorEffect effect = feature3.getEffect();
        Intrinsics.checkNotNull(effect);
        EnableMode enable = effect.getEnable();
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return enable;
    }

    public static final EnableMode forceCloseEditorMusic(FeatureConfig featureConfig) {
        FeatureEditor feature;
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        PageEditor pageEditorEnsurePageEditor = ensurePageEditor(featureConfig);
        FeatureEditor feature2 = pageEditorEnsurePageEditor.getFeature();
        if ((feature2 == null || feature2.getMusic() == null) && (feature = pageEditorEnsurePageEditor.getFeature()) != null) {
            feature.setMusic(new FeatureEditorMusic(null, null, null, null, null, null, null, null, null));
        }
        FeatureEditor feature3 = pageEditorEnsurePageEditor.getFeature();
        Intrinsics.checkNotNull(feature3);
        FeatureEditorMusic music = feature3.getMusic();
        Intrinsics.checkNotNull(music);
        EnableMode enable = music.getEnable();
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return enable;
    }

    public static final PageEditor ensurePageEditor(FeatureConfig featureConfig) {
        PageEditor pageEditor;
        if (featureConfig.getPageEditor() == null) {
            featureConfig.setPageEditor(new PageEditor(null, null, ComponentLoadMode.DECREASE, null, null, null, null));
        }
        PageEditor pageEditor2 = featureConfig.getPageEditor();
        if ((pageEditor2 == null || pageEditor2.getFeature() == null) && (pageEditor = featureConfig.getPageEditor()) != null) {
            pageEditor.setFeature(new FeatureEditor(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
        }
        PageEditor pageEditor3 = featureConfig.getPageEditor();
        Intrinsics.checkNotNull(pageEditor3);
        return pageEditor3;
    }

    public static final void forceCloseAllAtIncreaseMode(FeatureConfig featureConfig) {
        FeatureEditorAdvanceEditor advanceEditor;
        FeatureEditorBeauty beauty;
        AiEnhanceTemplate aiEnhance;
        FeatureEraseSourceInfoTemplate eraseSourceInfo;
        FeatureGenericTemplate genericTemplate;
        FeatureEditorVideoClip videoClip;
        FeatureAIImageExpand aiImageExpand;
        FeatureEditorAIText aiText;
        FeatureEditorBrush brush;
        FeatureEditorAddImage addImage;
        FeatureEditorThumbs thumbs;
        FeatureEditorBackground background;
        FeatureEditorPinch pinch;
        FeatureEditorUnifyTrimCrop unifyTrimCrop;
        FeatureEditorShare share;
        FeatureEditorSettings settings;
        FeatureEditorVoiceChange voiceChange;
        FeatureEditorAutoCaption autoCaption;
        FeatureEditorEffect effect;
        FeatureEditorHDR hdr;
        FeatureEditorTag tag;
        FeatureEditorImageAdjust imageAdjust;
        FeatureEditorQuickSave quickSave;
        FeatureEditorFilter filter;
        FeatureEditorSticker sticker;
        FeatureEditorMusic music;
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        PageEditor pageEditorEnsurePageEditor = ensurePageEditor(featureConfig);
        FeatureEditor feature = pageEditorEnsurePageEditor.getFeature();
        if (feature != null && (music = feature.getMusic()) != null) {
            music.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature2 = pageEditorEnsurePageEditor.getFeature();
        if (feature2 != null && (sticker = feature2.getSticker()) != null) {
            sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature3 = pageEditorEnsurePageEditor.getFeature();
        if (feature3 != null && (filter = feature3.getFilter()) != null) {
            filter.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature4 = pageEditorEnsurePageEditor.getFeature();
        if (feature4 != null && (quickSave = feature4.getQuickSave()) != null) {
            quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature5 = pageEditorEnsurePageEditor.getFeature();
        if (feature5 != null && (imageAdjust = feature5.getImageAdjust()) != null) {
            imageAdjust.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature6 = pageEditorEnsurePageEditor.getFeature();
        if (feature6 != null && (tag = feature6.getTag()) != null) {
            tag.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature7 = pageEditorEnsurePageEditor.getFeature();
        if (feature7 != null && (hdr = feature7.getHdr()) != null) {
            hdr.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature8 = pageEditorEnsurePageEditor.getFeature();
        if (feature8 != null && (effect = feature8.getEffect()) != null) {
            effect.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature9 = pageEditorEnsurePageEditor.getFeature();
        if (feature9 != null && (autoCaption = feature9.getAutoCaption()) != null) {
            autoCaption.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature10 = pageEditorEnsurePageEditor.getFeature();
        if (feature10 != null && (voiceChange = feature10.getVoiceChange()) != null) {
            voiceChange.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature11 = pageEditorEnsurePageEditor.getFeature();
        if (feature11 != null && (settings = feature11.getSettings()) != null) {
            settings.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature12 = pageEditorEnsurePageEditor.getFeature();
        if (feature12 != null && (share = feature12.getShare()) != null) {
            share.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature13 = pageEditorEnsurePageEditor.getFeature();
        if (feature13 != null && (unifyTrimCrop = feature13.getUnifyTrimCrop()) != null) {
            unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature14 = pageEditorEnsurePageEditor.getFeature();
        if (feature14 != null && (pinch = feature14.getPinch()) != null) {
            pinch.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature15 = pageEditorEnsurePageEditor.getFeature();
        if (feature15 != null && (background = feature15.getBackground()) != null) {
            background.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature16 = pageEditorEnsurePageEditor.getFeature();
        if (feature16 != null && (thumbs = feature16.getThumbs()) != null) {
            thumbs.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature17 = pageEditorEnsurePageEditor.getFeature();
        if (feature17 != null && (addImage = feature17.getAddImage()) != null) {
            addImage.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature18 = pageEditorEnsurePageEditor.getFeature();
        if (feature18 != null && (brush = feature18.getBrush()) != null) {
            brush.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature19 = pageEditorEnsurePageEditor.getFeature();
        if (feature19 != null && (aiText = feature19.getAiText()) != null) {
            aiText.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature20 = pageEditorEnsurePageEditor.getFeature();
        if (feature20 != null && (aiImageExpand = feature20.getAiImageExpand()) != null) {
            aiImageExpand.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature21 = pageEditorEnsurePageEditor.getFeature();
        if (feature21 != null && (videoClip = feature21.getVideoClip()) != null) {
            videoClip.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature22 = pageEditorEnsurePageEditor.getFeature();
        if (feature22 != null && (genericTemplate = feature22.getGenericTemplate()) != null) {
            genericTemplate.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature23 = pageEditorEnsurePageEditor.getFeature();
        if (feature23 != null && (eraseSourceInfo = feature23.getEraseSourceInfo()) != null) {
            eraseSourceInfo.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature24 = pageEditorEnsurePageEditor.getFeature();
        if (feature24 != null && (aiEnhance = feature24.getAiEnhance()) != null) {
            aiEnhance.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature25 = pageEditorEnsurePageEditor.getFeature();
        if (feature25 != null && (beauty = feature25.getBeauty()) != null) {
            beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureEditor feature26 = pageEditorEnsurePageEditor.getFeature();
        if (feature26 != null && (advanceEditor = feature26.getAdvanceEditor()) != null) {
            advanceEditor.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
    }
}
