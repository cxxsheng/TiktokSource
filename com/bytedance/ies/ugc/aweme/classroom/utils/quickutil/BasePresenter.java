package com.bytedance.ies.ugc.aweme.classroom.utils.quickutil;

import X.C0X0O;
import X.C842660Wur;
import X.C843670WwU;
import X.C843710WwY;
import X.C845180Wyv;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostALog;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.CourseLearningInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.Lesson;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayCtrlVisibleViewModel;
import com.bytedance.ies.ugc.aweme.classroom.datasource.AnchorInfo;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomInitialRequestResultViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomPreloadViewModel;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import com.bytedance.ies.ugc.aweme.classroom.model.ClassroomEnterParams;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public abstract class BasePresenter extends QPresenter {
    public TransmitHandler a;
    public final ViewModelLazy b;
    public final ViewModelLazy c;
    public final ViewModelLazy d;
    public final ViewModelLazy e;
    public final ViewModelLazy f;
    public final ViewModelLazy g;
    public final ViewModelLazy h;
    public final ViewModelLazy i;
    public final ViewModelLazy j;
    public final Lazy k;
    public final Lazy l;

    public abstract void T(QModel qModel);

    public final long V() {
        return ((Number) this.l.getValue()).longValue();
    }

    public final Course W() {
        return m0().hl1().getCourse();
    }

    public final long X() {
        return ((Number) this.k.getValue()).longValue();
    }

    public final ClassroomCourseInfoViewModel Y() {
        return (ClassroomCourseInfoViewModel) this.g.getValue();
    }

    public final ClassroomMonitor$Value$CourseType Z() {
        return o0().Yk1();
    }

    public final C842660Wur a0() {
        return (C842660Wur) this.i.getValue();
    }

    public final ClassroomInitialRequestResultViewModel d0() {
        return (ClassroomInitialRequestResultViewModel) this.h.getValue();
    }

    public final LessonState e0() {
        return m0().hl1().getCurrentLesson();
    }

    public final ClassroomLessonOperationViewModel i0() {
        return (ClassroomLessonOperationViewModel) this.d.getValue();
    }

    public final C845180Wyv m0() {
        return (C845180Wyv) this.f.getValue();
    }

    public final PlayCtrlVisibleViewModel n0() {
        return (PlayCtrlVisibleViewModel) this.j.getValue();
    }

    public final C843710WwY o0() {
        return (C843710WwY) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        TransmitHandler transmitHandler = this.a;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
    }

    public final Boolean p0() {
        return m0().hl1().isTrialMode();
    }

    public final boolean q0() {
        if (V() > 0) {
            return true;
        }
        return false;
    }

    public final Handler f0() {
        TransmitHandler transmitHandler;
        synchronized (this) {
            if (this.a == null) {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "BasePresenter_getMainHandler_handler");
                this.a = transmitHandler2;
            }
            transmitHandler = this.a;
        }
        return transmitHandler;
    }

    public final FragmentManager b0() {
        FragmentManager childFragmentManager;
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null) {
            FragmentManager supportFragmentManager = QPresenterKt.getActivity(this).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            return supportFragmentManager;
        }
        return childFragmentManager;
    }

    public final String r0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request_page%3Dcourse_video_detail%26show_joinvip_panel%3D1%26out_room%3D1%26author_id%3D");
        sb.append(V());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sslocal://webcast_redirect?entry=vip_user_homepage&url_query=");
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public final LifecycleOwner c0() {
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != null && fragment.isAdded() && !fragment.isDetached() && !fragment.isRemoving() && fragment.getActivity() != null) {
            LifecycleOwner value = fragment.getViewLifecycleOwnerLiveData().getValue();
            if (value != null) {
                return value;
            }
            IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog != null) {
                iBaseHostALog.i("lifecycle_owner_tag", "fragment view lifecycle owner is null");
            }
            return fragment;
        }
        return QPresenterKt.getActivity(this);
    }

    public final Long k0() {
        Course course;
        CourseLearningInfo learningInfo;
        Lesson learningLesson;
        Long lValueOf;
        AnchorInfo anchorInfoEnterAnchorInfo$aweme_classroom_release;
        ClassroomEnterParams classroomEnterParams = o0().a;
        if (((classroomEnterParams == null || (anchorInfoEnterAnchorInfo$aweme_classroom_release = classroomEnterParams.enterAnchorInfo$aweme_classroom_release()) == null || (lValueOf = anchorInfoEnterAnchorInfo$aweme_classroom_release.getAnchorLessonId()) == null) && ((course = m0().hl1().getCourse()) == null || (learningInfo = course.getLearningInfo()) == null || (learningLesson = learningInfo.getLearningLesson()) == null || (lValueOf = Long.valueOf(learningLesson.getLessonId())) == null)) || lValueOf.longValue() <= 0) {
            return null;
        }
        return lValueOf;
    }

    public BasePresenter() {
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(82);
        int i = 0;
        this.b = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C843670WwU.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.c = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomLessonOperationViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.e = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomPreloadViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.f = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C845180Wyv.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.g = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomCourseInfoViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.h = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomInitialRequestResultViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_202 = AFLambdaS318S0000000_20.get$arr$(85);
        this.i = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C842660Wur.class), new ALambdaS851S0100000_20((QPresenter) this, 202), aFLambdaS318S0000000_202, i);
        this.j = new ViewModelLazy(Reflection.getOrCreateKotlinClass(PlayCtrlVisibleViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, 202), aFLambdaS318S0000000_202, i);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 197));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 196));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        T(qModel);
    }

    public final boolean U(LessonState lessonState) {
        LessonType lessonType;
        LessonStatus lessonStatus;
        if (Intrinsics.areEqual(p0(), Boolean.FALSE) && Z() != ClassroomMonitor$Value$CourseType.Live) {
            if (lessonState != null && (lessonStatus = lessonState.getLessonStatus()) != null) {
                lessonType = lessonStatus.getLessonType();
            } else {
                lessonType = null;
            }
            if (lessonType == LessonType.VideoLesson) {
                return true;
            }
            return false;
        }
        return false;
    }
}
