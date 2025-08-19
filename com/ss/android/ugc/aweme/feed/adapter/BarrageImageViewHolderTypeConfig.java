package com.ss.android.ugc.aweme.feed.adapter;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class BarrageImageViewHolderTypeConfig extends BarrageViewHolderTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarrageImageViewHolderTypeConfig(Function1<? super VideoViewHolderProducerParams, ? extends FeedImageViewHolder> producer) {
        super(10, AFLambdaS353S0000000_1.get$arr$(168), AFLambdaS353S0000000_1.get$arr$(169), new ALambdaS885S0100000_1(producer, (Function1<? super Boolean, Unit>) NitaOptAB.OPEN_ALL));
        Intrinsics.checkNotNullParameter(producer, "producer");
    }
}
