package com.ss.android.ugc.aweme.ml.video.panel.source;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.lvideo.PageResponse;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource", f = "BasePageDataSource.kt", i = {0, 0, 0, 1, 1, 1}, l = {32, MotionEventCompat.AXIS_GENERIC_8}, m = "request$suspendImpl", n = {"$this", "request", "type", "$this", "resp", "type"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes14.dex */
public final class BasePageDataSource$request$1<Value, Resp extends PageResponse> extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BasePageDataSource<Value, Resp> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePageDataSource$request$1(BasePageDataSource<Value, Resp> basePageDataSource, Continuation<? super BasePageDataSource$request$1> continuation) {
        super(continuation);
        this.this$0 = basePageDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BasePageDataSource.LIZJ(this.this$0, null, 0, this);
    }
}
