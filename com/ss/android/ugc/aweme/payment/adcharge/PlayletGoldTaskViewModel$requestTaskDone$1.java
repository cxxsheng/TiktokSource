package com.ss.android.ugc.aweme.payment.adcharge;

import X.C094Z;
import X.C0GGN;
import X.C1137030faM;
import X.C1140280ffb;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.request.GoldTaskDoneFailException;
import com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskRequest;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel$requestTaskDone$1", f = "PlayletGoldTaskViewModel.kt", i = {}, l = {76, 83}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PlayletGoldTaskViewModel$requestTaskDone$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ PlayletGoldTaskViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletGoldTaskViewModel$requestTaskDone$1(PlayletGoldTaskViewModel playletGoldTaskViewModel, Context context, Continuation<? super PlayletGoldTaskViewModel$requestTaskDone$1> continuation) {
        super(2, continuation);
        this.this$0 = playletGoldTaskViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletGoldTaskViewModel$requestTaskDone$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        C1140280ffb value;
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
            Lazy lazy = PlayletGoldTaskRequest.LIZ;
            PlayletGoldTaskViewModel playletGoldTaskViewModel = this.this$0;
            String str2 = playletGoldTaskViewModel.e;
            String str3 = playletGoldTaskViewModel.f;
            int i2 = playletGoldTaskViewModel.d;
            C1140280ffb value2 = playletGoldTaskViewModel.a.getValue();
            Integer numBoxInt = null;
            if (value2 != null) {
                str = value2.LJI;
            } else {
                str = null;
            }
            MutableLiveData<C1140280ffb> mutableLiveData = this.this$0.a;
            if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null) {
                numBoxInt = Boxing.boxInt(value.LIZ);
            }
            this.label = 1;
            obj = PlayletGoldTaskRequest.LIZ(str2, i2, str3, str, numBoxInt);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final PlayletGoldTaskViewModel playletGoldTaskViewModel2 = this.this$0;
        final Context context = this.$context;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel$requestTaskDone$1.1

            @DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel$requestTaskDone$1$1$1", f = "PlayletGoldTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel$requestTaskDone$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes54.dex */
            public static final class C03381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ Context $context;
                public final /* synthetic */ Throwable $exception;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03381(Context context, Throwable th, Continuation<? super C03381> continuation) {
                    super(2, continuation);
                    this.$context = context;
                    this.$exception = th;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C03381(this.$context, this.$exception, continuation);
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
                        DuxToast.showText(this.$context, ((GoldTaskDoneFailException) this.$exception).getRes().LJFF);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                C1137030faM c1137030faM;
                C1140280ffb c1140280ffb;
                C1140280ffb c1140280ffb2;
                Result result = (Result) obj2;
                String str4 = null;
                if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                    Object objM1875unboximpl = result.m1875unboximpl();
                    if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                        objM1875unboximpl = null;
                    }
                    C0GGN c0ggn = (C0GGN) objM1875unboximpl;
                    MutableLiveData<C1137030faM> mutableLiveData2 = playletGoldTaskViewModel2.b;
                    if (c0ggn != null) {
                        c1137030faM = c0ggn.LIZIZ;
                    } else {
                        c1137030faM = null;
                    }
                    C094Z.LJFF(mutableLiveData2, c1137030faM);
                    MutableLiveData<C1140280ffb> mutableLiveData3 = playletGoldTaskViewModel2.a;
                    if (c0ggn != null) {
                        c1140280ffb = c0ggn.LIZ;
                    } else {
                        c1140280ffb = null;
                    }
                    C094Z.LJFF(mutableLiveData3, c1140280ffb);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("短剧激励金币任务完成上报 next reqUniqueId=");
                    if (c0ggn != null && (c1140280ffb2 = c0ggn.LIZ) != null) {
                        str4 = c1140280ffb2.LJI;
                    }
                    sb.append(str4);
                    ALog.i("PlayletGoldTaskViewModel", StringBuilderCache.release(sb));
                } else {
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(result.m1875unboximpl());
                    if ((thM1869exceptionOrNullimpl instanceof GoldTaskDoneFailException) && context != null) {
                        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C03381(context, thM1869exceptionOrNullimpl, null), continuation);
                        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objWithContext;
                        }
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.label = 2;
        if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
