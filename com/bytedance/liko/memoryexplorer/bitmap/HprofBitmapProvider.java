package com.bytedance.liko.memoryexplorer.bitmap;

import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTrace;
import com.bytedance.liko.memoryexplorer.bitmap.BitmapDecoder;
import java.awt.Dimension;
import java.io.File;

/* loaded from: classes49.dex */
public class HprofBitmapProvider implements BitmapDecoder.BitmapDataProvider {
    public final byte[] mBuffer;
    public final int mHeight;
    public final File mImageFile;
    public LeakTrace mLeakTrace;
    public final int mWidth;

    public File getImageFile() {
        return this.mImageFile;
    }

    public LeakTrace getLeakTrace() {
        return this.mLeakTrace;
    }

    @Override // com.bytedance.liko.memoryexplorer.bitmap.BitmapDecoder.BitmapDataProvider
    public byte[] getPixelBytes() {
        return this.mBuffer;
    }

    @Override // com.bytedance.liko.memoryexplorer.bitmap.BitmapDecoder.BitmapDataProvider
    public String getBitmapConfigName() {
        int i = this.mWidth * this.mHeight;
        byte[] bArr = this.mBuffer;
        int length = bArr.length / i;
        if (i > bArr.length) {
            return null;
        }
        if (length != 2) {
            if (length != 4) {
                return "ALPHA_8";
            }
            return "ARGB_8888";
        }
        return "RGB_565";
    }

    @Override // com.bytedance.liko.memoryexplorer.bitmap.BitmapDecoder.BitmapDataProvider
    public Dimension getDimension() {
        if (this.mWidth >= 0 && this.mHeight >= 0) {
            return new Dimension(this.mWidth, this.mHeight);
        }
        return null;
    }

    public HprofBitmapProvider(LeakTrace leakTrace, byte[] bArr, int i, int i2, File file) {
        this.mLeakTrace = leakTrace;
        this.mBuffer = bArr;
        this.mWidth = i;
        this.mHeight = i2;
        this.mImageFile = file;
    }
}
