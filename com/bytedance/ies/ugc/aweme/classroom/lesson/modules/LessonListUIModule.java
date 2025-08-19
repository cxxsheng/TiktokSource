package com.bytedance.ies.ugc.aweme.classroom.lesson.modules;

import X.C845080Wyl;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.AbsLessonListPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListPresenterParams;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListScrollPresenter$observerOrientationChange$1$2;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListScrollPresenter$observerScrollTo$1$5;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListSyncPresenter$notifyUpdateAfterDataSetChange$1;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListSyncPresenter$subscribeSwitchLesson$1$3;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ScrollToLesson;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class LessonListUIModule extends LessonBaseUIModule {
    public final LessonListPresenterParams a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LessonListUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new LessonListViewInitPresenter(this.a));
        final LessonListPresenterParams lessonListPresenterParams = this.a;
        qGroupPresenter.add(new AbsLessonListPresenter(lessonListPresenterParams) { // from class: X.0Wyq
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(lessonListPresenterParams);
                Intrinsics.checkNotNullParameter(lessonListPresenterParams, "params");
            }

            @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.AbsLessonListPresenter, X.C843420Ww5, X.AbstractC843410Ww4
            public final void s0(QModel qModel) {
                super.s0(qModel);
                LessonListSourceType lessonListSourceTypeZ0 = z0();
                LessonListSourceType lessonListSourceType = LessonListSourceType.ONLY_CATEGORY;
                if (lessonListSourceTypeZ0 != lessonListSourceType) {
                    AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListSyncPresenter$subscribeSwitchLesson$1$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((LessonOperationState) obj).getSwitchLesson();
                        }
                    }, false, false, AFLambdaS378S0000000_20.get$arr$(48), new LessonListSyncPresenter$subscribeSwitchLesson$1$3(this, null), 24);
                }
                if (z0() != lessonListSourceType) {
                    C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(c0()), null, null, new LessonListSyncPresenter$notifyUpdateAfterDataSetChange$1(this, null), 7);
                }
            }
        });
        final LessonListPresenterParams lessonListPresenterParams2 = this.a;
        qGroupPresenter.add(new AbsLessonListPresenter(lessonListPresenterParams2) { // from class: X.0Wyp
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(lessonListPresenterParams2);
                Intrinsics.checkNotNullParameter(lessonListPresenterParams2, "params");
            }

            @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.AbsLessonListPresenter, X.C843420Ww5, X.AbstractC843410Ww4
            public final void s0(QModel qModel) {
                super.s0(qModel);
                AbstractC374180Eez.bl1((AbstractC374180Eez) this.u.getValue(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListScrollPresenter$observerScrollTo$1$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((ScrollToLesson) obj).getUniqueId();
                    }
                }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListScrollPresenter$observerScrollTo$1$2
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((ScrollToLesson) obj).getTriggerId();
                    }
                }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListScrollPresenter$observerScrollTo$1$3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((ScrollToLesson) obj).getTargetState();
                    }
                }, AFLambdaS378S0000000_20.get$arr$(47), new LessonListScrollPresenter$observerScrollTo$1$5(this, null), 96);
                if (!y0().getInFullScreen() && !z0().isMixed()) {
                    AbstractC374180Eez.dl1(m0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListScrollPresenter$observerOrientationChange$1$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((ClassroomPageState) obj).getOrientationType();
                        }
                    }, true, true, null, new LessonListScrollPresenter$observerOrientationChange$1$2(this, null), 56);
                }
            }
        });
        qGroupPresenter.add(new C845080Wyl(this.a));
        qGroupPresenter.add(new LessonListCorePresenter(this.a));
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d069a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonListUIModule(String uniqueId, LessonListSourceType sourceType, boolean z, OrientationType orientationType, int i, Long l, Long l2, boolean z2) {
        super(R.id.oqd);
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        this.a = new LessonListPresenterParams(uniqueId, sourceType, z, orientationType, i, l, l2, Boolean.valueOf(z2));
    }
}
