package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.C1393290mFg;
import X.InterfaceC1393930mGi;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource$loadPanelDataFromLocal$1", f = "PrimaryPanelBeautySource.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class PrimaryPanelBeautySource$loadPanelDataFromLocal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PrimaryPanelBeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryPanelBeautySource$loadPanelDataFromLocal$1(PrimaryPanelBeautySource primaryPanelBeautySource, Continuation<? super PrimaryPanelBeautySource$loadPanelDataFromLocal$1> continuation) {
        super(2, continuation);
        this.this$0 = primaryPanelBeautySource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrimaryPanelBeautySource$loadPanelDataFromLocal$1(this.this$0, continuation);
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
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PrimaryPanelBeautySource$loadPanelDataFromLocal$1$localData$1(this.this$0, null), 2, null);
            this.label = 1;
            obj = deferredAsync$default.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<BeautyCategory> list = (List) obj;
        if (list != null) {
            PrimaryPanelBeautySource primaryPanelBeautySource = this.this$0;
            primaryPanelBeautySource.LJJLL(list);
            primaryPanelBeautySource.LJIJJ = false;
        } else {
            PrimaryPanelBeautySource primaryPanelBeautySource2 = this.this$0;
            InterfaceC1393930mGi interfaceC1393930mGi = primaryPanelBeautySource2.LIZIZ.getDataConfig().LIZ;
            if (interfaceC1393930mGi != null) {
                C1393290mFg c1393290mFg = primaryPanelBeautySource2.LJIJI;
                BeautyFilterConfig beautyFilterConfig = primaryPanelBeautySource2.LIZIZ;
                c1393290mFg.getClass();
                primaryPanelBeautySource2.LJJLL(C1393290mFg.LIZ(interfaceC1393930mGi, beautyFilterConfig));
                primaryPanelBeautySource2.LJIJJ = true;
            }
        }
        return Unit.INSTANCE;
    }
}
