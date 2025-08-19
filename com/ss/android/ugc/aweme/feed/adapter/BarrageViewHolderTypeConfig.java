package com.ss.android.ugc.aweme.feed.adapter;

import X.C938403et;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class BarrageViewHolderTypeConfig extends FeedTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarrageViewHolderTypeConfig(int i, Function1<? super TypeParams, Boolean> typePredicate, Function1<? super C938403et, ? extends View> viewProducer, Function1<? super VideoViewHolderProducerParams, ? extends IFeedViewHolder> videoViewHolderProducer) {
        super(i, new ALambdaS885S0100000_1(typePredicate, (Function1<? super Boolean, Unit>) 130), viewProducer, new ALambdaS885S0100000_1(videoViewHolderProducer, (Function1<? super Boolean, Unit>) 131));
        Intrinsics.checkNotNullParameter(typePredicate, "typePredicate");
        Intrinsics.checkNotNullParameter(viewProducer, "viewProducer");
        Intrinsics.checkNotNullParameter(videoViewHolderProducer, "videoViewHolderProducer");
    }
}
