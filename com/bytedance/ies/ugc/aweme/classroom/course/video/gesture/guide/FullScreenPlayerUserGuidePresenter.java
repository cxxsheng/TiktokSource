package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide;

import X.AbstractC843410Ww4;
import X.C504001r1;
import X.C842180Wu5;
import X.C842900WvF;
import X.C842920WvH;
import X.C842950WvK;
import X.C844740WyD;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import X.RunnableC842890WvE;
import Y.ACListenerS49S0100000_12;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.utils.UserGuideHelper;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AccountUtils;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class FullScreenPlayerUserGuidePresenter extends AbstractC843410Ww4 implements InterfaceC2362161HRz {

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f7615m = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C842920WvH.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), AFLambdaS318S0000000_20.get$arr$(82), 0);
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 101));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 103));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 102));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 104));
    public Job r;
    public GuideType s;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GuideType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GuideType[] $VALUES;
        public static final GuideType BRIGHTNESS;
        public static final GuideType DOUBLE_TAP;
        public static final GuideType LONG_PRESS;
        public static final GuideType VOLUME;
        public final Alignment alignment;
        public final int hintRes;
        public final String lottieAnimName;

        public static EnumEntries<GuideType> getEntries() {
            return $ENTRIES;
        }

        public final Alignment getAlignment() {
            return this.alignment;
        }

        public final int getHintRes() {
            return this.hintRes;
        }

        public final String getLottieAnimName() {
            return this.lottieAnimName;
        }

        public static GuideType[] values() {
            return (GuideType[]) $VALUES.clone();
        }

        public final GuideType nextType() {
            int i = C842900WvF.LIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return null;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return DOUBLE_TAP;
                }
                return LONG_PRESS;
            }
            return VOLUME;
        }

        static {
            GuideType guideType = new GuideType("BRIGHTNESS", 0, Alignment.START, R.string.__res_0x7f11145b, "player_anim/classroom_player_user_guide_swipe_up_down.json");
            BRIGHTNESS = guideType;
            GuideType guideType2 = new GuideType("VOLUME", 1, Alignment.END, R.string.__res_0x7f11145e, "player_anim/classroom_player_user_guide_swipe_up_down.json");
            VOLUME = guideType2;
            Alignment alignment = Alignment.CENTER;
            GuideType guideType3 = new GuideType("LONG_PRESS", 2, alignment, R.string.__res_0x7f11145d, "player_anim/classroom_player_user_guide_long_press.json");
            LONG_PRESS = guideType3;
            GuideType guideType4 = new GuideType("DOUBLE_TAP", 3, alignment, R.string.__res_0x7f11145c, "player_anim/classroom_double_tap.json");
            DOUBLE_TAP = guideType4;
            GuideType[] guideTypeArr = {guideType, guideType2, guideType3, guideType4};
            $VALUES = guideTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(guideTypeArr);
        }

        public static GuideType valueOf(String str) {
            return (GuideType) Enum.valueOf(GuideType.class, str);
        }

        public GuideType(String str, int i, Alignment alignment, int i2, String str2) {
            this.alignment = alignment;
            this.hintRes = i2;
            this.lottieAnimName = str2;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Alignment {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Alignment[] $VALUES;
        public static final Alignment CENTER;
        public static final Alignment END;
        public static final Alignment START;

        public static EnumEntries<Alignment> getEntries() {
            return $ENTRIES;
        }

        public static Alignment[] values() {
            return (Alignment[]) $VALUES.clone();
        }

        static {
            Alignment alignment = new Alignment("CENTER", 0);
            CENTER = alignment;
            Alignment alignment2 = new Alignment("START", 1);
            START = alignment2;
            Alignment alignment3 = new Alignment("END", 2);
            END = alignment3;
            Alignment[] alignmentArr = {alignment, alignment2, alignment3};
            $VALUES = alignmentArr;
            $ENTRIES = EnumEntriesKt.enumEntries(alignmentArr);
        }

        public static Alignment valueOf(String str) {
            return (Alignment) Enum.valueOf(Alignment.class, str);
        }

        public Alignment(String str, int i) {
        }
    }

    public static boolean v0() {
        if (C504001r1.LIZ() && !PadUtils.LIZJ()) {
            return true;
        }
        return false;
    }

    public final DuxImageView w0() {
        return (DuxImageView) this.n.getValue();
    }

    public final LottieAnimationView y0() {
        return (LottieAnimationView) this.p.getValue();
    }

    public final Drawable x0() {
        if (C842180Wu5.LJIIJ(this)) {
            return C842950WvK.LIZLLL(getQContext().context(), R.drawable.__res_0x7f080ffe);
        }
        if (C842180Wu5.LIZJ(this)) {
            return C842950WvK.LIZLLL(getQContext().context(), R.drawable.__res_0x7f080ffc);
        }
        return null;
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        C842180Wu5.LJIILJJIL(this, this);
    }

    public final void B0(boolean z) {
        if (z) {
            Job job = this.r;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.r = null;
        }
        ((BaseStateViewModel) this.f7615m.getValue()).il1(AFLambdaS378S0000000_20.get$arr$(33));
        this.s = null;
        y0().setProgress(0.0f);
        y0().cancelAnimation();
        ViewExtensionsKt.makeGone(getView());
    }

    public final void z0(boolean z) {
        if (z) {
            ViewExtensionsKt.LJII(w0());
            ViewExtensionsKt.LJII((View) this.o.getValue());
            y0().cancelAnimation();
        } else {
            ViewExtensionsKt.LJIIIIZZ(w0());
            ViewExtensionsKt.LJIIIIZZ((View) this.o.getValue());
            y0().playAnimation();
        }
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
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        InterfaceC842820Wv7 videoStateInquirer2;
        EPPlayerState currentState;
        IBaseHostStorage iBaseHostStorage;
        IBaseHostStorage iBaseHostStorage2;
        final ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (!v0() ? !(UserGuideHelper.LIZIZ() || Intrinsics.areEqual(m0().hl1().isTrialMode(), Boolean.TRUE)) : !(UserGuideHelper.LIZJ() || Intrinsics.areEqual(m0().hl1().isTrialMode(), Boolean.TRUE))) {
            if (z && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null && (videoStateInquirer2 = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null && (currentState = videoStateInquirer2.getCurrentState()) != null && currentState.getStatus() <= EPPlayerState.STATE_COMPLETED.getStatus()) {
                w0().setImageDrawable(x0());
                final ConstraintSet constraintSet = new ConstraintSet();
                View view = getView();
                if ((view instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) view) != null) {
                    if (C842180Wu5.LJIIJ(this)) {
                        constraintSet.clone(constraintLayout);
                        constraintSet.constrainWidth(R.id._302_res_0x7f0ac29f, DuxUnitExtensionKt.dp2px(188));
                        constraintSet.applyTo(constraintLayout);
                    } else if (C842180Wu5.LJII(this)) {
                        TimonTransmit.android_view_View_postOnAnimation(constraintLayout, new Runnable() { // from class: X.0BpS
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int measuredWidth = constraintLayout.getMeasuredWidth();
                                if (measuredWidth > 0) {
                                    constraintSet.clone(constraintLayout);
                                    constraintSet.constrainWidth(R.id._302_res_0x7f0ac29f, measuredWidth / 3);
                                    constraintSet.applyTo(constraintLayout);
                                }
                            }
                        });
                    }
                    getView().bringToFront();
                }
                ((BaseStateViewModel) this.f7615m.getValue()).il1(AFLambdaS378S0000000_20.get$arr$(32));
                String strLIZ = AccountUtils.LIZ();
                if (!AccountUtils.LIZIZ(strLIZ) && (iBaseHostStorage2 = (IBaseHostStorage) UserGuideHelper.LIZ.getValue()) != null) {
                    iBaseHostStorage2.storeBoolean("ep_classroom_video_lesson_user_guide_repo", strLIZ, true);
                }
                String strLIZ2 = AccountUtils.LIZ();
                if (!AccountUtils.LIZIZ(strLIZ2) && (iBaseHostStorage = (IBaseHostStorage) UserGuideHelper.LIZ.getValue()) != null) {
                    iBaseHostStorage.storeBoolean("ep_classroom_video_lesson_user_guide", strLIZ2, true);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS49S0100000_12(this, 5));
                TimonTransmit.android_view_View_postOnAnimation(getView(), new RunnableC842890WvE(this, GuideType.BRIGHTNESS));
                return;
            }
            B0(true);
            return;
        }
        B0(true);
    }
}
