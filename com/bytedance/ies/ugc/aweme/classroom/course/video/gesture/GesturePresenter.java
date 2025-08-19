package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture;

import X.AbstractC374180Eez;
import X.AbstractC842730Wuy;
import X.C780202uT;
import X.C842180Wu5;
import X.C842640Wup;
import X.C842650Wuq;
import X.C842870WvC;
import X.C843850Wwm;
import X.C844740WyD;
import X.C845590Wza;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.view.VideoGestureLayout;
import com.bytedance.ies.ugc.aweme.classroom.course.video.speed.PlaySpeedMode;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class GesturePresenter extends AbsVolumePresenter implements InterfaceC2362161HRz {
    public boolean q;
    public boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f7613t;
    public Long p = 0L;
    public float u = 1.0f;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
    }

    public final Long z0() {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null) {
            return Long.valueOf(videoStateInquirer.getCurrentPlayPosition());
        }
        return null;
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        LessonState lessonStateE0;
        VideoInfo video;
        Double dValueOf;
        InterfaceC842820Wv7 videoStateInquirer = null;
        if (e0() != null && (lessonStateE0 = e0()) != null && (video = lessonStateE0.getVideo()) != null && (dValueOf = Double.valueOf(video.getDuration())) != null) {
            dValueOf.doubleValue();
        }
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.GesturePresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new GesturePresenter$initComponent$1$2(this, null), 62);
        final Context context = getQContext().context();
        Context context2 = QPresenterKt.getContext(this);
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ != null) {
            videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer();
        }
        ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(this, 50);
        Intrinsics.checkNotNullParameter(context2, "context");
        C842640Wup c842640Wup = new C842640Wup(context2, videoStateInquirer);
        aLambdaS904S0100000_20.invoke(new C842650Wuq(c842640Wup));
        final VideoGestureListener videoGestureListener = new VideoGestureListener(c842640Wup);
        final ALambdaS904S0100000_20 aLambdaS904S0100000_202 = new ALambdaS904S0100000_20(this, 51);
        ((VideoGestureLayout) getQuery().find(R.id.tkw).view()).setGestureDetector(new AbstractC842730Wuy(context, videoGestureListener, aLambdaS904S0100000_202) { // from class: X.0Wuz
            public final Function1<MotionEvent, Unit> LIZIZ;

            @Override // X.AbstractC842730Wuy, android.view.GestureDetector
            public final boolean onTouchEvent(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                boolean zOnTouchEvent = super.onTouchEvent(ev);
                this.LIZIZ.invoke(ev);
                return zOnTouchEvent;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, videoGestureListener);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(videoGestureListener, "listener");
                Intrinsics.checkNotNullParameter(aLambdaS904S0100000_202, "afterOnTouchEvent");
                this.LIZIZ = aLambdaS904S0100000_202;
            }
        });
        C842180Wu5.LJIILJJIL(this, this);
    }

    public final void y0(boolean z) {
        float currentSpeed;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        InterfaceC842820Wv7 videoStateInquirer;
        this.q = z;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ2 != null && (videoStateInquirer = interfaceC843780WwfLIZIZ2.getVideoStateInquirer()) != null) {
            currentSpeed = videoStateInquirer.getCurrentSpeed();
        } else {
            currentSpeed = 1.0f;
        }
        n0().jl1(z);
        QLiveData<C780202uT> qLiveData = a0().d;
        PlaySpeedMode playSpeedMode = PlaySpeedMode.THREE;
        qLiveData.setValue(new C780202uT(z, playSpeedMode.getSpeedValue()));
        if (z) {
            this.u = currentSpeed;
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ3 = C842180Wu5.LIZIZ(this);
            if (interfaceC843780WwfLIZIZ3 != null) {
                interfaceC843780WwfLIZIZ3.setSpeed(playSpeedMode.getSpeedValue());
            }
            this.p = z0();
            return;
        }
        if (currentSpeed != this.u && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null) {
            interfaceC843780WwfLIZIZ.setSpeed(this.u);
        }
        Long l = this.p;
        Long lZ0 = z0();
        HashMap<String, String> commonParams = o0().Zk1();
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        c842870WvC.LIZJ(l, "video_timestamp_begin");
        c842870WvC.LIZJ(lZ0, "video_timestamp_end");
        C843850Wwm.LIZ("ep_video_long_press", c842870WvC.LIZ);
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
        final ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        final ConstraintSet constraintSet = new ConstraintSet();
        View view = getView();
        if (view instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) view;
        } else {
            constraintLayout = null;
        }
        if (C842180Wu5.LJIIJ(this)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._408_res_0x7f0ac8ef);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f080ffe);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cab);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f080ffe);
            }
            if (constraintLayout != null) {
                constraintSet.clone(constraintLayout);
                constraintSet.setMargin(R.id._1oi_res_0x7f0ab40b, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + C845590Wza.LIZJ());
                constraintSet.constrainWidth(R.id._408_res_0x7f0ac8ef, DuxUnitExtensionKt.dp2px(188));
                constraintSet.constrainWidth(R.id.cab, DuxUnitExtensionKt.dp2px(188));
                constraintSet.applyTo(constraintLayout);
            }
        } else if (C842180Wu5.LJI(this) && constraintLayout != null) {
            constraintSet.clone(constraintLayout);
            constraintSet.setMargin(R.id._1oi_res_0x7f0ab40b, 3, DuxUnitExtensionKt.dp2px(16));
            constraintSet.applyTo(constraintLayout);
        }
        if (C842180Wu5.LIZJ(this) && constraintLayout != null) {
            TimonTransmit.android_view_View_postOnAnimation(constraintLayout, new Runnable() { // from class: X.0BpR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredWidth = constraintLayout.getMeasuredWidth();
                    if (measuredWidth > 0) {
                        int i2 = measuredWidth / 3;
                        constraintSet.clone(constraintLayout);
                        constraintSet.constrainWidth(R.id._408_res_0x7f0ac8ef, i2);
                        constraintSet.constrainWidth(R.id.cab, i2);
                        constraintSet.applyTo(constraintLayout);
                    }
                }
            });
        }
    }
}
