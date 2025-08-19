package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod", f = "XPoiCreationPublishMethod.kt", i = {0}, l = {143}, m = "handleImages", n = {"resultList"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class XPoiCreationPublishMethod$handleImages$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ XPoiCreationPublishMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPoiCreationPublishMethod$handleImages$1(XPoiCreationPublishMethod xPoiCreationPublishMethod, Continuation<? super XPoiCreationPublishMethod$handleImages$1> continuation) {
        super(continuation);
        this.this$0 = xPoiCreationPublishMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
