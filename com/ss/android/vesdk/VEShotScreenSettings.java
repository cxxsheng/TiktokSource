package com.ss.android.vesdk;

import X.InterfaceC1756310vhC;
import X.InterfaceC1756320vhD;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VERecorder;

/* loaded from: classes30.dex */
public class VEShotScreenSettings {
    public VESize LIZ;
    public final VESize LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public Bitmap.CompressFormat LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public InterfaceC1756310vhC LJIILL;
    public InterfaceC1756320vhD LJIILLIIL;
    public VERecorder.IBitmapShotScreenCallback LJIIZILJ;
    public VERecorder.IVEFrameShotScreenCallback LJIJ;

    public static final class Builder {
        public final VEShotScreenSettings mShotScreenSettings;

        public VEShotScreenSettings build() {
            return this.mShotScreenSettings;
        }

        public final void LIZ() {
            this.mShotScreenSettings.LJIILIIL = true;
        }

        public final void LIZLLL() {
            this.mShotScreenSettings.LJIIJ = true;
        }

        public final void LJ() {
            this.mShotScreenSettings.LJI = true;
        }

        public Builder() {
            this.mShotScreenSettings = new VEShotScreenSettings(0);
        }

        public Builder(VEShotScreenSettings vEShotScreenSettings) {
            this.mShotScreenSettings = vEShotScreenSettings;
        }

        public final void LIZIZ(String str) {
            this.mShotScreenSettings.LIZLLL = str;
        }

        public final void LIZJ(VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback) {
            this.mShotScreenSettings.LJIJ = iVEFrameShotScreenCallback;
        }

        public final void LJFF(String str) {
            this.mShotScreenSettings.LJIIJJI = str;
        }

        public final void LJI(int i) {
            this.mShotScreenSettings.LJIILJJIL = i;
        }

        public final void LJII(InterfaceC1756310vhC interfaceC1756310vhC) {
            this.mShotScreenSettings.LJIILL = interfaceC1756310vhC;
        }

        public final void LJIIIIZZ(InterfaceC1756320vhD interfaceC1756320vhD) {
            this.mShotScreenSettings.LJIILLIIL = interfaceC1756320vhD;
        }

        public Builder setBitmapCallback(VERecorder.IBitmapShotScreenCallback iBitmapShotScreenCallback) {
            this.mShotScreenSettings.LJIIZILJ = iBitmapShotScreenCallback;
            return this;
        }

        public Builder setEnableUpscaleShot(boolean z) {
            this.mShotScreenSettings.LJIIL = z;
            return this;
        }

        public Builder setFormat(Bitmap.CompressFormat compressFormat) {
            this.mShotScreenSettings.LJFF = compressFormat;
            return this;
        }

        public Builder setIsTakePicture(boolean z) {
            this.mShotScreenSettings.LJIIIIZZ = z;
            return this;
        }

        public Builder setNeedDelay(boolean z) {
            this.mShotScreenSettings.LJIIIZ = z;
            return this;
        }

        public Builder setNeedEffect(boolean z) {
            this.mShotScreenSettings.LIZJ = z;
            return this;
        }

        public Builder setNeedPreviewAfterShotScreen(boolean z) {
            this.mShotScreenSettings.LJ = z;
            return this;
        }

        public Builder setShotScreenInHD(boolean z) {
            this.mShotScreenSettings.LJII = z;
            return this;
        }

        public Builder setTargetResolution(VESize vESize) {
            this.mShotScreenSettings.LIZ = vESize;
            return this;
        }
    }

    public VEShotScreenSettings() {
        this.LIZIZ = new VESize(360, 640);
        this.LJIIJ = false;
        this.LJIIJJI = "";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEShotScreenSettings{mTargetResolution=");
        sb.append(this.LIZ);
        sb.append(", mRotate=");
        sb.append(this.LJIILJJIL);
        sb.append(", mNeedEffect=");
        sb.append(this.LIZJ);
        sb.append(", mFileName='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", mNeedPreviewAfterShotScreen=");
        sb.append(this.LJ);
        sb.append(", mFormat=");
        sb.append(this.LJFF);
        sb.append(", mNeedOriginPic=");
        sb.append(this.LJI);
        sb.append(", mShotScreenInHD=");
        sb.append(this.LJII);
        sb.append(", mIsTakePicture=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mNeedDelay=");
        sb.append(this.LJIIIZ);
        sb.append(", mGetFrameWithTexture=");
        sb.append(this.LJIIJ);
        sb.append(", mPathOfTexture=");
        sb.append(this.LJIIJJI);
        sb.append(", mEnableUpscaleShot=");
        sb.append(this.LJIIL);
        sb.append(", mRequestTwoFrame=");
        sb.append(this.LJIILIIL);
        sb.append(", mScreenCallback=");
        sb.append(this.LJIILL);
        sb.append(", mOnInfoCallback=");
        sb.append(this.LJIILLIIL);
        sb.append(", mBitmapCallback=");
        sb.append(this.LJIIZILJ);
        sb.append(", mFrameCallback=");
        sb.append(this.LJIJ);
        sb.append(", mOriginFrameTargetResolution=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ VEShotScreenSettings(int i) {
        this();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof VEShotScreenSettings)) {
            return false;
        }
        VEShotScreenSettings vEShotScreenSettings = (VEShotScreenSettings) obj;
        if (this.LIZJ != vEShotScreenSettings.LIZJ || !this.LIZLLL.equals(vEShotScreenSettings.LIZLLL) || this.LJ != vEShotScreenSettings.LJ || this.LJFF != vEShotScreenSettings.LJFF || !this.LIZ.equals(vEShotScreenSettings.LIZ) || this.LJIILJJIL != vEShotScreenSettings.LJIILJJIL || this.LJI != vEShotScreenSettings.LJI || this.LJII != vEShotScreenSettings.LJII || this.LJIIIIZZ != vEShotScreenSettings.LJIIIIZZ || this.LJIIIZ != vEShotScreenSettings.LJIIIZ || this.LJIIJ != vEShotScreenSettings.LJIIJ || !this.LJIIJJI.equals(vEShotScreenSettings.LJIIJJI) || this.LJIIL != vEShotScreenSettings.LJIIL || this.LJIILIIL != vEShotScreenSettings.LJIILIIL || !this.LIZIZ.equals(vEShotScreenSettings.LIZIZ)) {
            return false;
        }
        return true;
    }
}
