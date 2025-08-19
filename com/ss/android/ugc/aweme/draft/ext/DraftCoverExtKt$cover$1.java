package com.ss.android.ugc.aweme.draft.ext;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt", f = "DraftCoverExt.kt", i = {0}, l = {80}, m = "cover", n = {"defaultCover"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class DraftCoverExtKt$cover$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public DraftCoverExtKt$cover$1(Continuation<? super DraftCoverExtKt$cover$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DraftCoverExtKt.LIZ(null, this);
    }
}
