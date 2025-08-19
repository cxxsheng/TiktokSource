package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.service;

import X.C23611096w;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.service.TabLandGuideServiceImpl$checkFrequencyControl$1", f = "TabLandGuideServiceImpl.kt", i = {0, 0, 1, 1, 2, 4, 4, 5, 5, 6, 6, 7}, l = {57, 57, 58, 58, BaseNotice.CREATOR, BaseNotice.CREATOR, BaseNotice.CREATOR, 64, 64}, m = "invokeSuspend", n = {"meetGlobalCondition", "meetBizCondition", "meetGlobalCondition", "meetBizCondition", "meetBizCondition", "meetGlobalCondition", "meetBizCondition", "meetGlobalCondition", "meetBizCondition", "meetGlobalCondition", "meetBizCondition", "meetBizCondition"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0"})
/* loaded from: classes45.dex */
public final class TabLandGuideServiceImpl$checkFrequencyControl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, Boolean, Unit> $callback;
    public final /* synthetic */ C23611096w $data;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TabLandGuideServiceImpl$checkFrequencyControl$1(Function2<? super Boolean, ? super Boolean, Unit> function2, C23611096w c23611096w, Continuation<? super TabLandGuideServiceImpl$checkFrequencyControl$1> continuation) {
        super(2, continuation);
        this.$callback = function2;
        this.$data = c23611096w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TabLandGuideServiceImpl$checkFrequencyControl$1 tabLandGuideServiceImpl$checkFrequencyControl$1 = new TabLandGuideServiceImpl$checkFrequencyControl$1(this.$callback, this.$data, continuation);
        tabLandGuideServiceImpl$checkFrequencyControl$1.L$0 = obj;
        return tabLandGuideServiceImpl$checkFrequencyControl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0165 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.service.TabLandGuideServiceImpl$checkFrequencyControl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
