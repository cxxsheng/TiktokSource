package com.bytedance.ies.ugc.aweme.classroom.course.video.play;

import X.AbstractC374180Eez;
import X.C2362151HRy;
import X.C374190Ef0;
import X.C398460Fd3;
import X.C842180Wu5;
import X.C842870WvC;
import X.C843420Ww5;
import X.C843590WwM;
import X.C843660WwT;
import X.C843850Wwm;
import X.C844080Wx9;
import X.C844120WxD;
import X.C844640Wy3;
import X.C844670Wy6;
import X.C844680Wy7;
import X.C844690Wy8;
import X.C844730WyC;
import X.C844740WyD;
import X.C845110Wyo;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import com.bytedance.classroom.classroom_base.performance.ClassroomPageMonitorEvent;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.classroom.hostapi.dependency.video.EPPlayRequest;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.course.ClassroomVideoManagerExtension;
import com.bytedance.ies.ugc.aweme.classroom.course.video.completed.live.LiveLessonPlayingUIModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.completed.video.VideoLessonCompletedModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.loading.error.VideoLessonErrorModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.loading.loading.VideoLessonLoadingModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.trial.TrailLessonModule;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.utils.UserGuideHelper;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AppUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class LessonPlayPresenter extends C843420Ww5 implements InterfaceC2362161HRz {
    public String o = "";
    public final ViewModelLazy p;
    public final ViewModelLazy q;
    public C844680Wy7 r;
    public final C844690Wy8 s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7618t;
    public final Lazy u;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    public final InterfaceC843780Wwf w0() {
        return (InterfaceC843780Wwf) this.u.getValue();
    }

    public final void z0() {
        QUIManager uiManager = getQContext().getUiManager();
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        uiManager.setVisibility(VideoLessonErrorModule.class, 0);
    }

    public LessonPlayPresenter() {
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(82);
        int i = 0;
        this.p = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C374190Ef0.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.q = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NoteOperationViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.s = new C844690Wy8();
        this.f7618t = true;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 113));
    }

    @Override // X.C843420Ww5, com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() throws JSONException {
        x0("leave");
        C844680Wy7 c844680Wy7 = this.r;
        if (c844680Wy7 != null && !c844680Wy7.LIZJ) {
            c844680Wy7.LJ = 9;
            c844680Wy7.LIZLLL = 0;
            c844680Wy7.LJFF = "启播前切换下一个课时";
            c844680Wy7.LIZIZ();
        }
        ClassroomPageMonitorEvent pageMonitorEvent = ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(QPresenterKt.getContext(this));
        pageMonitorEvent.markCanceled();
        pageMonitorEvent.markAllEnd();
        pageMonitorEvent.reportEvent(QPresenterKt.getContext(this), AFLambdaS378S0000000_20.get$arr$(39));
        super.onUnBind();
        InterfaceC843780Wwf interfaceC843780WwfW0 = w0();
        if (interfaceC843780WwfW0 != null) {
            interfaceC843780WwfW0.release();
        }
    }

    public final void x0(String str) {
        long currentPlayPosition;
        InterfaceC843780Wwf interfaceC843780WwfW0 = w0();
        if (interfaceC843780WwfW0 != null) {
            currentPlayPosition = interfaceC843780WwfW0.getCurrentPlayPosition();
        } else {
            currentPlayPosition = 0;
        }
        C844120WxD.LJIIJ(Long.valueOf(currentPlayPosition), o0().Zk1(), str);
    }

    @Override // X.C843420Ww5, X.AbstractC843410Ww4
    public final void s0(QModel qModel) throws JSONException {
        super.s0(qModel);
        QUIManager uiManager = getQContext().getUiManager();
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        uiManager.setVisibility(VideoLessonLoadingModule.class, 0);
        AbstractC374180Eez.dl1(d0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.play.LessonPlayPresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C844640Wy3) obj).LIZ;
            }
        }, false, false, null, new LessonPlayPresenter$initComponent$1$2(this, null), 62);
        InterfaceC843780Wwf interfaceC843780WwfW0 = w0();
        if (interfaceC843780WwfW0 != null) {
            interfaceC843780WwfW0.LJIILIIL(this);
        }
        InterfaceC843780Wwf interfaceC843780WwfW02 = w0();
        if (interfaceC843780WwfW02 != null) {
            interfaceC843780WwfW02.LJIILIIL(this.s);
        }
        LessonState lessonStateE0 = e0();
        if (lessonStateE0 != null) {
            y0(lessonStateE0, null);
        }
        AbstractC374180Eez.al1((C374190Ef0) this.p.getValue(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.play.LessonPlayPresenter$subscribeLessonSwitchOperator$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C844730WyC) obj).LIZ;
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.play.LessonPlayPresenter$subscribeLessonSwitchOperator$1$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C844730WyC) obj).LIZIZ;
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.play.LessonPlayPresenter$subscribeLessonSwitchOperator$1$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C844730WyC) obj).LIZJ);
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.play.LessonPlayPresenter$subscribeLessonSwitchOperator$1$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C844730WyC) obj).LIZLLL;
            }
        }, new LessonPlayPresenter$subscribeLessonSwitchOperator$1$5(this, null));
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.play.LessonPlayPresenter$subscribeLessonSwitchOperator$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new LessonPlayPresenter$subscribeLessonSwitchOperator$2$2(this, null), 60);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.classroom.hostapi.dependency.video.EPPlayRequest v0(com.bytedance.ies.ugc.aweme.classroom.model.LessonState r16) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.course.video.play.LessonPlayPresenter.v0(com.bytedance.ies.ugc.aweme.classroom.model.LessonState):com.bytedance.classroom.hostapi.dependency.video.EPPlayRequest");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    public final void y0(LessonState lessonState, SwitchLesson switchLesson) throws JSONException {
        SwitchLessonType switchType;
        boolean z;
        String vid;
        boolean z2;
        long jLongValue;
        boolean z3;
        boolean z4;
        InterfaceC843780Wwf interfaceC843780WwfW0;
        LessonType lessonType;
        String videoModel;
        SwitchLessonType switchType2;
        boolean z5;
        LessonTrialType trial;
        InterfaceC843780Wwf interfaceC843780WwfW02;
        LessonStatus lessonStatus;
        LessonStatus lessonStatus2;
        LessonState lessonStateE0;
        LessonTrialType trial2;
        InterfaceC843780Wwf interfaceC843780WwfW03;
        Long lessonNum;
        EPPlayerState currentState;
        String uniqueId;
        InterfaceC842820Wv7 videoStateInquirer;
        if (switchLesson != null) {
            switchType = switchLesson.getSwitchType();
        } else {
            switchType = null;
        }
        if (Intrinsics.areEqual(this.o, lessonState.getUniqueId()) && switchType != SwitchLessonType.CLICK_REPLAY && switchType != SwitchLessonType.AUTO_PLAY) {
            return;
        }
        ClassroomPageMonitorEvent.Companion companion = ClassroomPageMonitorEvent.Companion;
        ClassroomPageMonitorEvent pageMonitorEvent = companion.getPageMonitorEvent(QPresenterKt.getContext(this));
        if (lessonState.getTrial() != null) {
            z = true;
        } else {
            z = false;
        }
        pageMonitorEvent.markIsTrailLesson(z);
        pageMonitorEvent.markLessonType(lessonState.getLessonType());
        String uniqueId2 = lessonState.getUniqueId();
        VideoInfo video = lessonState.getVideo();
        if (video == null || (vid = video.getVid()) == null) {
            vid = "null";
        }
        pageMonitorEvent.markPlayStart(uniqueId2, vid);
        if (switchLesson != null) {
            InterfaceC843780Wwf interfaceC843780WwfW04 = w0();
            if (interfaceC843780WwfW04 != null && (videoStateInquirer = interfaceC843780WwfW04.getVideoStateInquirer()) != null) {
                currentState = videoStateInquirer.getCurrentState();
            } else {
                currentState = null;
            }
            if (currentState != EPPlayerState.STATE_COMPLETED) {
                LessonState preLesson = switchLesson.getPreLesson();
                if (preLesson != null) {
                    uniqueId = preLesson.getUniqueId();
                } else {
                    uniqueId = null;
                }
                if (!Intrinsics.areEqual(uniqueId, switchLesson.getNextLesson().getUniqueId()) && switchLesson.getSwitchType() == SwitchLessonType.CLICK_LESSON) {
                    x0("choose_other_lesson");
                }
            }
        }
        this.o = lessonState.getUniqueId();
        VideoInfo video2 = lessonState.getVideo();
        Course courseW = W();
        if (courseW != null && courseW.getCourseType() == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || !C842180Wu5.LJ(this)) {
            QUIManager uiManager = getQContext().getUiManager();
            Intrinsics.checkNotNullParameter(uiManager, "uiManager");
            uiManager.setVisibility(VideoLessonLoadingModule.class, 0);
        }
        QUIManager uiManager2 = getQContext().getUiManager();
        Class<?> cls = getQContext().getUiManager().getRootModule().getClass();
        Number sequence = lessonState.getSequence();
        long jLongValue2 = 0;
        if (sequence != null) {
            jLongValue = sequence.longValue();
        } else {
            jLongValue = 0;
        }
        Course course = m0().hl1().getCourse();
        if (course != null && (lessonNum = course.getLessonNum()) != null) {
            jLongValue2 = lessonNum.longValue();
        }
        if (C845110Wyo.LIZ(lessonState)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (jLongValue == jLongValue2 && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        uiManager2.bind(cls, new C843660WwT(lessonState, z4, p0(), Boolean.valueOf(C842180Wu5.LJ(this)), o0().Zk1()));
        if (C842180Wu5.LJ(this) && !C845110Wyo.LIZ(lessonState) && (interfaceC843780WwfW03 = w0()) != null) {
            interfaceC843780WwfW03.LJII(false);
        }
        Course course2 = m0().hl1().getCourse();
        if ((course2 == null || course2.getCourseType() != 4) && (interfaceC843780WwfW0 = w0()) != null) {
            interfaceC843780WwfW0.setSensorEnabled(C845110Wyo.LIZ(lessonState));
        }
        Boolean boolP0 = p0();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolP0, bool) && (lessonStateE0 = e0()) != null && (trial2 = lessonStateE0.getTrial()) != null && trial2.disallowTrial()) {
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
            if (interfaceC843780WwfLIZIZ != null) {
                interfaceC843780WwfLIZIZ.stop();
            }
            i0().el1(AFLambdaS318S0000000_20.get$arr$(57));
            QUIManager uiManager3 = getQContext().getUiManager();
            Intrinsics.checkNotNullParameter(uiManager3, "uiManager");
            uiManager3.setVisibility(TrailLessonModule.class, 0);
            C398460Fd3.LIZ("show", o0().Zk1());
            ClassroomPageMonitorEvent pageMonitorEvent2 = companion.getPageMonitorEvent(QPresenterKt.getContext(this));
            pageMonitorEvent2.markPlayFailed(-4001, null);
            pageMonitorEvent2.markAllEnd();
            pageMonitorEvent2.reportEvent(QPresenterKt.getContext(this), AFLambdaS378S0000000_20.get$arr$(34));
            return;
        }
        LessonState lessonStateE02 = e0();
        if (lessonStateE02 != null && (lessonStatus2 = lessonStateE02.getLessonStatus()) != null) {
            lessonType = lessonStatus2.getLessonType();
        } else {
            lessonType = null;
        }
        if (lessonType == LessonType.LiveLesson) {
            LessonState lessonStateE03 = e0();
            if (lessonStateE03 != null) {
                lessonStatus = lessonStateE03.getLessonStatus();
            } else {
                lessonStatus = null;
            }
            if (lessonStatus != LessonStatus.LIVE_HAS_PLAYBACK) {
                InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this);
                if (interfaceC843780WwfLIZIZ2 != null) {
                    interfaceC843780WwfLIZIZ2.stop();
                }
                i0().el1(AFLambdaS318S0000000_20.get$arr$(58));
                QUIManager uiManager4 = getQContext().getUiManager();
                Intrinsics.checkNotNullParameter(uiManager4, "uiManager");
                uiManager4.setVisibility(LiveLessonPlayingUIModule.class, 0);
                ClassroomPageMonitorEvent pageMonitorEvent3 = companion.getPageMonitorEvent(QPresenterKt.getContext(this));
                pageMonitorEvent3.markPlayFailed(-4002, null);
                pageMonitorEvent3.markAllEnd();
                pageMonitorEvent3.reportEvent(QPresenterKt.getContext(this), AFLambdaS378S0000000_20.get$arr$(35));
                return;
            }
        }
        if (video2 != null && video2.getVid() != null && video2.getVid().length() != 0 && (videoModel = video2.getVideoModel()) != null && videoModel.length() != 0) {
            EPPlayRequest ePPlayRequestV0 = v0(lessonState);
            if (ePPlayRequestV0 == null) {
                z0();
                switchType2 = null;
            } else {
                InterfaceC843780Wwf interfaceC843780WwfW05 = w0();
                if (interfaceC843780WwfW05 != null) {
                    interfaceC843780WwfW05.LJIIJ(ePPlayRequestV0);
                }
                C844680Wy7 c844680Wy7 = this.r;
                if (c844680Wy7 != null) {
                    c844680Wy7.LJ = 9;
                    c844680Wy7.LIZLLL = 0;
                    c844680Wy7.LJFF = "启播前切换下一个课时";
                    c844680Wy7.LIZIZ();
                }
                switchType2 = null;
                this.r = null;
                VideoInfo video3 = lessonState.getVideo();
                if (video3 != null) {
                    C844680Wy7 c844680Wy72 = new C844680Wy7(Z());
                    String vid2 = video3.getVid();
                    if (vid2 == null) {
                        vid2 = "";
                    }
                    c844680Wy72.LJIILLIIL = vid2;
                    String strValueOf = String.valueOf(X());
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    c844680Wy72.LJIIIZ = strValueOf;
                    String uniqueId3 = lessonState.getUniqueId();
                    Intrinsics.checkNotNullParameter(uniqueId3, "<set-?>");
                    c844680Wy72.LJIILL = uniqueId3;
                    if (Intrinsics.areEqual(p0(), bool) && (trial = lessonState.getTrial()) != null && trial.allowTrial()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    c844680Wy72.LJIIZILJ = z5;
                    c844680Wy72.LJIJ = lessonState.getLessonType();
                    String strValueOf2 = String.valueOf(ePPlayRequestV0.LJI);
                    Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
                    c844680Wy72.LJIIJJI = strValueOf2;
                    c844680Wy72.LJIILIIL = (long) (ePPlayRequestV0.LJIIJ * 1000);
                    c844680Wy72.LJIILJJIL = ePPlayRequestV0.LIZLLL;
                    c844680Wy72.LJIIJ = this.f7618t;
                    c844680Wy72.LIZLLL();
                    this.r = c844680Wy72;
                    C844690Wy8 c844690Wy8 = this.s;
                    c844690Wy8.getClass();
                    C844670Wy6 c844670Wy6 = c844690Wy8.a;
                    if (c844670Wy6 != null && c844670Wy6.LIZIZ) {
                        c844670Wy6.LIZIZ();
                    }
                    C844670Wy6 c844670Wy62 = new C844670Wy6(c844680Wy72.LJIIIIZZ);
                    String str = c844680Wy72.LJIIIZ;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c844670Wy62.LJIIIZ = str;
                    String str2 = c844680Wy72.LJIILL;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    c844670Wy62.LJIIJ = str2;
                    c844670Wy62.LJIILL = c844680Wy72.LJIILJJIL;
                    String str3 = c844680Wy72.LJIIJJI;
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    c844670Wy62.LJIILLIIL = str3;
                    c844670Wy62.LJIILJJIL = c844680Wy72.LJIILIIL;
                    c844670Wy62.LJIIL = c844680Wy72.LJIIZILJ;
                    String str4 = c844680Wy72.LJIILLIIL;
                    Intrinsics.checkNotNullParameter(str4, "<set-?>");
                    c844670Wy62.LJIIJJI = str4;
                    c844690Wy8.a = c844670Wy62;
                }
            }
            Course course3 = m0().hl1().getCourse();
            if (course3 == null || course3.getCourseType() != 4) {
                if (switchLesson != null) {
                    switchType2 = switchLesson.getSwitchType();
                }
                if (switchType2 != SwitchLessonType.CLICK_REPLAY && (interfaceC843780WwfW02 = w0()) != null) {
                    interfaceC843780WwfW02.setSensorEnabled(C845110Wyo.LIZ(lessonState));
                }
            }
            i0().el1(new ALambdaS851S0100000_20(lessonState, 112));
            return;
        }
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ3 = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ3 != null) {
            interfaceC843780WwfLIZIZ3.stop();
        }
        i0().el1(AFLambdaS318S0000000_20.get$arr$(59));
        z0();
        ClassroomPageMonitorEvent pageMonitorEvent4 = companion.getPageMonitorEvent(QPresenterKt.getContext(this));
        pageMonitorEvent4.markPlayFailed(-4003, null);
        pageMonitorEvent4.markAllEnd();
        pageMonitorEvent4.reportEvent(QPresenterKt.getContext(this), AFLambdaS378S0000000_20.get$arr$(36));
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        long currentPlayPosition;
        InterfaceC842820Wv7 videoStateInquirer2;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (f != f2) {
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
            if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer2 = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null) {
                currentPlayPosition = videoStateInquirer2.getCurrentPlayPosition();
            } else {
                currentPlayPosition = 0;
            }
            Long lValueOf = Long.valueOf(currentPlayPosition);
            HashMap<String, String> commonParams = o0().Zk1();
            Intrinsics.checkNotNullParameter(commonParams, "commonParams");
            C842870WvC c842870WvC = new C842870WvC();
            c842870WvC.LJ(commonParams);
            c842870WvC.LIZJ(lValueOf, "video_timestamp");
            c842870WvC.LIZJ(Float.valueOf(f2), "rate");
            C843850Wwm.LIZ("ep_video_switch_speed", c842870WvC.LIZ);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 stateInquirer, String str, FirstFrameEvent event) throws JSONException {
        int i;
        LessonState lessonStateLIZIZ;
        ClassroomVideoManagerExtension classroomVideoManagerExtension;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(stateInquirer, "stateInquirer");
        Intrinsics.checkNotNullParameter(event, "event");
        C844740WyD.LIZIZ(stateInquirer, event);
        C844680Wy7 c844680Wy7 = this.r;
        if (c844680Wy7 != null) {
            String strValueOf = String.valueOf(((EPVideoStateInquirer) stateInquirer).LIZLLL.LJIIIZ);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c844680Wy7.LJIIL = strValueOf;
        }
        C844680Wy7 c844680Wy72 = this.r;
        if (c844680Wy72 != null) {
            c844680Wy72.LJIJI = event.getCodeType();
        }
        C844680Wy7 c844680Wy73 = this.r;
        if (c844680Wy73 != null) {
            c844680Wy73.LJIJJ = event.getPreloadSize();
        }
        C844680Wy7 c844680Wy74 = this.r;
        if (c844680Wy74 != null) {
            c844680Wy74.LIZIZ();
        }
        LessonState lessonStateLIZLLL = null;
        if (event.getPreloadSize() > 0 && ((IBaseHostApp) AppUtils.LIZ.getValue()).isDebug()) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预加载成功 大小：");
            sb.append(event.getPreloadSize());
            sb.append("kb ");
            C844680Wy7 c844680Wy75 = this.r;
            if (c844680Wy75 != null) {
                lValueOf = Long.valueOf(Math.max(0L, c844680Wy75.LJII - c844680Wy75.LJI));
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            duxToastV2.LJFF(fragmentActivityActivity, new DuxToastContent.DuxToastTextContent(StringBuilderCache.release(sb)), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
        this.r = null;
        ClassroomPageMonitorEvent pageMonitorEvent = ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(QPresenterKt.getContext(this));
        EPVideoStateInquirer ePVideoStateInquirer = (EPVideoStateInquirer) stateInquirer;
        C2362151HRy c2362151HRy = ePVideoStateInquirer.LIZLLL;
        if (c2362151HRy != null) {
            i = c2362151HRy.LJIIJJI;
        } else {
            i = 0;
        }
        pageMonitorEvent.markCodecType(i);
        pageMonitorEvent.markPlayEnd();
        pageMonitorEvent.markSuccess();
        pageMonitorEvent.markAllEnd();
        pageMonitorEvent.reportEvent(QPresenterKt.getContext(this), AFLambdaS378S0000000_20.get$arr$(38));
        if (!ePVideoStateInquirer.LIZLLL.LJIIIIZZ || !ePVideoStateInquirer.isFullScreen()) {
            QUIManager uiManager = getQContext().getUiManager();
            Intrinsics.checkNotNullParameter(uiManager, "uiManager");
            uiManager.setVisibility(PlayingLayersUIModule.class, 0);
            if (!UserGuideHelper.LIZ()) {
                n0().nl1();
            }
            getQContext().getUiManager().setVisibility(VideoLessonCompletedModule.class, 8);
        }
        ClassroomVideoManagerExtension classroomVideoManagerExtension2 = this.n;
        if (classroomVideoManagerExtension2 != null) {
            lessonStateLIZIZ = classroomVideoManagerExtension2.LIZIZ(SwitchLessonType.AUTO_PLAY);
        } else {
            lessonStateLIZIZ = null;
        }
        if (this.f7618t && (classroomVideoManagerExtension = this.n) != null) {
            lessonStateLIZLLL = classroomVideoManagerExtension.LIZLLL(SwitchLessonType.AUTO_PLAY);
        }
        ArrayList arrayList = new ArrayList();
        EPPlayRequest ePPlayRequestV0 = v0(lessonStateLIZIZ);
        if (ePPlayRequestV0 != null) {
            arrayList.add(ePPlayRequestV0);
        }
        EPPlayRequest ePPlayRequestV02 = v0(lessonStateLIZLLL);
        if (ePPlayRequestV02 != null) {
            arrayList.add(ePPlayRequestV02);
        }
        if (!arrayList.isEmpty()) {
            InterfaceC843780Wwf interfaceC843780WwfW0 = w0();
            if (interfaceC843780WwfW0 != null) {
                interfaceC843780WwfW0.preload(arrayList, LivePhotoEditExperiments.DEFAULT);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preLesson ");
            sb2.append(lessonStateLIZLLL);
            sb2.append(" nextLesson is ");
            sb2.append(lessonStateLIZIZ);
            C844080Wx9.LIZ("Classroom_PreLoad", StringBuilderCache.release(sb2));
        }
        this.f7618t = false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) throws JSONException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C844680Wy7 c844680Wy7 = this.r;
        if (c844680Wy7 != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 6;
            }
            c844680Wy7.LJ = 6;
            c844680Wy7.LIZLLL = iIntValue;
            c844680Wy7.LJFF = "video play failed";
            c844680Wy7.LIZIZ();
        }
        this.r = null;
        ClassroomPageMonitorEvent pageMonitorEvent = ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(QPresenterKt.getContext(this));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video play failed engine error ");
        sb.append(num);
        pageMonitorEvent.markPlayFailed(-4003, StringBuilderCache.release(sb));
        pageMonitorEvent.markAllEnd();
        pageMonitorEvent.reportEvent(QPresenterKt.getContext(this), AFLambdaS378S0000000_20.get$arr$(37));
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C843590WwM c843590WwM = OrientationType.Companion;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        c843590WwM.getClass();
        OrientationType orientationTypeLIZ = C843590WwM.LIZ(interfaceC843780WwfLIZIZ);
        i0().jl1(orientationTypeLIZ, false);
        ((NoteOperationViewModel) this.q.getValue()).gl1(orientationTypeLIZ);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C843590WwM c843590WwM = OrientationType.Companion;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        c843590WwM.getClass();
        m0().il1(new ALambdaS904S0100000_20(C843590WwM.LIZ(interfaceC843780WwfLIZIZ), 54));
        if (!z) {
            i0().el1(new ALambdaS851S0100000_20(this, 111));
        }
        InterfaceC843780Wwf interfaceC843780WwfW0 = w0();
        if (interfaceC843780WwfW0 != null) {
            lValueOf = Long.valueOf(interfaceC843780WwfW0.getCurrentPlayPosition());
        } else {
            lValueOf = null;
        }
        HashMap<String, String> commonParams = o0().Zk1();
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        c842870WvC.LIZJ(lValueOf, "video_timestamp");
        C843850Wwm.LIZ("ep_video_switch_half_screen", c842870WvC.LIZ);
    }
}
