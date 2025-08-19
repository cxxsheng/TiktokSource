package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi$Companion", f = "ShoppingDrawFeedApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "getAdFeed", n = {}, s = {})
/* loaded from: classes40.dex */
public final class ShoppingDrawFeedApi$Companion$getAdFeed$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShoppingDrawFeedApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingDrawFeedApi$Companion$getAdFeed$1(ShoppingDrawFeedApi.Companion companion, Continuation<? super ShoppingDrawFeedApi$Companion$getAdFeed$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0, null, 0, 0, null, this);
    }
}
