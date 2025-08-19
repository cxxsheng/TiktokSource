package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum AssetMediaType {
    kAssetTypeUnknow(0),
    kAssetTypeImage(1),
    kAssetTypeVideo(2),
    kAssetTypeGif(3),
    kAssetTypeLivePhoto(4);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static AssetMediaType swigToEnum(int i) {
        AssetMediaType[] assetMediaTypeArr = (AssetMediaType[]) AssetMediaType.class.getEnumConstants();
        if (i < assetMediaTypeArr.length && i >= 0) {
            AssetMediaType assetMediaType = assetMediaTypeArr[i];
            if (assetMediaType.swigValue == i) {
                return assetMediaType;
            }
        }
        for (AssetMediaType assetMediaType2 : assetMediaTypeArr) {
            if (assetMediaType2.swigValue == i) {
                return assetMediaType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(AssetMediaType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    AssetMediaType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    AssetMediaType(AssetMediaType assetMediaType) {
        int i = assetMediaType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    AssetMediaType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
