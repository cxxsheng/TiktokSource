package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C0UYW;
import X.C842130Wu0;
import X.C842180Wu5;
import X.C844120WxD;
import X.C844740WyD;
import X.C845180Wyv;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import Y.ACListenerS45S0100000_8;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.ClassroomFeedbackViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.ClassroomFeedbackViewModel$getUnreadCount$2;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.FeedbackPresenter;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class FeedbackPresenter extends AbstractC843410Ww4 implements InterfaceC2362161HRz {

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f7624m = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomFeedbackViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), AFLambdaS318S0000000_20.get$arr$(82), 0);

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
    }

    public final ClassroomFeedbackViewModel x0() {
        return (ClassroomFeedbackViewModel) this.f7624m.getValue();
    }

    public final DuxImageView w0() {
        return (DuxImageView) getQuery().find(R.id.bmr).viewNullable();
    }

    public final void v0() {
        DuxImageView duxImageViewW0;
        int i;
        if (!Intrinsics.areEqual(p0(), Boolean.TRUE) && !C842180Wu5.LIZJ(this)) {
            DuxImageView duxImageViewW02 = w0();
            int i2 = 8;
            if (duxImageViewW02 != null) {
                if (x0().hl1().LIZLLL) {
                    i = 0;
                } else {
                    i = 8;
                }
                duxImageViewW02.setVisibility(i);
            }
            View viewViewNullable = getQuery().find(R.id.il__res_0x7f0a3b74).viewNullable();
            if (viewViewNullable != null) {
                if (x0().hl1().LIZJ) {
                    i2 = 0;
                }
                viewViewNullable.setVisibility(i2);
            }
            if (!x0().hl1().LJ && (duxImageViewW0 = w0()) != null && duxImageViewW0.getVisibility() == 0) {
                x0().il1(AFLambdaS377S0000000_19.get$arr$(108));
                C844120WxD.LIZLLL("show", o0().Zk1(), x0().hl1().LIZJ);
                return;
            }
            return;
        }
        DuxImageView duxImageViewW03 = w0();
        if (duxImageViewW03 != null) {
            C842130Wu0.LJ(duxImageViewW03);
        }
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        DuxImageView duxImageViewW0 = w0();
        if (duxImageViewW0 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageViewW0, new ACListenerS45S0100000_8(this, 0));
        }
        AbstractC374180Eez.cl1(x0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.FeedbackPresenter$initComponent$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0UYW) obj).LIZJ);
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.FeedbackPresenter$initComponent$2$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0UYW) obj).LIZLLL);
            }
        }, false, new FeedbackPresenter$initComponent$2$3(this, null), 124);
        c0().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Wxu
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onForeGround();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onForeGround() {
                FeedbackPresenter feedbackPresenter = this.a;
                if (C843810Wwi.LIZIZ(feedbackPresenter.W())) {
                    ClassroomFeedbackViewModel classroomFeedbackViewModelX0 = feedbackPresenter.x0();
                    classroomFeedbackViewModelX0.getClass();
                    C373940Eeb.LIZ(ViewModelKt.getViewModelScope(classroomFeedbackViewModelX0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), AFLambdaS433S0000000_20.get$arr$(2), new ClassroomFeedbackViewModel$getUnreadCount$2(classroomFeedbackViewModelX0, null), 2);
                }
            }
        });
        C845180Wyv c845180WyvM0 = m0();
        AbstractC374180Eez.dl1(c845180WyvM0, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.FeedbackPresenter$initComponent$4$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).getCourse();
            }
        }, false, false, null, new FeedbackPresenter$initComponent$4$2(c845180WyvM0, this, null), 62);
        C842180Wu5.LJIILJJIL(this, this);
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

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 interfaceC842820Wv7, String str, FirstFrameEvent firstFrameEvent) {
        C844740WyD.LIZIZ(interfaceC842820Wv7, firstFrameEvent);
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
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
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
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        DuxImageView duxImageViewW0;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        v0();
        if (!z && (duxImageViewW0 = w0()) != null && ViewExtensionsKt.isVisibile(duxImageViewW0)) {
            C844120WxD.LIZLLL("show", o0().Zk1(), x0().hl1().LIZJ);
        }
    }
}
