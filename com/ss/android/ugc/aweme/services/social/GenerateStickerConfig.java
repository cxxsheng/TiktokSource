package com.ss.android.ugc.aweme.services.social;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GenerateStickerConfig {
    public final boolean deletable;
    public final int endTime;
    public final String extra;
    public final String extra2;
    public final String extra3;
    public final String filePath;
    public final float height;
    public final int inDuration;
    public final String inStickerId;
    public final boolean isLyric;
    public final int layerWeight;
    public final StickerPosition position;
    public final float rotate;
    public final float scale;
    public final StickerTextConfig stickerText;
    public boolean useVERender;
    public final float width;

    public final GenerateStickerConfig copy(StickerPosition position, float f, float f2, int i, float f3, float f4, int i2, boolean z, StickerTextConfig stickerTextConfig, String str, String str2, String str3, boolean z2, String str4, int i3, String str5) {
        Intrinsics.checkNotNullParameter(position, "position");
        return new GenerateStickerConfig(position, f, f2, i, f3, f4, i2, z, stickerTextConfig, str, str2, str3, z2, str4, i3, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenerateStickerConfig)) {
            return false;
        }
        GenerateStickerConfig generateStickerConfig = (GenerateStickerConfig) obj;
        return Intrinsics.areEqual(this.position, generateStickerConfig.position) && Float.compare(this.rotate, generateStickerConfig.rotate) == 0 && Float.compare(this.scale, generateStickerConfig.scale) == 0 && this.layerWeight == generateStickerConfig.layerWeight && Float.compare(this.width, generateStickerConfig.width) == 0 && Float.compare(this.height, generateStickerConfig.height) == 0 && this.endTime == generateStickerConfig.endTime && this.deletable == generateStickerConfig.deletable && Intrinsics.areEqual(this.stickerText, generateStickerConfig.stickerText) && Intrinsics.areEqual(this.extra, generateStickerConfig.extra) && Intrinsics.areEqual(this.extra2, generateStickerConfig.extra2) && Intrinsics.areEqual(this.extra3, generateStickerConfig.extra3) && this.isLyric == generateStickerConfig.isLyric && Intrinsics.areEqual(this.inStickerId, generateStickerConfig.inStickerId) && this.inDuration == generateStickerConfig.inDuration && Intrinsics.areEqual(this.filePath, generateStickerConfig.filePath);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.position.hashCode() * 31) + Float.floatToIntBits(this.rotate)) * 31) + Float.floatToIntBits(this.scale)) * 31) + this.layerWeight) * 31) + Float.floatToIntBits(this.width)) * 31) + Float.floatToIntBits(this.height)) * 31) + this.endTime) * 31) + (this.deletable ? 1231 : 1237)) * 31;
        StickerTextConfig stickerTextConfig = this.stickerText;
        int iHashCode2 = (iHashCode + (stickerTextConfig == null ? 0 : stickerTextConfig.hashCode())) * 31;
        String str = this.extra;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.extra2;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra3;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isLyric ? 1231 : 1237)) * 31;
        String str4 = this.inStickerId;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.inDuration) * 31;
        String str5 = this.filePath;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "GenerateStickerConfig(position=" + this.position + ", rotate=" + this.rotate + ", scale=" + this.scale + ", layerWeight=" + this.layerWeight + ", width=" + this.width + ", height=" + this.height + ", endTime=" + this.endTime + ", deletable=" + this.deletable + ", stickerText=" + this.stickerText + ", extra=" + this.extra + ", extra2=" + this.extra2 + ", extra3=" + this.extra3 + ", isLyric=" + this.isLyric + ", inStickerId=" + this.inStickerId + ", inDuration=" + this.inDuration + ", filePath=" + this.filePath + ')';
    }

    public final boolean getDeletable() {
        return this.deletable;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getExtra2() {
        return this.extra2;
    }

    public final String getExtra3() {
        return this.extra3;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final float getHeight() {
        return this.height;
    }

    public final int getInDuration() {
        return this.inDuration;
    }

    public final String getInStickerId() {
        return this.inStickerId;
    }

    public final int getLayerWeight() {
        return this.layerWeight;
    }

    public final StickerPosition getPosition() {
        return this.position;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getScale() {
        return this.scale;
    }

    public final StickerTextConfig getStickerText() {
        return this.stickerText;
    }

    public final boolean getUseVERender() {
        return this.useVERender;
    }

    public final float getWidth() {
        return this.width;
    }

    public final boolean isLyric() {
        return this.isLyric;
    }

    public final void setUseVERender(boolean z) {
        this.useVERender = z;
    }

    public GenerateStickerConfig(StickerPosition position, float f, float f2, int i, float f3, float f4, int i2, boolean z, StickerTextConfig stickerTextConfig, String str, String str2, String str3, boolean z2, String str4, int i3, String str5) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.position = position;
        this.rotate = f;
        this.scale = f2;
        this.layerWeight = i;
        this.width = f3;
        this.height = f4;
        this.endTime = i2;
        this.deletable = z;
        this.stickerText = stickerTextConfig;
        this.extra = str;
        this.extra2 = str2;
        this.extra3 = str3;
        this.isLyric = z2;
        this.inStickerId = str4;
        this.inDuration = i3;
        this.filePath = str5;
    }
}
