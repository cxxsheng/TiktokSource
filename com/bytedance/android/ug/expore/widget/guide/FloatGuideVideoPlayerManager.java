package com.bytedance.android.ug.expore.widget.guide;

import X.C08PP;
import X.C0XNL;
import X.C1117400f4h;
import X.C1120020f8v;
import X.C19591011e5;
import X.InterpolatorC836940Wld;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS62S0100000_25;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.expore.widget.guide.FloatGuideVideoPlayerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@Deprecated(message = "功能已迁移，线上实验开启后无问题即可下掉实现")
/* loaded from: classes19.dex */
public final class FloatGuideVideoPlayerManager {
    public static FloatGuideVideoPlayerManager LJJII;
    public final Context LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public C1120020f8v LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public ISimPlayer LJII;
    public final C08PP LJIIIIZZ;
    public FloatWinMgr LJIIIZ;
    public AudioManager LJIIJ;
    public AudioFocusRequest LJIIJJI;
    public final C1117400f4h LJIIL;
    public WeakReference<View> LJIILIIL;
    public WeakReference<Surface> LJIILJJIL;
    public WeakReference<AppCompatSeekBar> LJIILL;
    public WeakReference<View> LJIILLIIL;
    public int LJIIZILJ;
    public ValueAnimator LJIJ;
    public final int LJIJI;
    public final ACListenerS41S0100000_3 LJIJJ;
    public final FloatGuideVideoPlayerManager$backAction$1 LJIJJLI;
    public final ACListenerS62S0100000_25 LJIL;
    public final ACListenerS41S0100000_3 LJJ;
    public final ACListenerS41S0100000_3 LJJI;
    public Long LJJIFFI;

    public final boolean LJI() {
        FloatWinMgr floatWinMgr = this.LJIIIZ;
        if (floatWinMgr == null || !floatWinMgr.LJ()) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        View view;
        LJIIJJI();
        LJIIL();
        WeakReference<View> weakReference = this.LJIILLIIL;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setAlpha(1.0f);
        }
    }

    public final boolean LJII() {
        ISimPlayer.IPlayState playState;
        ISimPlayer iSimPlayer = this.LJII;
        if (iSimPlayer == null || (playState = iSimPlayer.getPlayState()) == null || !playState.isPlaying()) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.LJIJ;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.LJIJ) != null) {
            valueAnimator.cancel();
        }
    }

    public final void LJIIL() {
        QmiHandler.removeMessages2(this.LJIIIIZZ, this.LIZIZ);
        sendEmptyMessageDelayed(this.LIZIZ, PageSessionHandleDelay.DEFAULT);
    }

    public final void LJIIJ() {
        final View view;
        WeakReference<View> weakReference = this.LJIILLIIL;
        if (weakReference != null && (view = weakReference.get()) != null) {
            LJIIJJI();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(320L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(4));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03as
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(8);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    view.setVisibility(0);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 63));
            valueAnimatorOfFloat.start();
            this.LJIJ = valueAnimatorOfFloat;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1120020f8v LJFF() {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.guide.FloatGuideVideoPlayerManager.LJFF():X.0f8v");
    }

    public final void LIZJ(boolean z) {
        int i;
        View view;
        if (z) {
            postDelayed(new Runnable() { // from class: X.0f2F
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(false);
                }
            }, 100L);
            return;
        }
        if (LJII()) {
            i = R.drawable.__res_0x7f081556;
        } else {
            i = R.drawable.__res_0x7f081557;
        }
        WeakReference<View> weakReference = this.LJIILLIIL;
        ImageView imageView = null;
        if (weakReference != null && (view = weakReference.get()) != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ep);
        }
        if (!(imageView instanceof ImageView) || imageView == null) {
            return;
        }
        imageView.setImageResource(i);
    }

    public final void LJ(Bundle bundle) {
        View view;
        WeakReference<View> weakReference = this.LJIILIIL;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setVisibility(8);
        }
        FloatWinMgr floatWinMgr = this.LJIIIZ;
        if (floatWinMgr != null) {
            floatWinMgr.LIZIZ(bundle, null);
        }
        if (Intrinsics.areEqual(LJJII, this)) {
            LJJII = null;
        }
    }

    public final void LJIIIIZZ(int i) {
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        int i2 = i * 1000;
        long jLIZIZ = LJFF().LIZIZ();
        ISimPlayer iSimPlayer = this.LJII;
        if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
            currentPosition = videoInfoProvider.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        long j = jLIZIZ - currentPosition;
        if (i2 > 0) {
            if (j >= i2) {
                ISimPlayer iSimPlayer2 = this.LJII;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.seek(((currentPosition + r7) * 100.0f) / jLIZIZ);
                    return;
                }
                return;
            }
            ISimPlayer iSimPlayer3 = this.LJII;
            if (iSimPlayer3 == null) {
                return;
            }
            iSimPlayer3.seek(0.0f);
            return;
        }
        if (i2 >= 0) {
            return;
        }
        if (currentPosition >= Math.abs(i2)) {
            ISimPlayer iSimPlayer4 = this.LJII;
            if (iSimPlayer4 == null) {
                return;
            }
            iSimPlayer4.seek(((currentPosition + i2) * 100.0f) / jLIZIZ);
            return;
        }
        ISimPlayer iSimPlayer5 = this.LJII;
        if (iSimPlayer5 == null) {
            return;
        }
        iSimPlayer5.seek(0.0f);
    }

    public final void LJIILIIL(boolean z) {
        WeakReference<AppCompatSeekBar> weakReference;
        AppCompatSeekBar appCompatSeekBar;
        long currentPosition;
        long jLongValue;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        FloatWinMgr floatWinMgr = this.LJIIIZ;
        if (floatWinMgr != null && floatWinMgr.LJ() && (weakReference = this.LJIILL) != null && (appCompatSeekBar = weakReference.get()) != null) {
            sendEmptyMessageDelayed(this.LIZJ, 300L);
            if (z) {
                appCompatSeekBar.setProgress(100);
                return;
            }
            if (this.LJJIFFI == null) {
                this.LJJIFFI = Long.valueOf(LJFF().LIZIZ());
            }
            ISimPlayer iSimPlayer = this.LJII;
            if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            Long l = this.LJJIFFI;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 1;
            }
            appCompatSeekBar.setProgress((int) (((0 + currentPosition) * 100.0f) / Math.max(jLongValue, 1L)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0f4h] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.bytedance.android.ug.expore.widget.guide.FloatGuideVideoPlayerManager$backAction$1] */
    public FloatGuideVideoPlayerManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = 10;
        this.LIZJ = 20;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(6));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(10));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 65));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.08PP
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    int i = msg.what;
                    FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = this.r;
                    if (i == floatGuideVideoPlayerManager.LIZIZ) {
                        floatGuideVideoPlayerManager.LJIIJ();
                    } else if (i == floatGuideVideoPlayerManager.LIZJ) {
                        floatGuideVideoPlayerManager.LJIILIIL(false);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "FloatGuideVideoPlayerManager_<init>_H");
        this.LJIIIIZZ = (C08PP) transmitHandler;
        this.LJIIL = new AudioManager.OnAudioFocusChangeListener() { // from class: X.0f4h
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                if (i != 1) {
                    try {
                        FloatGuideVideoPlayerManager.LJIIIZ(this.a, true, 2);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            }
        };
        this.LJIIZILJ = -1;
        this.LJIJI = 15;
        this.LJIJJ = new ACListenerS41S0100000_3(this, 255);
        this.LJIJJLI = new View.OnClickListener() { // from class: com.bytedance.android.ug.expore.widget.guide.FloatGuideVideoPlayerManager$backAction$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PendingIntent.CanceledException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, FloatGuideVideoPlayerManager$backAction$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(FloatGuideVideoPlayerManager$backAction$1 floatGuideVideoPlayerManager$backAction$1, View view) throws PendingIntent.CanceledException {
                floatGuideVideoPlayerManager$backAction$1.a.LIZLLL();
                C19591011e5.LJ(AppContextManager.INSTANCE.getApplicationContext(), new ALambdaS835S0100000_4(floatGuideVideoPlayerManager$backAction$1.a, 64));
                String simpleName = null;
                floatGuideVideoPlayerManager$backAction$1.a.LJ(null);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(floatGuideVideoPlayerManager$backAction$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.gu.FloatGuideVideoPlayerManager$backAction$1", "com_bytedance_android_ug_expore_widget_guide_FloatGuideVideoPlayerManager$backAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.LJIL = new ACListenerS62S0100000_25(this, 6);
        this.LJJ = new ACListenerS41S0100000_3(this, 256);
        this.LJJI = new ACListenerS41S0100000_3(this, 254);
    }

    public static void LIZ(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, onClickListener);
        }
    }

    public static void LJIIIZ(FloatGuideVideoPlayerManager floatGuideVideoPlayerManager, boolean z, int i) {
        ISimPlayer iSimPlayer;
        if (((i & 1) == 0 && z && !floatGuideVideoPlayerManager.LJI()) || (iSimPlayer = floatGuideVideoPlayerManager.LJII) == null) {
            return;
        }
        iSimPlayer.pause();
    }

    public final void LIZIZ(ViewGroup viewGroup, int i, Integer num, Integer num2) {
        ViewGroup.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            if (num != null) {
                num.intValue();
                layoutParams.width = (int) UIUtils.dip2Px(this.LIZ, num.intValue() * 1.0f);
            }
            if (num2 != null) {
                num2.intValue();
                layoutParams.height = (int) UIUtils.dip2Px(this.LIZ, num2.intValue() * 1.0f);
            }
        }
    }
}
