package com.ss.android.ugc.aweme.im.picker.business.migrate.datasource;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.DoubaoDataSource", f = "DoubaoDataSource.kt", i = {}, l = {16}, m = "onLoad-IoAF18A", n = {}, s = {})
/* loaded from: classes31.dex */
public final class DoubaoDataSource$onLoad$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DoubaoDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubaoDataSource$onLoad$1(DoubaoDataSource doubaoDataSource, Continuation<? super DoubaoDataSource$onLoad$1> continuation) {
        super(continuation);
        this.this$0 = doubaoDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJI = this.this$0.LJI(this);
        return objLJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJI : Result.m1865boximpl(objLJI);
    }
}
