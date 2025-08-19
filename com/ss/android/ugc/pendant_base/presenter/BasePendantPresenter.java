package com.ss.android.ugc.pendant_base.presenter;

import X.AbstractC1130810fQK;
import X.AnonymousClass0273;
import X.C1125620fHx;
import X.C1128530fMe;
import X.C1129430fO6;
import X.C1130750fQE;
import X.C1130850fQO;
import X.C1130870fQQ;
import X.C1131490fRQ;
import X.InterfaceC1128660fMr;
import X.InterfaceC1130790fQI;
import X.InterfaceC1130900fQT;
import X.InterfaceC303530BoK;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.config.PendantState;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class BasePendantPresenter extends AbstractC1130810fQK implements IPendant {
    public final String f;
    public final C1129430fO6 g;
    public PendantState h;
    public boolean i;
    public final String j;
    public final Lazy k;
    public final HashSet<Disposable> l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f14066m;
    public long n;

    public void d(InterfaceC1130900fQT view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public void enableCountDownWhenHide(boolean z) {
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public void mobPendantVisible(boolean z, String pageName, Activity activity) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public void tryHideArrowAndShowPendant() {
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public void tryHidePendantAndShowArrow() {
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public void tryStartPendantCount() {
    }

    @Override // X.AbstractC1130810fQK
    public String LLZLLLL() {
        return this.f;
    }

    public C1129430fO6 b() {
        return this.g;
    }

    public void c() {
        updatePendantState(PendantState.COUNT_DOWN, true);
        startPendantCount();
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public final void release() {
        PendantFactoryImpl.LJII().LJI(LLZLLLL());
        Iterator<Disposable> it = this.l.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Disposable next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.dispose();
        }
        b().LIZJ.stopTimer();
    }

    public final void e() {
        StringBuilder sb;
        long jCurrentTimeMillis = this.n - (System.currentTimeMillis() / 1000);
        long jMax = Math.max(jCurrentTimeMillis, 1L);
        StringBuffer stringBuffer = new StringBuffer();
        if (jMax > 3600) {
            long j = 3600;
            long j2 = jMax / j;
            int i = (int) j2;
            if (j2 < 10) {
                sb = StringBuilderCache.get();
                sb.append('0');
            } else {
                sb = StringBuilderCache.get();
            }
            sb.append(i);
            sb.append(':');
            stringBuffer.append(StringBuilderCache.release(sb));
            AnonymousClass0273.LIZ(jMax, (int) ((jMax % j) / 60), stringBuffer);
        } else {
            AnonymousClass0273.LIZ(jMax, (int) ((jMax % 3600) / 60), stringBuffer);
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        updateText(string);
        if (jCurrentTimeMillis < 1) {
            Disposable disposable = this.f14066m;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f14066m = null;
            updateProgress(0.0f);
            c();
        }
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public void startPendantCount() {
        if (this.h == PendantState.COUNT_DOWN) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LLZLLLL());
            sb.append(":start timer");
            C1128530fMe.LIZ(StringBuilderCache.release(sb));
            b().LIZJ.LJIILLIIL(b().LIZ.LJIIJJI);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LLZLLLL());
        sb2.append(":filter start timer. state:");
        sb2.append(this.h);
        C1128530fMe.LIZ(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public void stopPendantCount() {
        if (this.h == PendantState.COUNT_DOWN) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LLZLLLL());
            sb.append(":stop timer");
            C1128530fMe.LIZ(StringBuilderCache.release(sb));
            b().LIZJ.stopTimer();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LLZLLLL());
        sb2.append(":filter stop timer. state:");
        sb2.append(this.h);
        C1128530fMe.LIZ(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public final void updateCoolDownTimeStamp(long j) {
        this.n = j;
    }

    /* renamed from: com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter$updatePendantState$2, reason: invalid class name */
    /* loaded from: classes13.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
        }
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public final void updateTotalCount(long j) {
        b().LIZJ.updateTotalCount(j);
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public void updateProgress(float f) {
        Iterator<InterfaceC1130900fQT> it = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1130900fQT next = it.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.pendant.view.ICountTimeView");
            ((InterfaceC1128660fMr) next).updateProgress(f);
        }
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public void updateText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Iterator<InterfaceC1130900fQT> it = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1130900fQT next = it.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.pendant.view.ICountTimeView");
            ((InterfaceC1128660fMr) next).LJ(text);
        }
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public final void setPendantGray(boolean z) {
        Object parent;
        View view;
        Object tag;
        Iterator<InterfaceC1130900fQT> it = this.b.iterator();
        while (it.hasNext()) {
            View view2 = it.next().getView();
            Object obj = null;
            if (view2 != null) {
                parent = view2.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
            if (view != null) {
                tag = view.getTag(R.id.s96);
            } else {
                tag = null;
            }
            if (tag instanceof Boolean) {
                obj = tag;
            }
            if (!Intrinsics.areEqual(Boolean.valueOf(z), obj)) {
                C1125620fHx.LIZ(view, z);
                if (view != null) {
                    view.setTag(R.id.s96, Boolean.valueOf(z));
                }
            }
        }
    }

    public void LJJLIIIJ(float f, float f2) {
        Iterator<InterfaceC1130900fQT> it = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZLLL(f, f2);
        }
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public final void updateTotalCountByProp(long j, float f) {
        float progress = b().LIZJ.getProgress();
        b().LIZJ.updateTotalCount(j);
        b().LIZJ.LJ(j * progress);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePendantPresenter(C1129430fO6 pipelineConfig, String key) {
        super(key);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        this.f = key;
        this.g = pipelineConfig;
        this.h = PendantState.COUNT_DOWN;
        this.j = "BasePendantPresenter";
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(611));
        this.l = new HashSet<>();
        this.n = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.pendant.IPendant
    public void hidePendant(boolean z, boolean z2) {
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hidePendant: 隐藏挂件, hideAll = ");
        sb.append(z2);
        sb.append(",  ");
        sb.append(getClass().getName());
        sb.append(", key = ");
        sb.append(LLZLLLL());
        sb.append(", hashCode = ");
        sb.append(hashCode());
        C1128530fMe.LIZIZ(str, StringBuilderCache.release(sb));
        if (z2) {
            LLZZJLIL();
            return;
        }
        if (this.b.size() <= 0) {
            return;
        }
        Object obj = (InterfaceC1130900fQT) this.b.get(r1.size() - 1);
        if (obj == null) {
            return;
        }
        this.c.put(obj, Boolean.FALSE);
        ((View) obj).setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.pendant.IPendant
    public void showPendant(boolean z, boolean z2) {
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPendant: 展示挂件, showAll = ");
        sb.append(z2);
        sb.append(",  ");
        sb.append(getClass().getName());
        sb.append("， key = ");
        sb.append(LLZLLLL());
        sb.append(", hashCode = ");
        sb.append(hashCode());
        C1128530fMe.LIZIZ(str, StringBuilderCache.release(sb));
        int i = C1131490fRQ.LIZ;
        if (z2) {
            LLZZZZ();
            return;
        }
        if (this.b.size() <= 0) {
            return;
        }
        Object obj = (InterfaceC1130900fQT) this.b.get(r1.size() - 1);
        if (obj == null) {
            return;
        }
        this.c.put(obj, Boolean.TRUE);
        ((View) obj).setVisibility(0);
    }

    @Override // com.ss.android.ugc.pendant.IPendant
    public final void updatePendantState(PendantState newState, boolean z) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(newState, "newState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPendantStateChange:");
        sb.append(newState);
        C1128530fMe.LIZ(StringBuilderCache.release(sb));
        this.h = newState;
        if (!z) {
            return;
        }
        int i = C1130870fQQ.LIZ[newState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    LLZZJLIL();
                    b().LIZJ.stopTimer();
                    return;
                } else {
                    LLZZJLIL();
                    b().LIZJ.stopTimer();
                    return;
                }
            }
            if (this.n > 0) {
                e();
                if (this.f14066m == null) {
                    Disposable d = Observable.interval(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 322), 165), new AConsumerS112S0100000_25((Function1) AnonymousClass2.INSTANCE, 165));
                    this.f14066m = d;
                    Intrinsics.checkNotNull(d);
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.l.add(d);
                }
            }
            LLZZZZ();
            return;
        }
        Function0<String> function0 = b().LIZ.LJIIL;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        if (TextUtils.isEmpty(strInvoke)) {
            return;
        }
        Intrinsics.checkNotNull(strInvoke);
        updateText(strInvoke);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0fQN] */
    @Override // com.ss.android.ugc.pendant.IPendant
    public final void createView(ViewGroup root, Function2<? super ViewGroup, ? super View, Unit> function2) {
        ViewGroup frameLayout;
        boolean z;
        Intrinsics.checkNotNullParameter(root, "root");
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createView: 展示挂件，");
        sb.append(getClass().getName());
        sb.append(", key = ");
        sb.append(LLZLLLL());
        sb.append(", hashCode = ");
        sb.append(hashCode());
        sb.append(", mViews.size = ");
        sb.append(this.b.size());
        C1128530fMe.LIZIZ(str, StringBuilderCache.release(sb));
        PendantState pendantState = this.h;
        if (pendantState != PendantState.FINISH && pendantState != PendantState.UNKNOWN) {
            this.i = true;
            final C1130850fQO c1130850fQO = b().LIZ;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Context context = root.getContext();
            Context context2 = context;
            if (context == null) {
                context2 = applicationContext;
            }
            Intrinsics.checkNotNullParameter(context2, "context");
            final C1130750fQE c1130750fQELIZ = b().LIZIZ.LIZ(b().LIZ, context2);
            this.b.add(c1130750fQELIZ);
            ((ArrayList) this.d).add("");
            ((ArrayList) this.e).add("");
            Map<InterfaceC1130900fQT, Boolean> map = this.c;
            Boolean bool = Boolean.TRUE;
            map.put(c1130750fQELIZ, bool);
            if (context2 instanceof LifecycleOwner) {
                ((LifecycleOwner) context2).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0fQM
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_CREATE) {
                            onCreate();
                        } else if (event == Lifecycle.Event.ON_RESUME) {
                            onResume();
                        } else if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                    public final void onCreate() {
                        AbstractC1130810fQK abstractC1130810fQK = this;
                        Object obj = c1130750fQELIZ;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
                        abstractC1130810fQK.LLZZLLIL((View) obj);
                        this.a(c1130750fQELIZ);
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        try {
                            c1130750fQELIZ.release();
                            int iIndexOf = this.b.indexOf(c1130750fQELIZ);
                            this.b.remove(c1130750fQELIZ);
                            if (iIndexOf >= 0 && iIndexOf < this.b.size()) {
                                ((ArrayList) this.d).remove(iIndexOf);
                                ((ArrayList) this.e).remove(iIndexOf);
                            }
                            this.c.remove(c1130750fQELIZ);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pre.ba.BaseFloatPendantPresenter$createView$1", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                            ALog.e(this.a, "pendant destroy err, t=" + th);
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResume() {
                        try {
                            int iIndexOf = this.b.indexOf(c1130750fQELIZ);
                            int size = this.b.size() - 1;
                            if (iIndexOf != size) {
                                C1097730eYy.LIZ(iIndexOf, size, this.b);
                                C1097730eYy.LIZ(iIndexOf, size, this.d);
                                C1097730eYy.LIZ(iIndexOf, size, this.e);
                                this.a(c1130750fQELIZ);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pre.ba.BaseFloatPendantPresenter$createView$1", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
                            ALog.e(this.a, "pendant resume err, t=" + th);
                        }
                    }
                });
            } else {
                c1130750fQELIZ.LLLIIL(new InterfaceC303530BoK() { // from class: X.0fQN
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC303530BoK
                    public final void LIZIZ(View floatView) {
                        Intrinsics.checkNotNullParameter(floatView, "floatView");
                        InterfaceC1130900fQT interfaceC1130900fQT = (InterfaceC1130900fQT) floatView;
                        this.b.add(interfaceC1130900fQT);
                        ((ArrayList) this.d).add("");
                        ((ArrayList) this.e).add("");
                        this.c.put(floatView, Boolean.TRUE);
                        this.LLZZZIL("onAttach()", interfaceC1130900fQT);
                        this.LLZZLLIL(floatView);
                        this.a(c1130750fQELIZ);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC303530BoK
                    public final void LIZ(View floatView) {
                        Intrinsics.checkNotNullParameter(floatView, "floatView");
                        InterfaceC1130900fQT interfaceC1130900fQT = (InterfaceC1130900fQT) floatView;
                        interfaceC1130900fQT.release();
                        this.b.remove(interfaceC1130900fQT);
                        CollectionsKt__MutableCollectionsKt.removeLast(this.d);
                        CollectionsKt__MutableCollectionsKt.removeLast(this.e);
                        this.c.remove(floatView);
                        this.LLZZZIL("onDetach()", interfaceC1130900fQT);
                        if (this.b.size() > 0) {
                            AbstractC1130810fQK abstractC1130810fQK = this;
                            InterfaceC1130900fQT interfaceC1130900fQT2 = abstractC1130810fQK.b.get(r1.size() - 1);
                            Intrinsics.checkNotNullExpressionValue(interfaceC1130900fQT2, "get(...)");
                            abstractC1130810fQK.a(interfaceC1130900fQT2);
                        }
                    }
                });
            }
            Object tag = root.getTag(R.id.s92);
            if (!(tag instanceof ViewGroup) || (frameLayout = (ViewGroup) tag) == null) {
                Context context3 = root.getContext();
                if (context3 != null) {
                    applicationContext = context3;
                }
                frameLayout = new FrameLayout(applicationContext);
                root.setTag(R.id.s92, frameLayout);
                IPendantGrayService iPendantGrayService = (IPendantGrayService) ServiceManagerExt.getOrNull(IPendantGrayService.class);
                if (iPendantGrayService != null && iPendantGrayService.isPendantSetGray()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C1125620fHx.LIZ(frameLayout, true);
                    frameLayout.setTag(R.id.s96, bool);
                } else {
                    frameLayout.setTag(R.id.s96, Boolean.FALSE);
                }
                if (function2 == null) {
                    root.addView(frameLayout, -1, -1);
                }
            }
            c1130750fQELIZ.getView();
            c1130750fQELIZ.setTag(R.id.s9__res_0x7f0a7e8f, LLZLLLL());
            if (function2 == null) {
                Intrinsics.checkNotNull(c1130750fQELIZ, "null cannot be cast to non-null type android.view.View");
                frameLayout.addView(c1130750fQELIZ, -2, -2);
            }
            c1130750fQELIZ.LLZZZIL(c1130850fQO.LJII, c1130850fQO.LJIIIZ, c1130850fQO.LJIIIIZZ, c1130850fQO.LJIIJ);
            c1130750fQELIZ.LIZLLL(c1130850fQO.LJFF, c1130850fQO.LJI);
            c1130750fQELIZ.setCanDrag(c1130850fQO.LIZLLL);
            c1130750fQELIZ.setStaySide(c1130850fQO.LJ);
            c1130750fQELIZ.setOnDragUpListener(new InterfaceC1130790fQI() { // from class: X.0fQP
                @Override // X.InterfaceC1130790fQI
                public final void LIZLLL(float f, float f2, View view) {
                    Float fValueOf;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("view:[");
                    Float fValueOf2 = null;
                    if (view != null) {
                        fValueOf = Float.valueOf(view.getX());
                    } else {
                        fValueOf = null;
                    }
                    sb2.append(fValueOf);
                    sb2.append(", ");
                    if (view != null) {
                        fValueOf2 = Float.valueOf(view.getY());
                    }
                    sb2.append(fValueOf2);
                    sb2.append("], target:[");
                    sb2.append(f);
                    sb2.append(", ");
                    sb2.append(f2);
                    sb2.append(']');
                    StringBuilderCache.release(sb2);
                    C1130850fQO c1130850fQO2 = c1130850fQO;
                    c1130850fQO2.LJFF = f;
                    c1130850fQO2.LJI = f2;
                    this.LJJLIIIJ(f, f2);
                }
            });
            c1130750fQELIZ.setOnManaulDragUpListener(new InterfaceC1130790fQI() { // from class: X.0fQU
                @Override // X.InterfaceC1130790fQI
                public final void LIZLLL(float f, float f2, View view) {
                    ((IGoldBoosterService) this.k.getValue()).notifyIsDragUp(f, f2, c1130750fQELIZ.LJJLJ(true));
                }
            });
            d(c1130750fQELIZ);
            if (function2 != null) {
                Intrinsics.checkNotNull(c1130750fQELIZ, "null cannot be cast to non-null type android.view.View");
                function2.invoke(frameLayout, c1130750fQELIZ);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not show pendant for state:");
        sb2.append(this.h);
        C1128530fMe.LIZ(StringBuilderCache.release(sb2));
    }
}
