package com.ss.android.ugc.aweme.feed.search_picture.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("vision_search_longpress_entrance_video_search")
/* loaded from: classes15.dex */
public final class VisionSearchVideoLongPressForVideoExp {
    public static final VisionSearchVideoLongPressForVideoExp INSTANCE = new VisionSearchVideoLongPressForVideoExp();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(365));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
