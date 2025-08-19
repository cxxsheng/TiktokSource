package com.ss.android.ugc.aweme.face2face.v2.sharevideo;

import X.C08CP;
import X.C0W6H;
import X.C0XNL;
import X.C1381870lxG;
import X.C1383480lzr;
import X.C2227308hI;
import X.C556160Lkp;
import Y.AObjectS166S0100000_29;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.F2fMob;
import com.ss.android.ugc.aweme.face2face.v2.AwemeSource;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel;
import com.ss.android.ugc.aweme.face2face.v2.VideoShareState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class F2FShareVideoView extends FrameLayout {
    public final Lazy A;
    public boolean a;
    public User b;
    public final CoroutineScope c;
    public final Set<String> d;
    public VideoShareState e;
    public int f;
    public String g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public ValueAnimator k;
    public ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9728m;
    public final int n;
    public final int o;
    public final int p;
    public final Lazy q;
    public final Lazy r;
    public ValueAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f9729t;
    public final Lazy u;
    public final int v;
    public final int w;
    public final int x;
    public final Lazy y;
    public final Lazy z;

    public final int getEntranceType() {
        return this.f;
    }

    private final SmartImageView getCover() {
        return (SmartImageView) this.h.getValue();
    }

    private final TextView getSubtitle() {
        return (TextView) this.r.getValue();
    }

    private final View getSubtitleLoading() {
        return (View) this.u.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.i.getValue();
    }

    private final TextView getTitlePostfix() {
        return (TextView) this.f9728m.getValue();
    }

    public final TextView getAction() {
        return (TextView) this.A.getValue();
    }

    public final TextView getGuide() {
        return (TextView) this.z.getValue();
    }

    public final View getLine() {
        return (View) this.y.getValue();
    }

    public final View getSubtitleLayout() {
        return (View) this.q.getValue();
    }

    public final View getTitleLayout() {
        return (View) this.j.getValue();
    }

    private final FragmentActivity getActivity() {
        ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityByContext = activityUtilActivity.getActivityByContext(context);
        if (activityByContext instanceof FragmentActivity) {
            return (FragmentActivity) activityByContext;
        }
        return null;
    }

    public final F2FUserViewModel getVm() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return (F2FUserViewModel) new ViewModelProvider(activity).get(F2FUserViewModel.class);
        }
        return null;
    }

    public final void LIZIZ() {
        if (this.a) {
            return;
        }
        this.a = true;
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new F2FShareVideoView$onCreate$1(this, null), 3, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C556160Lkp.LIZ.LJJIIJ(C08CP.LIZ(new ALambdaS897S0100000_13(activity, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), new AObjectS166S0100000_29(this, 124));
        }
    }

    public static void LIZJ() {
        Vibrator vibrator;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        Object systemService = null;
        if (currentActivity != null) {
            systemService = currentActivity.getSystemService("vibrator");
        }
        if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createWaveform(new long[]{0, 50, 40, 100}, new int[]{0, 64, 0, 48}, -1));
            } else {
                vibrator.vibrate(new long[]{0, 50, 40, 100}, -1);
            }
        }
    }

    public final void setEntranceType(int i) {
        this.f = i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.v2.sha167.F2FShareVideoView", "com_ss_android_ugc_aweme_face2face_v2_sharevideo_F2FShareVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setCoverState(VideoShareState videoShareState) {
        Aweme aweme;
        Video video;
        UrlModel cover;
        int i = C1381870lxG.LIZ[videoShareState.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            F2FUserViewModel vm = getVm();
            if (vm != null && (aweme = vm.i) != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null && !Intrinsics.areEqual(this.g, cover.getUri())) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                lightenImageRequestBuilderLoad.into(getCover());
                lightenImageRequestBuilderLoad.display();
                this.g = cover.getUri();
                return;
            }
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) null);
        lightenImageRequestBuilderLoad2.into(getCover());
        lightenImageRequestBuilderLoad2.display();
        this.g = null;
    }

    public final void setState(VideoShareState videoShareState) {
        String uid;
        User userCl1;
        setCoverState(videoShareState);
        setTitleState(videoShareState);
        setSubtitleState(videoShareState);
        setGuideAndActionState(videoShareState);
        User user = this.b;
        User userCl12 = null;
        if (user != null) {
            String uid2 = user.getUid();
            F2FUserViewModel vm = getVm();
            if (vm != null && (userCl1 = vm.cl1()) != null) {
                uid = userCl1.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(uid2, uid)) {
                VideoShareState videoShareState2 = this.e;
                VideoShareState videoShareState3 = VideoShareState.SENDING;
                if (videoShareState2 == videoShareState3 && videoShareState == VideoShareState.SENT) {
                    LIZJ();
                } else if (videoShareState2 == videoShareState3 && videoShareState == VideoShareState.REJECTED) {
                    LIZJ();
                }
            }
        }
        if (videoShareState == VideoShareState.SENDING) {
            F2FUserViewModel vm2 = getVm();
            if (vm2 != null) {
                userCl12 = vm2.cl1();
            }
            this.b = userCl12;
        }
        if (videoShareState == VideoShareState.IDLE || videoShareState == VideoShareState.DISABLED) {
            LIZ(videoShareState, "show");
        }
        this.e = videoShareState;
    }

    private final void setGuideAndActionState(VideoShareState videoShareState) {
        switch (C1381870lxG.LIZ[videoShareState.ordinal()]) {
            case 1:
            case 4:
                View line = getLine();
                if (line != null) {
                    line.setVisibility(0);
                }
                TextView guide = getGuide();
                if (guide != null) {
                    guide.setVisibility(0);
                }
                TextView guide2 = getGuide();
                if (guide2 != null) {
                    String strLJIL = C0W6H.LIZIZ().LJIL();
                    if (strLJIL == null || strLJIL.length() <= 0) {
                        strLJIL = "和朋友一起抖一抖，面对面分享视频";
                    }
                    guide2.setText(strLJIL);
                }
                TextView action = getAction();
                if (action != null) {
                    action.setVisibility(8);
                    break;
                }
                break;
            case 2:
                View line2 = getLine();
                if (line2 != null) {
                    line2.setVisibility(0);
                }
                TextView guide3 = getGuide();
                if (guide3 != null) {
                    guide3.setVisibility(0);
                }
                TextView guide4 = getGuide();
                if (guide4 != null) {
                    String strLJIJJLI = C0W6H.LIZIZ().LJIJJLI();
                    if (strLJIJJLI == null || strLJIJJLI.length() <= 0) {
                        strLJIJJLI = "快去发现有趣视频，一起分享给朋友";
                    }
                    guide4.setText(strLJIJJLI);
                }
                TextView action2 = getAction();
                if (action2 != null) {
                    action2.setVisibility(8);
                    break;
                }
                break;
            case 3:
                TextView action3 = getAction();
                if (action3 != null) {
                    action3.setText("重试");
                }
                TextView action4 = getAction();
                if (action4 != null) {
                    action4.setBackgroundResource(R.drawable.__res_0x7f080b4e);
                }
                TextView action5 = getAction();
                if (action5 != null) {
                    action5.setTextColor(this.w);
                    break;
                }
                break;
            case 5:
                TextView action6 = getAction();
                if (action6 != null) {
                    String strLIZ = C0W6H.LIZIZ().LIZ();
                    if (strLIZ == null || strLIZ.length() <= 0) {
                        strLIZ = "功能内测，对方版本暂不可接收";
                    }
                    action6.setText(strLIZ);
                }
                TextView action7 = getAction();
                if (action7 != null) {
                    action7.setBackgroundResource(R.drawable.__res_0x7f080b4e);
                }
                TextView action8 = getAction();
                if (action8 != null) {
                    action8.setTextColor(this.x);
                    break;
                }
                break;
            case 6:
            case 8:
            case 9:
            case 10:
                TextView action9 = getAction();
                if (action9 != null) {
                    action9.setText("分享视频给对方");
                }
                TextView action10 = getAction();
                if (action10 != null) {
                    action10.setBackgroundResource(R.drawable.__res_0x7f080b4d);
                }
                TextView action11 = getAction();
                if (action11 != null) {
                    action11.setTextColor(this.v);
                    break;
                }
                break;
            case 7:
                TextView action12 = getAction();
                if (action12 != null) {
                    action12.setText("取消分享");
                }
                TextView action13 = getAction();
                if (action13 != null) {
                    action13.setBackgroundResource(R.drawable.__res_0x7f080b4e);
                }
                TextView action14 = getAction();
                if (action14 != null) {
                    action14.setTextColor(this.w);
                    break;
                }
                break;
        }
        if (this.e.isGuideVisible() && !videoShareState.isGuideVisible()) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 58));
            valueAnimatorOfFloat.setDuration(500L);
            if (this.e.delayAppearAnimator()) {
                valueAnimatorOfFloat.setStartDelay(250L);
            }
            valueAnimatorOfFloat.setInterpolator(new C1383480lzr());
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lxI
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    TextView action15 = this.a.getAction();
                    if (action15 != null) {
                        action15.setVisibility(0);
                    }
                    View line3 = this.a.getLine();
                    if (line3 != null) {
                        line3.setVisibility(8);
                    }
                    TextView guide5 = this.a.getGuide();
                    if (guide5 != null) {
                        guide5.setVisibility(8);
                    }
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setTitleState(com.ss.android.ugc.aweme.face2face.v2.VideoShareState r10) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FShareVideoView.setTitleState(com.ss.android.ugc.aweme.face2face.v2.VideoShareState):void");
    }

    public final void setSubtitleState(VideoShareState videoShareState) {
        TextView subtitle;
        TextView subtitle2;
        TextView subtitle3;
        switch (C1381870lxG.LIZ[videoShareState.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                View subtitleLoading = getSubtitleLoading();
                if (subtitleLoading != null) {
                    subtitleLoading.setVisibility(8);
                }
                TextView subtitle4 = getSubtitle();
                if (subtitle4 != null) {
                    subtitle4.setText("");
                    break;
                }
                break;
            case 7:
                F2FUserViewModel vm = getVm();
                if (vm != null && vm.cl1() != null && (subtitle3 = getSubtitle()) != null) {
                    String strLJJ = C0W6H.LIZIZ().LJJ();
                    if (strLJJ == null || strLJJ.length() <= 0) {
                        strLJJ = "等待接收，对方离开将分享失败";
                    }
                    subtitle3.setText(strLJJ);
                }
                TextView subtitle5 = getSubtitle();
                if (subtitle5 != null) {
                    subtitle5.setTextColor(this.n);
                }
                View subtitleLoading2 = getSubtitleLoading();
                if (subtitleLoading2 != null) {
                    subtitleLoading2.setVisibility(0);
                    break;
                }
                break;
            case 8:
                F2FUserViewModel vm2 = getVm();
                if (vm2 != null && vm2.cl1() != null && (subtitle2 = getSubtitle()) != null) {
                    subtitle2.setText("对方已接收");
                }
                TextView subtitle6 = getSubtitle();
                if (subtitle6 != null) {
                    subtitle6.setTextColor(this.o);
                }
                View subtitleLoading3 = getSubtitleLoading();
                if (subtitleLoading3 != null) {
                    subtitleLoading3.setVisibility(8);
                    break;
                }
                break;
            case 9:
                F2FUserViewModel vm3 = getVm();
                if (vm3 != null && vm3.cl1() != null && (subtitle = getSubtitle()) != null) {
                    subtitle.setText("对方拒绝接收你的分享");
                }
                TextView subtitle7 = getSubtitle();
                if (subtitle7 != null) {
                    subtitle7.setTextColor(this.p);
                }
                View subtitleLoading4 = getSubtitleLoading();
                if (subtitleLoading4 != null) {
                    subtitleLoading4.setVisibility(8);
                    break;
                }
                break;
            case 10:
                TextView subtitle8 = getSubtitle();
                if (subtitle8 != null) {
                    subtitle8.setText("发送失败");
                }
                TextView subtitle9 = getSubtitle();
                if (subtitle9 != null) {
                    subtitle9.setTextColor(this.p);
                }
                View subtitleLoading5 = getSubtitleLoading();
                if (subtitleLoading5 != null) {
                    subtitleLoading5.setVisibility(8);
                    break;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        float alpha = 1.0f;
        float alpha2 = 0.0f;
        if (this.e.isSingleLine() && !videoShareState.isSingleLine()) {
            ValueAnimator valueAnimator = this.f9729t;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                ValueAnimator valueAnimator2 = this.f9729t;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.f9729t = null;
                View subtitleLayout = getSubtitleLayout();
                if (subtitleLayout != null) {
                    alpha2 = subtitleLayout.getAlpha();
                }
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(alpha2, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 59));
            valueAnimatorOfFloat.setDuration(500L);
            if (this.e.delayAppearAnimator()) {
                valueAnimatorOfFloat.setStartDelay(250L);
            }
            valueAnimatorOfFloat.setInterpolator(new C1383480lzr());
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lxK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    View subtitleLayout2 = this.a.getSubtitleLayout();
                    if (subtitleLayout2 != null) {
                        subtitleLayout2.setVisibility(0);
                    }
                }
            });
            valueAnimatorOfFloat.start();
            this.s = valueAnimatorOfFloat;
            return;
        }
        if (this.e.isSingleLine() || !videoShareState.isSingleLine()) {
            return;
        }
        ValueAnimator valueAnimator3 = this.s;
        if (valueAnimator3 != null && valueAnimator3.isRunning()) {
            ValueAnimator valueAnimator4 = this.s;
            if (valueAnimator4 != null) {
                valueAnimator4.cancel();
            }
            this.s = null;
            View subtitleLayout2 = getSubtitleLayout();
            if (subtitleLayout2 != null) {
                alpha = subtitleLayout2.getAlpha();
            }
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(alpha, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS213S0100000_29(this, 60));
        valueAnimatorOfFloat2.setDuration(500L);
        valueAnimatorOfFloat2.setInterpolator(new C1383480lzr());
        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lxL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View subtitleLayout3 = this.a.getSubtitleLayout();
                if (subtitleLayout3 != null) {
                    subtitleLayout3.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View subtitleLayout3 = this.a.getSubtitleLayout();
                if (subtitleLayout3 != null) {
                    subtitleLayout3.setVisibility(0);
                }
            }
        });
        valueAnimatorOfFloat2.start();
        this.f9729t = valueAnimatorOfFloat2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FShareVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4478, this);
        this.c = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.d = new LinkedHashSet();
        this.e = VideoShareState.LOADING;
        this.f = 65280;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 257));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 300));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 301));
        this.f9728m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 302));
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0615d8);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06103a);
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 299));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 298));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 170));
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060098);
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 297));
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 296));
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 295));
    }

    public final void LIZ(VideoShareState videoShareState, String str) {
        String aid;
        String value;
        String str2;
        User userCl1;
        User userCl12;
        AwemeSource awemeSource;
        Aweme aweme;
        String authorUid;
        Aweme aweme2;
        F2FUserViewModel vm;
        User userCl13;
        String uid;
        String uid2 = null;
        if (Intrinsics.areEqual(str, "show") && (vm = getVm()) != null && (userCl13 = vm.cl1()) != null && (uid = userCl13.getUid()) != null && uid.length() > 0 && !this.d.add(uid)) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("action_type", str);
        F2FUserViewModel vm2 = getVm();
        String str3 = "";
        if (vm2 == null || (aweme2 = vm2.i) == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("group_id", aid);
        F2FUserViewModel vm3 = getVm();
        if (vm3 != null && (aweme = vm3.i) != null && (authorUid = aweme.getAuthorUid()) != null) {
            str3 = authorUid;
        }
        eventMapBuilder.appendParam("author_id", str3);
        F2FUserViewModel vm4 = getVm();
        if (vm4 == null || (awemeSource = vm4.j) == null || (value = awemeSource.getValue()) == null) {
            value = AwemeSource.LAST_LIKE.getValue();
        }
        eventMapBuilder.appendParam("source", value);
        if (ArraysKt___ArraysKt.contains(new String[]{"show", "share", "cancel"}, str)) {
            Object objValueOf = "0";
            if (videoShareState != VideoShareState.DISABLED) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilder.appendParam("btn_type", str2);
            F2FUserViewModel vm5 = getVm();
            if (vm5 != null && (userCl12 = vm5.cl1()) != null) {
                uid2 = userCl12.getUid();
            }
            eventMapBuilder.appendParam("friend_uid", uid2);
            F2FUserViewModel vm6 = getVm();
            if (vm6 != null && (userCl1 = vm6.cl1()) != null) {
                objValueOf = Integer.valueOf(userCl1.getFollowStatus());
            }
            eventMapBuilder.appendParam("relation_tag", objValueOf);
        }
        eventMapBuilder.appendParam("enter_method", F2fMob.LIZ.get(Integer.valueOf(this.f)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_video_share", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FShareVideoView", "com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FShareVideoView", "mobF2FVideoShareEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/face2face/v2/VideoShareState;)V", "0");
    }
}
