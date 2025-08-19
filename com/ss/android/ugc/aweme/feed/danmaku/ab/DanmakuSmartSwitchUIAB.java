package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("enable_danmaku_smart_interact")
/* loaded from: classes14.dex */
public final class DanmakuSmartSwitchUIAB {
    public static final Lazy LIZ = FeedDescExternalKt.LIZLLL(AFLambdaS318S0000000_20.get$arr$(282));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
