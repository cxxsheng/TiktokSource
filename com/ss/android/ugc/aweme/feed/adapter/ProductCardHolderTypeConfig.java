package com.ss.android.ugc.aweme.feed.adapter;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ProductCardHolderTypeConfig extends FeedTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardHolderTypeConfig(Function1<? super VideoViewHolderProducerParams, ? extends ProductCardViewHolder> producer) {
        super(27, AFLambdaS353S0000000_1.get$arr$(CameraPositionSearchWaitTime.DEFAULT), FeedTypeConfigKt.LIZ, new ALambdaS885S0100000_1(producer, (Function1<? super Boolean, Unit>) 142));
        Intrinsics.checkNotNullParameter(producer, "producer");
    }
}
