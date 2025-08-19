package com.ss.android.ugc.aweme.im.contactpicker.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository", f = "AllRemovableMembersRepository.kt", i = {0, 0}, l = {263}, m = "findBySecUid", n = {"this", "idList"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class AllRemovableMembersRepository$findBySecUid$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AllRemovableMembersRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllRemovableMembersRepository$findBySecUid$1(AllRemovableMembersRepository allRemovableMembersRepository, Continuation<? super AllRemovableMembersRepository$findBySecUid$1> continuation) {
        super(continuation);
        this.this$0 = allRemovableMembersRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
