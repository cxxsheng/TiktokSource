package com.ss.android.ugc.aweme.social;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.InfiniComposerConfigParser", f = "InfiniComposerConfigParser.kt", i = {0, 0, 1, 1}, l = {152, 165}, m = "buildComposerIntent", n = {"this", "onlyParseResources", "this", "intent"}, s = {"L$0", "Z$0", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class InfiniComposerConfigParser$buildComposerIntent$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniComposerConfigParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniComposerConfigParser$buildComposerIntent$1(InfiniComposerConfigParser infiniComposerConfigParser, Continuation<? super InfiniComposerConfigParser$buildComposerIntent$1> continuation) {
        super(continuation);
        this.this$0 = infiniComposerConfigParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(false, false, this);
    }
}
