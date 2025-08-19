package com.ss.android.ugc.aweme.xiaoyi;

import X.C0LTI;
import X.C13EX;
import X.C13EY;
import X.InterfaceC20029413Ij;
import X.InterfaceC463880I0x;
import com.ss.android.ugc.aweme.experiment.XiaoyiDonationRuleOptimExperiment;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer$onTriggerDonation$1", f = "DonationCenterForServer.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class DonationCenterForServer$onTriggerDonation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CopyOnWriteArrayList<C0LTI> $donationProviders;
    public final /* synthetic */ InterfaceC20029413Ij $donationService;
    public final /* synthetic */ InterfaceC463880I0x $trigger;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DonationCenterForServer$onTriggerDonation$1(CopyOnWriteArrayList<C0LTI> copyOnWriteArrayList, InterfaceC463880I0x interfaceC463880I0x, InterfaceC20029413Ij interfaceC20029413Ij, Continuation<? super DonationCenterForServer$onTriggerDonation$1> continuation) {
        super(2, continuation);
        this.$donationProviders = copyOnWriteArrayList;
        this.$trigger = interfaceC463880I0x;
        this.$donationService = interfaceC20029413Ij;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DonationCenterForServer$onTriggerDonation$1 donationCenterForServer$onTriggerDonation$1 = new DonationCenterForServer$onTriggerDonation$1(this.$donationProviders, this.$trigger, this.$donationService, continuation);
        donationCenterForServer$onTriggerDonation$1.L$0 = obj;
        return donationCenterForServer$onTriggerDonation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (DonationInfoStore.LJ() < 19) {
                C13EY.LIZ.getClass();
                if (C13EX.LIZ().LIZIZ()) {
                    DonationCenterForServer donationCenterForServer = DonationCenterForServer.LIZ;
                    CopyOnWriteArrayList<C0LTI> copyOnWriteArrayList = this.$donationProviders;
                    InterfaceC463880I0x interfaceC463880I0x = this.$trigger;
                    this.label = 1;
                    obj = donationCenterForServer.LIZJ(copyOnWriteArrayList, interfaceC463880I0x, coroutineScope, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        Pair pair = (Pair) obj;
        HashMap map = (HashMap) pair.getFirst();
        boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        DonationCenterForServer.LIZ.getClass();
        long j = DonationCenterForServer.LIZIZ().getLong(DonationCenterForServer.LJ, -1L);
        long j2 = DonationCenterForServer.LIZIZ().getLong(DonationCenterForServer.LJI, -1L) * 1000;
        if (!zBooleanValue && j > 0 && j2 > 0 && System.currentTimeMillis() < j + j2) {
            return Unit.INSTANCE;
        }
        long j3 = DonationCenterForServer.LIZIZ().getLong(DonationCenterForServer.LJFF, 0L);
        if (!zBooleanValue && j3 > 0 && System.currentTimeMillis() < j3) {
            return Unit.INSTANCE;
        }
        if (((Boolean) XiaoyiDonationRuleOptimExperiment.LIZ.getValue()).booleanValue()) {
            CopyOnWriteArrayList<C0LTI> copyOnWriteArrayList2 = this.$donationProviders;
            InterfaceC463880I0x interfaceC463880I0x2 = this.$trigger;
            InterfaceC20029413Ij interfaceC20029413Ij = this.$donationService;
            if (DonationCenterForServer.LIZ(copyOnWriteArrayList2, interfaceC463880I0x2, map, zBooleanValue, interfaceC20029413Ij, true)) {
                DonationCenterForServer.LIZ(copyOnWriteArrayList2, interfaceC463880I0x2, map, zBooleanValue, interfaceC20029413Ij, false);
            }
        } else {
            Boxing.boxBoolean(DonationCenterForServer.LIZ(this.$donationProviders, this.$trigger, map, zBooleanValue, this.$donationService, false));
        }
        return Unit.INSTANCE;
    }
}
