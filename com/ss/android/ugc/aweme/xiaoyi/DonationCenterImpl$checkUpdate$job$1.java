package com.ss.android.ugc.aweme.xiaoyi;

import X.C0LTI;
import X.InterfaceC463880I0x;
import com.GlobalProxyLancet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$checkUpdate$job$1", f = "DonationCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DonationCenterImpl$checkUpdate$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.BooleanRef $hasUpdate;
    public final /* synthetic */ ConcurrentHashMap<C0LTI, Boolean> $map;
    public final /* synthetic */ InterfaceC463880I0x $trigger;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DonationCenterImpl$checkUpdate$job$1(InterfaceC463880I0x interfaceC463880I0x, ConcurrentHashMap<C0LTI, Boolean> concurrentHashMap, Ref.BooleanRef booleanRef, Continuation<? super DonationCenterImpl$checkUpdate$job$1> continuation) {
        super(2, continuation);
        this.$trigger = interfaceC463880I0x;
        this.$map = concurrentHashMap;
        this.$hasUpdate = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DonationCenterImpl$checkUpdate$job$1 donationCenterImpl$checkUpdate$job$1 = new DonationCenterImpl$checkUpdate$job$1(this.$trigger, this.$map, this.$hasUpdate, continuation);
        donationCenterImpl$checkUpdate$job$1.L$0 = obj;
        return donationCenterImpl$checkUpdate$job$1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CopyOnWriteArrayList<C0LTI> copyOnWriteArrayList = DonationCenterImpl.e;
            InterfaceC463880I0x interfaceC463880I0x = this.$trigger;
            ConcurrentHashMap<C0LTI, Boolean> concurrentHashMap = this.$map;
            Ref.BooleanRef booleanRef = this.$hasUpdate;
            Iterator<C0LTI> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DonationCenterImpl$checkUpdate$job$1$1$1(it.next(), interfaceC463880I0x, concurrentHashMap, booleanRef, null), 2, null).start();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
