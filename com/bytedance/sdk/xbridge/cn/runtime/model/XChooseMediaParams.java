package com.bytedance.sdk.xbridge.cn.runtime.model;

import X.C0KT6;
import X.C0KT7;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XChooseMediaParams {
    public final C0KT6 LIZ;
    public final C0KT7 LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final String cameraType;
    public final int compressHeight;
    public final Boolean compressImage;
    public final int compressWidth;
    public int cropRatioHeight;
    public int cropRatioWidth;
    public boolean isNeedCut;
    public final int maxCount;
    public final List<String> mediaTypes;
    public boolean needBase64Data;
    public final boolean needBinaryData;
    public final Boolean saveToPhotoAlbum;
    public final String sourceType;

    public final String getCameraType() {
        return this.cameraType;
    }

    public final int getCompressHeight() {
        return this.compressHeight;
    }

    public final Boolean getCompressImage() {
        return this.compressImage;
    }

    public final int getCompressWidth() {
        return this.compressWidth;
    }

    public final int getCropRatioHeight() {
        return this.cropRatioHeight;
    }

    public final int getCropRatioWidth() {
        return this.cropRatioWidth;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final List<String> getMediaTypes() {
        return this.mediaTypes;
    }

    public final boolean getNeedBase64Data() {
        return this.needBase64Data;
    }

    public final boolean getNeedBinaryData() {
        return this.needBinaryData;
    }

    public final Boolean getSaveToPhotoAlbum() {
        return this.saveToPhotoAlbum;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public final boolean isNeedCut() {
        return this.isNeedCut;
    }

    public final void LIZ(int i) {
        this.cropRatioHeight = i;
    }

    public final void LIZIZ(int i) {
        this.cropRatioWidth = i;
    }

    public final void LIZJ(boolean z) {
        this.needBase64Data = z;
    }

    public final void LIZLLL(boolean z) {
        this.isNeedCut = z;
    }

    public XChooseMediaParams(List<String> list, String sourceType, int i, Boolean bool, Boolean bool2, String cameraType, boolean z, int i2, int i3, C0KT6 c0kt6, C0KT7 c0kt7) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(cameraType, "cameraType");
        this.mediaTypes = list;
        this.sourceType = sourceType;
        this.maxCount = i;
        this.compressImage = bool;
        this.saveToPhotoAlbum = bool2;
        this.cameraType = cameraType;
        this.needBinaryData = z;
        this.compressWidth = i2;
        this.compressHeight = i3;
        this.LIZ = c0kt6;
        this.LIZIZ = c0kt7;
    }
}
