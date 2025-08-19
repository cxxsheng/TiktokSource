package com.ss.android.ugc.aweme.payment.adcharge.bottomaction;

import X.C1691750u14;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil;
import com.ss.android.ugc.aweme.payment.request.CustomizedFreeStrategyRequest;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.HashSet;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$unlockAndEnterPlaylet$1$1", f = "NewIAAClickFreeUtil.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class NewIAAClickFreeUtil$unlockAndEnterPlaylet$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1691750u14 $chargeVM;
    public final /* synthetic */ String $fromEntry;
    public final /* synthetic */ Aweme $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewIAAClickFreeUtil$unlockAndEnterPlaylet$1$1(Aweme aweme, String str, C1691750u14 c1691750u14, Continuation<? super NewIAAClickFreeUtil$unlockAndEnterPlaylet$1$1> continuation) {
        super(2, continuation);
        this.$it = aweme;
        this.$fromEntry = str;
        this.$chargeVM = c1691750u14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewIAAClickFreeUtil$unlockAndEnterPlaylet$1$1(this.$it, this.$fromEntry, this.$chargeVM, continuation);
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$it, this.$fromEntry, this.$chargeVM, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$unlockAndEnterPlaylet$1$1$1", f = "NewIAAClickFreeUtil.kt", i = {}, l = {BaseNotice.CREATOR, IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$unlockAndEnterPlaylet$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1691750u14 $chargeVM;
        public final /* synthetic */ String $fromEntry;
        public final /* synthetic */ Aweme $it;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Aweme aweme, String str, C1691750u14 c1691750u14, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$it = aweme;
            this.$fromEntry = str;
            this.$chargeVM = c1691750u14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$it, this.$fromEntry, this.$chargeVM, continuation);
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
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                HashSet<String> hashSet = CustomizedFreeStrategyRequest.LIZ;
                Aweme aweme = this.$it;
                String str = this.$fromEntry;
                this.label = 1;
                obj = CustomizedFreeStrategyRequest.LIZ(aweme, str);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            final Flow flow = (Flow) obj;
            if (flow != null) {
                final Aweme aweme2 = this.$it;
                final C1691750u14 c1691750u14 = this.$chargeVM;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.08z9
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                        Object objLIZ = NewIAAClickFreeUtil.LIZ.LIZ(((Result) obj2).m1875unboximpl(), flow, aweme2, c1691750u14, 3, continuation);
                        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objLIZ;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 2;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
