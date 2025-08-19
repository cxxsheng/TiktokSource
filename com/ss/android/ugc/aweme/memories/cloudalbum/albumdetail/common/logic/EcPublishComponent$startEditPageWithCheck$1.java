package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent", f = "EcPublishComponent.kt", i = {0, 0, 0, 0, 0, 0}, l = {395, 426}, m = "startEditPageWithCheck", n = {"this", "onDone", "destination$iv$iv", "element$iv$iv", "originSize", "isSinglePublish"}, s = {"L$0", "L$1", "L$2", "L$4", "I$0", "I$1"})
/* loaded from: classes5.dex */
public final class EcPublishComponent$startEditPageWithCheck$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EcPublishComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcPublishComponent$startEditPageWithCheck$1(EcPublishComponent ecPublishComponent, Continuation<? super EcPublishComponent$startEditPageWithCheck$1> continuation) {
        super(continuation);
        this.this$0 = ecPublishComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.z0(0, null, null, this);
    }
}
