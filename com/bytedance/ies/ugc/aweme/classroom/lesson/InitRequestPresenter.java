package com.bytedance.ies.ugc.aweme.classroom.lesson;

import O.O;
import X.AbstractC374180Eez;
import X.AbstractC844710WyA;
import X.AbstractC844770WyG;
import X.C0UXH;
import X.C1781706rc;
import X.C817020Vub;
import X.C842540Wuf;
import X.C843420Ww5;
import X.C844390Wxe;
import X.C844630Wy2;
import X.InterfaceC844280WxT;
import X.InterfaceC847830X7q;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import com.bytedance.classroom.classroom_base.performance.ClassroomPageMonitorEvent;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.datasource.InitialRequestEvent;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomEzLessonListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS54S0500000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class InitRequestPresenter extends C843420Ww5 {
    public final ViewModelLazy o = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C844390Wxe.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), AFLambdaS318S0000000_20.get$arr$(82), 0);
    public ClassroomEzLessonListViewModel p;

    public final C844630Wy2 w0() {
        String uniqueKey = String.valueOf(X());
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        String strC = O.C(uniqueKey, "_ep_classroom_lesson_page_init_request");
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        AbstractC844770WyG abstractC844770WyGRemove = C0UXH.LIZ.remove(strC);
        if (abstractC844770WyGRemove == null) {
            abstractC844770WyGRemove = null;
        }
        return (C844630Wy2) abstractC844770WyGRemove;
    }

    @Override // X.C843420Ww5, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        super.s0(qModel);
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$observerCurrentCategoryChange$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSelectCategory();
            }
        }, true, false, null, new InitRequestPresenter$observerCurrentCategoryChange$1$2(this, null), 56);
        AbstractC374180Eez.dl1(m0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$observerCurrentCategoryChange$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).getCurrentCategory();
            }
        }, true, true, null, new InitRequestPresenter$observerCurrentCategoryChange$2$2(this, null), 56);
        AbstractC374180Eez.dl1((AbstractC374180Eez) this.o.getValue(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeInitialRequest$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InitialRequestEvent) obj).getType();
            }
        }, false, false, null, new InitRequestPresenter$subscribeInitialRequest$1$2(this, null), 56);
        ClassroomPageMonitorEvent pageMonitorEvent = ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(QPresenterKt.getContext(this));
        pageMonitorEvent.markFragmentCreateEnd();
        pageMonitorEvent.markUIEnd();
        pageMonitorEvent.markNetStart();
        ((AbstractC374180Eez) this.o.getValue()).el1(new ALambdaS851S0100000_20(this, 134));
    }

    public final void z0(boolean z) throws JSONException {
        C844630Wy2 c844630Wy2W0 = w0();
        if (c844630Wy2W0 != null) {
            c844630Wy2W0.LIZ("new init request start");
        }
        final ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseTypeZ = Z();
        AbstractC844710WyA abstractC844710WyA = new AbstractC844710WyA(classroomMonitor$Value$CourseTypeZ) { // from class: X.0Wy2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(classroomMonitor$Value$CourseTypeZ, "ep_classroom_lesson_page_init_request");
                Intrinsics.checkNotNullParameter(classroomMonitor$Value$CourseTypeZ, "courseType");
            }
        };
        String strValueOf = String.valueOf(X());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        abstractC844710WyA.LJIIIZ = strValueOf;
        abstractC844710WyA.LJIIJ = z;
        abstractC844710WyA.LIZLLL();
        String uniqueKey = String.valueOf(X());
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        String strC = O.C(uniqueKey, "_", abstractC844710WyA.LIZ);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        C0UXH.LIZ.put(strC, abstractC844710WyA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(LessonCategoryState lessonCategoryState) {
        ClassroomEzLessonListViewModel classroomEzLessonListViewModel = this.p;
        if (classroomEzLessonListViewModel != null) {
            List<InterfaceC844280WxT> data = classroomEzLessonListViewModel.getData().getData();
            if (!data.isEmpty()) {
                HashMap map = new HashMap();
                for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(data)) {
                    int index = indexedValue.getIndex();
                    InterfaceC844280WxT interfaceC844280WxT = (InterfaceC844280WxT) indexedValue.getValue();
                    if (interfaceC844280WxT instanceof LessonCategoryState) {
                        LessonCategoryState lessonCategoryState2 = (LessonCategoryState) interfaceC844280WxT;
                        if (Intrinsics.areEqual(lessonCategoryState2.getUniqueId(), lessonCategoryState.getUniqueId()) && !Intrinsics.areEqual(lessonCategoryState, interfaceC844280WxT)) {
                            map.put(Integer.valueOf(index), lessonCategoryState2.copy(lessonCategoryState2.uniqueId, lessonCategoryState2.title, lessonCategoryState2.version, true));
                        } else if (lessonCategoryState2.getCurrent()) {
                            map.put(Integer.valueOf(index), lessonCategoryState2.copy(lessonCategoryState2.uniqueId, lessonCategoryState2.title, lessonCategoryState2.version, false));
                        }
                    }
                }
                InterfaceC847830X7q<InterfaceC844280WxT> data2 = classroomEzLessonListViewModel.getData();
                for (Map.Entry entry : map.entrySet()) {
                    data2.LIZLLL(((Number) entry.getKey()).intValue(), entry.getValue());
                }
            }
        }
    }

    public final void y0(int i, String str) {
        ClassroomPageMonitorEvent pageMonitorEvent = ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(QPresenterKt.getContext(this));
        pageMonitorEvent.markNetError(i, str);
        pageMonitorEvent.markNetEnd();
        pageMonitorEvent.markAllEnd();
        pageMonitorEvent.reportEvent(QPresenterKt.getContext(this), AFLambdaS378S0000000_20.get$arr$(46));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v0(X.AbstractC844520Wxr r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter.v0(X.0Wxr, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ClassroomEzLessonListViewModel x0(final ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseType, final long j, final int i, final Long l, Long l2, Long l3, final LessonListSourceType lessonListSourceType) {
        final long jLongValue;
        FragmentActivity fragmentActivityActivity;
        Long lessonNum;
        Long presetLessonNum;
        Course course = m0().hl1().getCourse();
        final long jLongValue2 = 0;
        if (course != null && (presetLessonNum = course.getPresetLessonNum()) != null) {
            jLongValue = presetLessonNum.longValue();
        } else {
            jLongValue = 0;
        }
        Course course2 = m0().hl1().getCourse();
        if (course2 != null && (lessonNum = course2.getLessonNum()) != null) {
            jLongValue2 = lessonNum.longValue();
        }
        C817020Vub c817020Vub = new C817020Vub(new C1781706rc(new Function0<ViewModel>() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$ezListViewModelFactory$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ViewModel invoke() {
                boolean z;
                ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseType2 = classroomMonitor$Value$CourseType;
                long j2 = j;
                boolean zAreEqual = Intrinsics.areEqual(this.m0().hl1().isTrialMode(), Boolean.TRUE);
                long j3 = jLongValue;
                long j4 = jLongValue2;
                int i2 = i;
                Long l4 = l;
                if (lessonListSourceType == LessonListSourceType.ONLY_CATEGORY) {
                    z = true;
                } else {
                    z = false;
                }
                return new ClassroomEzLessonListViewModel(classroomMonitor$Value$CourseType2, j2, zAreEqual, j3, j4, i2, l4, z);
            }
        }));
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment == null || (fragmentActivityActivity = C842540Wuf.LIZIZ(fragment)) == null) {
            fragmentActivityActivity = getQContext().activity();
        }
        Lifecycle lifecycle = fragmentActivityActivity.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return (ClassroomEzLessonListViewModel) c817020Vub.LIZ(lifecycle, (String) new ALambdaS54S0500000_20(new ALambdaS851S0100000_20(this, 132), ClassroomEzLessonListViewModel.class, lessonListSourceType, l3, l2, 0).invoke(), ClassroomEzLessonListViewModel.class);
    }
}
