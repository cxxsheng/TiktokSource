package com.ss.android.ugc.aweme.feed.adapter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class VideoViewHolderTypeConfig extends FeedTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoViewHolderTypeConfig(Function1<? super VideoViewHolderProducerParams, ? extends VideoViewHolder> producer) {
        super(0, FeedTypeConfigKt.LIZIZ, FeedTypeConfigKt.LIZ, new ALambdaS885S0100000_1(producer, (Function1<? super Boolean, Unit>) 149));
        Intrinsics.checkNotNullParameter(producer, "producer");
    }
}
