package com.ss.android.ugc.aweme.topic.base;

import X.C898510Z6o;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.topic.base.BaseTopicViewModel$sendRequest$1", f = "BaseTopicViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class BaseTopicViewModel$sendRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Continuation<? super C898510Z6o>, Object> $request;
    public int label;
    public final /* synthetic */ BaseTopicViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseTopicViewModel$sendRequest$1(Function1<? super Continuation<? super C898510Z6o>, ? extends Object> function1, BaseTopicViewModel baseTopicViewModel, Continuation<? super BaseTopicViewModel$sendRequest$1> continuation) {
        super(2, continuation);
        this.$request = function1;
        this.this$0 = baseTopicViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseTopicViewModel$sendRequest$1(this.$request, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super C898510Z6o>, Object> function1 = this.$request;
                    this.label = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                C898510Z6o c898510Z6o = (C898510Z6o) obj;
                if (c898510Z6o == null) {
                    this.this$0.Yk1().setValue(LoadState.EMPTY);
                } else {
                    Integer statusCode = c898510Z6o.getStatusCode();
                    if (statusCode != null && statusCode.intValue() == 0) {
                        this.this$0.Yk1().setValue(LoadState.SUCCESS);
                    } else {
                        BaseTopicViewModel baseTopicViewModel = this.this$0;
                        Integer statusCode2 = c898510Z6o.getStatusCode();
                        if (statusCode2 != null) {
                            iIntValue = statusCode2.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        ApiServerException apiServerException = new ApiServerException(iIntValue);
                        baseTopicViewModel.getClass();
                        baseTopicViewModel.Yk1().setValue(LoadState.ERROR);
                        ((MutableLiveData) baseTopicViewModel.e.getValue()).setValue(apiServerException);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ba.BaseTopicViewModel$sendRequest$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                BaseTopicViewModel baseTopicViewModel2 = this.this$0;
                baseTopicViewModel2.getClass();
                baseTopicViewModel2.Yk1().setValue(LoadState.ERROR);
                ((MutableLiveData) baseTopicViewModel2.e.getValue()).setValue(e);
            }
            this.this$0.Zk1();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.Zk1();
            throw th;
        }
    }
}
