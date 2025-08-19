package com.ss.android.vesdk;

import X.C1756030vgk;
import X.InterfaceC1756180vgz;
import X.InterfaceC1756190vh0;

/* loaded from: classes30.dex */
public class VEMusicSRTEffectParam {
    public boolean mAddMask;
    public String mEffectResourcePath;
    public int mFontFaceIndex;
    public String mFontTTFPath;
    public InterfaceC1756180vgz mGetMusicProgressInvoker;
    public int mMaskColor;
    public boolean mParamUpdated;
    public C1756030vgk[] mSrtData;

    public boolean getAddMask() {
        return this.mAddMask;
    }

    public String getEffectResPath() {
        return this.mEffectResourcePath;
    }

    public int getFontFaceIndex() {
        return this.mFontFaceIndex;
    }

    public String getFontTTFPath() {
        return this.mFontTTFPath;
    }

    public int getMaskColor() {
        return this.mMaskColor;
    }

    public VEMusicSRTEffectParam() {
        this.mMaskColor = 1291845632;
    }

    private boolean getParamUpdated() {
        if (!this.mParamUpdated) {
            return false;
        }
        this.mParamUpdated = false;
        return true;
    }

    public float getMusicProgress() {
        InterfaceC1756180vgz interfaceC1756180vgz = this.mGetMusicProgressInvoker;
        if (interfaceC1756180vgz != null) {
            return interfaceC1756180vgz.LIZ();
        }
        return 0.0f;
    }

    public int[][] getSrtData() {
        int[][] iArr = new int[this.mSrtData.length][];
        for (int i = 0; i < this.mSrtData.length; i++) {
            iArr[i] = convertDataToUnicode32(null);
        }
        return iArr;
    }

    private int[] convertDataToUnicode32(C1756030vgk c1756030vgk) {
        throw null;
    }

    public void setAddMask(boolean z) {
        this.mAddMask = z;
        this.mParamUpdated = true;
    }

    public void setMaskColor(int i) {
        this.mMaskColor = i;
        this.mParamUpdated = true;
    }

    public void updateEffectResPath(C1756030vgk[] c1756030vgkArr, String str, String str2, int i, InterfaceC1756180vgz interfaceC1756180vgz) {
        this.mSrtData = c1756030vgkArr;
        this.mFontTTFPath = str2;
        this.mEffectResourcePath = str;
        this.mFontFaceIndex = i;
        this.mGetMusicProgressInvoker = interfaceC1756180vgz;
        this.mParamUpdated = true;
    }

    public VEMusicSRTEffectParam(C1756030vgk[] c1756030vgkArr, String str, String str2, int i, InterfaceC1756180vgz interfaceC1756180vgz) {
        this.mMaskColor = 1291845632;
        this.mSrtData = c1756030vgkArr;
        this.mFontTTFPath = str2;
        this.mEffectResourcePath = str;
        this.mFontFaceIndex = i;
        this.mGetMusicProgressInvoker = interfaceC1756180vgz;
        this.mParamUpdated = true;
    }

    public VEMusicBitmapParam generateBitmap(String str, int i, int i2, int i3, float f, int i4, int i5, int i6) {
        InterfaceC1756180vgz interfaceC1756180vgz = this.mGetMusicProgressInvoker;
        if (interfaceC1756180vgz != null && (interfaceC1756180vgz instanceof InterfaceC1756190vh0)) {
            return ((InterfaceC1756190vh0) interfaceC1756180vgz).LIZIZ();
        }
        return null;
    }

    public VEMusicBitmapParam generateBitmapUnicode(int[] iArr, int i, int i2, int i3, float f, int i4, int i5, int i6) {
        if (iArr != null && iArr.length > 0) {
            return generateBitmap(new String(iArr, 0, iArr.length), i, i2, i3, f, i4, i5, i6);
        }
        return null;
    }
}
