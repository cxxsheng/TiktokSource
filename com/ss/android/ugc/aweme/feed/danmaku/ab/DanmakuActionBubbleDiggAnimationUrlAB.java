package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("danmaku_bubble_digg_animation_url")
/* loaded from: classes.dex */
public final class DanmakuActionBubbleDiggAnimationUrlAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuActionBubbleDiggAnimationUrlAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "danmaku_bubble_digg_animation_url", 31744, "https://p3.douyinpic.com/aweme-client-static-resource/danmaku_expose_digg_in_bubble.webp~tplv-obj.image");
        }
    });
}
