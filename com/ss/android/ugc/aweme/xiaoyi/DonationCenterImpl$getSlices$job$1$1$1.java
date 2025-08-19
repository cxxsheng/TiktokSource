package com.ss.android.ugc.aweme.xiaoyi;

import X.C0LTI;
import X.C0LTJ;
import X.C20030613Iv;
import X.InterfaceC463880I0x;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$getSlices$job$1$1$1", f = "DonationCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DonationCenterImpl$getSlices$job$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map.Entry<C0LTI, Boolean> $it;
    public final /* synthetic */ ConcurrentHashSet<C20030613Iv> $slices;
    public final /* synthetic */ InterfaceC463880I0x $trigger;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DonationCenterImpl$getSlices$job$1$1$1(Map.Entry<? extends C0LTI, Boolean> entry, InterfaceC463880I0x interfaceC463880I0x, ConcurrentHashSet<C20030613Iv> concurrentHashSet, Continuation<? super DonationCenterImpl$getSlices$job$1$1$1> continuation) {
        super(2, continuation);
        this.$it = entry;
        this.$trigger = interfaceC463880I0x;
        this.$slices = concurrentHashSet;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonationCenterImpl$getSlices$job$1$1$1(this.$it, this.$trigger, this.$slices, continuation);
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
            C0LTJ c0ltjLJ = this.$it.getKey().LJ(this.$trigger);
            if (c0ltjLJ == null) {
                return Unit.INSTANCE;
            }
            ConcurrentHashSet<C20030613Iv> concurrentHashSet = this.$slices;
            DonationCenterImpl donationCenterImpl = DonationCenterImpl.a;
            concurrentHashSet.add(new C20030613Iv(c0ltjLJ.getCardType(), this.$it.getKey().LIZLLL(), c0ltjLJ.LIZ().getValue(), new ArrayList(), c0ltjLJ.LIZIZ(), null, null, 224));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
