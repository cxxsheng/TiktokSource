package com.bytedance.ies.argus.base;

import com.bytedance.sdk.xbridge.cn.auth.BDXBridgePermission;
import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.argus.base.ArgusInitializer$ensureLocalJsbPermissionReady$1$asyncScope$1", f = "ArgusInitializer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class ArgusInitializer$ensureLocalJsbPermissionReady$1$asyncScope$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IPermissionConfigProvider $permissionConfigProvider;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgusInitializer$ensureLocalJsbPermissionReady$1$asyncScope$1(IPermissionConfigProvider iPermissionConfigProvider, Continuation<? super ArgusInitializer$ensureLocalJsbPermissionReady$1$asyncScope$1> continuation) {
        super(2, continuation);
        this.$permissionConfigProvider = iPermissionConfigProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArgusInitializer$ensureLocalJsbPermissionReady$1$asyncScope$1(this.$permissionConfigProvider, continuation);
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
            BDXBridgePermission bDXBridgePermission = BDXBridgePermission.INSTANCE;
            IPermissionConfigProvider iPermissionConfigProvider = this.$permissionConfigProvider;
            bDXBridgePermission.getClass();
            BDXBridgePermission.LIZ(iPermissionConfigProvider, true);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
