package com.bytedance.ies.ugc.aweme.classroom.datasource;

import X.AbstractC844610Wy0;
import com.bytedance.ies.ugc.aweme.classroom.bean.CourseResponse;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel$requestCourseInfo$2", f = "ClassroomCourseInfoViewModel.kt", i = {1, 1}, l = {82, 85}, m = "invokeSuspend", n = {"requestResult", "response"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class ClassroomCourseInfoViewModel$requestCourseInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC844610Wy0>, Object> {
    public final /* synthetic */ long $courseId;
    public final /* synthetic */ ClassroomMonitor$Value$CourseType $courseType;
    public final /* synthetic */ boolean $retry;
    public final /* synthetic */ String $sourcePage;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ClassroomCourseInfoViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomCourseInfoViewModel$requestCourseInfo$2(ClassroomCourseInfoViewModel classroomCourseInfoViewModel, long j, boolean z, ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseType, String str, Continuation<? super ClassroomCourseInfoViewModel$requestCourseInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = classroomCourseInfoViewModel;
        this.$courseId = j;
        this.$retry = z;
        this.$courseType = classroomMonitor$Value$CourseType;
        this.$sourcePage = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClassroomCourseInfoViewModel$requestCourseInfo$2(this.this$0, this.$courseId, this.$retry, this.$courseType, this.$sourcePage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC844610Wy0> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel$requestCourseInfo$2$1", f = "ClassroomCourseInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel$requestCourseInfo$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CourseResponse $response;
        public int label;
        public final /* synthetic */ ClassroomCourseInfoViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ClassroomCourseInfoViewModel classroomCourseInfoViewModel, CourseResponse courseResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = classroomCourseInfoViewModel;
            this.$response = courseResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$response, continuation);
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
                this.this$0.b.setValue(this.$response);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws org.json.JSONException {
        /*
            r13 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r6 = 2
            r1 = 1
            r3 = 0
            if (r0 == 0) goto L35
            if (r0 == r1) goto L4d
            if (r0 != r6) goto L6d
            java.lang.Object r7 = r13.L$1
            com.bytedance.ies.ugc.aweme.classroom.bean.CourseResponse r7 = (com.bytedance.ies.ugc.aweme.classroom.bean.CourseResponse) r7
            java.lang.Object r4 = r13.L$0
            kotlin.ResultKt.throwOnFailure(r14)
        L18:
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel r0 = r13.this$0
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.ies.ugc.aweme.classroom.bean.Course> r1 = r0.c
            if (r7 == 0) goto L33
            com.bytedance.ies.ugc.aweme.classroom.bean.Course r0 = r7.getCourse()
        L22:
            r1.postValue(r0)
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel r0 = r13.this$0
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r0 = r0.d
            if (r7 == 0) goto L2f
            java.lang.String r3 = r7.getEpClassSchema()
        L2f:
            r0.postValue(r3)
            return r4
        L33:
            r0 = r3
            goto L22
        L35:
            kotlin.ResultKt.throwOnFailure(r14)
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel r0 = r13.this$0
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseDataSource r7 = r0.a
            long r8 = r13.$courseId
            boolean r10 = r13.$retry
            com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType r11 = r13.$courseType
            java.lang.String r12 = r13.$sourcePage
            r13.label = r1
            java.lang.Object r14 = r7.LIZIZ(r8, r10, r11, r12, r13)
            if (r14 != r5) goto L50
            return r5
        L4d:
            kotlin.ResultKt.throwOnFailure(r14)
        L50:
            r4 = r14
            X.0Wy0 r4 = (X.AbstractC844610Wy0) r4
            com.bytedance.ies.ugc.aweme.classroom.bean.CourseResponse r7 = r4.LIZ
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel$requestCourseInfo$2$1 r1 = new com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel$requestCourseInfo$2$1
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel r0 = r13.this$0
            r1.<init>(r0, r7, r3)
            r13.L$0 = r4
            r13.L$1 = r7
            r13.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r13)
            if (r0 != r5) goto L18
            return r5
        L6d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel$requestCourseInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
