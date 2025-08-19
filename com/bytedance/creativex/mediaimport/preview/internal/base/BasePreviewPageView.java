package com.bytedance.creativex.mediaimport.preview.internal.base;

import X.AbstractC1354670lFO;
import X.AbstractC19900512mu;
import X.C0MAK;
import X.C0MAV;
import X.C0QYP;
import X.C0QYS;
import X.C0QYW;
import X.C19900812mx;
import X.C20306914Rc;
import X.C568020M9l;
import X.C675590QVe;
import X.InterfaceC1370420len;
import X.InterfaceC1370480let;
import X.InterfaceC2312111FVm;
import X.InterfaceC547080LQx;
import X.InterpolatorC699070RNm;
import X.ViewOnAttachStateChangeListenerC2312061FVh;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS177S0100000_40;
import android.content.Context;
import android.graphics.PointF;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView;
import com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BasePreviewPageView<DATA> implements InterfaceC1370420len<DATA>, InterfaceC1370480let, InterfaceC547080LQx<DATA> {
    public final Context a;
    public final LifecycleOwner b;
    public final C0MAV<DATA> c;
    public final ViewGroup d;
    public final boolean e;
    public final Function2<Boolean, DATA, Pair<View, Boolean>> f;
    public final List<C0MAK<DATA>> g;
    public final PublishSubject h;
    public final PublishSubject i;
    public final PublishSubject j;
    public final CompositeDisposable k;
    public final List<Function0<Unit>> l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f7472m;
    public View n;
    public ScaleGestureLayout o;
    public DATA p;
    public final C20306914Rc q;
    public final AObjectS177S0100000_40 r;
    public final AObjectS177S0100000_40 s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC2312061FVh f7473t;

    public void LJII(DATA data) {
    }

    public abstract void LJIIJJI(Uri uri, Object obj);

    public abstract void LJIIL(DATA data);

    public abstract boolean LJIILL();

    public abstract C0QYW LJIIZILJ();

    public LifecycleObserver LJI() {
        return this.q;
    }

    public InterfaceC2312111FVm LJIILLIIL() {
        return new C19900812mx(this);
    }

    @Override // X.InterfaceC1370420len
    public final View getContentView() {
        return LJFF();
    }

    public final ViewGroup LJFF() {
        ViewGroup viewGroup = this.f7472m;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    @Override // X.InterfaceC1370420len
    public final Observable<AbstractC1354670lFO<DATA>> LIZ() {
        Observable<AbstractC1354670lFO<DATA>> observableDoOnSubscribe = this.j.hide().doOnSubscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS934S0100000_50(this, 55), 0));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        return observableDoOnSubscribe;
    }

    @Override // X.InterfaceC1370420len
    public final Observable<AbstractC19900512mu> LIZJ() {
        Observable<AbstractC19900512mu> observableDoOnSubscribe = this.i.hide().doOnSubscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS934S0100000_50(this, 54), 0));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        return observableDoOnSubscribe;
    }

    @Override // X.InterfaceC1370420len
    public final Observable<DATA> LIZLLL() {
        Observable<DATA> observableDoOnSubscribe = this.h.hide().doOnSubscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS934S0100000_50(this, 56), 0));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        return observableDoOnSubscribe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIJ() {
        MutableLiveData mutableLiveDataLIZIZ;
        Pair pair;
        C0MAV<DATA> c0mav = this.c;
        Object first = null;
        if (c0mav != null && (mutableLiveDataLIZIZ = c0mav.LIZIZ()) != null && (pair = (Pair) mutableLiveDataLIZIZ.getValue()) != null) {
            first = pair.getFirst();
        }
        if (first == this.p) {
            return true;
        }
        return false;
    }

    public C0QYP LJIILIIL() {
        C0QYP c0qyp = new C0QYP();
        c0qyp.LJ = 220L;
        c0qyp.LJFF = 220L;
        c0qyp.LJI = 220L;
        c0qyp.LJII = 220L;
        Pair<? extends PointF, ? extends PointF> pair = C675590QVe.LIZ;
        PointF first = pair.getFirst();
        PointF second = pair.getSecond();
        c0qyp.LIZ = new InterpolatorC699070RNm(first, second);
        c0qyp.LIZIZ = new InterpolatorC699070RNm(first, second);
        c0qyp.LIZJ = new InterpolatorC699070RNm(first, second);
        c0qyp.LIZLLL = new InterpolatorC699070RNm(first, second);
        return c0qyp;
    }

    public final boolean LJIJI() {
        DATA data = this.p;
        if (data != null) {
            String strN71 = n71(data);
            Uri uriNq0 = Nq0(data);
            if (!C568020M9l.LIZIZ(uriNq0, strN71)) {
                LJIIL(data);
                return false;
            }
            List<C0MAK<DATA>> list = this.g;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((C0MAK) it.next()).LIZ(data);
                }
            }
            LJIIJJI(uriNq0, data);
            return true;
        }
        return false;
    }

    public void LJIIIZ() {
        ViewGroup viewGroupLJIILJJIL = LJIILJJIL(this.d);
        Intrinsics.checkNotNullParameter(viewGroupLJIILJJIL, "<set-?>");
        this.f7472m = viewGroupLJIILJJIL;
        ViewGroup content = LJFF();
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.jx0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ScaleGestureLayout scaleGestureLayout = (ScaleGestureLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        scaleGestureLayout.I.LIZIZ = LJIILL();
        this.o = scaleGestureLayout;
        ViewGroup content2 = LJFF();
        Intrinsics.checkNotNullParameter(content2, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.muv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // X.InterfaceC1370420len
    public void destroy() {
        MutableLiveData mutableLiveDataLIZIZ;
        MutableLiveData mutableLiveDataH0;
        this.k.clear();
        Iterator it = ((ArrayList) this.l).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        ((ArrayList) this.l).clear();
        C0MAV<DATA> c0mav = this.c;
        if (c0mav != null && (mutableLiveDataH0 = c0mav.h0()) != null) {
            mutableLiveDataH0.removeObserver(this.r);
        }
        C0MAV<DATA> c0mav2 = this.c;
        if (c0mav2 != null && (mutableLiveDataLIZIZ = c0mav2.LIZIZ()) != null) {
            mutableLiveDataLIZIZ.removeObserver(this.s);
        }
        this.b.getLifecycle().removeObserver(LJI());
    }

    @Override // X.InterfaceC1370420len
    public final void LJ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ((ArrayList) this.l).add(block);
    }

    public void LJIIIIZZ(boolean z) {
        if (z && !LJIIJ()) {
            ScaleGestureLayout scaleGestureLayout = this.o;
            if (scaleGestureLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gestureLayout");
                scaleGestureLayout = null;
            }
            scaleGestureLayout.LJIIJ();
        }
    }

    public ViewGroup LJIILJJIL(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d375f, viewGroup, this.e);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1370480let
    public final boolean LIZIZ(Function0<Unit> actualExit) {
        Function2<Boolean, DATA, Pair<View, Boolean>> function2;
        Object first;
        final View view;
        MutableLiveData mutableLiveDataLIZIZ;
        Pair pair;
        Intrinsics.checkNotNullParameter(actualExit, "actualExit");
        if (LJIIJ() && (function2 = this.f) != null) {
            Boolean bool = Boolean.FALSE;
            C0MAV<DATA> c0mav = this.c;
            if (c0mav != null && (mutableLiveDataLIZIZ = c0mav.LIZIZ()) != null && (pair = (Pair) mutableLiveDataLIZIZ.getValue()) != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            Pair pair2 = (Pair) function2.invoke(bool, first);
            if (pair2 != null && (view = (View) pair2.getFirst()) != null) {
                C0QYS c0qys = new C0QYS() { // from class: X.0QYU
                    @Override // X.C0QYS
                    public final View LIZ() {
                        return view;
                    }
                };
                ScaleGestureLayout scaleGestureLayout = this.o;
                if (scaleGestureLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gestureLayout");
                    scaleGestureLayout = null;
                }
                scaleGestureLayout.LIZLLL(c0qys.LIZIZ(), c0qys.LIZJ(), LJIIZILJ(), LJIILIIL(), actualExit);
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJ(DATA data) {
        Function2<Boolean, DATA, Pair<View, Boolean>> function2;
        Object first;
        MutableLiveData mutableLiveDataLIZIZ;
        Pair pair;
        this.p = data;
        LJIJI();
        if (LJIIJ() && (function2 = this.f) != null) {
            Boolean bool = Boolean.TRUE;
            C0MAV<DATA> c0mav = this.c;
            ScaleGestureLayout scaleGestureLayout = null;
            if (c0mav != null && (mutableLiveDataLIZIZ = c0mav.LIZIZ()) != null && (pair = (Pair) mutableLiveDataLIZIZ.getValue()) != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            Pair pair2 = (Pair) function2.invoke(bool, first);
            if (pair2 != null) {
                final View view = (View) pair2.getFirst();
                if (((Boolean) pair2.getSecond()).booleanValue() && view != null) {
                    C0QYS c0qys = new C0QYS() { // from class: X.0QYV
                        @Override // X.C0QYS
                        public final View LIZ() {
                            return view;
                        }
                    };
                    ScaleGestureLayout scaleGestureLayout2 = this.o;
                    if (scaleGestureLayout2 != null) {
                        scaleGestureLayout = scaleGestureLayout2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("gestureLayout");
                    }
                    scaleGestureLayout.LIZJ(c0qys.LIZIZ(), c0qys.LIZJ(), LJIIZILJ(), LJIILIIL());
                }
            }
        }
        LJFF().addOnAttachStateChangeListener(this.f7473t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1FVh] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.14Rc] */
    public BasePreviewPageView(Context context, LifecycleOwner lifecycleOwner, C0MAV<DATA> c0mav, ViewGroup viewGroup, boolean z, Function2<? super Boolean, ? super DATA, ? extends Pair<? extends View, Boolean>> function2, List<? extends C0MAK<DATA>> validators) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(validators, "validators");
        this.a = context;
        this.b = lifecycleOwner;
        this.c = c0mav;
        this.d = viewGroup;
        this.e = z;
        this.f = function2;
        this.g = validators;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.h = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.i = publishSubjectCreate2;
        PublishSubject publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.j = publishSubjectCreate3;
        this.k = new CompositeDisposable();
        this.l = new ArrayList();
        this.q = new ByteXGenericLifecycleObserver() { // from class: X.14Rc
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
            }
        };
        this.r = new AObjectS177S0100000_40(this, 5);
        this.s = new AObjectS177S0100000_40(this, 4);
        this.f7473t = new View.OnAttachStateChangeListener(this) { // from class: X.1FVh
            public final /* synthetic */ BasePreviewPageView<DATA> a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.destroy();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                MutableLiveData mutableLiveDataLIZIZ;
                MutableLiveData mutableLiveDataH0;
                Intrinsics.checkNotNullParameter(v, "v");
                C0MAV<DATA> c0mav2 = this.a.c;
                if (c0mav2 != 0 && (mutableLiveDataH0 = c0mav2.h0()) != null) {
                    BasePreviewPageView<DATA> basePreviewPageView = this.a;
                    mutableLiveDataH0.observe(basePreviewPageView.b, basePreviewPageView.r);
                }
                InterfaceC568440MBb interfaceC568440MBb = this.a.c;
                if (interfaceC568440MBb != null && (mutableLiveDataLIZIZ = interfaceC568440MBb.LIZIZ()) != null) {
                    BasePreviewPageView<DATA> basePreviewPageView2 = this.a;
                    mutableLiveDataLIZIZ.observe(basePreviewPageView2.b, basePreviewPageView2.s);
                }
                this.a.b.getLifecycle().addObserver(this.a.LJI());
            }
        };
    }
}
