package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.IDisableCommentStrategy;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BravoInputConfig implements Serializable {
    public transient TrackNodeParams a;
    public transient IDisableCommentStrategy b;
    public CompatConfig compatConfig;
    public EvaluationContentConfig evaluationContentConfig;
    public EvaluationExtraConfig evaluationExtraConfig;
    public ExtConfig extConfig;
    public FastEmojiConfig fastEmojiConfig;
    public String fullPageTitle;
    public ImagesPreviewConfig imagesPreviewConfig;
    public InputAreaConfig inputAreaConfig;
    public RichEditorConfig richEditorConfig;
    public CommentPublishScene sceneId;
    public String sendBtnText;
    public boolean showInDialog;
    public WordCountConfig wordCountConfig;

    @Deprecated(message = "输入框预期不对外提供该能力，仅for全屏单页发布器使用")
    public static /* synthetic */ void getSendBtnText$annotations() {
    }

    public final BravoInputConfig copy(CommentPublishScene sceneId, String str, InputAreaConfig inputAreaConfig, RichEditorConfig richEditorConfig, FastEmojiConfig fastEmojiConfig, ExtConfig extConfig, WordCountConfig wordCountConfig, ImagesPreviewConfig imagesPreviewConfig, String str2, EvaluationContentConfig evaluationContentConfig, EvaluationExtraConfig evaluationExtraConfig, TrackNodeParams trackNodeParams, boolean z, IDisableCommentStrategy iDisableCommentStrategy, CompatConfig compatConfig) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(inputAreaConfig, "inputAreaConfig");
        Intrinsics.checkNotNullParameter(wordCountConfig, "wordCountConfig");
        Intrinsics.checkNotNullParameter(imagesPreviewConfig, "imagesPreviewConfig");
        Intrinsics.checkNotNullParameter(compatConfig, "compatConfig");
        return new BravoInputConfig(sceneId, str, inputAreaConfig, richEditorConfig, fastEmojiConfig, extConfig, wordCountConfig, imagesPreviewConfig, str2, evaluationContentConfig, evaluationExtraConfig, trackNodeParams, z, iDisableCommentStrategy, compatConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BravoInputConfig)) {
            return false;
        }
        BravoInputConfig bravoInputConfig = (BravoInputConfig) obj;
        return this.sceneId == bravoInputConfig.sceneId && Intrinsics.areEqual(this.sendBtnText, bravoInputConfig.sendBtnText) && Intrinsics.areEqual(this.inputAreaConfig, bravoInputConfig.inputAreaConfig) && Intrinsics.areEqual(this.richEditorConfig, bravoInputConfig.richEditorConfig) && Intrinsics.areEqual(this.fastEmojiConfig, bravoInputConfig.fastEmojiConfig) && Intrinsics.areEqual(this.extConfig, bravoInputConfig.extConfig) && Intrinsics.areEqual(this.wordCountConfig, bravoInputConfig.wordCountConfig) && Intrinsics.areEqual(this.imagesPreviewConfig, bravoInputConfig.imagesPreviewConfig) && Intrinsics.areEqual(this.fullPageTitle, bravoInputConfig.fullPageTitle) && Intrinsics.areEqual(this.evaluationContentConfig, bravoInputConfig.evaluationContentConfig) && Intrinsics.areEqual(this.evaluationExtraConfig, bravoInputConfig.evaluationExtraConfig) && Intrinsics.areEqual(this.a, bravoInputConfig.a) && this.showInDialog == bravoInputConfig.showInDialog && Intrinsics.areEqual(this.b, bravoInputConfig.b) && Intrinsics.areEqual(this.compatConfig, bravoInputConfig.compatConfig);
    }

    public int hashCode() {
        int iHashCode = this.sceneId.hashCode() * 31;
        String str = this.sendBtnText;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.inputAreaConfig.hashCode()) * 31;
        RichEditorConfig richEditorConfig = this.richEditorConfig;
        int iHashCode3 = (iHashCode2 + (richEditorConfig == null ? 0 : richEditorConfig.hashCode())) * 31;
        FastEmojiConfig fastEmojiConfig = this.fastEmojiConfig;
        int iHashCode4 = (iHashCode3 + (fastEmojiConfig == null ? 0 : fastEmojiConfig.hashCode())) * 31;
        ExtConfig extConfig = this.extConfig;
        int iHashCode5 = (((((iHashCode4 + (extConfig == null ? 0 : extConfig.hashCode())) * 31) + this.wordCountConfig.hashCode()) * 31) + this.imagesPreviewConfig.hashCode()) * 31;
        String str2 = this.fullPageTitle;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        EvaluationContentConfig evaluationContentConfig = this.evaluationContentConfig;
        int iHashCode7 = (iHashCode6 + (evaluationContentConfig == null ? 0 : evaluationContentConfig.hashCode())) * 31;
        EvaluationExtraConfig evaluationExtraConfig = this.evaluationExtraConfig;
        int iHashCode8 = (iHashCode7 + (evaluationExtraConfig == null ? 0 : evaluationExtraConfig.hashCode())) * 31;
        TrackNodeParams trackNodeParams = this.a;
        int iHashCode9 = (((iHashCode8 + (trackNodeParams == null ? 0 : trackNodeParams.hashCode())) * 31) + (this.showInDialog ? 1231 : 1237)) * 31;
        IDisableCommentStrategy iDisableCommentStrategy = this.b;
        return ((iHashCode9 + (iDisableCommentStrategy != null ? iDisableCommentStrategy.hashCode() : 0)) * 31) + this.compatConfig.hashCode();
    }

    public String toString() {
        return "BravoInputConfig(sceneId=" + this.sceneId + ", sendBtnText=" + this.sendBtnText + ", inputAreaConfig=" + this.inputAreaConfig + ", richEditorConfig=" + this.richEditorConfig + ", fastEmojiConfig=" + this.fastEmojiConfig + ", extConfig=" + this.extConfig + ", wordCountConfig=" + this.wordCountConfig + ", imagesPreviewConfig=" + this.imagesPreviewConfig + ", fullPageTitle=" + this.fullPageTitle + ", evaluationContentConfig=" + this.evaluationContentConfig + ", evaluationExtraConfig=" + this.evaluationExtraConfig + ", trackNodeParams=" + this.a + ", showInDialog=" + this.showInDialog + ", disableCommentStrategy=" + this.b + ", compatConfig=" + this.compatConfig + ')';
    }

    public final CompatConfig getCompatConfig() {
        return this.compatConfig;
    }

    public final IDisableCommentStrategy getDisableCommentStrategy() {
        return this.b;
    }

    public final EvaluationContentConfig getEvaluationContentConfig() {
        return this.evaluationContentConfig;
    }

    public final EvaluationExtraConfig getEvaluationExtraConfig() {
        return this.evaluationExtraConfig;
    }

    public final ExtConfig getExtConfig() {
        return this.extConfig;
    }

    public final FastEmojiConfig getFastEmojiConfig() {
        return this.fastEmojiConfig;
    }

    public final String getFullPageTitle() {
        return this.fullPageTitle;
    }

    public final ImagesPreviewConfig getImagesPreviewConfig() {
        return this.imagesPreviewConfig;
    }

    public final InputAreaConfig getInputAreaConfig() {
        return this.inputAreaConfig;
    }

    public final RichEditorConfig getRichEditorConfig() {
        return this.richEditorConfig;
    }

    public final CommentPublishScene getSceneId() {
        return this.sceneId;
    }

    public final String getSendBtnText() {
        return this.sendBtnText;
    }

    public final boolean getShowInDialog() {
        return this.showInDialog;
    }

    public final TrackNodeParams getTrackNodeParams() {
        return this.a;
    }

    public final WordCountConfig getWordCountConfig() {
        return this.wordCountConfig;
    }

    public final void setDisableCommentStrategy(IDisableCommentStrategy iDisableCommentStrategy) {
        this.b = iDisableCommentStrategy;
    }

    public final void setEvaluationContentConfig(EvaluationContentConfig evaluationContentConfig) {
        this.evaluationContentConfig = evaluationContentConfig;
    }

    public final void setEvaluationExtraConfig(EvaluationExtraConfig evaluationExtraConfig) {
        this.evaluationExtraConfig = evaluationExtraConfig;
    }

    public final void setExtConfig(ExtConfig extConfig) {
        this.extConfig = extConfig;
    }

    public final void setFastEmojiConfig(FastEmojiConfig fastEmojiConfig) {
        this.fastEmojiConfig = fastEmojiConfig;
    }

    public final void setFullPageTitle(String str) {
        this.fullPageTitle = str;
    }

    public final void setRichEditorConfig(RichEditorConfig richEditorConfig) {
        this.richEditorConfig = richEditorConfig;
    }

    public final void setSendBtnText(String str) {
        this.sendBtnText = str;
    }

    public final void setShowInDialog(boolean z) {
        this.showInDialog = z;
    }

    public final void setTrackNodeParams(TrackNodeParams trackNodeParams) {
        this.a = trackNodeParams;
    }

    public final void setCompatConfig(CompatConfig compatConfig) {
        Intrinsics.checkNotNullParameter(compatConfig, "<set-?>");
        this.compatConfig = compatConfig;
    }

    public final void setImagesPreviewConfig(ImagesPreviewConfig imagesPreviewConfig) {
        Intrinsics.checkNotNullParameter(imagesPreviewConfig, "<set-?>");
        this.imagesPreviewConfig = imagesPreviewConfig;
    }

    public final void setInputAreaConfig(InputAreaConfig inputAreaConfig) {
        Intrinsics.checkNotNullParameter(inputAreaConfig, "<set-?>");
        this.inputAreaConfig = inputAreaConfig;
    }

    public final void setSceneId(CommentPublishScene commentPublishScene) {
        Intrinsics.checkNotNullParameter(commentPublishScene, "<set-?>");
        this.sceneId = commentPublishScene;
    }

    public final void setWordCountConfig(WordCountConfig wordCountConfig) {
        Intrinsics.checkNotNullParameter(wordCountConfig, "<set-?>");
        this.wordCountConfig = wordCountConfig;
    }

    public BravoInputConfig(CommentPublishScene sceneId, String str, InputAreaConfig inputAreaConfig, RichEditorConfig richEditorConfig, FastEmojiConfig fastEmojiConfig, ExtConfig extConfig, WordCountConfig wordCountConfig, ImagesPreviewConfig imagesPreviewConfig, String str2, EvaluationContentConfig evaluationContentConfig, EvaluationExtraConfig evaluationExtraConfig, TrackNodeParams trackNodeParams, boolean z, IDisableCommentStrategy iDisableCommentStrategy, CompatConfig compatConfig) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(inputAreaConfig, "inputAreaConfig");
        Intrinsics.checkNotNullParameter(wordCountConfig, "wordCountConfig");
        Intrinsics.checkNotNullParameter(imagesPreviewConfig, "imagesPreviewConfig");
        Intrinsics.checkNotNullParameter(compatConfig, "compatConfig");
        this.sceneId = sceneId;
        this.sendBtnText = str;
        this.inputAreaConfig = inputAreaConfig;
        this.richEditorConfig = richEditorConfig;
        this.fastEmojiConfig = fastEmojiConfig;
        this.extConfig = extConfig;
        this.wordCountConfig = wordCountConfig;
        this.imagesPreviewConfig = imagesPreviewConfig;
        this.fullPageTitle = str2;
        this.evaluationContentConfig = evaluationContentConfig;
        this.evaluationExtraConfig = evaluationExtraConfig;
        this.a = trackNodeParams;
        this.showInDialog = z;
        this.b = iDisableCommentStrategy;
        this.compatConfig = compatConfig;
    }
}
