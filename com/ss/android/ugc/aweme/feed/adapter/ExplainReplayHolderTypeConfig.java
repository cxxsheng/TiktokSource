package com.ss.android.ugc.aweme.feed.adapter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ExplainReplayHolderTypeConfig extends FeedTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainReplayHolderTypeConfig(Function1<? super VideoViewHolderProducerParams, ? extends ExplainReplayViewHolder> producer) {
        super(31, AFLambdaS353S0000000_1.get$arr$(181), AFLambdaS353S0000000_1.get$arr$(182), new ALambdaS885S0100000_1(producer, (Function1<? super Boolean, Unit>) 132));
        Intrinsics.checkNotNullParameter(producer, "producer");
    }
}
