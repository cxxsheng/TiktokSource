package com.bytedance.locallife.dito.core;

import X.C0XNL;
import X.C1907990zdq;
import X.C1908100ze1;
import X.C1909570zgO;
import X.C1910330zhc;
import X.C1910470zhq;
import X.C1910780ziL;
import X.C1910850ziS;
import X.C1912220zkf;
import X.C1912830zle;
import X.C1916390zrO;
import X.InterfaceC1910560zhz;
import X.InterfaceC1915830zqU;
import Y.AObjectS76S1200000_37;
import Y.AObserverS267S0100000_37;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoStyle;
import com.bytedance.locallife.dito.log.error.STYLE_BIND_ERROR;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS148S0110000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public abstract class BaseDitoView<T extends BaseDitoModel<?>> extends RoundFrameLayout implements InterfaceC1915830zqU, InterfaceC1910560zhz, View.OnLayoutChangeListener {
    public DitoDataCenter c;
    public BaseDitoModel<?> d;
    public DitoViewModel ditoViewModel;
    public int e;
    public final LifecycleRegistry f;
    public long g;
    public boolean h;
    public Map<String, Object> i;
    public boolean j;
    public C1910850ziS k;
    public C1910850ziS l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7970m;
    public boolean n;
    public final Lazy o;
    public AObjectS76S1200000_37 p;
    public final Object q;
    public final Lazy r;
    public Runnable s;

    /* renamed from: t, reason: collision with root package name */
    public Runnable f7971t;
    public Long u;

    public void LJJIIZI(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    public View getBackgroundContainer() {
        return this;
    }

    public Pair<View, ViewGroup> getStickViewPair() {
        return null;
    }

    public final void setModel(T t2) {
    }

    public final boolean getAutoDestroy() {
        return this.h;
    }

    public final Long getFcpTs() {
        return this.u;
    }

    public final boolean getHasSetPresetSize() {
        return this.n;
    }

    public final int getHolderPosition() {
        return this.e;
    }

    @Override // X.InterfaceC1915850zqW
    public LifecycleRegistry getLifecycleRegistry() {
        return this.f;
    }

    public final long getMStartTimestamps() {
        return this.g;
    }

    public final boolean getNeedUsePresetSize() {
        return this.f7970m;
    }

    public final Map<String, Object> getParams() {
        return this.i;
    }

    public final C1910850ziS getPresetHeight() {
        return this.l;
    }

    public final C1910850ziS getPresetWidth() {
        return this.k;
    }

    @Override // X.InterfaceC1915830zqU
    public final BaseDitoModel<?> zc() {
        return this.d;
    }

    @Override // X.InterfaceC1915830zqU
    public final DitoViewModel V7() {
        return getDitoViewModel();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleRegistry();
    }

    public final T getModel() {
        T t2 = (T) this.d;
        if (!(t2 instanceof BaseDitoModel)) {
            return null;
        }
        return t2;
    }

    public final int getTreeNodePosition() {
        return getPosition();
    }

    private final Observer<C1908100ze1> getStickStateObserver() {
        return (Observer) this.r.getValue();
    }

    public final boolean LJJJJ() {
        if (!this.f7970m) {
            return false;
        }
        if (this.k == null && this.l == null) {
            return false;
        }
        return true;
    }

    public final DitoDataCenter getDataCenter() {
        DitoDataCenter ditoDataCenter = this.c;
        if (ditoDataCenter != null) {
            return ditoDataCenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        return null;
    }

    public final DitoViewModel getDitoViewModel() {
        DitoViewModel ditoViewModel = this.ditoViewModel;
        if (ditoViewModel != null) {
            return ditoViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoViewModel");
        return null;
    }

    public final Observer<C1907990zdq> getStickScrollObserver() {
        return (Observer) this.o.getValue();
    }

    public final String LJJIJIIJI() {
        C1910330zhc c1910330zhc;
        String str;
        BaseDitoModel model = getModel();
        if (model == null || (c1910330zhc = model.LIZIZ) == null || (str = c1910330zhc.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    public final boolean LJJIJLIJ() {
        Pair<View, ViewGroup> stickViewPair = getStickViewPair();
        if (stickViewPair == null || stickViewPair.getFirst() == null || stickViewPair.getSecond() == null) {
            return false;
        }
        return true;
    }

    public final void LJJIIJZLJL() {
        if (this.j) {
            boolean z = C1910470zhq.LIZ;
            Iterator it = C1910470zhq.LJ(this).iterator();
            while (it.hasNext()) {
                ((View) it.next()).removeOnLayoutChangeListener(this);
            }
            this.j = false;
        }
    }

    public void LJJIJ() {
        String str;
        C1910330zhc c1910330zhc;
        getDataCenter().LJIIIZ().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("completeShow: tag = ");
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
    }

    public boolean LJJIJIIJIL() {
        boolean z = C1910470zhq.LIZ;
        for (Object obj : C1910470zhq.LJ(this)) {
            View view = (View) obj;
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public void LJJIL() {
        String str;
        C1910330zhc c1910330zhc;
        getDataCenter().LJII().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindData: tag = ");
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
    }

    public void LJJIZ() {
        String str;
        C1910330zhc c1910330zhc;
        getDataCenter().LJIILJJIL().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreload: tag = ");
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
    }

    public void LJJJI() {
        String str;
        C1910330zhc c1910330zhc;
        getDataCenter().LJIJI().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBindData: tag = ");
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
    }

    public final int getPosition() {
        C1910330zhc c1910330zhc;
        C1910330zhc c1910330zhc2;
        List<C1910330zhc> list;
        IntRange indices;
        int first;
        int last;
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null && (c1910330zhc2 = c1910330zhc.LIZJ) != null && (list = c1910330zhc2.LIZLLL) != null && (indices = CollectionsKt__CollectionsKt.getIndices(list)) != null && (first = indices.getFirst()) <= (last = indices.getLast())) {
            while (!Intrinsics.areEqual(c1910330zhc.LIZJ.LIZLLL.get(first), c1910330zhc)) {
                if (first != last) {
                    first++;
                }
            }
            return first;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        String str;
        C1910330zhc c1910330zhc;
        super.onAttachedToWindow();
        onResume();
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---onAttachedToWindow:");
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
    }

    public void onCreate() {
        String str;
        C1910330zhc c1910330zhc;
        this.g = SystemClock.elapsedRealtime();
        getDataCenter().LJIIJ().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate: tag = ");
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        getDataCenter().LJJLIIIIJ().observe(this, new AObserverS267S0100000_37(this, 30));
    }

    public void onDestroy() {
        String str;
        C1910330zhc c1910330zhc;
        getDataCenter().LJIIJJI().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy: tag = ");
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        String str;
        C1910330zhc c1910330zhc;
        String str2;
        C1910330zhc c1910330zhc2;
        super.onDetachedFromWindow();
        if (this.f7971t != null) {
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---highlightDelayRunnable:");
            BaseDitoModel model = getModel();
            if (model != null && (c1910330zhc2 = model.LIZIZ) != null) {
                str2 = c1910330zhc2.LIZIZ;
            } else {
                str2 = null;
            }
            sb.append(str2);
            c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
            TimonTransmit.android_view_View_removeCallbacks(this, this.f7971t);
            this.f7971t = null;
        }
        if (this.s != null) {
            C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("---backgroundResetRunnable:");
            BaseDitoModel model2 = getModel();
            if (model2 != null && (c1910330zhc = model2.LIZIZ) != null) {
                str = c1910330zhc.LIZIZ;
            } else {
                str = null;
            }
            sb2.append(str);
            c1916390zrO2.i("dito_component", StringBuilderCache.release(sb2));
            TimonTransmit.android_view_View_removeCallbacks(this, this.s);
            this.s = null;
        }
        onPause();
    }

    public void onPause() {
        String str;
        DitoNode ditoNode;
        C1910330zhc c1910330zhc;
        C1910780ziL c1910780ziL;
        BaseDitoModel model = getModel();
        if (model != null && (c1910780ziL = model.LJI) != null) {
            c1910780ziL.LJI = getHeight();
        }
        getDataCenter().LJIILIIL().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause: tag = ");
        BaseDitoModel model2 = getModel();
        if (model2 != null && (c1910330zhc = model2.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
        BaseDitoModel model3 = getModel();
        if (model3 != null && (ditoNode = model3.LIZIZ.LIZ) != null && ditoNode.isStickNode()) {
            TimonTransmit.android_view_View_post(this, new Runnable(this) { // from class: X.0ziJ
                public CallbackRunnable _d_p;
                public final /* synthetic */ BaseDitoView<BaseDitoModel<?>> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getDataCenter().LJZL().setValue(this.a.LJJIIJ());
                    this.a.getDataCenter().LJJJJLL().removeObserver(this.a.getStickScrollObserver());
                }
            });
        }
        LJJIIJZLJL();
        this.u = null;
    }

    public final C1912830zle LJJIIJ() {
        DitoNode ditoNode;
        String str;
        View first;
        BaseDitoModel model = getModel();
        ViewGroup second = null;
        if (model == null || (ditoNode = model.LIZIZ.LIZ) == null) {
            return null;
        }
        BaseDitoModel model2 = getModel();
        if (model2 == null || (str = model2.LIZIZ.LIZIZ) == null) {
            str = "";
        }
        if (ditoNode.isChildViewStick()) {
            Pair<View, ViewGroup> stickViewPair = getStickViewPair();
            if (stickViewPair != null) {
                first = stickViewPair.getFirst();
                second = stickViewPair.getSecond();
            } else {
                first = null;
            }
            return new C1912830zle(first, second, str, true, this);
        }
        if (ditoNode.isComponentStick()) {
            return new C1912830zle((View) CollectionsKt___CollectionsKt.firstOrNull(C1910470zhq.LJ(this)), null, str, false, null);
        }
        if (!ditoNode.isStick()) {
            return null;
        }
        Pair<View, ViewGroup> stickViewPair2 = getStickViewPair();
        if (stickViewPair2 != null) {
            View first2 = stickViewPair2.getFirst();
            ViewGroup second2 = stickViewPair2.getSecond();
            if (first2 != null && second2 != null) {
                return new C1912830zle(first2, second2, str, true, this);
            }
        }
        return new C1912830zle((View) CollectionsKt___CollectionsKt.firstOrNull(C1910470zhq.LJ(this)), null, str, false, null);
    }

    public void onResume() {
        String str;
        String str2;
        C1910330zhc c1910330zhc;
        C1910330zhc c1910330zhc2;
        C1910330zhc c1910330zhc3;
        DitoNode ditoNode;
        C1910330zhc c1910330zhc4;
        getDataCenter().LJIILL().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume: tag = ");
        BaseDitoModel model = getModel();
        String str3 = null;
        if (model != null && (c1910330zhc4 = model.LIZIZ) != null) {
            str = c1910330zhc4.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
        BaseDitoModel model2 = getModel();
        if (model2 != null && (ditoNode = model2.LIZIZ.LIZ) != null && ditoNode.isStickNode()) {
            TimonTransmit.android_view_View_post(this, new Runnable(this) { // from class: X.0ziI
                public CallbackRunnable _d_p;
                public final /* synthetic */ BaseDitoView<BaseDitoModel<?>> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getDataCenter().LJZL().setValue(this.a.LJJIIJ());
                    C1915930zqe<C1907990zdq> c1915930zqeLJJJJLL = this.a.getDataCenter().LJJJJLL();
                    BaseDitoView<BaseDitoModel<?>> baseDitoView = this.a;
                    c1915930zqeLJJJJLL.observe(baseDitoView, baseDitoView.getStickScrollObserver());
                }
            });
            getDataCenter().LJLILLLLZI().observe(this, getStickStateObserver());
        }
        if (LJJJJ()) {
            if (LJJIJIIJIL()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("====> preset listener set but child has size,  : tag = ");
                BaseDitoModel model3 = getModel();
                if (model3 != null && (c1910330zhc3 = model3.LIZIZ) != null) {
                    str3 = c1910330zhc3.LIZIZ;
                }
                sb2.append(str3);
                c1916390zrO.w("dito_component", StringBuilderCache.release(sb2));
                LJJIIZ(true);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("====> preset listener set : tag = ");
            BaseDitoModel model4 = getModel();
            if (model4 != null && (c1910330zhc2 = model4.LIZIZ) != null) {
                str2 = c1910330zhc2.LIZIZ;
            } else {
                str2 = null;
            }
            sb3.append(str2);
            c1916390zrO.i("dito_component", StringBuilderCache.release(sb3));
            boolean z = C1910470zhq.LIZ;
            List listLJ = C1910470zhq.LJ(this);
            if (!listLJ.isEmpty()) {
                Iterator it = listLJ.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).addOnLayoutChangeListener(this);
                }
                this.j = true;
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("====> preset listener set not container child,  : tag = ");
            BaseDitoModel model5 = getModel();
            if (model5 != null && (c1910330zhc = model5.LIZIZ) != null) {
                str3 = c1910330zhc.LIZIZ;
            }
            sb4.append(str3);
            c1916390zrO2.e("dito_component", StringBuilderCache.release(sb4));
        }
    }

    public final void setAutoDestroy(boolean z) {
        this.h = z;
    }

    public final void setHasSetPresetSize(boolean z) {
        this.n = z;
    }

    public final void setHolderPosition(int i) {
        this.e = i;
    }

    public final void setMStartTimestamps(long j) {
        this.g = j;
    }

    public final void setNeedUsePresetSize(boolean z) {
        this.f7970m = z;
    }

    public final void setPresetHeight(C1910850ziS c1910850ziS) {
        this.l = c1910850ziS;
    }

    public final void setPresetWidth(C1910850ziS c1910850ziS) {
        this.k = c1910850ziS;
    }

    public final void setDataCenter(DitoDataCenter ditoDataCenter) {
        Intrinsics.checkNotNullParameter(ditoDataCenter, "<set-?>");
        this.c = ditoDataCenter;
    }

    public final void setDitoViewModel(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<set-?>");
        this.ditoViewModel = ditoViewModel;
    }

    public final void setParams(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.i = map;
    }

    @Override // X.InterfaceC1910560zhz
    public final void LJIIIZ(Object obj) {
        C1910850ziS c1910850ziS = null;
        this.k = null;
        if (obj != null) {
            c1910850ziS = new C1910850ziS(obj);
        }
        this.l = c1910850ziS;
    }

    public void LJJIIZ(boolean z) {
        C1912220zkf.LJIILJJIL(getDitoViewModel(), 0L, new ALambdaS148S0110000_37(z, (boolean) this, 1));
    }

    @Override // com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.co.bas226", "com_bytedance_locallife_dito_core_BaseDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJJJIL(int i) {
        String str;
        C1910330zhc c1910330zhc;
        getDataCenter().LJIILLIIL().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewShow: showHeight = ");
        sb.append(i);
        sb.append(" , tag = ");
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
    }

    public void LJJJ(int i, int i2) {
        C1910780ziL c1910780ziL;
        BaseDitoModel model = getModel();
        if (model != null && (c1910780ziL = model.LJI) != null) {
            c1910780ziL.LJ = i2;
        }
    }

    public final void LJJJJI(DitoViewModel viewModel, BaseDitoModel<?> baseDitoModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        setDitoViewModel(viewModel);
        this.d = baseDitoModel;
        setDataCenter(getDitoViewModel().g);
        onCreate();
    }

    public final void LJJIII(BaseDitoModel<?> model, int i) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        this.d = model;
        this.e = i;
        LJJIL();
        getDataCenter().LJIIIIZZ().setValue(new C1909570zgO(this, model, this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind: tag = ");
        C1910330zhc c1910330zhc = model.LIZIZ;
        if (c1910330zhc != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
    }

    public final void LJJIJIL(Drawable highlightBg, long j) {
        Intrinsics.checkNotNullParameter(highlightBg, "highlightBg");
        C1916390zrO.LIZ.d("dito_component", "======= highLightSelf");
        getBackgroundContainer();
        final Drawable background = getBackground();
        setBackground(highlightBg);
        Runnable runnable = new Runnable(this) { // from class: X.0zai
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseDitoView<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                C1910330zhc c1910330zhc;
                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("---backgroundResetRunnable:");
                BaseDitoModel model = this.a.getModel();
                if (model != null && (c1910330zhc = model.LIZIZ) != null) {
                    str = c1910330zhc.LIZIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                c1916390zrO.d("dito_component", StringBuilderCache.release(sb));
                this.setBackground(background);
            }
        };
        this.s = runnable;
        TimonTransmit.android_view_View_postDelayed(this, runnable, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        DitoStyle style;
        C1910330zhc c1910330zhc;
        DitoNode ditoNode;
        C1910850ziS c1910850ziS;
        int measuredWidth;
        int measuredHeight;
        C1910850ziS c1910850ziS2;
        if (LJJJJ() && !LJJIJIIJIL()) {
            try {
                int mode = View.MeasureSpec.getMode(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                super.onMeasure(i, i2);
                if (mode == 1073741824) {
                    if (mode2 == 1073741824) {
                        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onMeasure preset size useless, tag:");
                        sb.append(LJJIJIIJI());
                        c1916390zrO.w("dito_component", StringBuilderCache.release(sb));
                        return;
                    }
                } else {
                    if (mode != 1073741824 && (c1910850ziS = this.k) != null) {
                        measuredWidth = C1910850ziS.LIZ(c1910850ziS, i, i2);
                    } else {
                        measuredWidth = getMeasuredWidth();
                    }
                    if (mode2 != 1073741824 && (c1910850ziS2 = this.l) != null) {
                        measuredHeight = C1910850ziS.LIZ(c1910850ziS2, i, i2);
                    } else {
                        measuredHeight = getMeasuredHeight();
                    }
                    C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onMeasure use preset,width:");
                    sb2.append(measuredWidth);
                    sb2.append(",height:");
                    sb2.append(measuredHeight);
                    sb2.append(",node:");
                    sb2.append(LJJIJIIJI());
                    c1916390zrO2.d("dito_component", StringBuilderCache.release(sb2));
                    setMeasuredDimension(measuredWidth, measuredHeight);
                    this.n = true;
                    LJJJ(measuredWidth, measuredHeight);
                    return;
                }
                measuredWidth = getMeasuredWidth();
                if (mode2 != 1073741824) {
                    measuredHeight = getMeasuredHeight();
                } else {
                    measuredHeight = getMeasuredHeight();
                }
                C1916390zrO c1916390zrO22 = C1916390zrO.LIZ;
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("onMeasure use preset,width:");
                sb22.append(measuredWidth);
                sb22.append(",height:");
                sb22.append(measuredHeight);
                sb22.append(",node:");
                sb22.append(LJJIJIIJI());
                c1916390zrO22.d("dito_component", StringBuilderCache.release(sb22));
                setMeasuredDimension(measuredWidth, measuredHeight);
                this.n = true;
                LJJJ(measuredWidth, measuredHeight);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.co.bas226", "omea", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    this.f7970m = false;
                    DitoViewModel ditoViewModel = getDitoViewModel();
                    STYLE_BIND_ERROR style_bind_error = STYLE_BIND_ERROR.LIZ;
                    String message = thM1869exceptionOrNullimpl.getMessage();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    BaseDitoModel model = getModel();
                    if (model != null && (c1910330zhc = model.LIZIZ) != null && (ditoNode = c1910330zhc.LIZ) != null) {
                        style = ditoNode.getStyle();
                    } else {
                        style = null;
                    }
                    TuplesKt.to("style", style);
                    C1912220zkf.LJIIJ(ditoViewModel, style_bind_error, message, linkedHashMap, thM1869exceptionOrNullimpl, LJJIJIIJI());
                }
            }
        }
        C1916390zrO c1916390zrO3 = C1916390zrO.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onMeasure,node:");
        sb3.append(LJJIJIIJI());
        sb3.append(",height:");
        sb3.append(View.MeasureSpec.getSize(i2));
        c1916390zrO3.d("dito_component", StringBuilderCache.release(sb3));
        this.n = false;
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = -1;
        this.f = new LifecycleRegistry(this);
        this.h = true;
        this.i = new LinkedHashMap();
        this.f7970m = true;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 165));
        this.q = new Object();
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 166));
    }

    public final void LJJIJL(final Drawable highlightBg, final long j, long j2) {
        Intrinsics.checkNotNullParameter(highlightBg, "highlightBg");
        C1916390zrO.LIZ.d("dito_component", "======= highLightSelf");
        if (j2 <= 0) {
            LJJIJIL(highlightBg, j);
            return;
        }
        Runnable runnable = new Runnable(this) { // from class: X.0ziR
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseDitoView<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIJIL(highlightBg, j);
            }
        };
        this.f7971t = runnable;
        TimonTransmit.android_view_View_postDelayed(this, runnable, j2);
    }

    @Override // com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        String str;
        C1910330zhc c1910330zhc;
        super.onSizeChanged(i, i2, i3, i4);
        getDataCenter().LJIIZILJ().setValue(new C1909570zgO(this, getModel(), this.i));
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged: tag = ");
        BaseDitoModel model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" , height = ");
        sb.append(i2);
        c1916390zrO.i("dito_component", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.u == null && i4 - i2 > getMinimumHeight() && i3 - i > getMinimumWidth()) {
            this.u = Long.valueOf(System.currentTimeMillis());
            getDataCenter().LJIIL().setValue(new C1909570zgO(this, getModel(), this.i));
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        String simpleName;
        Integer numValueOf;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag:");
        sb.append(LJJIJIIJI());
        sb.append(',');
        Integer numValueOf2 = null;
        if (view != null) {
            simpleName = view.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        sb.append(", layout changed====> width:");
        if (view != null) {
            numValueOf = Integer.valueOf(view.getWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",height:");
        if (view != null) {
            numValueOf2 = Integer.valueOf(view.getHeight());
        }
        sb.append(numValueOf2);
        c1916390zrO.d("dito_component", StringBuilderCache.release(sb));
        if (LJJIJIIJIL()) {
            LJJIIZ(false);
        }
    }
}
