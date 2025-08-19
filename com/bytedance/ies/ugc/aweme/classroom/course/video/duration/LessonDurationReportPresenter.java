package com.bytedance.ies.ugc.aweme.classroom.course.video.duration;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C842130Wu0;
import X.C842160Wu3;
import X.C843660WwT;
import X.C843840Wwl;
import X.InterfaceC843780Wwf;
import X.InterfaceC843860Wwn;
import android.app.Activity;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.ies.ugc.aweme.classroom.api.HistoryRequestParams;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class LessonDurationReportPresenter extends AbstractC843410Ww4 implements InterfaceC843860Wwn {

    /* renamed from: m, reason: collision with root package name */
    public C843660WwT f7611m;
    public final C843840Wwl n = new C843840Wwl();
    public LessonTrialType o;

    @Override // X.InterfaceC843860Wwn
    public final HashMap<String, String> LJJJJLL() {
        HashMap<String, String> map = new HashMap<>();
        C843660WwT c843660WwT = this.f7611m;
        if (c843660WwT != null) {
            map.putAll(c843660WwT.LJI());
        }
        return map;
    }

    @Override // X.InterfaceC843860Wwn
    public final long getVideoDuration() {
        long jDuration;
        C843660WwT c843660WwT = this.f7611m;
        if (c843660WwT != null) {
            jDuration = c843660WwT.duration();
        } else {
            jDuration = 0;
        }
        LessonTrialType lessonTrialType = this.o;
        if (lessonTrialType != null && lessonTrialType.allowTrial()) {
            LessonTrialType lessonTrialType2 = this.o;
            if (lessonTrialType2 == null) {
                return 0L;
            }
            return lessonTrialType2.trialDuration(jDuration);
        }
        C843660WwT c843660WwT2 = this.f7611m;
        if (c843660WwT2 == null) {
            return 0L;
        }
        return c843660WwT2.duration();
    }

    @Override // X.InterfaceC843860Wwn
    public final HistoryRequestParams LLLIIIIL() {
        String str;
        String str2;
        String courseIdStr;
        int iIntValue;
        Integer bizType;
        LessonState lessonState;
        C843660WwT c843660WwT = this.f7611m;
        LessonType lessonType = null;
        if (c843660WwT != null) {
            str = c843660WwT.LJI().get("lesson_id");
        } else {
            str = null;
        }
        C843660WwT c843660WwT2 = this.f7611m;
        if (c843660WwT2 != null) {
            str2 = c843660WwT2.LJI().get("vid");
        } else {
            str2 = null;
        }
        C843660WwT c843660WwT3 = this.f7611m;
        if (c843660WwT3 != null && (lessonState = c843660WwT3.a) != null) {
            lessonType = lessonState.getLessonType();
        }
        HistoryRequestParams historyRequestParams = new HistoryRequestParams();
        Course courseW = W();
        if (courseW == null || (courseIdStr = courseW.getCourseIdStr()) == null) {
            courseIdStr = "";
        }
        historyRequestParams.courseId(courseIdStr);
        Course courseW2 = W();
        if (courseW2 != null && (bizType = courseW2.getBizType()) != null) {
            iIntValue = bizType.intValue();
        } else {
            iIntValue = 0;
        }
        historyRequestParams.sourceType(iIntValue);
        historyRequestParams.lessonId(str);
        historyRequestParams.lessonType(lessonType);
        historyRequestParams.vid(str2);
        return historyRequestParams;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        HashMap<String, String> mapLJJJJLL;
        ComponentActivity componentActivity;
        super.onUnBind();
        C843840Wwl c843840Wwl = this.n;
        Context context = getQContext().context();
        c843840Wwl.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        c843840Wwl.LJFF(Long.valueOf(c843840Wwl.LIZIZ()));
        InterfaceC843860Wwn interfaceC843860Wwn = c843840Wwl.g;
        if (interfaceC843860Wwn != null) {
            mapLJJJJLL = interfaceC843860Wwn.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        c843840Wwl.LIZLLL("unRegister ", mapLJJJJLL);
        C843840Wwl.LJII(c843840Wwl, false, null, 3);
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(context);
        if (interfaceC843780WwfLIZ != null) {
            interfaceC843780WwfLIZ.LIZ(c843840Wwl);
            Activity activityLJI = C842130Wu0.LJI(context);
            if ((activityLJI instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityLJI) != null) {
                Lifecycle lifecycle = componentActivity.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                interfaceC843780WwfLIZ.LJI(lifecycle, c843840Wwl);
                c843840Wwl.h = null;
            }
        }
    }

    @Override // X.AbstractC843410Ww4
    public final void u0(QModel qModel) {
        if (qModel instanceof C843660WwT) {
            this.f7611m = (C843660WwT) qModel;
        }
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        ComponentActivity componentActivity;
        if (qModel instanceof C843660WwT) {
            this.f7611m = (C843660WwT) qModel;
        }
        C843840Wwl c843840Wwl = this.n;
        Context context = getQContext().context();
        c843840Wwl.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(context);
        if (interfaceC843780WwfLIZ != null) {
            Activity activityLJI = C842130Wu0.LJI(context);
            if ((activityLJI instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityLJI) != null) {
                c843840Wwl.h = interfaceC843780WwfLIZ;
                interfaceC843780WwfLIZ.LJIILIIL(c843840Wwl);
                Lifecycle lifecycle = componentActivity.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                interfaceC843780WwfLIZ.LIZJ(lifecycle, c843840Wwl);
            }
        }
        C843840Wwl c843840Wwl2 = this.n;
        c843840Wwl2.getClass();
        c843840Wwl2.g = this;
        this.n.i = AFLambdaS378S0000000_20.get$arr$(31);
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.duration.LessonDurationReportPresenter$initComponent$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new LessonDurationReportPresenter$initComponent$2$2(this, null), 62);
    }
}
