package com.bytedance.ies.ugc.aweme.classroom.datasource;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse;
import com.bytedance.ies.ugc.aweme.classroom.api.JoinVipParams;
import com.bytedance.ies.ugc.aweme.classroom.bean.JoinVipImGroupResponse;
import kotlin.Lazy;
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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomVipServiceEntranceModel$joinVipGroup$1", f = "ClassroomVipServiceEntranceModel.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ClassroomVipServiceEntranceModel$joinVipGroup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $courseId;
    public final /* synthetic */ Function1<JoinVipImGroupResponse, Unit> $joinSuccess;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ClassroomVipServiceEntranceModel$joinVipGroup$1(long j, Function1<? super JoinVipImGroupResponse, Unit> function1, Continuation<? super ClassroomVipServiceEntranceModel$joinVipGroup$1> continuation) {
        super(2, continuation);
        this.$courseId = j;
        this.$joinSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClassroomVipServiceEntranceModel$joinVipGroup$1(this.$courseId, this.$joinSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomVipServiceEntranceModel$joinVipGroup$1$1", f = "ClassroomVipServiceEntranceModel.kt", i = {}, l = {20, MotionEventCompat.AXIS_GAS}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomVipServiceEntranceModel$joinVipGroup$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $courseId;
        public final /* synthetic */ Function1<JoinVipImGroupResponse, Unit> $joinSuccess;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(long j, Function1<? super JoinVipImGroupResponse, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$courseId = j;
            this.$joinSuccess = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$courseId, this.$joinSuccess, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomVipServiceEntranceModel$joinVipGroup$1$1$1", f = "ClassroomVipServiceEntranceModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomVipServiceEntranceModel$joinVipGroup$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<JoinVipImGroupResponse, Unit> $joinSuccess;
            public final /* synthetic */ ClassroomApiResponse<JoinVipImGroupResponse> $joinVipImGroup;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00881(Function1<? super JoinVipImGroupResponse, Unit> function1, ClassroomApiResponse<JoinVipImGroupResponse> classroomApiResponse, Continuation<? super C00881> continuation) {
                super(2, continuation);
                this.$joinSuccess = function1;
                this.$joinVipImGroup = classroomApiResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00881(this.$joinSuccess, this.$joinVipImGroup, continuation);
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
                    this.$joinSuccess.invoke(this.$joinVipImGroup.getData());
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
                Lazy lazy = ClassroomApi.LIZ;
                long j = this.$courseId;
                this.label = 1;
                ClassroomApi.RealApi realApiLIZIZ = ClassroomApi.LIZIZ();
                JoinVipParams joinVipParams = new JoinVipParams();
                joinVipParams.courseId(j);
                obj = realApiLIZIZ.joinVipImGroup(joinVipParams, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ClassroomApiResponse classroomApiResponse = (ClassroomApiResponse) obj;
            if (classroomApiResponse.getData() != null) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C00881 c00881 = new C00881(this.$joinSuccess, classroomApiResponse, null);
                this.label = 2;
                if (BuildersKt.withContext(main, c00881, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$courseId, this.$joinSuccess, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
