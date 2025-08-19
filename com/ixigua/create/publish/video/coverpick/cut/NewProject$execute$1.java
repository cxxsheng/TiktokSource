package com.ixigua.create.publish.video.coverpick.cut;

import X.C1777400wFD;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.cut.NewProject", f = "NewProject.kt", i = {0, 0, 0}, l = {54}, m = "execute", n = {"this", "actionService", "project"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes30.dex */
public final class NewProject$execute$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1777400wFD this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewProject$execute$1(C1777400wFD c1777400wFD, Continuation<? super NewProject$execute$1> continuation) {
        super(continuation);
        this.this$0 = c1777400wFD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
