package com.bytedance.android.ug.expore.widget.refactor;

import X.C08PR;
import X.C0XNL;
import X.C1112760exD;
import X.C1116950f3y;
import X.C1116960f3z;
import X.C19591011e5;
import X.InterfaceC934300aJN;
import X.InterpolatorC836940Wld;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS59S0100000_22;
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
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class FloatGuideVideoPlayerManager {
    public static FloatGuideVideoPlayerManager LJJIII;
    public final Context LIZ;
    public final C1112760exD LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public C1116950f3y LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public ISimPlayer LJIIIIZZ;
    public final C08PR LJIIIZ;
    public FloatWinMgr LJIIJ;
    public AudioManager LJIIJJI;
    public AudioFocusRequest LJIIL;
    public final C1116960f3z LJIILIIL;
    public WeakReference<View> LJIILJJIL;
    public WeakReference<Surface> LJIILL;
    public WeakReference<AppCompatSeekBar> LJIILLIIL;
    public WeakReference<View> LJIIZILJ;
    public int LJIJ;
    public ValueAnimator LJIJI;
    public final int LJIJJ;
    public final ACListenerS59S0100000_22 LJIJJLI;
    public final FloatGuideVideoPlayerManager$backAction$1 LJIL;
    public final ACListenerS62S0100000_25 LJJ;
    public final ACListenerS41S0100000_3 LJJI;
    public final ACListenerS41S0100000_3 LJJIFFI;
    public Long LJJII;

    public final C1116950f3y LJFF() {
        if (this.LJ == null) {
            this.LJ = this.LIZIZ.LIZIZ;
        }
        C1116950f3y c1116950f3y = this.LJ;
        Intrinsics.checkNotNull(c1116950f3y);
        return c1116950f3y;
    }

    public final void LIZLLL() {
        View view;
        LJIIJJI();
        LJIIL();
        WeakReference<View> weakReference = this.LJIIZILJ;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setAlpha(1.0f);
        }
    }

    public final boolean LJI() {
        ISimPlayer.IPlayState playState;
        ISimPlayer iSimPlayer = this.LJIIIIZZ;
        if (iSimPlayer == null || (playState = iSimPlayer.getPlayState()) == null || !playState.isPlaying()) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.LJIJI;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.LJIJI) != null) {
            valueAnimator.cancel();
        }
    }

    public final void LJIIL() {
        QmiHandler.removeMessages2(this.LJIIIZ, this.LIZJ);
        sendEmptyMessageDelayed(this.LIZJ, PageSessionHandleDelay.DEFAULT);
    }

    public final void LJIIIZ() {
        final View view;
        WeakReference<View> weakReference = this.LJIIZILJ;
        if (weakReference != null && (view = weakReference.get()) != null) {
            LJIIJJI();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(320L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(4));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03at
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
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 66));
            valueAnimatorOfFloat.start();
            this.LJIJI = valueAnimatorOfFloat;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(r0, r1) == 1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        r0 = r7.LJIIJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (r0 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r0.LJ() != true) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        r0 = r7.LIZIZ.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r0 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        r0.onFailed();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
    
        if (r0.intValue() == 1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        r0 = r7.LIZIZ.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
    
        if (r0 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        r0.onShow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008e, code lost:
    
        r0 = X.C1120160f99.LIZ();
        r7.LJIJ = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0094, code lost:
    
        if (r0 != 1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0096, code lost:
    
        com.ss.ttvideoengine.TTVideoEngine.setIntValue(961, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009b, code lost:
    
        r0 = com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService.Companion.get().createPlayer();
        r7.LJIIIIZZ = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a7, code lost:
    
        if (r0 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a9, code lost:
    
        r0.setLoop(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ac, code lost:
    
        r1 = r7.LJIIIIZZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ae, code lost:
    
        if (r1 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b0, code lost:
    
        r1.setOnUIPlayListener(new X.C934290aJM(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b8, code lost:
    
        r2 = new X.C2165608Tr();
        r2.LJIIJJI = true;
        r2.LJIIL = 2000;
        r0 = LJFF();
        r4 = r0.LIZ;
        r1 = r0.LIZIZ;
        r3 = (r4 * 1.0f) / r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d1, code lost:
    
        if (r1 <= r4) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        r1 = r7.LIZIZ.LIZIZ.LJFF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d9, code lost:
    
        r0 = java.lang.Math.min((int) (r1 * ((java.lang.Number) r7.LJFF.getValue()).intValue()), ((java.lang.Number) r7.LJFF.getValue()).intValue() - (((java.lang.Number) r7.LJII.getValue()).intValue() * 2));
        r4 = new kotlin.Pair(java.lang.Integer.valueOf(r0), java.lang.Integer.valueOf((int) (r0 / r3)));
        r2.LJI = new kotlin.Triple<>(r4.getFirst(), r4.getSecond(), null);
        r2.LIZ = new kotlin.jvm.internal.ALambdaS856S0100000_25(r7, 13);
        r2.LJIILIIL = new kotlin.jvm.internal.ALambdaS909S0100000_25(r7, 16);
        r2.LIZLLL = new Y.ACListenerS42S0100000_4(r7, 53);
        r2.LIZIZ = new kotlin.jvm.internal.ALambdaS856S0100000_25(r7, 14);
        r2.LIZJ = new com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager$playFloatGuideVideo$config$1$5(r7);
        r0 = new com.ss.android.ugc.aweme.floatwindow.FloatWinMgr(r2);
        r7.LJIIJ = r0;
        r0.LJIIIIZZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x015b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x015c, code lost:
    
        r1 = r7.LIZIZ.LIZIZ.LJI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager.LJIIJ():void");
    }

    public final void LIZJ(boolean z) {
        int i;
        View view;
        if (z) {
            postDelayed(new Runnable() { // from class: X.0f2I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(false);
                }
            }, 100L);
            return;
        }
        if (LJI()) {
            i = R.drawable.__res_0x7f081556;
        } else {
            i = R.drawable.__res_0x7f081557;
        }
        WeakReference<View> weakReference = this.LJIIZILJ;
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
        WeakReference<View> weakReference = this.LJIILJJIL;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setVisibility(8);
        }
        FloatWinMgr floatWinMgr = this.LJIIJ;
        if (floatWinMgr != null) {
            floatWinMgr.LIZIZ(bundle, null);
        }
        if (Intrinsics.areEqual(LJJIII, this)) {
            LJJIII = null;
        }
    }

    public final void LJII(int i) {
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        int i2 = i * 1000;
        long j = LJFF().LIZJ;
        ISimPlayer iSimPlayer = this.LJIIIIZZ;
        if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
            currentPosition = videoInfoProvider.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        long j2 = j - currentPosition;
        if (i2 > 0) {
            if (j2 >= i2) {
                ISimPlayer iSimPlayer2 = this.LJIIIIZZ;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.seek(((currentPosition + r7) * 100.0f) / j);
                    return;
                }
                return;
            }
            ISimPlayer iSimPlayer3 = this.LJIIIIZZ;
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
            ISimPlayer iSimPlayer4 = this.LJIIIIZZ;
            if (iSimPlayer4 == null) {
                return;
            }
            iSimPlayer4.seek(((currentPosition + i2) * 100.0f) / j);
            return;
        }
        ISimPlayer iSimPlayer5 = this.LJIIIIZZ;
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
        FloatWinMgr floatWinMgr = this.LJIIJ;
        if (floatWinMgr != null && floatWinMgr.LJ() && (weakReference = this.LJIILLIIL) != null && (appCompatSeekBar = weakReference.get()) != null) {
            sendEmptyMessageDelayed(this.LIZLLL, 300L);
            if (z) {
                appCompatSeekBar.setProgress(100);
                return;
            }
            if (this.LJJII == null) {
                this.LJJII = Long.valueOf(LJFF().LIZJ);
            }
            ISimPlayer iSimPlayer = this.LJIIIIZZ;
            if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            Long l = this.LJJII;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 1;
            }
            appCompatSeekBar.setProgress((int) (((0 + currentPosition) * 100.0f) / Math.max(jLongValue, 1L)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0f3z] */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager$backAction$1] */
    public FloatGuideVideoPlayerManager(Context context, C1112760exD config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = config;
        this.LIZJ = 10;
        this.LIZLLL = 20;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(7));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(11));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 457));
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.08PR
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    int i = msg.what;
                    FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = this.r;
                    if (i == floatGuideVideoPlayerManager.LIZJ) {
                        floatGuideVideoPlayerManager.LJIIIZ();
                    } else if (i == floatGuideVideoPlayerManager.LIZLLL) {
                        floatGuideVideoPlayerManager.LJIILIIL(false);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "FloatGuideVideoPlayerManager_<init>_H");
        this.LJIIIZ = (C08PR) transmitHandler;
        this.LJIILIIL = new AudioManager.OnAudioFocusChangeListener() { // from class: X.0f3z
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                if (i != 1) {
                    try {
                        FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = this.a;
                        if (!floatGuideVideoPlayerManager.LIZIZ.LIZIZ.LJII) {
                            FloatGuideVideoPlayerManager.LJIIIIZZ(floatGuideVideoPlayerManager, true, 2);
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            }
        };
        this.LJIJ = -1;
        this.LJIJJ = 15;
        this.LJIJJLI = new ACListenerS59S0100000_22(this, 23);
        this.LJIL = new View.OnClickListener() { // from class: com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager$backAction$1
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
                InterfaceC934300aJN interfaceC934300aJN = floatGuideVideoPlayerManager$backAction$1.a.LIZIZ.LIZJ;
                if (interfaceC934300aJN != null) {
                    interfaceC934300aJN.LIZIZ();
                }
                floatGuideVideoPlayerManager$backAction$1.a.LIZLLL();
                C19591011e5.LJ(AppContextManager.INSTANCE.getApplicationContext(), new ALambdaS853S0100000_22(floatGuideVideoPlayerManager$backAction$1.a, 456));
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
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.re.FloatGuideVideoPlayerManager$backAction$1", "com_bytedance_android_ug_expore_widget_refactor_FloatGuideVideoPlayerManager$backAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.LJJ = new ACListenerS62S0100000_25(this, 7);
        this.LJJI = new ACListenerS41S0100000_3(this, 258);
        this.LJJIFFI = new ACListenerS41S0100000_3(this, 257);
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

    public static void LJIIIIZZ(FloatGuideVideoPlayerManager floatGuideVideoPlayerManager, boolean z, int i) {
        ISimPlayer iSimPlayer;
        FloatWinMgr floatWinMgr;
        if (((i & 1) != 0 || !z || ((floatWinMgr = floatGuideVideoPlayerManager.LJIIJ) != null && floatWinMgr.LJ())) && (iSimPlayer = floatGuideVideoPlayerManager.LJIIIIZZ) != null) {
            iSimPlayer.pause();
        }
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
