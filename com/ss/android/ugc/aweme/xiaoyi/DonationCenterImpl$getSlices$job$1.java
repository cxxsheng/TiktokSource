package com.ss.android.ugc.aweme.xiaoyi;

import X.C0LTI;
import X.C20030613Iv;
import X.InterfaceC463880I0x;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xiaoyi.experiment.LastDonationClearAB;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$getSlices$job$1", f = "DonationCenter.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DonationCenterImpl$getSlices$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isTodayLast;
    public final /* synthetic */ Map<C0LTI, Boolean> $map;
    public final /* synthetic */ ConcurrentHashSet<C20030613Iv> $slices;
    public final /* synthetic */ InterfaceC463880I0x $trigger;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DonationCenterImpl$getSlices$job$1(Map<C0LTI, Boolean> map, boolean z, InterfaceC463880I0x interfaceC463880I0x, ConcurrentHashSet<C20030613Iv> concurrentHashSet, Continuation<? super DonationCenterImpl$getSlices$job$1> continuation) {
        super(2, continuation);
        this.$map = map;
        this.$isTodayLast = z;
        this.$trigger = interfaceC463880I0x;
        this.$slices = concurrentHashSet;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonationCenterImpl$getSlices$job$1(this.$map, this.$isTodayLast, this.$trigger, this.$slices, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        InterfaceC463880I0x interfaceC463880I0x;
        ConcurrentHashSet<C20030613Iv> concurrentHashSet;
        Iterator<Map.Entry<C0LTI, Boolean>> it;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                z = this.Z$0;
                it = (Iterator) this.L$2;
                concurrentHashSet = (ConcurrentHashSet) this.L$1;
                interfaceC463880I0x = (InterfaceC463880I0x) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Map<C0LTI, Boolean> map = this.$map;
            z = this.$isTodayLast;
            interfaceC463880I0x = this.$trigger;
            concurrentHashSet = this.$slices;
            it = map.entrySet().iterator();
        }
        while (it.hasNext()) {
            Map.Entry<C0LTI, Boolean> next = it.next();
            Lazy lazy = DonationInfoStore.LIZ;
            FeatureType featureType = next.getKey().LIZLLL();
            Intrinsics.checkNotNullParameter(featureType, "featureType");
            Keva kevaLIZ = DonationInfoStore.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(featureType.getTypeKey());
            sb.append("_count_date");
            if (kevaLIZ.getLong(StringBuilderCache.release(sb), 0L) >= DonationInfoStore.LIZJ()) {
                Keva kevaLIZ2 = DonationInfoStore.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(featureType.getTypeKey());
                sb2.append("_count");
                if (kevaLIZ2.getInt(StringBuilderCache.release(sb2), 0) >= 3) {
                    continue;
                }
            }
            if (((Boolean) LastDonationClearAB.LIZ.getValue()).booleanValue() || !z || !next.getValue().booleanValue()) {
                if (next.getValue().booleanValue()) {
                    CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                    DonationCenterImpl$getSlices$job$1$1$1 donationCenterImpl$getSlices$job$1$1$1 = new DonationCenterImpl$getSlices$job$1$1$1(next, interfaceC463880I0x, concurrentHashSet, null);
                    this.L$0 = interfaceC463880I0x;
                    this.L$1 = concurrentHashSet;
                    this.L$2 = it;
                    this.Z$0 = z;
                    this.label = 1;
                    if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, donationCenterImpl$getSlices$job$1$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(next.getKey().LIZLLL());
                    sb3.append(" skipped because it is set to false");
                    StringBuilderCache.release(sb3);
                    Boxing.boxInt(0);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
