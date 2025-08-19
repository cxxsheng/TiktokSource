package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi$Companion", f = "VideoDoubleFeedApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "fetchAwemeListLoadMore", n = {}, s = {})
/* loaded from: classes17.dex */
public final class VideoDoubleFeedApi$Companion$fetchAwemeListLoadMore$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VideoDoubleFeedApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDoubleFeedApi$Companion$fetchAwemeListLoadMore$1(VideoDoubleFeedApi.Companion companion, Continuation<? super VideoDoubleFeedApi$Companion$fetchAwemeListLoadMore$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
