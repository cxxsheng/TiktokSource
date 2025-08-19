package com.lynx.canvas;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class KryptonFeatureFlag {
    public int LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;

    public static class Builder {
        public final KryptonFeatureFlag mFlag = new KryptonFeatureFlag(0);

        public KryptonFeatureFlag build() {
            return this.mFlag;
        }

        public Builder setCanvas2DCommandBufferSize(int i) {
            this.mFlag.LJIILJJIL = i;
            return this;
        }

        public Builder setDisableOffscreenCanvasBlitToScreen(boolean z) {
            this.mFlag.LJIIJJI = z;
            return this;
        }

        public Builder setEnableAfterframeCallback(boolean z) {
            this.mFlag.LJIIIIZZ = z;
            return this;
        }

        public Builder setEnableAndroidSystemTrace(boolean z) {
            this.mFlag.LJIIL = z;
            return this;
        }

        public Builder setEnableContextAttribute(boolean z) {
            this.mFlag.LJIL = z;
            return this;
        }

        public Builder setEnableDoFrameRefactor(boolean z) {
            this.mFlag.LJIJI = z;
            return this;
        }

        public Builder setEnableDrawImageReuse(boolean z) {
            this.mFlag.LJFF = z;
            return this;
        }

        public Builder setEnableFirstFrameCallback(boolean z) {
            this.mFlag.LJ = z;
            return this;
        }

        public Builder setEnablePath2DRelatedApiSkity(boolean z) {
            this.mFlag.LJIILLIIL = z;
            return this;
        }

        public Builder setEnablePerformanceStatisticsRelatedInterface(boolean z) {
            this.mFlag.LIZLLL = z;
            return this;
        }

        public Builder setEnableSar(boolean z) {
            this.mFlag.LJI = z;
            return this;
        }

        public Builder setEnableWebGL2(boolean z) {
            this.mFlag.LJIILL = z;
            return this;
        }

        public Builder setEnableWebGLLowMemoryMode(boolean z) {
            this.mFlag.LJIIIZ = z;
            return this;
        }

        public Builder setEnableWorkaroundFinishPerFrame(boolean z) {
            this.mFlag.LJIIZILJ = z;
            return this;
        }

        public Builder setExportExtraInfoInCanvasTouchEvent(boolean z) {
            this.mFlag.LJIJJ = z;
            return this;
        }

        public Builder setFirstOnScreenCanvasIsTheOnlyOnScreen(boolean z) {
            this.mFlag.LIZJ = z;
            return this;
        }

        public Builder setForceTextureBackend(boolean z) {
            this.mFlag.LJIJ = z;
            return this;
        }

        public Builder setGPUThreadGroup(int i) {
            this.mFlag.LIZ = i;
            return this;
        }

        public Builder setNeedBindingRaf(boolean z) {
            this.mFlag.LIZIZ = z;
            return this;
        }

        public Builder setNeedProcessGesture(boolean z) {
            this.mFlag.LJII = z;
            return this;
        }

        public Builder setNeedUseShaderReplaceBlitFramebuffer(boolean z) {
            this.mFlag.LJIIJ = z;
            return this;
        }

        public Builder setUseAurumAudioEngine(boolean z) {
            this.mFlag.LJIJJLI = z;
            return this;
        }

        public Builder setUseSkityAs2DBackend(boolean z) {
            this.mFlag.LJJ = z;
            return this;
        }

        public Builder setUseVsyncMonitorFromService(boolean z) {
            this.mFlag.LJIILIIL = z;
            return this;
        }
    }

    public boolean disableOffscreenCanvasBlitToScreen() {
        return this.LJIIJJI;
    }

    public boolean enableAfterFrameCallback() {
        return this.LJIIIIZZ;
    }

    public boolean enableAndroidSystemTrace() {
        return this.LJIIL;
    }

    public boolean enableFirstFrameCallback() {
        return this.LJ;
    }

    public boolean enablePerformanceStatisticsRelatedInterface() {
        return this.LIZLLL;
    }

    public boolean enableSar() {
        return this.LJI;
    }

    public boolean enableWebGLLowMemoryMode() {
        return this.LJIIIZ;
    }

    public int getCanvas2DCommandBufferSize() {
        return this.LJIILJJIL;
    }

    public boolean getEnableContextAttribute() {
        return this.LJIL;
    }

    public boolean getEnableDoFrameRefactor() {
        return this.LJIJI;
    }

    public boolean getEnablePath2DRelatedApiSkity() {
        return this.LJIILLIIL;
    }

    public boolean getEnableWebGL2() {
        return this.LJIILL;
    }

    public boolean getEnableWorkaroundFinishPerFrame() {
        return this.LJIIZILJ;
    }

    public boolean getExportExtraInfoInCanvasTouchEvent() {
        return this.LJIJJ;
    }

    public boolean getForceTextureBackend() {
        return this.LJIJ;
    }

    public int getGPUThreadGroup() {
        return this.LIZ;
    }

    public boolean getUseAurumAudioEngine() {
        return this.LJIJJLI;
    }

    public boolean getUseSkityAs2DBackend() {
        return this.LJJ;
    }

    public boolean getUseVsyncMonitorFromService() {
        return this.LJIILIIL;
    }

    public boolean isFirstOnScreenCanvasIsTheOnlyOnScreen() {
        return this.LIZJ;
    }

    public boolean isNeedBindingRaf() {
        return this.LIZIZ;
    }

    public boolean needUseShaderReplaceBlitFramebuffer() {
        return this.LJIIJ;
    }

    public KryptonFeatureFlag() {
        this.LJFF = true;
        this.LJIILIIL = true;
        this.LJIIZILJ = true;
        this.LJIJJLI = true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KryptonFeatureFlag{mGPUThreadGroup=");
        sb.append(this.LIZ);
        sb.append(", mNeedBindingRaf=");
        sb.append(this.LIZIZ);
        sb.append(", mFirstOnScreenCanvasIsTheOnlyOnScreen=");
        sb.append(this.LIZJ);
        sb.append(", mEnablePerformanceStatisticsRelatedInterface=");
        sb.append(this.LIZLLL);
        sb.append(", mEnableFirstFrameCallback=");
        sb.append(this.LJ);
        sb.append(", mEnableDrawImageReuse=");
        sb.append(this.LJFF);
        sb.append(", mEnableSar=");
        sb.append(this.LJI);
        sb.append(", mNeedProcessGesture=");
        sb.append(this.LJII);
        sb.append(", mEnableAfterFrameCallback=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mEnableWebGLLowMemoryMode=");
        sb.append(this.LJIIIZ);
        sb.append(", mNeedUseShaderReplaceBlitFramebuffer=");
        sb.append(this.LJIIJ);
        sb.append(", mDisableOffscreenCanvasBlitToScreen=");
        sb.append(this.LJIIJJI);
        sb.append(", mEnableAndroidSystemTrace=");
        sb.append(this.LJIIL);
        sb.append(", mUseVsyncMonitorFromService=");
        sb.append(this.LJIILIIL);
        sb.append(", mCanvas2DCommandBufferSize=");
        sb.append(this.LJIILJJIL);
        sb.append(", mEnableWebGL2=");
        sb.append(this.LJIILL);
        sb.append(", mEnablePath2DRelatedApiSkity=");
        sb.append(this.LJIILLIIL);
        sb.append(", mEnableWorkaroundFinishPerFrame=");
        sb.append(this.LJIIZILJ);
        sb.append(", mForceTextureBackend=");
        sb.append(this.LJIJ);
        sb.append(", mEnableDoFrameRefactor=");
        sb.append(this.LJIJI);
        sb.append(", mExportExtraInfoInCanvasTouchEvent=");
        sb.append(this.LJIJJ);
        sb.append(", mUseAurumAudioEngine=");
        sb.append(this.LJIJJLI);
        sb.append(", mEnableContextAttribute=");
        sb.append(this.LJIL);
        sb.append(", mUseSkityAs2DBackend=");
        sb.append(this.LJJ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ KryptonFeatureFlag(int i) {
        this();
    }
}
