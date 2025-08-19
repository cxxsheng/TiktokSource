package com.ss.android.vesdk;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes19.dex */
public class VEMVParams {
    public float backVolume;
    public String bgmPath;
    public int bgmTrimIn;
    public int bgmTrimOut;
    public VESize customRenderRes;
    public String[] extraParams;
    public VESize imageResizeRatio;
    public List<VESize> imgSizes;
    public boolean isSingleVideo;
    public int[] karaokeAudioDurations;
    public String[] karaokeAudioPaths;
    public float[] karaokeAudioSpeeds;
    public int[] mvDuration;
    public String mvPath;
    public float originalVolume;
    public int resFillMode;
    public MVResolution resMV;
    public String[] resourcesFilePaths;
    public String[] resourcesTypes;

    /* loaded from: classes11.dex */
    public enum MVResolution {
        RES_RANDOM,
        RES_720P,
        RES_1080P,
        RES_2K,
        RES_720P_REVERSE,
        RES_FROM_TEMPLATE,
        RES_CUSTOM
    }

    public VEMVParams() {
        this.backVolume = 1.0f;
        this.originalVolume = 1.0f;
        this.bgmTrimIn = -1;
        this.bgmTrimOut = -1;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEMVParams{mvPath='");
        sb.append(this.mvPath);
        sb.append('\'');
        sb.append(", resourcesFilePaths=");
        sb.append(Arrays.toString(this.resourcesFilePaths));
        sb.append(", resourcesTypes=");
        sb.append(Arrays.toString(this.resourcesTypes));
        sb.append(", isSingleVideo=");
        sb.append(this.isSingleVideo);
        sb.append(", mvDuration=");
        sb.append(Arrays.toString(this.mvDuration));
        sb.append(", bgmPath='");
        sb.append(this.bgmPath);
        sb.append('\'');
        sb.append(", bgmTrimIn=");
        sb.append(this.bgmTrimIn);
        sb.append(", bgmTrimOut=");
        sb.append(this.bgmTrimOut);
        sb.append(", imgSizes=");
        sb.append(this.imgSizes);
        sb.append(", backVolume=");
        sb.append(this.backVolume);
        sb.append(", originalVolume=");
        sb.append(this.originalVolume);
        sb.append(", resMV=");
        sb.append(this.resMV);
        sb.append(", karaokeAudioPaths=");
        sb.append(Arrays.toString(this.karaokeAudioPaths));
        sb.append(", karaokeAudioDurations=");
        sb.append(Arrays.toString(this.karaokeAudioDurations));
        sb.append(", karaokeAudioSpeeds=");
        sb.append(Arrays.toString(this.karaokeAudioSpeeds));
        sb.append(", customRenderRes=");
        sb.append(this.customRenderRes);
        sb.append(", imageResizeRatio=");
        sb.append(this.imageResizeRatio);
        sb.append(", imageResFillMode=");
        sb.append(this.resFillMode);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEMVParams(String str, String[] strArr, String[] strArr2) {
        this.backVolume = 1.0f;
        this.originalVolume = 1.0f;
        this.mvPath = str;
        this.resourcesFilePaths = strArr;
        this.resourcesTypes = strArr2;
        this.resMV = MVResolution.RES_RANDOM;
    }

    public VEMVParams(String str, String[] strArr, String[] strArr2, MVResolution mVResolution) {
        this.backVolume = 1.0f;
        this.originalVolume = 1.0f;
        this.mvPath = str;
        this.resourcesFilePaths = strArr;
        this.resourcesTypes = strArr2;
        this.resMV = mVResolution;
    }

    public VEMVParams(String str, String[] strArr, String[] strArr2, String str2, int i, int i2) {
        this.backVolume = 1.0f;
        this.originalVolume = 1.0f;
        this.mvPath = str;
        this.resourcesFilePaths = strArr;
        this.resourcesTypes = strArr2;
        this.bgmPath = str2;
        this.bgmTrimIn = i;
        this.bgmTrimOut = i2;
        this.resMV = MVResolution.RES_RANDOM;
    }

    public VEMVParams(String str, String[] strArr, String[] strArr2, int[] iArr, String[] strArr3, int[] iArr2, float[] fArr) {
        this.backVolume = 1.0f;
        this.originalVolume = 1.0f;
        if (strArr2[0].equals(UGCMonitor.TYPE_VIDEO) && iArr == null) {
            throw new VEException(-100, "Invalid params in karaoke mv mode!");
        }
        this.mvPath = str;
        this.resourcesFilePaths = strArr;
        this.resourcesTypes = strArr2;
        this.mvDuration = iArr;
        this.karaokeAudioPaths = strArr3;
        this.karaokeAudioDurations = iArr2;
        this.karaokeAudioSpeeds = fArr;
        this.resMV = MVResolution.RES_RANDOM;
        this.isSingleVideo = false;
    }

    public VEMVParams(String str, String[] strArr, String[] strArr2, String str2, int i, int i2, boolean z, int[] iArr) {
        this.backVolume = 1.0f;
        this.originalVolume = 1.0f;
        this.mvPath = str;
        this.resourcesFilePaths = strArr;
        this.resourcesTypes = strArr2;
        this.bgmPath = str2;
        this.bgmTrimIn = i;
        this.bgmTrimOut = i2;
        this.resMV = MVResolution.RES_RANDOM;
        this.isSingleVideo = z;
        this.mvDuration = iArr;
    }
}
