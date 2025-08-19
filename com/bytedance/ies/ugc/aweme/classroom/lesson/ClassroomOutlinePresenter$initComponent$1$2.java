package com.bytedance.ies.ugc.aweme.classroom.lesson;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OpenLessonPage;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomOutlinePresenter$initComponent$1$2", f = "ClassroomOutlinePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomOutlinePresenter$initComponent$1$2 extends SuspendLambda implements Function2<OpenLessonPage, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ClassroomOutlinePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomOutlinePresenter$initComponent$1$2(ClassroomOutlinePresenter classroomOutlinePresenter, Continuation<? super ClassroomOutlinePresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = classroomOutlinePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClassroomOutlinePresenter$initComponent$1$2 classroomOutlinePresenter$initComponent$1$2 = new ClassroomOutlinePresenter$initComponent$1$2(this.this$0, continuation);
        classroomOutlinePresenter$initComponent$1$2.L$0 = obj;
        return classroomOutlinePresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OpenLessonPage openLessonPage, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(openLessonPage, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OpenLessonPage openLessonPage = (OpenLessonPage) this.L$0;
            OrientationType fromOrientation = openLessonPage.getFromOrientation();
            OrientationType orientationType = OrientationType.HALF_SCREEN;
            if (fromOrientation == orientationType) {
                if (openLessonPage.getOpen()) {
                    Fragment fragmentFindFragmentByTag = this.this$0.b0().findFragmentByTag("ClassroomOutlineFragment");
                    if (fragmentFindFragmentByTag != null) {
                        FragmentTransaction fragmentTransactionBeginTransaction = this.this$0.b0().beginTransaction();
                        fragmentTransactionBeginTransaction.setMaxLifecycle(fragmentFindFragmentByTag, Lifecycle.State.STARTED);
                        fragmentTransactionBeginTransaction.addToBackStack("ClassroomOutlineFragment_setMaxLifecycle");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                } else if (this.this$0.m0().hl1().getOrientationType() == orientationType) {
                    this.this$0.b0().popBackStack("ClassroomOutlineFragment_setMaxLifecycle", 1);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
