package com.bytedance.ies.ugc.aweme.classroom.player.fullscreen;

import O.O;
import X.C0IOC;
import X.C1HS1;
import X.C2362091HRs;
import X.C2362101HRt;
import X.C2405331IzA;
import X.C842130Wu0;
import X.C844080Wx9;
import X.C845590Wza;
import X.InterfaceC2362121HRv;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.RunnableC2362131HRw;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController;
import com.bytedance.ies.ugc.aweme.classroom.player.EPVideoView;
import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoFullScreenOperator;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttvideoengine.utils.WeakHandler;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS161S0110000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class VideoFullScreenOperator implements C0IOC, KeyEvent.Callback, InterfaceC2362121HRv {
    public int A;
    public final EPVideoView a;
    public VideoScreenState b;
    public final Lazy c;
    public boolean d;
    public boolean e;
    public final Lazy f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakHandler f7641m;
    public ViewGroup n;
    public FrameLayout o;
    public C1HS1 p;
    public Window.Callback q;
    public final KeyEvent.DispatcherState r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public int f7642t;
    public int u;
    public int v;
    public int w;
    public final int[] x;
    public final C2362101HRt y;
    public ValueAnimator z;

    @Override // android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public final boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        return false;
    }

    public final EPPlayController LJIIJJI() {
        return this.a.getVideoPlayController$aweme_classroom_release();
    }

    public final int LJIIIIZZ() {
        return ((Number) this.f.getValue()).intValue();
    }

    public final Context LJIIIZ() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    public final void LJIILJJIL() {
        if (this.a.isUseSurfaceView()) {
            this.a.LJIILL();
        }
    }

    public final Activity LJIJI() {
        return C842130Wu0.LJI(LJIIIZ());
    }

    public final void LIZJ() {
        if (this.a.isUseSurfaceView()) {
            TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.1HS3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2282941EHh c2282941EHh = this.a.a.a;
                    ImageView imageView = c2282941EHh.c;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("frontCoverImageView");
                        imageView = null;
                    }
                    if (imageView.getVisibility() != 8) {
                        ImageView imageView2 = c2282941EHh.c;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("frontCoverImageView");
                            imageView2 = null;
                        }
                        imageView2.setVisibility(8);
                        ImageView imageView3 = c2282941EHh.c;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("frontCoverImageView");
                            imageView3 = null;
                        }
                        imageView3.setImageBitmap(null);
                    }
                }
            }, 50L);
        }
    }

    public final boolean LJIILL() {
        InterfaceC842820Wv7 videoStateInquirer = this.a.getVideoStateInquirer();
        if (!videoStateInquirer.LJ() && !videoStateInquirer.LIZ()) {
            return false;
        }
        return true;
    }

    public final void LJIJJ() {
        boolean z;
        Context applicationContext;
        int iLJIIIIZZ = LJIIIIZZ();
        if (!C2405331IzA.LIZ(iLJIIIIZZ) && iLJIIIIZZ != 1 && iLJIIIIZZ != 7 && iLJIIIIZZ != 9 && iLJIIIIZZ != 3) {
            z = false;
        } else {
            z = true;
        }
        if (this.l && z) {
            this.y.LIZLLL.remove(this);
            this.y.LIZLLL.add(this);
            C2362101HRt c2362101HRt = this.y;
            if (!c2362101HRt.LIZIZ) {
                if (c2362101HRt.LIZJ) {
                    QmiHandler.removeCallbacks2(c2362101HRt.LJFF, c2362101HRt.LJI);
                    c2362101HRt.LIZIZ = true;
                    c2362101HRt.LIZJ = false;
                    return;
                }
                try {
                    try {
                        if (c2362101HRt.LJ == null) {
                            Context context = c2362101HRt.LIZ;
                            if (context != null) {
                                applicationContext = context.getApplicationContext();
                            } else {
                                applicationContext = null;
                            }
                            c2362101HRt.LJ = new C2362091HRs(c2362101HRt, applicationContext);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.ful5.scr34", "doStartTrack", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C2362091HRs c2362091HRs = c2362101HRt.LJ;
                    if (c2362091HRs == null) {
                        return;
                    }
                    c2362091HRs.enable();
                    c2362101HRt.LIZIZ = true;
                } catch (IllegalStateException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.pl.ful5.scr34", "doStartTrack", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    C844080Wx9.LIZJ("ScreenOrientationHelper", e2);
                }
            }
        }
    }

    public final void LJIJJLI() {
        int width;
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, this.x);
        }
        int[] iArr = this.x;
        int height = 0;
        iArr[1] = RangesKt___RangesKt.coerceAtLeast(iArr[1] - C845590Wza.LIZJ(), 0);
        ViewGroup viewGroup2 = this.s;
        if (viewGroup2 != null) {
            width = viewGroup2.getWidth();
        } else {
            width = 0;
        }
        this.u = width;
        ViewGroup viewGroup3 = this.s;
        if (viewGroup3 != null) {
            height = viewGroup3.getHeight();
        }
        this.f7642t = height;
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            this.v = frameLayout.getWidth();
            this.w = frameLayout.getHeight();
        }
    }

    public static String LIZIZ(int i) {
        return C2405331IzA.LIZIZ(i);
    }

    public final void LJIIZILJ(int i) {
        this.k = true;
        this.f7641m.postDelayed(new Runnable() { // from class: X.1HS9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.k = false;
            }
        }, 200L);
        Activity activityLJIJI = LJIJI();
        if (activityLJIJI != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activityLJIJI, i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.pl.ful5.vid124", "reori2", "java/lang/Throwable", ProfileManager.VERSION);
                C844080Wx9.LIZJ("VideoFullScreenOperator", th);
                return;
            }
        }
        C844080Wx9.LIZ("VideoFullScreenOperator", O.C("requestOrientation ", LIZIZ(i)));
    }

    public VideoFullScreenOperator(EPVideoView videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        this.a = videoView;
        this.b = VideoScreenState.HALF;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 176));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 175));
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.l = true;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "VideoFullScreenOperator_<init>_handler");
        this.f7641m = weakHandler;
        this.r = new KeyEvent.DispatcherState();
        this.x = new int[2];
        this.y = new C2362101HRt(videoView.getContext());
        this.A = -1;
    }

    public static void LJIJ(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -1;
        layoutParams.height = -1;
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topToTop = 0;
            layoutParams2.bottomToBottom = 0;
            layoutParams2.startToStart = 0;
            layoutParams2.endToEnd = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
            return;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams3.gravity = 17;
            layoutParams3.leftMargin = 0;
            layoutParams3.topMargin = 0;
            return;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams4.addRule(13);
            layoutParams4.leftMargin = 0;
            layoutParams4.topMargin = 0;
            return;
        }
        if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
            return;
        }
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams5.gravity = 17;
        layoutParams5.leftMargin = 0;
        layoutParams5.topMargin = 0;
    }

    public final void LJIIL(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activityLJIJI = LJIJI();
        if (activityLJIJI != null) {
            if (z) {
                int i = this.A;
                Window window = activityLJIJI.getWindow();
                if (window != null) {
                    if (window.getAttributes() != null && (window.getAttributes().flags & 1024) == 1024) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                    }
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != i && i > 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), i);
                        return;
                    }
                    return;
                }
                return;
            }
            Window window2 = activityLJIJI.getWindow();
            if (window2 == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) == null) {
                return;
            }
            if (window2.getAttributes() != null && (window2.getAttributes().flags & 1024) == 1024) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 1024);
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) == 5638) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 5638);
        }
    }

    public final boolean LJIILLIIL(int i) {
        boolean z = false;
        if (i != -1 && i != 3) {
            if (this.h < 0 || this.i == 2 || this.j) {
                this.h = C842130Wu0.LIZIZ(LJIIIZ());
            }
            int i2 = this.h;
            if (i != i2) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needRequestOrientation ");
            sb.append(z);
            sb.append(", cur ");
            sb.append(LIZIZ(i2));
            sb.append(" , target ");
            sb.append(LIZIZ(i));
            C844080Wx9.LIZ("VideoFullScreenOperator", StringBuilderCache.release(sb));
            if (z) {
                LIZ(i, true);
            }
        }
        return z;
    }

    public final void LJFF(boolean z) {
        if (this.b != VideoScreenState.HALF) {
            return;
        }
        this.d = z;
        this.e = false;
        this.g = LJIIJ(true);
        if (LJIIJJI().LJ(this.g, false, this.d, this.e)) {
            return;
        }
        LJ(this.g, true, this.d, this.e);
        this.b = VideoScreenState.ENTERING_FULL;
        if (LJIILLIIL(this.g)) {
            LJIIZILJ(this.g);
            this.f7641m.sendMessageDelayed(Message.obtain(this.f7641m, 2, Boolean.valueOf(z)), 200L);
            this.j = false;
            return;
        }
        if (this.a.isUseSurfaceView() && this.a.getVideoStateInquirer().isPlaying()) {
            this.f7641m.sendMessageDelayed(Message.obtain(this.f7641m, 2, Boolean.valueOf(z)), 200L);
            this.j = false;
        } else {
            this.a.LJIILJJIL(new RunnableC2362131HRw(true, this, this.g, z, false));
        }
    }

    public final int LJIIJ(boolean z) {
        if (z) {
            if (LJIILL()) {
                if (C2405331IzA.LIZ(LJIIIIZZ())) {
                    return LJIIIIZZ();
                }
                if (LJIIIIZZ() == 3 && PadUtils.LIZJ()) {
                    return 3;
                }
                return 1;
            }
            int iLJIIIIZZ = LJIIIIZZ();
            if (iLJIIIIZZ != 1 && iLJIIIIZZ != 7 && iLJIIIIZZ != 9) {
                if (C2405331IzA.LIZ(LJIIIIZZ())) {
                    return LJIIIIZZ();
                }
                if (LJIIIIZZ() != 3) {
                    return 0;
                }
                if (!PadUtils.LIZJ()) {
                    C2362091HRs c2362091HRs = this.y.LJ;
                    if (c2362091HRs == null || c2362091HRs.LIZ != 8) {
                        return 0;
                    }
                    return 8;
                }
                return 3;
            }
            return LJIIIIZZ();
        }
        int iLJIIIIZZ2 = LJIIIIZZ();
        if (iLJIIIIZZ2 != 1 && iLJIIIIZZ2 != 7 && iLJIIIIZZ2 != 9) {
            if (C2405331IzA.LIZ(LJIIIIZZ())) {
                return LJIIIIZZ();
            }
            if (LJIIIIZZ() == 3) {
                if (PadUtils.LIZJ()) {
                    return 3;
                }
                return 1;
            }
            return LJIIIIZZ();
        }
        return 1;
    }

    @Override // X.C0IOC
    public final void handleMessage(Message message) {
        Integer numValueOf;
        final boolean zBooleanValue;
        Boolean bool = null;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
            if (numValueOf.intValue() == 1) {
                final int i = message.arg1;
                Object obj = message.obj;
                if (obj instanceof Boolean) {
                    bool = (Boolean) obj;
                }
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleSensorRotate  targetOrientation  ");
                sb.append(LIZIZ(i));
                sb.append(" isScreenOrientationChange ");
                sb.append(zBooleanValue);
                C844080Wx9.LIZ("VideoFullScreenOperator", StringBuilderCache.release(sb));
                if (PadUtils.LIZJ()) {
                    this.f7641m.post(new Runnable() { // from class: X.1HS2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            EPPlayController ePPlayControllerLJIIJJI = this.a.LJIIJJI();
                            int i2 = i;
                            boolean z = zBooleanValue;
                            Iterator<InterfaceC2362161HRz> it = ePPlayControllerLJIIJJI.c.iterator();
                            while (it.hasNext()) {
                                it.next().screenOrientationChangeBySensorRotate(i2, z, false);
                            }
                        }
                    });
                    return;
                }
                if (LJIILL()) {
                    return;
                }
                if (this.h < 0 || this.i == 2 || this.j) {
                    this.h = C842130Wu0.LIZIZ(LJIIIZ());
                }
                if (i == this.h || i == 9 || i == -1) {
                    return;
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (i == 1) {
                    if (this.b == VideoScreenState.FULL && !LJIILL() && this.y.LIZ()) {
                        LJI(true, false);
                        booleanRef.element = true;
                    }
                } else if (this.b == VideoScreenState.FULL) {
                    if (LJIILLIIL(i)) {
                        LJIIZILJ(i);
                    }
                } else if (this.y.LIZ()) {
                    LJFF(true);
                    booleanRef.element = true;
                }
                this.f7641m.post(new Runnable() { // from class: X.1HS0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EPPlayController ePPlayControllerLJIIJJI = this.a.LJIIJJI();
                        int i2 = i;
                        boolean z = zBooleanValue;
                        boolean z2 = booleanRef.element;
                        Iterator<InterfaceC2362161HRz> it = ePPlayControllerLJIIJJI.c.iterator();
                        while (it.hasNext()) {
                            it.next().screenOrientationChangeBySensorRotate(i2, z, z2);
                        }
                    }
                });
                return;
            }
            if (numValueOf.intValue() != 2 || this.b != VideoScreenState.ENTERING_FULL) {
                return;
            }
            Object obj2 = message.obj;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            this.a.LJIILJJIL(new RunnableC2362131HRw(true, this, this.g, ((Boolean) obj2).booleanValue(), false));
            this.j = true;
        }
    }

    @Override // android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i == 4) {
            event.startTracking();
            return true;
        }
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.b != VideoScreenState.FULL || i != 4 || keyEvent == null || !keyEvent.isTracking() || keyEvent.isCanceled()) {
            return false;
        }
        LJI(false, true);
        return true;
    }

    public final void LJIILIIL(boolean z, boolean z2) {
        Activity activityLJIJI;
        if (z) {
            if (!z2 && (activityLJIJI = LJIJI()) != null) {
                this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLJIJI.getWindow()));
            }
            Lazy lazy = PadUtils.LIZ;
            PadUtils.LIZ(new ALambdaS161S0110000_51(this, z2, 0), new ALambdaS882S0100000_51(this, 177));
            return;
        }
        LJIIL(true);
    }

    @Override // X.InterfaceC2362121HRv
    public final void LIZ(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScreenOrientationChanged :  targetOrientation ");
        sb.append(LIZIZ(i));
        sb.append(" isScreenModeChanged ");
        sb.append(z);
        C844080Wx9.LIZ("VideoFullScreenOperator", StringBuilderCache.release(sb));
        if (this.l && !this.k) {
            QmiHandler.removeMessages2(this.f7641m, 1);
            Message messageObtain = Message.obtain(this.f7641m, 1, i, 0);
            messageObtain.obj = Boolean.valueOf(z);
            this.f7641m.sendMessageDelayed(messageObtain, 200L);
        }
    }

    public final void LJI(boolean z, boolean z2) {
        if (this.b != VideoScreenState.FULL) {
            return;
        }
        this.g = LJIIJ(false);
        this.d = z;
        this.e = z2;
        if (LJIIJJI().LJ(this.g, true, this.d, this.e)) {
            return;
        }
        LJ(this.g, false, this.d, this.e);
        this.b = VideoScreenState.EXITING_FULL;
        if (LJIILLIIL(this.g)) {
            LJIIZILJ(this.g);
        }
        this.f7641m.post(new Runnable() { // from class: X.1HS5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoFullScreenOperator videoFullScreenOperator = this.a;
                videoFullScreenOperator.a.LJIILJJIL(new RunnableC2362131HRw(false, videoFullScreenOperator, videoFullScreenOperator.g, videoFullScreenOperator.d, videoFullScreenOperator.e));
            }
        });
    }

    public final void LJII(final Function1 function1, final Function1 function12, Function2 function2) {
        final EPVideoView ePVideoView = this.a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.z = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(function2, ePVideoView, 9));
        }
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.1HS7
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Function1 function13 = function1;
                    if (function13 != null) {
                        function13.invoke(ePVideoView);
                    }
                }
            });
        }
        ValueAnimator valueAnimator2 = this.z;
        if (valueAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.1HS6
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    function12.invoke(ePVideoView);
                }
            });
        }
        ValueAnimator valueAnimator3 = this.z;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(300L);
        }
        ValueAnimator valueAnimator4 = this.z;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void LIZLLL(int i, boolean z, boolean z2, boolean z3) {
        EPPlayController ePPlayControllerLJIIJJI = LJIIJJI();
        Iterator<InterfaceC2362161HRz> it = ePPlayControllerLJIIJJI.c.iterator();
        while (it.hasNext()) {
            it.next().onFullScreenChange(ePPlayControllerLJIIJJI.d, z, i, z2, z3);
        }
    }

    public final void LJ(int i, boolean z, boolean z2, boolean z3) {
        EPPlayController ePPlayControllerLJIIJJI = LJIIJJI();
        Iterator<InterfaceC2362161HRz> it = ePPlayControllerLJIIJJI.c.iterator();
        while (it.hasNext()) {
            it.next().onPreFullScreenChange(ePPlayControllerLJIIJJI.d, z, i, z2, z3);
        }
    }
}
