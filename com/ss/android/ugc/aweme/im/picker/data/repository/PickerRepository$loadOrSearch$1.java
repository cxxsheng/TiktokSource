package com.ss.android.ugc.aweme.im.picker.data.repository;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository", f = "PickerRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {135, 191}, m = "loadOrSearch-tZkwj4A", n = {"this", "cursor", "canLoadSearchMore", "canRepositoryLoadSearchMore", "loadSearchFromRepository", "fullList", "fullListMutex", "pageList", "nextRepository", "isLoadSearchingMore", "hasMore", "absentSize", "cursor", "canLoadSearchMore", "fullList", "lastRepository", "pageList", "$this$withLock_u24default$iv", "isLoadSearchingMore", "hasMore"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0"})
/* loaded from: classes6.dex */
public final class PickerRepository$loadOrSearch$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PickerRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerRepository$loadOrSearch$1(PickerRepository pickerRepository, Continuation<? super PickerRepository$loadOrSearch$1> continuation) {
        super(continuation);
        this.this$0 = pickerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJI = this.this$0.LJI(false, 0, null, null, null, null, null, null, this);
        return objLJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJI : Result.m1865boximpl(objLJI);
    }
}
