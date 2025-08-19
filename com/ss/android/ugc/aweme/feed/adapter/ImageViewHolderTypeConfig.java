package com.ss.android.ugc.aweme.feed.adapter;

import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ImageViewHolderTypeConfig extends FeedTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewHolderTypeConfig(Function1<? super VideoViewHolderProducerParams, ? extends FeedImageViewHolder> producer) {
        super(1, AFLambdaS353S0000000_1.get$arr$(BuildConfig.VERSION_CODE), AFLambdaS353S0000000_1.get$arr$(191), producer);
        Intrinsics.checkNotNullParameter(producer, "producer");
    }
}
