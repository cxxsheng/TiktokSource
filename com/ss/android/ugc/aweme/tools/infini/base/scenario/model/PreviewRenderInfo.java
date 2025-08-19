package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import X.C762380Tof;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PreviewRenderInfo implements Serializable {
    public static final C762380Tof Companion = new C762380Tof();
    public RenderChangeFrom buzFrom;
    public int canvasHeightOnSurface;
    public int canvasWidthOnSurface;
    public boolean disableSeekAfterPrepare;
    public boolean enableEffect;
    public String from;
    public ImageFillMode imageFillMode;
    public ImageResizeAlgorithm imageResizeAlgorithm;
    public int originWidthOnSurface;
    public int originalHeightOnSurface;
    public InfiniPreviewMode previewMode;
    public float ratio;
    public int renderCanvasHeight;
    public int renderCanvasWidth;
    public int resizeHeight;
    public int resizeWidth;
    public String style;

    public final RenderChangeFrom getBuzFrom() {
        return this.buzFrom;
    }

    public final int getCanvasHeightOnSurface() {
        return this.canvasHeightOnSurface;
    }

    public final int getCanvasWidthOnSurface() {
        return this.canvasWidthOnSurface;
    }

    public final boolean getDisableSeekAfterPrepare() {
        return this.disableSeekAfterPrepare;
    }

    public final boolean getEnableEffect() {
        return this.enableEffect;
    }

    public final String getFrom() {
        return this.from;
    }

    public final ImageFillMode getImageFillMode() {
        return this.imageFillMode;
    }

    public final ImageResizeAlgorithm getImageResizeAlgorithm() {
        return this.imageResizeAlgorithm;
    }

    public final int getOriginWidthOnSurface() {
        return this.originWidthOnSurface;
    }

    public final int getOriginalHeightOnSurface() {
        return this.originalHeightOnSurface;
    }

    public final InfiniPreviewMode getPreviewMode() {
        return this.previewMode;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public final int getRenderCanvasHeight() {
        return this.renderCanvasHeight;
    }

    public final int getRenderCanvasWidth() {
        return this.renderCanvasWidth;
    }

    public final int getResizeHeight() {
        return this.resizeHeight;
    }

    public final int getResizeWidth() {
        return this.resizeWidth;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String toIntroString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from=");
        sb.append(this.from);
        sb.append(" style=");
        sb.append(this.style);
        sb.append(" canvasWidthOnSurface=");
        sb.append(this.canvasWidthOnSurface);
        sb.append(" canvasHeightOnSurface=");
        sb.append(this.canvasHeightOnSurface);
        sb.append(" originWidthOnSurface=");
        sb.append(this.originWidthOnSurface);
        sb.append(" originalHeightOnSurface=");
        sb.append(this.originalHeightOnSurface);
        sb.append(" renderCanvasWidth=");
        sb.append(this.renderCanvasWidth);
        sb.append(" renderCanvasHeight=");
        sb.append(this.renderCanvasHeight);
        sb.append("previewMode=");
        sb.append(this.previewMode);
        return StringBuilderCache.release(sb);
    }

    public final void setEnableEffect(boolean z) {
        this.enableEffect = z;
    }

    public final void setResizeHeight(int i) {
        this.resizeHeight = i;
    }

    public final void setResizeWidth(int i) {
        this.resizeWidth = i;
    }

    public final void setFrom(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.from = from;
    }

    public final void setPreviewMode(InfiniPreviewMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.previewMode = mode;
    }

    public final void updateRenderSize(PreviewRenderInfo newRenderInfo) {
        Intrinsics.checkNotNullParameter(newRenderInfo, "newRenderInfo");
        this.from = newRenderInfo.from;
        this.style = newRenderInfo.style;
        this.canvasWidthOnSurface = newRenderInfo.canvasWidthOnSurface;
        this.canvasHeightOnSurface = newRenderInfo.canvasHeightOnSurface;
        this.originWidthOnSurface = newRenderInfo.originWidthOnSurface;
        this.originalHeightOnSurface = newRenderInfo.originalHeightOnSurface;
        int i = newRenderInfo.renderCanvasWidth;
        this.renderCanvasWidth = i;
        int i2 = newRenderInfo.renderCanvasHeight;
        this.renderCanvasHeight = i2;
        this.previewMode = newRenderInfo.previewMode;
        this.ratio = i / i2;
        this.resizeWidth = newRenderInfo.resizeWidth;
        this.resizeHeight = newRenderInfo.resizeHeight;
        this.disableSeekAfterPrepare = newRenderInfo.disableSeekAfterPrepare;
    }

    public final void setImageMode(ImageFillMode imageFillMode, ImageResizeAlgorithm imageResizeAlgorithm) {
        Intrinsics.checkNotNullParameter(imageFillMode, "imageFillMode");
        Intrinsics.checkNotNullParameter(imageResizeAlgorithm, "imageResizeAlgorithm");
        this.imageFillMode = imageFillMode;
        this.imageResizeAlgorithm = imageResizeAlgorithm;
    }

    public PreviewRenderInfo(String from, RenderChangeFrom buzFrom, String style, int i, int i2, int i3, int i4, int i5, int i6, boolean z, ImageFillMode imageFillMode, InfiniPreviewMode previewMode, ImageResizeAlgorithm imageResizeAlgorithm, boolean z2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(buzFrom, "buzFrom");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(imageFillMode, "imageFillMode");
        Intrinsics.checkNotNullParameter(previewMode, "previewMode");
        Intrinsics.checkNotNullParameter(imageResizeAlgorithm, "imageResizeAlgorithm");
        this.from = from;
        this.buzFrom = buzFrom;
        this.style = style;
        this.canvasWidthOnSurface = i;
        this.canvasHeightOnSurface = i2;
        this.originWidthOnSurface = i3;
        this.originalHeightOnSurface = i4;
        this.enableEffect = z;
        this.imageFillMode = imageFillMode;
        this.previewMode = previewMode;
        this.imageResizeAlgorithm = imageResizeAlgorithm;
        this.disableSeekAfterPrepare = z2;
        this.renderCanvasWidth = i5;
        this.renderCanvasHeight = i6;
        this.ratio = i5 / i6;
        this.resizeWidth = i5;
        this.resizeHeight = i6;
    }
}
