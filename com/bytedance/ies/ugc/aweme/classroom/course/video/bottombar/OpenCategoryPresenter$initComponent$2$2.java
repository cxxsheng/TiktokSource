package com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar;

import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar.OpenCategoryPresenter$initComponent$2$2", f = "OpenCategoryPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class OpenCategoryPresenter$initComponent$2$2 extends SuspendLambda implements Function2<Course, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View $entrance;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenCategoryPresenter$initComponent$2$2(View view, Continuation<? super OpenCategoryPresenter$initComponent$2$2> continuation) {
        super(2, continuation);
        this.$entrance = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenCategoryPresenter$initComponent$2$2 openCategoryPresenter$initComponent$2$2 = new OpenCategoryPresenter$initComponent$2$2(this.$entrance, continuation);
        openCategoryPresenter$initComponent$2$2.L$0 = obj;
        return openCategoryPresenter$initComponent$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Course course, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(course, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long presetLessonNum;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Course course = (Course) this.L$0;
            Long lessonNum = course.getLessonNum();
            if ((lessonNum != null && lessonNum.longValue() == 0) || ((presetLessonNum = course.getPresetLessonNum()) != null && presetLessonNum.longValue() == 0)) {
                View view = this.$entrance;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
            } else {
                View view2 = this.$entrance;
                if (view2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
