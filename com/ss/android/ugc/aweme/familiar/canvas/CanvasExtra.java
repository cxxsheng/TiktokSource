package com.ss.android.ugc.aweme.familiar.canvas;

import X.C0LL8;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.familiar.LayoutVersion;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CanvasExtra implements Serializable {
    public static final C0LL8 Companion = new Object() { // from class: X.0LL8
    };
    public boolean canExceedMaxCutTime;
    public final CanvasGesture canvasGesture;
    public boolean canvasNewStyle;
    public String canvasNewStyleArray;
    public int canvasNewStyleCurrentIndex;
    public String canvasNewStyleEffectId;
    public String canvasNewStyleNick;
    public String canvasNewStyleTitle;
    public final int canvasType;
    public String coverUrl;
    public String customLayout;
    public final int duration;
    public final boolean enableInteract;
    public final List<String> extraUploadFrames;
    public final List<VideoImageExtractBean> extraUploadMedia;
    public final Map<Integer, List<String>> extraUploadText;
    public final int fromRecordType;
    public int height;
    public final CanvasInteractContext interactContext;
    public final CanvasInteractContextV2 interactContextV2;
    public boolean isDurationChangeWithMusic;
    public boolean isFromVideoComposer;
    public LayoutVersion layoutVersion;
    public final float scaleMaxLimit;
    public final float scaleMinLimit;
    public boolean showCanvasCutTimePrompt;
    public final int socialExpressType;
    public boolean streamEdit;
    public float subtitleOffsetY;
    public boolean supportCut;
    public int supportMaxCutTimeMs;
    public boolean supportRecognizeSubtitle;
    public final UploadContext uploadContext;
    public int videoFrameHeight;
    public int videoFrameWidth;
    public float videoRectTopPixel;
    public int width;

    public final CanvasExtra copy(int i, int i2, int i3, int i4, int i5, float f, float f2, boolean z, CanvasInteractContext canvasInteractContext, CanvasInteractContextV2 canvasInteractContextV2, UploadContext uploadContext, CanvasGesture canvasGesture, List<String> extraUploadFrames, List<VideoImageExtractBean> extraUploadMedia, Map<Integer, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(canvasGesture, "canvasGesture");
        Intrinsics.checkNotNullParameter(extraUploadFrames, "extraUploadFrames");
        Intrinsics.checkNotNullParameter(extraUploadMedia, "extraUploadMedia");
        return new CanvasExtra(i, i2, i3, i4, i5, f, f2, z, canvasInteractContext, canvasInteractContextV2, uploadContext, canvasGesture, extraUploadFrames, extraUploadMedia, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CanvasExtra)) {
            return false;
        }
        CanvasExtra canvasExtra = (CanvasExtra) obj;
        return this.socialExpressType == canvasExtra.socialExpressType && this.fromRecordType == canvasExtra.fromRecordType && this.width == canvasExtra.width && this.height == canvasExtra.height && this.duration == canvasExtra.duration && Float.compare(this.scaleMinLimit, canvasExtra.scaleMinLimit) == 0 && Float.compare(this.scaleMaxLimit, canvasExtra.scaleMaxLimit) == 0 && this.enableInteract == canvasExtra.enableInteract && Intrinsics.areEqual(this.interactContext, canvasExtra.interactContext) && Intrinsics.areEqual(this.interactContextV2, canvasExtra.interactContextV2) && Intrinsics.areEqual(this.uploadContext, canvasExtra.uploadContext) && Intrinsics.areEqual(this.canvasGesture, canvasExtra.canvasGesture) && Intrinsics.areEqual(this.extraUploadFrames, canvasExtra.extraUploadFrames) && Intrinsics.areEqual(this.extraUploadMedia, canvasExtra.extraUploadMedia) && Intrinsics.areEqual(this.extraUploadText, canvasExtra.extraUploadText);
    }

    public int hashCode() {
        int iFloatToIntBits = ((((((((((((((this.socialExpressType * 31) + this.fromRecordType) * 31) + this.width) * 31) + this.height) * 31) + this.duration) * 31) + Float.floatToIntBits(this.scaleMinLimit)) * 31) + Float.floatToIntBits(this.scaleMaxLimit)) * 31) + (this.enableInteract ? 1231 : 1237)) * 31;
        CanvasInteractContext canvasInteractContext = this.interactContext;
        int iHashCode = (iFloatToIntBits + (canvasInteractContext == null ? 0 : canvasInteractContext.hashCode())) * 31;
        CanvasInteractContextV2 canvasInteractContextV2 = this.interactContextV2;
        int iHashCode2 = (iHashCode + (canvasInteractContextV2 == null ? 0 : canvasInteractContextV2.hashCode())) * 31;
        UploadContext uploadContext = this.uploadContext;
        int iHashCode3 = (((((((iHashCode2 + (uploadContext == null ? 0 : uploadContext.hashCode())) * 31) + this.canvasGesture.hashCode()) * 31) + this.extraUploadFrames.hashCode()) * 31) + this.extraUploadMedia.hashCode()) * 31;
        Map<Integer, List<String>> map = this.extraUploadText;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "CanvasExtra(socialExpressType=" + this.socialExpressType + ", fromRecordType=" + this.fromRecordType + ", width=" + this.width + ", height=" + this.height + ", duration=" + this.duration + ", scaleMinLimit=" + this.scaleMinLimit + ", scaleMaxLimit=" + this.scaleMaxLimit + ", enableInteract=" + this.enableInteract + ", interactContext=" + this.interactContext + ", interactContextV2=" + this.interactContextV2 + ", uploadContext=" + this.uploadContext + ", canvasGesture=" + this.canvasGesture + ", extraUploadFrames=" + this.extraUploadFrames + ", extraUploadMedia=" + this.extraUploadMedia + ", extraUploadText=" + this.extraUploadText + ')';
    }

    public final boolean getCanExceedMaxCutTime() {
        return this.canExceedMaxCutTime;
    }

    public final CanvasGesture getCanvasGesture() {
        return this.canvasGesture;
    }

    public final boolean getCanvasNewStyle() {
        return this.canvasNewStyle;
    }

    public final String getCanvasNewStyleArray() {
        return this.canvasNewStyleArray;
    }

    public final int getCanvasNewStyleCurrentIndex() {
        return this.canvasNewStyleCurrentIndex;
    }

    public final String getCanvasNewStyleEffectId() {
        return this.canvasNewStyleEffectId;
    }

    public final String getCanvasNewStyleNick() {
        return this.canvasNewStyleNick;
    }

    public final String getCanvasNewStyleTitle() {
        return this.canvasNewStyleTitle;
    }

    public final int getCanvasType() {
        return this.canvasType;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getCustomLayout() {
        return this.customLayout;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final boolean getEnableInteract() {
        return this.enableInteract;
    }

    public final List<String> getExtraUploadFrames() {
        return this.extraUploadFrames;
    }

    public final List<VideoImageExtractBean> getExtraUploadMedia() {
        return this.extraUploadMedia;
    }

    public final Map<Integer, List<String>> getExtraUploadText() {
        return this.extraUploadText;
    }

    public final int getFromRecordType() {
        return this.fromRecordType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final CanvasInteractContext getInteractContext() {
        return this.interactContext;
    }

    public final CanvasInteractContextV2 getInteractContextV2() {
        return this.interactContextV2;
    }

    public final LayoutVersion getLayoutVersion() {
        return this.layoutVersion;
    }

    public final float getScaleMaxLimit() {
        return this.scaleMaxLimit;
    }

    public final float getScaleMinLimit() {
        return this.scaleMinLimit;
    }

    public final boolean getShowCanvasCutTimePrompt() {
        return this.showCanvasCutTimePrompt;
    }

    public final int getSocialExpressType() {
        return this.socialExpressType;
    }

    public final boolean getStreamEdit() {
        return this.streamEdit;
    }

    public final float getSubtitleOffsetY() {
        return this.subtitleOffsetY;
    }

    public final boolean getSupportCut() {
        return this.supportCut;
    }

    public final int getSupportMaxCutTimeMs() {
        return this.supportMaxCutTimeMs;
    }

    public final boolean getSupportRecognizeSubtitle() {
        return this.supportRecognizeSubtitle;
    }

    public final UploadContext getUploadContext() {
        return this.uploadContext;
    }

    public final int getVideoFrameHeight() {
        return this.videoFrameHeight;
    }

    public final int getVideoFrameWidth() {
        return this.videoFrameWidth;
    }

    public final float getVideoRectTopPixel() {
        return this.videoRectTopPixel;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isDurationChangeWithMusic() {
        return this.isDurationChangeWithMusic;
    }

    public final boolean isFromVideoComposer() {
        return this.isFromVideoComposer;
    }

    public final boolean isVideoType() {
        int i = this.canvasType;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public CanvasExtra() {
        this(0, 0, 0, 0, 0, 0.25f, 10.0f, false, null, null, null, new CanvasGesture(true, true, true, true, 2), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public final void setCanExceedMaxCutTime(boolean z) {
        this.canExceedMaxCutTime = z;
    }

    public final void setCanvasNewStyle(boolean z) {
        this.canvasNewStyle = z;
    }

    public final void setCanvasNewStyleArray(String str) {
        this.canvasNewStyleArray = str;
    }

    public final void setCanvasNewStyleCurrentIndex(int i) {
        this.canvasNewStyleCurrentIndex = i;
    }

    public final void setCanvasNewStyleEffectId(String str) {
        this.canvasNewStyleEffectId = str;
    }

    public final void setCanvasNewStyleNick(String str) {
        this.canvasNewStyleNick = str;
    }

    public final void setCanvasNewStyleTitle(String str) {
        this.canvasNewStyleTitle = str;
    }

    public final void setCustomLayout(String str) {
        this.customLayout = str;
    }

    public final void setDurationChangeWithMusic(boolean z) {
        this.isDurationChangeWithMusic = z;
    }

    public final void setFromVideoComposer(boolean z) {
        this.isFromVideoComposer = z;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setShowCanvasCutTimePrompt(boolean z) {
        this.showCanvasCutTimePrompt = z;
    }

    public final void setStreamEdit(boolean z) {
        this.streamEdit = z;
    }

    public final void setSubtitleOffsetY(float f) {
        this.subtitleOffsetY = f;
    }

    public final void setSupportCut(boolean z) {
        this.supportCut = z;
    }

    public final void setSupportMaxCutTimeMs(int i) {
        this.supportMaxCutTimeMs = i;
    }

    public final void setSupportRecognizeSubtitle(boolean z) {
        this.supportRecognizeSubtitle = z;
    }

    public final void setVideoFrameHeight(int i) {
        this.videoFrameHeight = i;
    }

    public final void setVideoFrameWidth(int i) {
        this.videoFrameWidth = i;
    }

    public final void setVideoRectTopPixel(float f) {
        this.videoRectTopPixel = f;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setCoverUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverUrl = str;
    }

    public final void setLayoutVersion(LayoutVersion layoutVersion) {
        Intrinsics.checkNotNullParameter(layoutVersion, "<set-?>");
        this.layoutVersion = layoutVersion;
    }

    public final void copyProperties(CanvasExtra extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.supportMaxCutTimeMs = extra.supportMaxCutTimeMs;
        this.canExceedMaxCutTime = extra.canExceedMaxCutTime;
        this.supportCut = extra.supportCut;
        this.supportRecognizeSubtitle = extra.supportRecognizeSubtitle;
        this.showCanvasCutTimePrompt = extra.showCanvasCutTimePrompt;
        this.subtitleOffsetY = extra.subtitleOffsetY;
        this.isFromVideoComposer = extra.isFromVideoComposer;
        this.canvasNewStyle = extra.canvasNewStyle;
        this.canvasNewStyleArray = extra.canvasNewStyleArray;
        this.canvasNewStyleNick = extra.canvasNewStyleNick;
        this.canvasNewStyleTitle = extra.canvasNewStyleTitle;
        this.canvasNewStyleCurrentIndex = extra.canvasNewStyleCurrentIndex;
        this.canvasNewStyleEffectId = extra.canvasNewStyleEffectId;
        this.streamEdit = extra.streamEdit;
        this.videoFrameWidth = extra.videoFrameWidth;
        this.videoFrameHeight = extra.videoFrameHeight;
        this.customLayout = extra.customLayout;
        this.layoutVersion = extra.layoutVersion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CanvasExtra(int i, int i2, int i3, int i4, int i5, float f, float f2, boolean z, CanvasInteractContext canvasInteractContext, CanvasInteractContextV2 canvasInteractContextV2, UploadContext uploadContext, CanvasGesture canvasGesture, List<String> extraUploadFrames, List<VideoImageExtractBean> extraUploadMedia, Map<Integer, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(canvasGesture, "canvasGesture");
        Intrinsics.checkNotNullParameter(extraUploadFrames, "extraUploadFrames");
        Intrinsics.checkNotNullParameter(extraUploadMedia, "extraUploadMedia");
        this.socialExpressType = i;
        this.fromRecordType = i2;
        this.width = i3;
        this.height = i4;
        this.duration = i5;
        this.scaleMinLimit = f;
        this.scaleMaxLimit = f2;
        this.enableInteract = z;
        this.interactContext = canvasInteractContext;
        this.interactContextV2 = canvasInteractContextV2;
        this.uploadContext = uploadContext;
        this.canvasGesture = canvasGesture;
        this.extraUploadFrames = extraUploadFrames;
        this.extraUploadMedia = extraUploadMedia;
        this.extraUploadText = map;
        this.subtitleOffsetY = 0.75f;
        this.supportMaxCutTimeMs = -1;
        int i6 = 1;
        this.canExceedMaxCutTime = true;
        this.coverUrl = "";
        this.customLayout = "";
        this.layoutVersion = LayoutVersion.CUSTOM_LAYOUT;
        if (i == 10) {
            i6 = 2;
        } else if (i != 6 && i != 7 && i != 9 && i != 11 && i != 1 && i2 != 4 && i2 != 7) {
            i6 = 0;
        }
        this.canvasType = i6;
    }
}
