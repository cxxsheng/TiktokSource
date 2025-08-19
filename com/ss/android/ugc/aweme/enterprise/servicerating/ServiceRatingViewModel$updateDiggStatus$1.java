package com.ss.android.ugc.aweme.enterprise.servicerating;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingViewModel$updateDiggStatus$1", f = "ServiceRatingViewModel.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ServiceRatingViewModel$updateDiggStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $componentId;
    public final /* synthetic */ boolean $isDigged;
    public final /* synthetic */ ServiceRatingCommentInfo $serviceRatingInfo;
    public int label;
    public final /* synthetic */ ServiceRatingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceRatingViewModel$updateDiggStatus$1(boolean z, String str, ServiceRatingCommentInfo serviceRatingCommentInfo, ServiceRatingViewModel serviceRatingViewModel, Continuation<? super ServiceRatingViewModel$updateDiggStatus$1> continuation) {
        super(2, continuation);
        this.$isDigged = z;
        this.$componentId = str;
        this.$serviceRatingInfo = serviceRatingCommentInfo;
        this.this$0 = serviceRatingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceRatingViewModel$updateDiggStatus$1(this.$isDigged, this.$componentId, this.$serviceRatingInfo, this.this$0, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isDigged, this.$componentId, this.$serviceRatingInfo, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingViewModel$updateDiggStatus$1$1", f = "ServiceRatingViewModel.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingViewModel$updateDiggStatus$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $componentId;
        public final /* synthetic */ boolean $isDigged;
        public final /* synthetic */ ServiceRatingCommentInfo $serviceRatingInfo;
        public int label;
        public final /* synthetic */ ServiceRatingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, String str, ServiceRatingCommentInfo serviceRatingCommentInfo, ServiceRatingViewModel serviceRatingViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isDigged = z;
            this.$componentId = str;
            this.$serviceRatingInfo = serviceRatingCommentInfo;
            this.this$0 = serviceRatingViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$isDigged, this.$componentId, this.$serviceRatingInfo, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.$isDigged;
                    String str = this.$componentId;
                    ServiceRatingCommentInfo serviceRatingCommentInfo = this.$serviceRatingInfo;
                    ServiceRatingViewModel serviceRatingViewModel = this.this$0;
                    if (z) {
                        i = 1;
                    } else {
                        i = 3;
                    }
                    ServiceRatingDiggRequestBody serviceRatingDiggRequestBody = new ServiceRatingDiggRequestBody(i, str, serviceRatingCommentInfo.getCommentId());
                    ServiceRatingApi serviceRatingApi = (ServiceRatingApi) serviceRatingViewModel.a.getValue();
                    this.label = 1;
                    if (serviceRatingApi.updateDiggStatus(serviceRatingDiggRequestBody, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.ser8.ServiceRatingViewModel$updateDiggStatus$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }
}
