package com.ss.android.ugc.aweme.im.share.sharelist.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager", f = "ExternalDataSourceManager.kt", i = {}, l = {51, 52}, m = "preloadIMContacts", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ExternalDataSourceManager$preloadIMContacts$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ExternalDataSourceManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalDataSourceManager$preloadIMContacts$1(ExternalDataSourceManager externalDataSourceManager, Continuation<? super ExternalDataSourceManager$preloadIMContacts$1> continuation) {
        super(continuation);
        this.this$0 = externalDataSourceManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
