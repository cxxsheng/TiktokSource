package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.C844950WyY;
import X.C844960WyZ;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OpenCategory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS957S0100000_20;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter$initComponent$3$1$4", f = "SwitchLessonListFragmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchLessonListFragmentPresenter$initComponent$3$1$4 extends SuspendLambda implements Function2<OpenCategory, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchLessonListFragmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchLessonListFragmentPresenter$initComponent$3$1$4(SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter, Continuation<? super SwitchLessonListFragmentPresenter$initComponent$3$1$4> continuation) {
        super(2, continuation);
        this.this$0 = switchLessonListFragmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchLessonListFragmentPresenter$initComponent$3$1$4 switchLessonListFragmentPresenter$initComponent$3$1$4 = new SwitchLessonListFragmentPresenter$initComponent$3$1$4(this.this$0, continuation);
        switchLessonListFragmentPresenter$initComponent$3$1$4.L$0 = obj;
        return switchLessonListFragmentPresenter$initComponent$3$1$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OpenCategory openCategory, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(openCategory, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C844950WyY c844950WyYW0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OpenCategory openCategory = (OpenCategory) this.L$0;
            if (!openCategory.getPrepared()) {
                if (openCategory.getOpen()) {
                    SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter = this.this$0;
                    switchLessonListFragmentPresenter.getClass();
                    c844950WyYW0 = C844960WyZ.LIZ(LessonListSourceType.ONLY_CATEGORY, false, null, null, 1, switchLessonListFragmentPresenter.p, switchLessonListFragmentPresenter.q);
                } else {
                    c844950WyYW0 = this.this$0.w0();
                }
                SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter2 = this.this$0;
                if (!switchLessonListFragmentPresenter2.p.getInFullScreen() && switchLessonListFragmentPresenter2.o != LessonListSourceType.ONLY_LESSON) {
                    if (!openCategory.getOpen()) {
                        Fragment fragmentFindFragmentByTag = this.this$0.f7630m.getChildFragmentManager().findFragmentByTag("portrait_half_screen_category");
                        if (fragmentFindFragmentByTag != null) {
                            this.this$0.x0(new ALambdaS957S0100000_20(fragmentFindFragmentByTag, 6));
                        }
                    } else {
                        this.this$0.x0(new ALambdaS957S0100000_20(c844950WyYW0, 7));
                    }
                } else {
                    this.this$0.x0(new ALambdaS957S0100000_20(c844950WyYW0, 8));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
