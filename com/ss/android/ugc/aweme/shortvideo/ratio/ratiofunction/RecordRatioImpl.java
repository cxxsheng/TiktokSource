package com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction;

import X.C0RA2;
import X.C0RAG;
import X.C0RAH;
import X.C0RAN;
import X.C0RAO;
import X.C0RAP;
import X.C0RAQ;
import X.C1339120kqJ;
import X.C1G59;
import X.C547901y6;
import X.C695360R9f;
import X.C695370R9g;
import X.C695490R9s;
import X.C695520R9v;
import X.HandlerC285110Azi;
import X.InterfaceC695430R9m;
import X.InterfaceC705130ReW;
import android.animation.Animator;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction.RecordRatioImpl;
import com.ss.android.ugc.aweme.shortvideo.record.AnimType;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$showExpandAnim$3;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$showExpandAnim$6;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$showShrinkAnim$3;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$showShrinkAnim$6;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS22S0310000_16;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS34S0300100_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class RecordRatioImpl implements InterfaceC705130ReW<InterfaceC695430R9m>, InterfaceC695430R9m {
    public final C0RAP a;
    public final LifecycleOwner b;
    public final ShortVideoContext c;
    public Animator d;
    public Animator e;
    public int f;
    public int g;
    public RoundedCornerMaskView h;
    public ImageView i;
    public C695360R9f j;
    public C695360R9f k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f12510m;
    public final List<C0RAO> n;
    public final List<C0RAO> o;
    public final List<C0RAH> p;
    public final HandlerC285110Azi q;
    public Function0<Unit> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f12511t;
    public final Lazy u;
    public View v;

    @Override // X.InterfaceC695430R9m
    public final void LJFF(int i, int i2) {
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIIIIZZ(Function6<? super C695360R9f, ? super C695360R9f, ? super Float, ? super Integer, ? super Integer, ? super Float, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC705130ReW
    public final C0RA2 getApi() {
        return this;
    }

    @Override // X.InterfaceC695430R9m
    public final boolean LIZ() {
        if (this.f != 2 && this.g != 2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC695430R9m
    public final void hide() {
        View view = this.v;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordRatio");
            view = null;
        }
        view.setVisibility(8);
    }

    @Override // X.InterfaceC695430R9m
    public final void show() {
        View view = this.v;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordRatio");
            view = null;
        }
        view.setVisibility(0);
    }

    @Override // X.InterfaceC695430R9m
    public final void LIZLLL() {
        RoundedCornerMaskView roundedCornerMaskView;
        C695360R9f c695360R9f = this.j;
        if (c695360R9f != null && (roundedCornerMaskView = this.h) != null) {
            roundedCornerMaskView.LIZ(c695360R9f.LIZJ, c695360R9f.LIZ, c695360R9f.LIZIZ);
        }
    }

    @Override // X.InterfaceC705130ReW
    public final void onDestroy() {
        Animator animator = this.d;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.e;
        if (animator2 != null) {
            animator2.end();
        }
        ((ArrayList) this.n).clear();
        ((ArrayList) this.o).clear();
        this.r = null;
    }

    public final void LJIJJLI() {
        C695360R9f c695360R9f;
        C695360R9f c695360R9f2;
        Animator animator = this.e;
        if (animator != null) {
            if (animator.isRunning()) {
                animator.end();
            } else {
                animator.cancel();
            }
        }
        Animator animator2 = this.d;
        if (animator2 != null) {
            if (animator2.isRunning()) {
                animator2.end();
            } else {
                animator2.cancel();
            }
        }
        RoundedCornerMaskView roundedCornerMaskView = this.h;
        if (roundedCornerMaskView == null || (c695360R9f = this.j) == null || (c695360R9f2 = this.k) == null) {
            return;
        }
        this.d = RecordRatioUtils.LIZ(roundedCornerMaskView, c695360R9f, c695360R9f2, false);
        this.e = RecordRatioUtils.LIZ(roundedCornerMaskView, c695360R9f, c695360R9f2, true);
    }

    @Override // X.InterfaceC695430R9m
    public final void remove() {
        C0RAN c0ran = (C0RAN) this.u.getValue();
        View child = this.v;
        if (child == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordRatio");
            child = null;
        }
        C0RAQ layer = C0RAQ.LIZ;
        Intrinsics.checkNotNullParameter(c0ran, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(layer, "layer");
        c0ran.getCkCameraViewLikeFunction().LIZIZ(child, layer);
    }

    @Override // X.InterfaceC705130ReW
    public final void init() throws Throwable {
        View child = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getActivity()), R.layout.__res_0x7f0d2e91, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(8);
        C0RAN c0ran = (C0RAN) this.u.getValue();
        View view = this.v;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordRatio");
        } else {
            child = view;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        C0RAQ layer = C0RAQ.LIZ;
        Intrinsics.checkNotNullParameter(c0ran, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(layer, "layer");
        c0ran.getCkCameraViewLikeFunction().LJ(child, layoutParams, layer);
        this.h = (RoundedCornerMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vog);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ne__res_0x7f0a5a4e);
        if (!RecordComponentsPerfExperiment.LIZ()) {
            LJIJJLI();
        }
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIJJ() {
        boolean z;
        C695370R9g c695370R9gLIZLLL = RecordRatioUtils.LIZLLL(this.a.getActivity(), null, new ALambdaS953S0100000_16(this, 35));
        C695360R9f c695360R9f = c695370R9gLIZLLL.LIZ;
        C695360R9f c695360R9f2 = c695370R9gLIZLLL.LIZIZ;
        if (Intrinsics.areEqual(c695360R9f2, this.k) && Intrinsics.areEqual(c695360R9f, this.j)) {
            z = false;
        } else {
            z = true;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Relayout: ");
        sb.append(z);
        sb.append(", newShrunkMaskView: ");
        sb.append(c695360R9f);
        sb.append(" shrunkMaskView: ");
        sb.append(this.j);
        sb.append(",newExpandedMaskView: ");
        sb.append(c695360R9f2);
        sb.append(", expandedMaskView: ");
        sb.append(this.k);
        C1G59.LJIILJJIL(c1339120kqJ, "RecordRatioImpl Photo 3:4", StringBuilderCache.release(sb));
        RoundedCornerMaskView roundedCornerMaskView = this.h;
        if (roundedCornerMaskView != null) {
            int i = this.s;
            float f = this.f12511t;
            roundedCornerMaskView.h = false;
            roundedCornerMaskView.c = i;
            roundedCornerMaskView.d = f;
            roundedCornerMaskView.invalidate();
        }
        if (z) {
            this.k = c695360R9f2;
            this.j = c695360R9f;
            LJIJJLI();
        }
    }

    @Override // X.InterfaceC695430R9m
    public final void LJ(C695360R9f maskViewData) {
        Intrinsics.checkNotNullParameter(maskViewData, "maskViewData");
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIILIIL(Function0<Unit> onHideBlur) {
        Intrinsics.checkNotNullParameter(onHideBlur, "onHideBlur");
        this.r = onHideBlur;
    }

    @Override // X.InterfaceC695430R9m
    public final void LJI(C695520R9v listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.n).add(listener);
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIIJJI(C695490R9s listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.o).add(listener);
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIILL(C0RAG interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.p).add(interceptor);
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIJ(AnimType animType) {
        String str;
        long j;
        Intrinsics.checkNotNullParameter(animType, "animType");
        AnimType animType2 = AnimType.SHRINK;
        if (animType == animType2) {
            str = "ratio_in";
        } else {
            str = "ratio_out";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (animType == animType2) {
            j = this.l;
        } else {
            j = this.f12510m;
        }
        C547901y6.LIZ(jCurrentTimeMillis - j, str);
    }

    public final void LJIL(final Function1<? super Animator, Unit> function1, final Function1<? super Animator, Unit> function12) {
        Animator animator = this.e;
        if (animator != null) {
            animator.removeAllListeners();
        }
        Animator animator2 = this.e;
        if (animator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(animator2, new Animator.AnimatorListener() { // from class: X.0RAJ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator3) {
                    Iterator<C0RAO> it = this.a.o.iterator();
                    while (it.hasNext()) {
                        it.next().LIZLLL(animator3);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator3) {
                    Iterator<C0RAO> it = this.a.o.iterator();
                    while (it.hasNext()) {
                        it.next().LIZJ(animator3);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator3) {
                    long j;
                    function12.invoke(animator3);
                    Iterator it = ((ArrayList) this.a.o).iterator();
                    while (it.hasNext()) {
                        ((C0RAO) it.next()).LIZ(animator3);
                    }
                    RecordRatioImpl recordRatioImpl = this.a;
                    AnimType animType = AnimType.EXPAND;
                    if (C701330RWe.LJJJZ(recordRatioImpl.c)) {
                        j = 1000;
                    } else {
                        j = 0;
                    }
                    recordRatioImpl.LJIIIZ(animType, j, false, null);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator3) {
                    function1.invoke(animator3);
                    RecordRatioImpl recordRatioImpl = this.a;
                    if (recordRatioImpl.g == 1) {
                        recordRatioImpl.g = 2;
                    }
                    Iterator<C0RAO> it = recordRatioImpl.o.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ(animator3);
                    }
                }
            });
        }
        Animator animator3 = this.e;
        if (animator3 != null) {
            animator3.start();
        }
    }

    public final void LJJ(final Function1<? super Animator, Unit> function1, final Function1<? super Animator, Unit> function12) {
        Animator animator = this.d;
        if (animator != null) {
            animator.removeAllListeners();
        }
        Animator animator2 = this.d;
        if (animator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(animator2, new Animator.AnimatorListener() { // from class: X.0RAK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator3) {
                    Iterator<C0RAO> it = this.a.n.iterator();
                    while (it.hasNext()) {
                        it.next().LIZLLL(animator3);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator3) {
                    Iterator<C0RAO> it = this.a.n.iterator();
                    while (it.hasNext()) {
                        it.next().LIZJ(animator3);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator3) {
                    long j;
                    function12.invoke(animator3);
                    Iterator it = ((ArrayList) this.a.n).iterator();
                    while (it.hasNext()) {
                        ((C0RAO) it.next()).LIZ(animator3);
                    }
                    RecordRatioImpl recordRatioImpl = this.a;
                    AnimType animType = AnimType.SHRINK;
                    if (C701330RWe.LJJJZ(recordRatioImpl.c)) {
                        j = 1000;
                    } else {
                        j = 0;
                    }
                    recordRatioImpl.LJIIIZ(animType, j, false, null);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator3) {
                    function1.invoke(animator3);
                    RecordRatioImpl recordRatioImpl = this.a;
                    if (recordRatioImpl.f == 1) {
                        recordRatioImpl.f = 2;
                    }
                    Iterator<C0RAO> it = recordRatioImpl.n.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ(animator3);
                    }
                }
            });
        }
        Animator animator3 = this.d;
        if (animator3 != null) {
            animator3.start();
        }
    }

    @Override // X.InterfaceC695430R9m
    public final void LIZIZ(PhotoSessionCompanions$showExpandAnim$6 getBitmap, Function1 onStart, Function1 onEnd) {
        Intrinsics.checkNotNullParameter(getBitmap, "getBitmap");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        this.f12510m = System.currentTimeMillis();
        this.g = 1;
        getBitmap.invoke((Integer) 360, (Integer) 640, (Function1<? super Bitmap, ? extends Unit>) new ALambdaS22S0310000_16(this, (RecordRatioImpl) onStart, (Function1<? super Animator, Unit>) onEnd, (Function1<? super Animator, Unit>) true, true));
    }

    @Override // X.InterfaceC695430R9m
    public final void LJII(PhotoSessionCompanions$showShrinkAnim$3 onVEBlurReady, ALambdaS489S0200000_16 onStart, Function1 onEnd) {
        Intrinsics.checkNotNullParameter(onVEBlurReady, "onVEBlurReady");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        this.l = System.currentTimeMillis();
        this.f = 1;
        onVEBlurReady.invoke((Integer) 360, (Integer) 640, (Function0<? extends Unit>) new ALambdaS290S0300000_16(this, (RecordRatioImpl) onStart, (Function1<? super Animator, Unit>) onEnd, (Function1<? super Animator, Unit>) 20));
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIIJ(PhotoSessionCompanions$showShrinkAnim$6 getBitmap, Function1 onStart, Function1 onEnd) {
        Intrinsics.checkNotNullParameter(getBitmap, "getBitmap");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        this.l = System.currentTimeMillis();
        this.f = 1;
        getBitmap.invoke((Integer) 360, (Integer) 640, (Function1<? super Bitmap, ? extends Unit>) new ALambdaS22S0310000_16(this, (RecordRatioImpl) onStart, (Function1<? super Animator, Unit>) onEnd, (Function1<? super Animator, Unit>) true, true));
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIJI(PhotoSessionCompanions$showExpandAnim$3 onVEBlurReady, ALambdaS489S0200000_16 onStart, Function1 onEnd) {
        Intrinsics.checkNotNullParameter(onVEBlurReady, "onVEBlurReady");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        this.f12510m = System.currentTimeMillis();
        this.g = 1;
        onVEBlurReady.invoke((Integer) 360, (Integer) 640, (Function0<? extends Unit>) new ALambdaS290S0300000_16(this, (RecordRatioImpl) onStart, (Function1<? super Animator, Unit>) onEnd, (Function1<? super Animator, Unit>) 19));
    }

    public RecordRatioImpl(RecordRatioComponentV2 lifeCycleOwner, C0RAP ckCameraViewContext, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(ckCameraViewContext, "ckCameraViewContext");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = ckCameraViewContext;
        this.b = lifeCycleOwner;
        this.c = shortVideoContext;
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifeCycleOwner);
        QmiHandler.setName2(handlerC285110Azi, "RecordRatioImpl_<init>_safeHandler");
        this.q = handlerC285110Azi;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 532));
        if (!RecordComponentsPerfExperiment.LIZ()) {
            C695370R9g c695370R9gLIZLLL = RecordRatioUtils.LIZLLL(ckCameraViewContext.getActivity(), null, new ALambdaS953S0100000_16(this, 34));
            this.j = c695370R9gLIZLLL.LIZ;
            this.k = c695370R9gLIZLLL.LIZJ;
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init, shrunkMaskView: ");
            sb.append(this.j);
            sb.append(", expandedMaskView: ");
            sb.append(this.k);
            C1G59.LJIILJJIL(c1339120kqJ, "RecordRatioImpl Photo 3:4", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIIIZ(AnimType type, long j, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(type, "type");
        final ALambdaS34S0300100_16 aLambdaS34S0300100_16 = new ALambdaS34S0300100_16(type, (AnimType) this, (RecordRatioImpl) j, (long) function0, (Function0<Unit>) 0);
        if (j > 0) {
            this.q.postDelayed(new Runnable(aLambdaS34S0300100_16) { // from class: X.0RAM
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS34S0300100_16, "function");
                    this.a = aLambdaS34S0300100_16;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, j);
        } else {
            aLambdaS34S0300100_16.invoke();
        }
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIIL(boolean z, Function3<? super Integer, ? super Integer, ? super Function0<Unit>, Unit> onVEBlurReady, C695360R9f from, C695360R9f to, Function1<? super Animator, Unit> onStart, Function1<? super Animator, Unit> onEnd) {
        Intrinsics.checkNotNullParameter(onVEBlurReady, "onVEBlurReady");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIILLIIL(boolean z, Function3<? super Integer, ? super Integer, ? super Function1<? super Bitmap, Unit>, Unit> getBitmap, C695360R9f from, C695360R9f to, Function1<? super Animator, Unit> onStart, Function1<? super Animator, Unit> onEnd) {
        Intrinsics.checkNotNullParameter(getBitmap, "getBitmap");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
    }
}
