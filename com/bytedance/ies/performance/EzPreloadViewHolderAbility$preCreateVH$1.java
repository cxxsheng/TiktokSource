package com.bytedance.ies.performance;

import X.C0X2M;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.performance.EzPreloadViewHolderAbility$preCreateVH$1", f = "EzPreloadViewHolderAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class EzPreloadViewHolderAbility$preCreateVH$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EzListAdapter<?, ?> $adapter;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EzPreloadViewHolderAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EzPreloadViewHolderAbility$preCreateVH$1(EzListAdapter<?, ?> ezListAdapter, EzPreloadViewHolderAbility ezPreloadViewHolderAbility, Continuation<? super EzPreloadViewHolderAbility$preCreateVH$1> continuation) {
        super(2, continuation);
        this.$adapter = ezListAdapter;
        this.this$0 = ezPreloadViewHolderAbility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EzPreloadViewHolderAbility$preCreateVH$1 ezPreloadViewHolderAbility$preCreateVH$1 = new EzPreloadViewHolderAbility$preCreateVH$1(this.$adapter, this.this$0, continuation);
        ezPreloadViewHolderAbility$preCreateVH$1.L$0 = obj;
        return ezPreloadViewHolderAbility$preCreateVH$1;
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
            EzListAdapter<?, ?> ezListAdapter = this.$adapter;
            EzPreloadViewHolderAbility ezPreloadViewHolderAbility = this.this$0;
            try {
                List list = CollectionsKt___CollectionsKt.toList(RangesKt___RangesKt.until(0, ((ArrayList) ezListAdapter.getTypePool().getRealPool().LIZ).size()));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    int i = ezPreloadViewHolderAbility.a;
                    for (int i2 = 0; i2 < i; i2++) {
                        EzViewHolder<Object> ezViewHolderCreateViewHolder = ezListAdapter.createViewHolder(ezPreloadViewHolderAbility.b, iIntValue);
                        Intrinsics.checkNotNullExpressionValue(ezViewHolderCreateViewHolder, "createViewHolder(...)");
                        ezPreloadViewHolderAbility.LLJJJJ(iIntValue, ezViewHolderCreateViewHolder);
                    }
                }
                C0X2M.LIZ("EzPreloadAbility" + ezPreloadViewHolderAbility.c, "viewTypes: " + list + ": preloadCount " + ezPreloadViewHolderAbility.a);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.pe.EzPreloadViewHolderAbility$preCreateVH$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
