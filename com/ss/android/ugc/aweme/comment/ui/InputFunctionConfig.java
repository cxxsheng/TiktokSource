package com.ss.android.ugc.aweme.comment.ui;

import X.C09D1;
import X.C1055270dSU;
import X.C1055760dTH;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CustomExtensionConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationContentConfig;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InputFunctionConfig implements Serializable {
    public static final C1055760dTH Companion = new Object() { // from class: X.0dTH
    };
    public final List<CustomExtensionConfig> customExtensions;
    public final boolean enableAlbumCamera;
    public final EvaluationContentConfig evaluationContentConfig;
    public final Boolean fastEmojiX3Style;
    public String fullPageTitleText;
    public int inputMaxWordCount;
    public final boolean isAnonymousDisabled;
    public final boolean isAtDisabled;
    public final boolean isAudioCommentDisabled;
    public final boolean isCustomExtensionDisabled;
    public final boolean isEmojiDisabled;
    public final boolean isGifDisabled;
    public final boolean isImageDisabled;
    public boolean isImageLivePhotoEnable;
    public final boolean isImageOuter;
    public final boolean isLayoutOptDisable;
    public final boolean isLongCommentDisabled;
    public final boolean isMiniEmojiPanelDisabled;
    public final boolean isMultiDisabled;
    public final boolean isMultiImageDisabled;
    public final boolean isMultiSelectDefault;
    public final boolean isPreviewFlowDisabled;
    public final boolean isUploadVideoDisabled;
    public final boolean isVideoCommentDisabled;
    public final boolean isWordCountDisabled = false;
    public String publishBtnText;

    public final C09D1 getExtRichFunc() {
        return null;
    }

    public final void setExtRichFunc(C09D1 c09d1) {
    }

    public final List<CustomExtensionConfig> getCustomExtensions() {
        return this.customExtensions;
    }

    public final boolean getEnableAlbumCamera() {
        return this.enableAlbumCamera;
    }

    public final EvaluationContentConfig getEvaluationContentConfig() {
        return this.evaluationContentConfig;
    }

    public final Boolean getFastEmojiX3Style() {
        return this.fastEmojiX3Style;
    }

    public final String getFullPageTitleText() {
        return this.fullPageTitleText;
    }

    public final int getInputMaxWordCount() {
        return this.inputMaxWordCount;
    }

    public final String getPublishBtnText() {
        return this.publishBtnText;
    }

    public final boolean isAnonymousDisabled() {
        return this.isAnonymousDisabled;
    }

    public final boolean isAtDisabled() {
        return this.isAtDisabled;
    }

    public final boolean isAudioCommentDisabled() {
        return this.isAudioCommentDisabled;
    }

    public final boolean isCustomExtensionDisabled() {
        return this.isCustomExtensionDisabled;
    }

    public final boolean isEmojiDisabled() {
        return this.isEmojiDisabled;
    }

    public final boolean isGifDisabled() {
        return this.isGifDisabled;
    }

    public final boolean isImageDisabled() {
        return this.isImageDisabled;
    }

    public final boolean isImageLivePhotoEnable() {
        return this.isImageLivePhotoEnable;
    }

    public final boolean isImageOuter() {
        return this.isImageOuter;
    }

    public final boolean isLayoutOptDisable() {
        return this.isLayoutOptDisable;
    }

    public final boolean isLongCommentDisabled() {
        return this.isLongCommentDisabled;
    }

    public final boolean isMiniEmojiPanelDisabled() {
        return this.isMiniEmojiPanelDisabled;
    }

    public final boolean isMultiDisabled() {
        return this.isMultiDisabled;
    }

    public final boolean isMultiImageDisabled() {
        return this.isMultiImageDisabled;
    }

    public final boolean isMultiSelectDefault() {
        return this.isMultiSelectDefault;
    }

    public final boolean isPreviewFlowDisabled() {
        return this.isPreviewFlowDisabled;
    }

    public final boolean isUploadVideoDisabled() {
        return this.isUploadVideoDisabled;
    }

    public final boolean isVideoCommentDisabled() {
        return this.isVideoCommentDisabled;
    }

    public final boolean isWordCountDisabled() {
        return this.isWordCountDisabled;
    }

    @JvmStatic
    public static final C1055270dSU newBuilder() {
        Companion.getClass();
        return new C1055270dSU();
    }

    public final void setImageLivePhotoEnable(boolean z) {
        this.isImageLivePhotoEnable = z;
    }

    public final void setInputMaxWordCount(int i) {
        this.inputMaxWordCount = i;
    }

    public final void setFullPageTitleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fullPageTitleText = str;
    }

    public final void setPublishBtnText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.publishBtnText = str;
    }

    public InputFunctionConfig(C1055270dSU c1055270dSU, DefaultConstructorMarker defaultConstructorMarker) {
        this.isAtDisabled = c1055270dSU.LIZ;
        this.isGifDisabled = c1055270dSU.LIZIZ;
        this.isImageDisabled = c1055270dSU.LIZJ;
        this.isImageLivePhotoEnable = c1055270dSU.LJIL;
        this.isMultiDisabled = c1055270dSU.LIZLLL;
        this.isMultiSelectDefault = c1055270dSU.LJIJI;
        this.enableAlbumCamera = c1055270dSU.LJIJJ;
        this.isImageOuter = c1055270dSU.LJ;
        this.isVideoCommentDisabled = c1055270dSU.LJI;
        this.isAudioCommentDisabled = c1055270dSU.LJFF;
        this.isEmojiDisabled = c1055270dSU.LJII;
        this.isLayoutOptDisable = c1055270dSU.LJIIIIZZ;
        this.isMiniEmojiPanelDisabled = c1055270dSU.LJIIIZ;
        this.inputMaxWordCount = c1055270dSU.LJIIJ;
        this.publishBtnText = c1055270dSU.LJIIJJI;
        this.fullPageTitleText = c1055270dSU.LJIIL;
        this.isLongCommentDisabled = c1055270dSU.LJIILIIL;
        this.isAnonymousDisabled = c1055270dSU.LJIILJJIL;
        this.isCustomExtensionDisabled = c1055270dSU.LJIILL;
        this.customExtensions = c1055270dSU.LJIILLIIL;
        this.isUploadVideoDisabled = c1055270dSU.LJIIZILJ;
        this.isMultiImageDisabled = c1055270dSU.LJIJ;
        this.isPreviewFlowDisabled = c1055270dSU.LJIJJLI;
        this.evaluationContentConfig = c1055270dSU.LJJ;
        this.fastEmojiX3Style = c1055270dSU.LJJI;
    }
}
