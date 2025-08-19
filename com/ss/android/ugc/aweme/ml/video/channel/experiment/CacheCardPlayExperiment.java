package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C0LRO;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("big_card_play_experiment")
/* loaded from: classes6.dex */
public final class CacheCardPlayExperiment {

    @Group(isDefault = true, value = "线上")
    public static final C0LRO LIZ = new C0LRO(false, PageSessionHandleDelay.DEFAULT);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(368));
}
