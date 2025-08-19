package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.C973380bKP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$tryPreloadBoundField$1", f = "NearbyC2RefreshComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshComponent$tryPreloadBoundField$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyC2HomepageRequestViewModel $vm;
    public int label;
    public final /* synthetic */ NearbyC2RefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2RefreshComponent$tryPreloadBoundField$1(NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel, NearbyC2RefreshComponent nearbyC2RefreshComponent, Continuation<? super NearbyC2RefreshComponent$tryPreloadBoundField$1> continuation) {
        super(2, continuation);
        this.$vm = nearbyC2HomepageRequestViewModel;
        this.this$0 = nearbyC2RefreshComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2RefreshComponent$tryPreloadBoundField$1(this.$vm, this.this$0, continuation);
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
            NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = this.$vm;
            NearbyC2RefreshComponent nearbyC2RefreshComponent = this.this$0;
            try {
                nearbyC2HomepageRequestViewModel.fl1().LIZLLL();
                GrouponHomePageRepository grouponHomePageRepository = (GrouponHomePageRepository) nearbyC2RefreshComponent.j.getValue();
                if (grouponHomePageRepository != null) {
                    grouponHomePageRepository.LIZLLL();
                }
                C973380bKP.LIZ();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$tryPreloadBoundField$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
