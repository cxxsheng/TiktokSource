package com.bytedance.ott.sourceui.api.utils.extension;

import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;

/* loaded from: classes3.dex */
public final class CastSourceUIPlayInfoExtKt {
    public static final long getPixelCount(ResolutionInfo resolutionInfo) {
        Long pixelCount;
        if (resolutionInfo != null && (pixelCount = resolutionInfo.getPixelCount()) != null) {
            return pixelCount.longValue();
        }
        return 0L;
    }

    public static final boolean is4K(ResolutionInfo resolutionInfo) {
        if (getPixelCount(resolutionInfo) >= 8294400) {
            return true;
        }
        return false;
    }

    public static final <T> T getExtra(PlayInfo playInfo, String str) {
        return (T) HashMapExtKt.get(playInfo.getExtras(), str);
    }

    public static final void setExtra(PlayInfo playInfo, String str, Object obj) {
        playInfo.getExtras().put(str, obj);
    }

    public static final <T> T getExtra(PlayInfo playInfo, String str, T t2) {
        return (T) HashMapExtKt.get(playInfo.getExtras(), str, t2);
    }
}
