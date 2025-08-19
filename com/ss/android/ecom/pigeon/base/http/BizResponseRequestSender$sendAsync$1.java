package com.ss.android.ecom.pigeon.base.http;

import X.C1099700ec9;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpRequest;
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
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.base.http.BizResponseRequestSender$sendAsync$1", f = "BizResponseRequestSender.kt", i = {}, l = {32, MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class BizResponseRequestSender$sendAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IOperationCallback<BizResponse> $callback;
    public final /* synthetic */ String $path;
    public final /* synthetic */ PigeonHttpRequest $request;
    public int label;
    public final /* synthetic */ BizResponseRequestSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BizResponseRequestSender$sendAsync$1(PigeonHttpRequest pigeonHttpRequest, BizResponseRequestSender bizResponseRequestSender, String str, IOperationCallback<? super BizResponse> iOperationCallback, Continuation<? super BizResponseRequestSender$sendAsync$1> continuation) {
        super(2, continuation);
        this.$request = pigeonHttpRequest;
        this.this$0 = bizResponseRequestSender;
        this.$path = str;
        this.$callback = iOperationCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BizResponseRequestSender$sendAsync$1(this.$request, this.this$0, this.$path, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.base.http.BizResponseRequestSender$sendAsync$1$1", f = "BizResponseRequestSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.base.http.BizResponseRequestSender$sendAsync$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IOperationCallback<BizResponse> $callback;
        public final /* synthetic */ C1099700ec9<BizResponse> $container;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(IOperationCallback<? super BizResponse> iOperationCallback, C1099700ec9<BizResponse> c1099700ec9, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = iOperationCallback;
            this.$container = c1099700ec9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$container, continuation);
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
                this.$callback.onSuccess(this.$container.LIZJ);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.base.http.BizResponseRequestSender$sendAsync$1$2", f = "BizResponseRequestSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.base.http.BizResponseRequestSender$sendAsync$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IOperationCallback<BizResponse> $callback;
        public final /* synthetic */ C1099700ec9<BizResponse> $container;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(IOperationCallback<? super BizResponse> iOperationCallback, C1099700ec9<BizResponse> c1099700ec9, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = iOperationCallback;
            this.$container = c1099700ec9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, this.$container, continuation);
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
                IOperationCallback<BizResponse> iOperationCallback = this.$callback;
                PigeonError pigeonErrorLIZIZ = this.$container.LIZIZ();
                if (pigeonErrorLIZIZ == null) {
                    pigeonErrorLIZIZ = new PigeonError(10500);
                }
                iOperationCallback.onFail(pigeonErrorLIZIZ);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onExecute, request dispatched. ");
            sb.append(this.$request);
            PigeonLogger.dd("BizResponseRequestSender#sendAsync", StringBuilderCache.release(sb));
            C1099700ec9<BizResponse> c1099700ec9LIZLLL = this.this$0.LIZLLL(this.$path, this.$request);
            if (c1099700ec9LIZLLL.LIZJ != null) {
                CoroutineDispatcher main = PigeonDispatchers.INSTANCE.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$callback, c1099700ec9LIZLLL, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                CoroutineDispatcher main2 = PigeonDispatchers.INSTANCE.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callback, c1099700ec9LIZLLL, null);
                this.label = 2;
                if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
