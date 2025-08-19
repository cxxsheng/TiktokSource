package com.ss.android.ugc.aweme.feedliveshare.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_share_video_theater_channel_id")
/* loaded from: classes.dex */
public final class LongVideoTheaterChannel {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LongVideoTheaterChannel$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feedliveshare.experiment.LongVideoTheaterChannel$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "feed_share_video_theater_channel_id", 31744, "94349594999");
        }
    });
}
