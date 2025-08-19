package com.ss.android.ugc.aweme.feed.alien_card.template.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("feed_card_bytelink_window_left_interval")
/* loaded from: classes.dex */
public final class AlienCardTemplateByteLinkWindowLeftInterval {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AlienCardTemplateByteLinkWindowLeftInterval$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateByteLinkWindowLeftInterval$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(ABManager.getInstance().getIntValue(true, "feed_card_bytelink_window_left_interval", 31744, 4), 0));
        }
    });
}
