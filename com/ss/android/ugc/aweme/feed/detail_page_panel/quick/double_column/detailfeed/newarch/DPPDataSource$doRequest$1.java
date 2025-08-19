package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource", f = "DPPDataSource.kt", i = {}, l = {86, 87}, m = "doRequest", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DPPDataSource$doRequest$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DPPDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DPPDataSource$doRequest$1(DPPDataSource dPPDataSource, Continuation<? super DPPDataSource$doRequest$1> continuation) {
        super(continuation);
        this.this$0 = dPPDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIJJ(null, this);
    }
}
