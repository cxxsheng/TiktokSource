package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page;

import X.C844060Wx7;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomLessonListPageFragment;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OpenLessonPage;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.SwitchLessonPageFragmentPresenter$initComponent$1$3", f = "SwitchLessonPageFragmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchLessonPageFragmentPresenter$initComponent$1$3 extends SuspendLambda implements Function2<OpenLessonPage, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchLessonPageFragmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchLessonPageFragmentPresenter$initComponent$1$3(SwitchLessonPageFragmentPresenter switchLessonPageFragmentPresenter, Continuation<? super SwitchLessonPageFragmentPresenter$initComponent$1$3> continuation) {
        super(2, continuation);
        this.this$0 = switchLessonPageFragmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchLessonPageFragmentPresenter$initComponent$1$3 switchLessonPageFragmentPresenter$initComponent$1$3 = new SwitchLessonPageFragmentPresenter$initComponent$1$3(this.this$0, continuation);
        switchLessonPageFragmentPresenter$initComponent$1$3.L$0 = obj;
        return switchLessonPageFragmentPresenter$initComponent$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OpenLessonPage openLessonPage, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(openLessonPage, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OpenLessonPage openLessonPage = (OpenLessonPage) this.L$0;
            if (openLessonPage.getOpen()) {
                C844060Wx7 c844060Wx7 = ClassroomLessonListPageFragment.Companion;
                OrientationType orientationType = openLessonPage.getFromOrientation();
                Course courseW = this.this$0.W();
                if (courseW != null) {
                    numBoxInt = Boxing.boxInt(courseW.getCourseType());
                } else {
                    numBoxInt = null;
                }
                c844060Wx7.getClass();
                Intrinsics.checkNotNullParameter(orientationType, "orientationType");
                ClassroomLessonListPageFragment classroomLessonListPageFragment = new ClassroomLessonListPageFragment();
                classroomLessonListPageFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("orientation_type", Integer.valueOf(orientationType.getValue())), TuplesKt.to("course_type", numBoxInt)));
                classroomLessonListPageFragment.show(this.this$0.b0(), "ClassroomLessonListPageFragment");
            } else {
                List<Fragment> fragments = this.this$0.b0().getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                for (Fragment fragment : fragments) {
                    if (fragment instanceof ClassroomLessonListPageFragment) {
                        ClassroomLessonListPageFragment classroomLessonListPageFragment2 = (ClassroomLessonListPageFragment) fragment;
                        if (classroomLessonListPageFragment2.isAdded()) {
                            if (openLessonPage.getAnimator()) {
                                classroomLessonListPageFragment2.dismiss();
                            } else {
                                classroomLessonListPageFragment2.dismissWithoutAnimation();
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
