package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("danmaku_bubble_support_panel")
/* loaded from: classes14.dex */
public final class DanmakuActionBubbleStyle {
    public static final Lazy LIZ = FeedDescExternalKt.LIZLLL(AFLambdaS318S0000000_20.get$arr$(259));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
