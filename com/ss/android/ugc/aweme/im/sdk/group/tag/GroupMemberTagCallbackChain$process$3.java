package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C375840Ehf;
import X.InterfaceC375780EhZ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain$process$3", f = "GetGroupMemberTagEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupMemberTagCallbackChain$process$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GroupMemberTagRequestParams $requestParams;
    public final /* synthetic */ C375840Ehf $result;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagCallbackChain$process$3(GroupMemberTagRequestParams groupMemberTagRequestParams, C375840Ehf c375840Ehf, Continuation<? super GroupMemberTagCallbackChain$process$3> continuation) {
        super(2, continuation);
        this.$requestParams = groupMemberTagRequestParams;
        this.$result = c375840Ehf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupMemberTagCallbackChain$process$3(this.$requestParams, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC375780EhZ interfaceC375780EhZ = this.$requestParams.LJIIIZ;
            if (interfaceC375780EhZ != null) {
                interfaceC375780EhZ.LIZ(this.$result);
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
