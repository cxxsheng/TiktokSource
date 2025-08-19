package com.bytedance.ies.ugc.aweme.tempo.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew", f = "PoiEvilResLoaderNew.kt", i = {}, l = {239}, m = "internalLoad", n = {}, s = {})
/* loaded from: classes26.dex */
public final class PoiEvilResLoaderNew$internalLoad$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PoiEvilResLoaderNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiEvilResLoaderNew$internalLoad$1(PoiEvilResLoaderNew poiEvilResLoaderNew, Continuation<? super PoiEvilResLoaderNew$internalLoad$1> continuation) {
        super(continuation);
        this.this$0 = poiEvilResLoaderNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
