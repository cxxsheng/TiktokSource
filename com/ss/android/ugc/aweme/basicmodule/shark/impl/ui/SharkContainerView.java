package com.ss.android.ugc.aweme.basicmodule.shark.impl.ui;

import X.AbstractC992620bpR;
import X.AbstractC993540bqv;
import X.C0XNL;
import X.C896003Vj;
import X.C989690bki;
import X.C992010boS;
import X.C992540bpJ;
import X.C992550bpK;
import X.C992570bpM;
import X.C992650bpU;
import X.C992660bpV;
import X.InterfaceC978770bT6;
import X.InterfaceC989000bjb;
import X.InterfaceC989520bkR;
import X.InterfaceC992670bpW;
import X.InterfaceC992730bpc;
import X.InterfaceC992780bph;
import X.InterfaceC992870bpq;
import X.InterfaceC992880bpr;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.basicmodule.shark.api.SharkViewModel;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS18S1110000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class SharkContainerView extends FrameLayout implements InterfaceC992780bph, InterfaceC989520bkR, InterfaceC992880bpr {
    public static final /* synthetic */ int i = 0;
    public final C992540bpJ a;
    public final AbstractC992620bpR b;
    public final Lazy c;
    public C992650bpU d;
    public final C989690bki e;
    public final C992660bpV f;
    public SharkViewModel g;
    public final Map<String, ? extends InterfaceC989000bjb<?, ?>> h;

    public final C992540bpJ getConfig() {
        return this.a;
    }

    public final AbstractC992620bpR getGlobalConfig() {
        return this.b;
    }

    public final C992660bpV getMLifecycleDelegate() {
        return this.f;
    }

    public final SharkViewModel getViewModel() {
        return this.g;
    }

    private final List<AbsElement<?>> getMChildren() {
        return getCardElement();
    }

    public final InterfaceC992730bpc getContainerMobDelegate() {
        return (InterfaceC992730bpc) this.c.getValue();
    }

    public final List<AbsElement<?>> getCardElement() {
        AbsElement<?> absElement = this.b.LJII.LJFF;
        if (!(absElement instanceof AbstractC993540bqv)) {
            absElement = null;
        }
        AbstractC993540bqv abstractC993540bqv = (AbstractC993540bqv) absElement;
        ArrayList arrayList = new ArrayList();
        if (abstractC993540bqv != null) {
            arrayList.addAll(abstractC993540bqv.LJIIZILJ);
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        MutableLiveData<SharkViewModel.SharkViewLifecycle> mutableLiveData;
        super.onAttachedToWindow();
        SharkViewModel sharkViewModel = this.g;
        if (sharkViewModel != null && (mutableLiveData = sharkViewModel.a) != null) {
            mutableLiveData.setValue(SharkViewModel.SharkViewLifecycle.ON_ATTACH_WINDOW);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        MutableLiveData<SharkViewModel.SharkViewLifecycle> mutableLiveData;
        super.onDetachedFromWindow();
        SharkViewModel sharkViewModel = this.g;
        if (sharkViewModel != null && (mutableLiveData = sharkViewModel.a) != null) {
            mutableLiveData.setValue(SharkViewModel.SharkViewLifecycle.ON_DETACH_WINDOW);
        }
    }

    public final void LJ() {
        MutableLiveData<Integer> mutableLiveData;
        SharkViewModel sharkViewModel = this.g;
        if (sharkViewModel != null && (mutableLiveData = sharkViewModel.b) != null) {
            mutableLiveData.setValue(0);
        }
        for (AbsElement<?> absElement : getCardElement()) {
            InterfaceC989000bjb interfaceC989000bjb = (InterfaceC989000bjb) ((LinkedHashMap) this.h).get(absElement.LJIILL());
            if (interfaceC989000bjb != null) {
                interfaceC989000bjb.LIZJ(absElement);
            }
        }
    }

    @Override // X.InterfaceC992880bpr
    public final void onCreate() {
        SharkViewModel sharkViewModel;
        MutableLiveData<SharkViewModel.SharkViewLifecycle> mutableLiveData;
        ViewModelStoreOwner viewModelStoreOwner = ViewTreeViewModelStoreOwner.get(this);
        if (viewModelStoreOwner != null) {
            sharkViewModel = (SharkViewModel) new ViewModelProvider(viewModelStoreOwner).get(SharkViewModel.class);
        } else {
            sharkViewModel = null;
        }
        this.g = sharkViewModel;
        if (sharkViewModel != null && (mutableLiveData = sharkViewModel.a) != null) {
            mutableLiveData.setValue(SharkViewModel.SharkViewLifecycle.ON_CREATE);
        }
        this.f.onCreate();
    }

    @Override // X.InterfaceC992880bpr
    public final void onDestroy() {
        MutableLiveData<SharkViewModel.SharkViewLifecycle> mutableLiveData;
        SharkViewModel sharkViewModel = this.g;
        if (sharkViewModel != null && (mutableLiveData = sharkViewModel.a) != null) {
            mutableLiveData.setValue(SharkViewModel.SharkViewLifecycle.ON_DESTROY);
        }
        this.f.onDestroy();
        Iterator<T> it = this.e.LIZ.iterator();
        while (it.hasNext()) {
            ((C992010boS) it.next()).LIZIZ();
        }
        this.b.LIZIZ();
        C992540bpJ c992540bpJ = this.a;
        c992540bpJ.LIZLLL = null;
        c992540bpJ.LJ = null;
        c992540bpJ.LJII = null;
        c992540bpJ.LJIIIIZZ = null;
    }

    public final void setViewModel(SharkViewModel sharkViewModel) {
        this.g = sharkViewModel;
    }

    public final void LIZJ(InterfaceC992870bpq eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.e.LIZ(eventListener);
    }

    @Override // X.InterfaceC992880bpr
    public final void LIZ(View view) {
        MutableLiveData<SharkViewModel.SharkViewLifecycle> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        SharkViewModel sharkViewModel = this.g;
        if (sharkViewModel != null && (mutableLiveData = sharkViewModel.a) != null) {
            mutableLiveData.setValue(SharkViewModel.SharkViewLifecycle.ON_CREATE_VIEW);
        }
        this.f.LIZ(view);
    }

    public final View Hh0(int i2) {
        Object next;
        Iterator<T> it = getCardElement().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((AbsElement) next).LJI() == i2) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbsElement absElement = (AbsElement) next;
        if (absElement == null) {
            return null;
        }
        return absElement.LJIILLIIL();
    }

    @Override // X.InterfaceC989520bkR
    public final void LJIIIZ(InterfaceC978770bT6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        for (AbsElement<?> absElement : getMChildren()) {
            InterfaceC989000bjb interfaceC989000bjb = (InterfaceC989000bjb) ((LinkedHashMap) this.h).get(absElement.LJIILL());
            if (interfaceC989000bjb != null) {
                interfaceC989000bjb.LIZ(absElement, event);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.ui.sha153", "com_ss_android_ugc_aweme_basicmodule_shark_impl_ui_SharkContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(String initData, InterfaceC992730bpc interfaceC992730bpc) {
        Intrinsics.checkNotNullParameter(initData, "initData");
        C992540bpJ c992540bpJ = this.a;
        c992540bpJ.getClass();
        c992540bpJ.LIZJ = initData;
        if (interfaceC992730bpc != null) {
            this.a.LIZLLL = interfaceC992730bpc;
        }
        C992540bpJ c992540bpJ2 = this.a;
        LIZLLL(c992540bpJ2.LIZIZ, c992540bpJ2.LIZJ, false);
    }

    public final void LJFF(int i2, InterfaceC978770bT6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<AbsElement<?>> mChildren = getMChildren();
        ArrayList arrayList = new ArrayList();
        for (Object obj : mChildren) {
            if (((AbsElement) obj).LJI() == i2) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbsElement<?> absElement = (AbsElement) it.next();
            InterfaceC989000bjb interfaceC989000bjb = (InterfaceC989000bjb) ((LinkedHashMap) this.h).get(absElement.LJIILL());
            if (interfaceC989000bjb != null) {
                interfaceC989000bjb.LIZ(absElement, event);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharkContainerView(C992540bpJ config, AbstractC992620bpR globalConfig, Context context) {
        Lifecycle lifecycle;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(globalConfig, "globalConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = config;
        this.b = globalConfig;
        C896003Vj c896003Vj = new C896003Vj(context);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 188));
        this.e = new C989690bki();
        this.f = new C992660bpV();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-2, -2));
        LifecycleOwner lifecycleOwner = (LifecycleOwner) (context instanceof LifecycleOwner ? context : null);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(c896003Vj);
        }
        globalConfig.LJIIIZ = config;
        globalConfig.LJFF = config.LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(config.LJIIJ);
        this.h = linkedHashMap;
    }

    public final void LIZLLL(final String schema, String initData, final boolean z) {
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(initData, "initData");
        C992650bpU c992650bpU = new C992650bpU(SystemClock.elapsedRealtime());
        c992650bpU.LIZLLL = !z ? 1 : 0;
        this.d = c992650bpU;
        getContainerMobDelegate().onLoadStart();
        InterfaceC992730bpc interfaceC992730bpc = this.a.LIZLLL;
        if (interfaceC992730bpc != null) {
            interfaceC992730bpc.onLoadStart();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AbstractC992620bpR config = this.b;
        ALambdaS960S0100000_23 aLambdaS960S0100000_23 = new ALambdaS960S0100000_23(this, 10);
        Function2<AbsElement<?>, View, Unit> function2 = new Function2<AbsElement<?>, View, Unit>() { // from class: com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView$loadUri$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(AbsElement<?> absElement, View view) {
                AbsElement<?> rootElement = absElement;
                View rootView = view;
                Intrinsics.checkNotNullParameter(rootElement, "rootElement");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                C992650bpU c992650bpU2 = this.this$0.d;
                if (c992650bpU2 != null) {
                    String strLJFF = rootElement.LJFF();
                    Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
                    c992650bpU2.LIZIZ = strLJFF;
                }
                C992650bpU c992650bpU3 = this.this$0.d;
                if (c992650bpU3 != null) {
                    String strLJIILL = rootElement.LJIILL();
                    Intrinsics.checkNotNullParameter(strLJIILL, "<set-?>");
                    c992650bpU3.LIZJ = strLJIILL;
                }
                C992650bpU c992650bpU4 = this.this$0.d;
                if (c992650bpU4 != null) {
                    c992650bpU4.LJFF = SystemClock.elapsedRealtime();
                }
                this.this$0.addView(rootView);
                C992570bpM c992570bpM = new C992570bpM(1, schema, !z ? 1 : 0);
                String strLJFF2 = rootElement.LJFF();
                Intrinsics.checkNotNullParameter(strLJFF2, "<set-?>");
                c992570bpM.LJ = strLJFF2;
                String strLJIILL2 = rootElement.LJIILL();
                Intrinsics.checkNotNullParameter(strLJIILL2, "<set-?>");
                c992570bpM.LIZLLL = strLJIILL2;
                this.this$0.getContainerMobDelegate().LIZ(c992570bpM, this.this$0.d);
                InterfaceC992730bpc interfaceC992730bpc2 = this.this$0.getConfig().LIZLLL;
                if (interfaceC992730bpc2 != null) {
                    interfaceC992730bpc2.LIZ(c992570bpM, this.this$0.d);
                }
                return Unit.INSTANCE;
            }
        };
        ALambdaS18S1110000_23 aLambdaS18S1110000_23 = new ALambdaS18S1110000_23(this, schema, z, 2);
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            JSONObject jSONObjectLIZJ = C992550bpK.LIZJ(initData);
            if (jSONObjectLIZJ != null) {
                C992550bpK.LIZIZ(context, config, jSONObjectLIZJ, aLambdaS960S0100000_23, function2, aLambdaS18S1110000_23);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.ui.sha35", "ccon4v", "java/lang/Exception", ProfileManager.VERSION);
            SharkMobHelper.LIZJ("unknown", "", "parse dsl response failed", MapsKt__MapsKt.mapOf(TuplesKt.to("sdk_version", "0.0.3"), TuplesKt.to("dsl", initData), TuplesKt.to("error", String.valueOf(e.getMessage()))));
            aLambdaS18S1110000_23.invoke(String.valueOf(e.getMessage()));
        }
        SharkViewModel sharkViewModel = this.g;
        if (sharkViewModel != null && (mutableLiveData2 = sharkViewModel.d) != null) {
            mutableLiveData2.setValue(schema);
        }
        SharkViewModel sharkViewModel2 = this.g;
        if (sharkViewModel2 != null && (mutableLiveData = sharkViewModel2.c) != null) {
            mutableLiveData.setValue(initData);
        }
        boolean z2 = this.a.LJI.LIZ;
    }

    @Override // X.InterfaceC992780bph
    public final void LIZIZ(String uri, String initData, InterfaceC992730bpc interfaceC992730bpc, InterfaceC992670bpW interfaceC992670bpW) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(initData, "initData");
        if (uri.length() == 0) {
            if (interfaceC992730bpc != null) {
                interfaceC992730bpc.LIZ(new C992570bpM(0, uri, 0), null);
                return;
            }
            return;
        }
        C992540bpJ c992540bpJ = this.a;
        c992540bpJ.getClass();
        c992540bpJ.LIZIZ = uri;
        Uri uri2 = Uri.parse(uri);
        try {
            C992540bpJ c992540bpJ2 = this.a;
            uri2.getQueryParameter(Scene.SCENE_SERVICE);
            c992540bpJ2.getClass();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas2.sha1.im.ui.sha153", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (initData.length() == 0) {
            C992540bpJ c992540bpJ3 = this.a;
            c992540bpJ3.getClass();
            c992540bpJ3.LIZJ = "{}";
        } else {
            C992540bpJ c992540bpJ4 = this.a;
            c992540bpJ4.getClass();
            c992540bpJ4.LIZJ = initData;
        }
        if (interfaceC992730bpc != null) {
            this.a.LIZLLL = interfaceC992730bpc;
        }
        if (interfaceC992670bpW != null) {
            this.a.LJ = interfaceC992670bpW;
        }
        C992540bpJ config = this.a;
        Intrinsics.checkNotNullParameter(config, "config");
        LIZLLL(config.LIZIZ, config.LIZJ, true);
    }
}
