package com.ss.android.ugc.aweme.usercenter.service;

import X.C379350EnK;
import X.C380450Ep6;
import X.C380470Ep8;
import X.InterfaceC379550Ene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.model.FriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService$onFriendStatusChange$1", f = "UCUserRelationStatusLocalUpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UCUserRelationStatusLocalUpdateService$onFriendStatusChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isAdd;
    public final /* synthetic */ Function0<Unit> $onFinish;
    public final /* synthetic */ String $uid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCUserRelationStatusLocalUpdateService$onFriendStatusChange$1(String str, boolean z, Function0<Unit> function0, Continuation<? super UCUserRelationStatusLocalUpdateService$onFriendStatusChange$1> continuation) {
        super(2, continuation);
        this.$uid = str;
        this.$isAdd = z;
        this.$onFinish = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UCUserRelationStatusLocalUpdateService$onFriendStatusChange$1(this.$uid, this.$isAdd, this.$onFinish, continuation);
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local update, onFriendStatusChange, ");
            sb.append(this.$uid);
            sb.append(", isAdd=");
            sb.append(this.$isAdd);
            C379350EnK.LIZIZ(StringBuilderCache.release(sb));
            InterfaceC379550Ene<FriendModel, C380470Ep8> interfaceC379550EneLJI = TableStorageIns.LIZ.LJI();
            if (this.$isAdd) {
                if (interfaceC379550EneLJI.LJI().query(this.$uid) == null) {
                    FriendIdlModel friendIdlModel = new FriendIdlModel();
                    friendIdlModel.setUid(this.$uid);
                    C380470Ep8 c380470Ep8 = new C380470Ep8();
                    C380450Ep6.LJI(friendIdlModel, c380470Ep8);
                    interfaceC379550EneLJI.LIZJ("mark_friend").LIZ(CollectionsKt__CollectionsJVMKt.listOf(c380470Ep8));
                }
            } else {
                interfaceC379550EneLJI.LIZJ("mark_friend").LJI(CollectionsKt__CollectionsJVMKt.listOf(this.$uid), null);
                UCUserRelationStatusLocalUpdateService.LJI(this.$uid, "mark_friend");
            }
            this.$onFinish.invoke();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
