package com.bytedance.ies.ugc.aweme.classroom.outline;

import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$6$1", f = "ClassroomOutlineFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomOutlineFragment$initObserver$6$1 extends SuspendLambda implements Function2<OutlineLoadState, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ClassroomOutlineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomOutlineFragment$initObserver$6$1(ClassroomOutlineFragment classroomOutlineFragment, Continuation<? super ClassroomOutlineFragment$initObserver$6$1> continuation) {
        super(2, continuation);
        this.this$0 = classroomOutlineFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClassroomOutlineFragment$initObserver$6$1 classroomOutlineFragment$initObserver$6$1 = new ClassroomOutlineFragment$initObserver$6$1(this.this$0, continuation);
        classroomOutlineFragment$initObserver$6$1.L$0 = obj;
        return classroomOutlineFragment$initObserver$6$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OutlineLoadState outlineLoadState, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(outlineLoadState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View viewBV;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OutlineLoadState outlineLoadState = (OutlineLoadState) this.L$0;
            ClassroomOutlineFragment classroomOutlineFragment = this.this$0;
            classroomOutlineFragment.getClass();
            LoadState loadState = outlineLoadState.getCourseAndLessonLoadState().LIZ;
            LoadState loadState2 = LoadState.Error;
            if (loadState == loadState2 && outlineLoadState.getRecommendListLoadState() == loadState2) {
                View viewBV2 = classroomOutlineFragment.BV();
                if (viewBV2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewBV2);
                }
            } else {
                View viewBV3 = classroomOutlineFragment.BV();
                if (viewBV3 != null && viewBV3.getVisibility() == 0 && (viewBV = classroomOutlineFragment.BV()) != null) {
                    ViewExtensionsKt.makeGone(viewBV);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
