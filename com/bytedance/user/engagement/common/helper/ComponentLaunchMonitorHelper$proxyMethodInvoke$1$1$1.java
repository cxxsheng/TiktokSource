package com.bytedance.user.engagement.common.helper;

import X.C446290HVg;
import X.InterfaceC462830Hyg;
import Y.AComparatorS64S0000000_10;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.user.engagement.common.helper.ComponentLaunchMonitorHelper$proxyMethodInvoke$1$1$1", f = "ComponentLaunchMonitorHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ComponentLaunchMonitorHelper$proxyMethodInvoke$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C446290HVg $parseLaunchComponent;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentLaunchMonitorHelper$proxyMethodInvoke$1$1$1(C446290HVg c446290HVg, Continuation<? super ComponentLaunchMonitorHelper$proxyMethodInvoke$1$1$1> continuation) {
        super(2, continuation);
        this.$parseLaunchComponent = c446290HVg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComponentLaunchMonitorHelper$proxyMethodInvoke$1$1$1(this.$parseLaunchComponent, continuation);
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
            C446290HVg c446290HVg = this.$parseLaunchComponent;
            if (c446290HVg != null) {
                int i = 0;
                Object[] array = ComponentLaunchMonitorHelper.b.toArray(new InterfaceC462830Hyg[0]);
                if (array != null) {
                    InterfaceC462830Hyg[] interfaceC462830HygArr = (InterfaceC462830Hyg[]) array;
                    if (interfaceC462830HygArr.length > 1) {
                        ArraysKt___ArraysJvmKt.sortWith(interfaceC462830HygArr, new AComparatorS64S0000000_10(8));
                    }
                    int length = interfaceC462830HygArr.length;
                    while (i < length) {
                        InterfaceC462830Hyg interfaceC462830Hyg = interfaceC462830HygArr[i];
                        i++;
                        interfaceC462830Hyg.LJI(c446290HVg);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
