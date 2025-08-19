package com.bytedance.ies.ugc.aweme.classroom.utils;

import X.C845590Wza;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes14.dex */
public final class VideoSizeUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(111));

    public static float LIZ() {
        return ((Number) LIZ.getValue()).floatValue();
    }

    public static float LIZIZ(Context context) {
        if (PadUtils.LIZJ()) {
            return C845590Wza.LIZ(context) * 0.32f;
        }
        return LIZ();
    }

    public static boolean LIZJ(VideoInfo videoInfo) {
        if (videoInfo != null && videoInfo.getWidth() >= videoInfo.getHeight()) {
            return true;
        }
        return false;
    }
}
