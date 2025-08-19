package com.ss.android.ugc.aweme.feed.adapter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class BarrageVideoViewHolderTypeConfig extends BarrageViewHolderTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarrageVideoViewHolderTypeConfig(Function1<? super VideoViewHolderProducerParams, ? extends VideoViewHolder> producer) {
        super(11, AFLambdaS353S0000000_1.get$arr$(171), FeedTypeConfigKt.LIZ, new ALambdaS885S0100000_1(producer, (Function1<? super Boolean, Unit>) 129));
        Intrinsics.checkNotNullParameter(producer, "producer");
    }
}
