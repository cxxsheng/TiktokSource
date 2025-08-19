package com.ss.android.ugc.aweme.aigc.net.server;

import X.C0GGG;
import X.C419220GPd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.aweme.AwemeCreationAggregateApiApi;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AICreationQueueTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiGenerationTaskQueryScene;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.server.AigcGenerationQueryServerImpl$queryTaskInfo$1", f = "AigcGenerationQueryServerImpl.kt", i = {}, l = {91, 99, 103}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AigcGenerationQueryServerImpl$queryTaskInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationShortId;
    public final /* synthetic */ Function1<Throwable, Unit> $onError;
    public final /* synthetic */ Function1<AICreationQueueTaskResponse, Unit> $onSuccess;
    public final /* synthetic */ AiGenerationTaskQueryScene $queryScene;
    public final /* synthetic */ String $querySource;
    public final /* synthetic */ String $serverMsgId;
    public final /* synthetic */ List<C0GGG> $taskQuery;
    public final /* synthetic */ Boolean $useNew;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AigcGenerationQueryServerImpl$queryTaskInfo$1(List<C0GGG> list, String str, Boolean bool, AiGenerationTaskQueryScene aiGenerationTaskQueryScene, String str2, String str3, Function1<? super AICreationQueueTaskResponse, Unit> function1, Function1<? super Throwable, Unit> function12, Continuation<? super AigcGenerationQueryServerImpl$queryTaskInfo$1> continuation) {
        super(2, continuation);
        this.$taskQuery = list;
        this.$querySource = str;
        this.$useNew = bool;
        this.$queryScene = aiGenerationTaskQueryScene;
        this.$conversationShortId = str2;
        this.$serverMsgId = str3;
        this.$onSuccess = function1;
        this.$onError = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcGenerationQueryServerImpl$queryTaskInfo$1(this.$taskQuery, this.$querySource, this.$useNew, this.$queryScene, this.$conversationShortId, this.$serverMsgId, this.$onSuccess, this.$onError, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.server.AigcGenerationQueryServerImpl$queryTaskInfo$1$1", f = "AigcGenerationQueryServerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aigc.net.server.AigcGenerationQueryServerImpl$queryTaskInfo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<AICreationQueueTaskResponse, Unit> $onSuccess;
        public final /* synthetic */ AICreationQueueTaskResponse $response;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super AICreationQueueTaskResponse, Unit> function1, AICreationQueueTaskResponse aICreationQueueTaskResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onSuccess = function1;
            this.$response = aICreationQueueTaskResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$onSuccess, this.$response, continuation);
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
                this.$onSuccess.invoke(this.$response);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.server.AigcGenerationQueryServerImpl$queryTaskInfo$1$2", f = "AigcGenerationQueryServerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aigc.net.server.AigcGenerationQueryServerImpl$queryTaskInfo$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Exception $e;
        public final /* synthetic */ Function1<Throwable, Unit> $onError;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super Throwable, Unit> function1, Exception exc, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onError = function1;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onError, this.$e, continuation);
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
                this.$onError.invoke(this.$e);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.ne.ser4.AigcGenerationQueryServerImpl$queryTaskInfo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onError, e, null);
            this.label = 3;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            List<C0GGG> list = this.$taskQuery;
            String str = this.$querySource;
            Boolean bool = this.$useNew;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            C419220GPd c419220GPd = new C419220GPd(list, str, zBooleanValue, this.$queryScene, this.$conversationShortId, this.$serverMsgId);
            this.label = 1;
            obj = AwemeCreationAggregateApiApi.LIZ(c419220GPd, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main2 = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onSuccess, (AICreationQueueTaskResponse) obj, null);
        this.label = 2;
        if (BuildersKt.withContext(main2, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
