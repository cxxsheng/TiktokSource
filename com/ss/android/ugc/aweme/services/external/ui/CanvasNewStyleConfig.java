package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.aweme.familiar.LayoutVersion;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CanvasNewStyleConfig implements Serializable {
    public int animEndTime;
    public String animPath;
    public int animStartTime;
    public String animationJson;
    public float canvasInitScale;
    public CanvasNewStyleInputParam canvasNewStyleInputParam;
    public String coverUrl;
    public int currentStyleIndex;
    public String customLayout;
    public String effectId;
    public LayoutVersion layoutVersion;
    public float scaleMagnifyFactor;
    public boolean streamEdit;
    public boolean styleHasTitle;
    public int videoFrameHeight;
    public int videoFrameWidth;
    public int videoHeight;
    public float videoRectTopPixel;
    public int videoWidth;

    public final CanvasNewStyleConfig copy(String animPath, String animationJson, boolean z, String str, CanvasNewStyleInputParam canvasNewStyleInputParam, float f, float f2, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(animPath, "animPath");
        Intrinsics.checkNotNullParameter(animationJson, "animationJson");
        Intrinsics.checkNotNullParameter(canvasNewStyleInputParam, "canvasNewStyleInputParam");
        return new CanvasNewStyleConfig(animPath, animationJson, z, str, canvasNewStyleInputParam, f, f2, i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CanvasNewStyleConfig)) {
            return false;
        }
        CanvasNewStyleConfig canvasNewStyleConfig = (CanvasNewStyleConfig) obj;
        return Intrinsics.areEqual(this.animPath, canvasNewStyleConfig.animPath) && Intrinsics.areEqual(this.animationJson, canvasNewStyleConfig.animationJson) && this.styleHasTitle == canvasNewStyleConfig.styleHasTitle && Intrinsics.areEqual(this.effectId, canvasNewStyleConfig.effectId) && Intrinsics.areEqual(this.canvasNewStyleInputParam, canvasNewStyleConfig.canvasNewStyleInputParam) && Float.compare(this.scaleMagnifyFactor, canvasNewStyleConfig.scaleMagnifyFactor) == 0 && Float.compare(this.videoRectTopPixel, canvasNewStyleConfig.videoRectTopPixel) == 0 && this.currentStyleIndex == canvasNewStyleConfig.currentStyleIndex && this.animStartTime == canvasNewStyleConfig.animStartTime && this.animEndTime == canvasNewStyleConfig.animEndTime && this.videoWidth == canvasNewStyleConfig.videoWidth && this.videoHeight == canvasNewStyleConfig.videoHeight;
    }

    public int hashCode() {
        int iHashCode = ((((this.animPath.hashCode() * 31) + this.animationJson.hashCode()) * 31) + (this.styleHasTitle ? 1231 : 1237)) * 31;
        String str = this.effectId;
        return ((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.canvasNewStyleInputParam.hashCode()) * 31) + Float.floatToIntBits(this.scaleMagnifyFactor)) * 31) + Float.floatToIntBits(this.videoRectTopPixel)) * 31) + this.currentStyleIndex) * 31) + this.animStartTime) * 31) + this.animEndTime) * 31) + this.videoWidth) * 31) + this.videoHeight;
    }

    public String toString() {
        return "CanvasNewStyleConfig(animPath=" + this.animPath + ", animationJson=" + this.animationJson + ", styleHasTitle=" + this.styleHasTitle + ", effectId=" + this.effectId + ", canvasNewStyleInputParam=" + this.canvasNewStyleInputParam + ", scaleMagnifyFactor=" + this.scaleMagnifyFactor + ", videoRectTopPixel=" + this.videoRectTopPixel + ", currentStyleIndex=" + this.currentStyleIndex + ", animStartTime=" + this.animStartTime + ", animEndTime=" + this.animEndTime + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ')';
    }

    public final int getAnimEndTime() {
        return this.animEndTime;
    }

    public final String getAnimPath() {
        return this.animPath;
    }

    public final int getAnimStartTime() {
        return this.animStartTime;
    }

    public final String getAnimationJson() {
        return this.animationJson;
    }

    public final float getCanvasInitScale() {
        return this.canvasInitScale;
    }

    public final CanvasNewStyleInputParam getCanvasNewStyleInputParam() {
        return this.canvasNewStyleInputParam;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final int getCurrentStyleIndex() {
        return this.currentStyleIndex;
    }

    public final String getCustomLayout() {
        return this.customLayout;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final LayoutVersion getLayoutVersion() {
        return this.layoutVersion;
    }

    public final float getScaleMagnifyFactor() {
        return this.scaleMagnifyFactor;
    }

    public final boolean getStreamEdit() {
        return this.streamEdit;
    }

    public final boolean getStyleHasTitle() {
        return this.styleHasTitle;
    }

    public final int getVideoFrameHeight() {
        return this.videoFrameHeight;
    }

    public final int getVideoFrameWidth() {
        return this.videoFrameWidth;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final float getVideoRectTopPixel() {
        return this.videoRectTopPixel;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public CanvasNewStyleConfig() {
        this("", "", false, null, new CanvasNewStyleInputParam("", ""), 1.0f, 0.0f, 0, 0, UserPublishActiveness.INVALID_VALUE, 0, 0);
    }

    public final void setAnimEndTime(int i) {
        this.animEndTime = i;
    }

    public final void setAnimStartTime(int i) {
        this.animStartTime = i;
    }

    public final void setCanvasInitScale(float f) {
        this.canvasInitScale = f;
    }

    public final void setCurrentStyleIndex(int i) {
        this.currentStyleIndex = i;
    }

    public final void setCustomLayout(String str) {
        this.customLayout = str;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setScaleMagnifyFactor(float f) {
        this.scaleMagnifyFactor = f;
    }

    public final void setStreamEdit(boolean z) {
        this.streamEdit = z;
    }

    public final void setStyleHasTitle(boolean z) {
        this.styleHasTitle = z;
    }

    public final void setVideoFrameHeight(int i) {
        this.videoFrameHeight = i;
    }

    public final void setVideoFrameWidth(int i) {
        this.videoFrameWidth = i;
    }

    public final void setVideoHeight(int i) {
        this.videoHeight = i;
    }

    public final void setVideoRectTopPixel(float f) {
        this.videoRectTopPixel = f;
    }

    public final void setVideoWidth(int i) {
        this.videoWidth = i;
    }

    public final void setAnimPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.animPath = str;
    }

    public final void setAnimationJson(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.animationJson = str;
    }

    public final void setCanvasNewStyleInputParam(CanvasNewStyleInputParam canvasNewStyleInputParam) {
        Intrinsics.checkNotNullParameter(canvasNewStyleInputParam, "<set-?>");
        this.canvasNewStyleInputParam = canvasNewStyleInputParam;
    }

    public final void setCoverUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverUrl = str;
    }

    public final void setLayoutVersion(LayoutVersion layoutVersion) {
        Intrinsics.checkNotNullParameter(layoutVersion, "<set-?>");
        this.layoutVersion = layoutVersion;
    }

    public CanvasNewStyleConfig(String animPath, String animationJson, boolean z, String str, CanvasNewStyleInputParam canvasNewStyleInputParam, float f, float f2, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(animPath, "animPath");
        Intrinsics.checkNotNullParameter(animationJson, "animationJson");
        Intrinsics.checkNotNullParameter(canvasNewStyleInputParam, "canvasNewStyleInputParam");
        this.animPath = animPath;
        this.animationJson = animationJson;
        this.styleHasTitle = z;
        this.effectId = str;
        this.canvasNewStyleInputParam = canvasNewStyleInputParam;
        this.scaleMagnifyFactor = f;
        this.videoRectTopPixel = f2;
        this.currentStyleIndex = i;
        this.animStartTime = i2;
        this.animEndTime = i3;
        this.videoWidth = i4;
        this.videoHeight = i5;
        this.coverUrl = "";
        this.canvasInitScale = 1.0f;
        this.customLayout = "";
        this.layoutVersion = LayoutVersion.CUSTOM_LAYOUT;
    }
}
