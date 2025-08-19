package com.lynx.tasm.ui.image;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.lynx.tasm.ui.image.LynxScalingUtils;

/* loaded from: classes32.dex */
public class ImageResizeMode {
    public static ScalingUtils.ScaleType defaultValue() {
        return ScalingUtils.ScaleType.FIT_XY;
    }

    public static ScalingUtils.ScaleType getRealScaleType(ScalingUtils.ScaleType scaleType) {
        if (scaleType == ScalingUtils.ScaleType.FIT_CENTER) {
            return LynxScalingUtils.ScaleType.FIT_CENTER;
        }
        if (scaleType == ScalingUtils.ScaleType.CENTER_CROP) {
            return LynxScalingUtils.ScaleType.CENTER_CROP;
        }
        if (scaleType == ScalingUtils.ScaleType.CENTER) {
            return LynxScalingUtils.ScaleType.CENTER;
        }
        if (scaleType == ScalingUtils.ScaleType.FIT_XY) {
            return LynxScalingUtils.ScaleType.FIT_XY;
        }
        return scaleType;
    }

    public static ScalingUtils.ScaleType toScaleType(String str) {
        if ("aspectFit".equals(str)) {
            return ScalingUtils.ScaleType.FIT_CENTER;
        }
        if ("aspectFill".equals(str)) {
            return ScalingUtils.ScaleType.CENTER_CROP;
        }
        if ("scaleToFill".equals(str)) {
            return ScalingUtils.ScaleType.FIT_XY;
        }
        if ("center".equals(str)) {
            return ScalingUtils.ScaleType.CENTER;
        }
        if (str != null && !str.equals("none") && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid resize mode: '");
            sb.append(str);
            sb.append("'");
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        return defaultValue();
    }
}
