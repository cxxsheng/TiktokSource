package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod", f = "XPoiCreationEditMethod.kt", i = {0, 0}, l = {122}, m = "handleImages", n = {"this", "resultList"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class XPoiCreationEditMethod$handleImages$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ XPoiCreationEditMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPoiCreationEditMethod$handleImages$1(XPoiCreationEditMethod xPoiCreationEditMethod, Continuation<? super XPoiCreationEditMethod$handleImages$1> continuation) {
        super(continuation);
        this.this$0 = xPoiCreationEditMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
