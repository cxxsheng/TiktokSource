package com.ss.android.ugc.aweme.feed.adapter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SoftAdHolderTypeConfig extends FeedTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoftAdHolderTypeConfig(Function1<? super VideoViewHolderProducerParams, ? extends VideoViewHolder> producer) {
        super(81, AFLambdaS353S0000000_1.get$arr$(209), FeedTypeConfigKt.LIZ, new ALambdaS885S0100000_1(producer, (Function1<? super Boolean, Unit>) 145));
        Intrinsics.checkNotNullParameter(producer, "producer");
    }
}
