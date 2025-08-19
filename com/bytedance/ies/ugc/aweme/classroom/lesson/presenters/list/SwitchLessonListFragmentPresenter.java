package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.AbstractC374180Eez;
import X.AbstractC844270WxS;
import X.C844080Wx9;
import X.C844950WyY;
import X.C844960WyZ;
import X.C844980Wyb;
import X.InterfaceC844990Wyc;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.datasource.AnchorInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class SwitchLessonListFragmentPresenter extends AbstractC844270WxS {

    /* renamed from: m, reason: collision with root package name */
    public final Fragment f7630m;
    public final int n;
    public final LessonListSourceType o;
    public final OrientationType p;
    public final boolean q;
    public final List<InterfaceC844990Wyc> r;

    public final C844950WyY w0() {
        Long anchorCategoryId;
        int anchorType;
        AnchorInfo anchorInfoV0 = v0();
        LessonListSourceType lessonListSourceType = this.o;
        Long anchorLessonId = null;
        if (anchorInfoV0 != null) {
            anchorCategoryId = anchorInfoV0.getAnchorCategoryId();
            anchorLessonId = anchorInfoV0.getAnchorLessonId();
        } else {
            anchorCategoryId = null;
        }
        if (anchorInfoV0 != null) {
            anchorType = anchorInfoV0.getAnchorType();
        } else {
            anchorType = 2;
        }
        return C844960WyZ.LIZ(lessonListSourceType, false, anchorCategoryId, anchorLessonId, anchorType, this.p, this.q);
    }

    public final void x0(final Function2<? super FragmentTransaction, ? super View, Unit> function2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!this.f7630m.isRemoving() && !this.f7630m.isDetached() && this.f7630m.isAdded()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), this.n);
            View view = this.f7630m.getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, this.n);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.isAttachedToWindow() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.f7630m.getChildFragmentManager().beginTransaction();
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
                function2.invoke(fragmentTransactionBeginTransaction, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "apply(...)");
                y0(fragmentTransactionBeginTransaction, true);
                return;
            }
            ((ArrayList) this.r).add(new InterfaceC844990Wyc() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter$commitFragmentTransaction$2
                @Override // X.InterfaceC844990Wyc
                public final void LIZ(View it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter = this.LIZ;
                    Fragment fragment = switchLessonListFragmentPresenter.f7630m;
                    ALambdaS243S0300000_20 aLambdaS243S0300000_20 = new ALambdaS243S0300000_20(switchLessonListFragmentPresenter, (SwitchLessonListFragmentPresenter) function2, (Function2<? super FragmentTransaction, ? super View, Unit>) it, (View) 1);
                    if (!switchLessonListFragmentPresenter.f7630m.isRemoving() && !switchLessonListFragmentPresenter.f7630m.isDetached() && switchLessonListFragmentPresenter.f7630m.isAdded()) {
                        aLambdaS243S0300000_20.invoke(fragment);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        Course courseW;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), this.n);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Wya
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (!this.a.r.isEmpty()) {
                        Iterator<InterfaceC844990Wyc> it = this.a.r.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(v);
                        }
                        ((ArrayList) this.a.r).clear();
                    }
                }
            });
        }
        x0(new ALambdaS957S0100000_20(this, 5));
        ClassroomLessonOperationViewModel classroomLessonOperationViewModelI0 = i0();
        LifecycleOwner lifecycleOwnerC0 = c0();
        OrientationType orientationType = this.p;
        boolean z = false;
        if ((orientationType == OrientationType.HALF_SCREEN || (orientationType.getInFullScreen() && (courseW = W()) != null && courseW.getCourseType() == 4)) && this.o == LessonListSourceType.ONLY_LESSON) {
            z = true;
        }
        if (!z) {
            AbstractC374180Eez.dl1(classroomLessonOperationViewModelI0, lifecycleOwnerC0, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter$initComponent$3$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonOperationState) obj).getSelectCategory();
                }
            }, true, false, null, new SwitchLessonListFragmentPresenter$initComponent$3$1$2(this, null), 56);
        }
        if (this.o != LessonListSourceType.ONLY_LESSON) {
            AbstractC374180Eez.dl1(classroomLessonOperationViewModelI0, lifecycleOwnerC0, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter$initComponent$3$1$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonOperationState) obj).getOpenCategory();
                }
            }, false, false, null, new SwitchLessonListFragmentPresenter$initComponent$3$1$4(this, null), 56);
        }
        if (C844980Wyb.LIZIZ(this.p, this.o)) {
            AbstractC374180Eez.dl1(classroomLessonOperationViewModelI0, lifecycleOwnerC0, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter$initComponent$3$1$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonOperationState) obj).getSwitchLesson();
                }
            }, false, false, null, new SwitchLessonListFragmentPresenter$initComponent$3$1$6(this, null), 56);
        }
    }

    public static void y0(FragmentTransaction fragmentTransaction, boolean z) {
        try {
            fragmentTransaction.commitNowAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.pre68.lis.swi18", "safcom11nowall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
            C844080Wx9.LIZJ("SwitchLessonListFragmentPresenter", e);
            if (z) {
                C844080Wx9.LIZIZ("SwitchLessonListFragmentPresenter", "execute transaction immediate");
            } else {
                C844080Wx9.LIZIZ("SwitchLessonListFragmentPresenter", "execute transaction in container view attach to window");
            }
            C844080Wx9.LIZIZ("SwitchLessonListFragmentPresenter", ExceptionsKt__ExceptionsKt.stackTraceToString(e));
        }
    }

    public SwitchLessonListFragmentPresenter(Fragment attachFragment, int i, LessonListSourceType initSourceType, OrientationType orientationType, boolean z) {
        Intrinsics.checkNotNullParameter(attachFragment, "attachFragment");
        Intrinsics.checkNotNullParameter(initSourceType, "initSourceType");
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        this.f7630m = attachFragment;
        this.n = i;
        this.o = initSourceType;
        this.p = orientationType;
        this.q = z;
        this.r = new ArrayList();
    }
}
