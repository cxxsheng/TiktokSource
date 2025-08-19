package com.bytedance.ies.ugc.aweme.classroom.lesson;

import X.C844950WyY;
import X.C844980Wyb;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OpenCategory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomLessonListFragment$closeWithAnimationWhenPrepared$1$2", f = "ClassroomLessonListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomLessonListFragment$closeWithAnimationWhenPrepared$1$2 extends SuspendLambda implements Function2<OpenCategory, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C844950WyY this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomLessonListFragment$closeWithAnimationWhenPrepared$1$2(C844950WyY c844950WyY, Continuation<? super ClassroomLessonListFragment$closeWithAnimationWhenPrepared$1$2> continuation) {
        super(2, continuation);
        this.this$0 = c844950WyY;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClassroomLessonListFragment$closeWithAnimationWhenPrepared$1$2 classroomLessonListFragment$closeWithAnimationWhenPrepared$1$2 = new ClassroomLessonListFragment$closeWithAnimationWhenPrepared$1$2(this.this$0, continuation);
        classroomLessonListFragment$closeWithAnimationWhenPrepared$1$2.L$0 = obj;
        return classroomLessonListFragment$closeWithAnimationWhenPrepared$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OpenCategory openCategory, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(openCategory, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View view;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OpenCategory openCategory = (OpenCategory) this.L$0;
            if (!openCategory.getOpen() && openCategory.getPrepared()) {
                final C844950WyY c844950WyY = this.this$0;
                c844950WyY.getClass();
                if (C844980Wyb.LIZ(c844950WyY.getOrientationType()) && c844950WyY.uV() == LessonListSourceType.ONLY_CATEGORY && (view = c844950WyY.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oqd)) != null) {
                    TimonTransmit.android_view_View_postOnAnimation(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0BQ1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(0.0f);
                            ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationY(-height);
                            final C844950WyY c844950WyY2 = c844950WyY;
                            viewPropertyAnimatorTranslationY.setListener(new AnimatorListenerAdapter() { // from class: X.0BQ0
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    ((ClassroomLessonOperationViewModel) c844950WyY2.d.getValue()).il1(c844950WyY2.getOrientationType(), false);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationStart(animation);
                                    View view2 = c844950WyY2.getView();
                                    if (view2 != null) {
                                        view2.setBackground(null);
                                    }
                                }
                            }).start();
                        }
                    });
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
