package com.ss.android.ugc.aweme.xiaoyi;

import X.C0LTI;
import X.InterfaceC463880I0x;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$checkUpdate$job$1$1$1", f = "DonationCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DonationCenterImpl$checkUpdate$job$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.BooleanRef $hasUpdate;
    public final /* synthetic */ ConcurrentHashMap<C0LTI, Boolean> $map;
    public final /* synthetic */ C0LTI $provider;
    public final /* synthetic */ InterfaceC463880I0x $trigger;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DonationCenterImpl$checkUpdate$job$1$1$1(C0LTI c0lti, InterfaceC463880I0x interfaceC463880I0x, ConcurrentHashMap<C0LTI, Boolean> concurrentHashMap, Ref.BooleanRef booleanRef, Continuation<? super DonationCenterImpl$checkUpdate$job$1$1$1> continuation) {
        super(2, continuation);
        this.$provider = c0lti;
        this.$trigger = interfaceC463880I0x;
        this.$map = concurrentHashMap;
        this.$hasUpdate = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonationCenterImpl$checkUpdate$job$1$1$1(this.$provider, this.$trigger, this.$map, this.$hasUpdate, continuation);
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
            boolean zLIZJ = this.$provider.LIZJ(this.$trigger);
            this.$map.put(this.$provider, Boxing.boxBoolean(zLIZJ));
            if (zLIZJ) {
                this.$hasUpdate.element = true;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
