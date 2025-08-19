package com.ss.android.vesdk;

import X.C1765120vvP;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes30.dex */
public class VEDebugSettings {
    public String mCaptureDir;
    public boolean mEnableImageDump;
    public String mImageDumpDir;
    public ImageDumpType mImageDumpType;
    public String mPreviewDir;

    public enum ImageDumpType {
        CAPTURE,
        PREVIEW,
        BOTH
    }

    public String getCapDumpDir() {
        return this.mCaptureDir;
    }

    public boolean getEnableImageDump() {
        return this.mEnableImageDump;
    }

    public String getImageDumpDir() {
        return this.mImageDumpDir;
    }

    public ImageDumpType getImageDumpType() {
        return this.mImageDumpType;
    }

    public String getPrvDumpDir() {
        return this.mPreviewDir;
    }

    public int getImageDumpTypeValue() {
        return this.mImageDumpType.ordinal();
    }

    public boolean isNeedDumpCapture() {
        if (this.mEnableImageDump) {
            ImageDumpType imageDumpType = this.mImageDumpType;
            if (imageDumpType == ImageDumpType.BOTH || imageDumpType == ImageDumpType.CAPTURE) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isNeedDumpPreview() {
        if (this.mEnableImageDump) {
            ImageDumpType imageDumpType = this.mImageDumpType;
            if (imageDumpType == ImageDumpType.BOTH || imageDumpType == ImageDumpType.PREVIEW) {
                return true;
            }
            return false;
        }
        return false;
    }

    public VEDebugSettings() {
        this.mImageDumpType = ImageDumpType.CAPTURE;
        this.mImageDumpDir = "sdcard/vemo";
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mImageDumpDir);
        String str = File.separator;
        sb.append(str);
        sb.append("capture");
        this.mCaptureDir = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.mImageDumpDir);
        sb2.append(str);
        sb2.append("preview");
        this.mPreviewDir = StringBuilderCache.release(sb2);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DebugSettings{mEnableImageDump=");
        sb.append(this.mEnableImageDump);
        sb.append(", mImageDumpType=");
        sb.append(this.mImageDumpType);
        sb.append(", mImageDumpDir=");
        sb.append(this.mImageDumpDir);
        sb.append(", mCaptureDir=");
        sb.append(this.mCaptureDir);
        sb.append(", mPreviewDir=");
        sb.append(this.mPreviewDir);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public void init() {
        if (this.mEnableImageDump) {
            File file = new File(this.mImageDumpDir);
            if (!file.exists() && !file.isDirectory()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dump directory is not exist, so do mkdir {");
                sb.append(this.mImageDumpDir);
                sb.append("}");
                C1765120vvP.LJI("VEDebugSettings", StringBuilderCache.release(sb));
                file.mkdir();
            }
            if (isNeedDumpCapture()) {
                File file2 = new File(this.mCaptureDir);
                if (!file2.exists() && !file2.isDirectory()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Dump capture directory is not exist, so do mkdir {");
                    sb2.append(this.mCaptureDir);
                    sb2.append("}");
                    C1765120vvP.LJI("VEDebugSettings", StringBuilderCache.release(sb2));
                    file2.mkdir();
                }
            }
            if (isNeedDumpPreview()) {
                File file3 = new File(this.mPreviewDir);
                if (!file3.exists() && !file3.isDirectory()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Dump preview directory is not exist, so do mkdir {");
                    sb3.append(this.mPreviewDir);
                    sb3.append("}");
                    C1765120vvP.LJI("VEDebugSettings", StringBuilderCache.release(sb3));
                    file3.mkdir();
                }
            }
        }
    }
}
