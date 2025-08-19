package com.ss.android.ugc.aweme.poi.anchor.poi.recommend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService", f = "PoiFrameService.kt", i = {0, 0, 0}, l = {157}, m = "sendExtractResult", n = {"this", "creationId", "sendStartTime"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes10.dex */
public final class PoiFrameService$sendExtractResult$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PoiFrameService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFrameService$sendExtractResult$1(PoiFrameService poiFrameService, Continuation<? super PoiFrameService$sendExtractResult$1> continuation) {
        super(continuation);
        this.this$0 = poiFrameService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, this);
    }
}
