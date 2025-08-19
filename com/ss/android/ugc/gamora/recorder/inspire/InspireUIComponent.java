package com.ss.android.ugc.gamora.recorder.inspire;

import X.AbstractC2274651Dts;
import X.AbstractC694000R3z;
import X.C0GOK;
import X.C0GT8;
import X.C0GWO;
import X.C0GWT;
import X.C0GZ0;
import X.C0R40;
import X.C2268221DjV;
import X.C417570GIu;
import X.C420340GTl;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC420390GTq;
import X.InterfaceC424300Gdd;
import X.InterfaceC429690GmK;
import X.InterfaceC680210QfQ;
import X.InterfaceC688480Qsl;
import android.content.res.Configuration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class InspireUIComponent extends UIStateComponent<InterfaceC424300Gdd, C0GT8, C420340GTl> implements InterfaceC680210QfQ, InterfaceC424300Gdd, InterfaceC429690GmK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public AbstractC2274651Dts b;
    public int c;
    public final Lazy d;
    public final C680150QfK e;
    public InspireCategory f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public volatile boolean j;
    public Job k;
    public final CopyOnWriteArrayList<Job> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C0GT8> f14007m;
    public final Function0<C420340GTl> n;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GT8> getDefaultStates() {
        return this.f14007m;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C420340GTl> getSceneActions() {
        return this.n;
    }

    @Override // X.InterfaceC424300Gdd
    public final InspireCategory t71() {
        return this.f;
    }

    @Override // X.InterfaceC424300Gdd
    public final void kC() {
        setState(AFLambdaS362S0000000_9.get$arr$(615));
    }

    public final InterfaceC420390GTq s0() {
        return (InterfaceC420390GTq) this.e.getValue(this, o[0]);
    }

    public final InspireScene t0() {
        return (InspireScene) this.d.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InspireUIComponent.class, "inspireLogicApi", "getInspireLogicApi()Lcom/ss/android/ugc/gamora/recorder/inspire/InspireLogicComponentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.i.getValue().getClass();
        ((LinkedHashMap) ((C0GWO) this.h.getValue()).LIZ).clear();
        C2268221DjV.LIZ().LJJJJLI().updateInspireRepo(null);
        C2268221DjV.LIZ().LJJJJLI().clearCoverCache();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
        if (this.a.LIZLLL(InterfaceC688480Qsl.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688480Qsl.class, new ALambdaS893S0100000_9(this, 1143));
        }
        s0().gO0().observe(this, new C0GZ0(new ALambdaS893S0100000_9(this, 1145)));
        s0().i50().observe(this, new C0GZ0(new ALambdaS893S0100000_9(this, 1147)));
    }

    @Override // X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        setState(new ALambdaS893S0100000_9(newConfig, 1142));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C417570GIu) {
            setState(new ALambdaS893S0100000_9(event, 1148));
        }
    }

    @Override // X.InterfaceC424300Gdd
    public final void LJJIIJ(boolean z) {
        int i;
        InspireScene inspireSceneT0 = t0();
        ConstraintLayout constraintLayout = inspireSceneT0.k;
        if (constraintLayout != null) {
            if (z) {
                i = 1;
            } else {
                i = 4;
            }
            constraintLayout.setImportantForAccessibility(i);
            if (!z) {
                ConstraintLayout constraintLayout2 = inspireSceneT0.k;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    constraintLayout2 = null;
                }
                constraintLayout2.performAccessibilityAction(128, null);
            }
        }
    }

    public InspireUIComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 587));
        this.e = C680170QfM.LIZ(diContainer, InterfaceC420390GTq.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 585));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 584));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 586));
        this.j = true;
        this.l = new CopyOnWriteArrayList<>();
        this.f14007m = new ALambdaS840S0100000_9(this, 583);
        this.n = new ALambdaS840S0100000_9(this, 588);
    }

    public final void LJJLIIIIJ(boolean z) {
        AbstractC2274651Dts abstractC2274651Dts = null;
        if (z) {
            AbstractC2274651Dts abstractC2274651Dts2 = this.b;
            if (abstractC2274651Dts2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentScene");
                abstractC2274651Dts2 = null;
            }
            if (!abstractC2274651Dts2.isAdded(t0())) {
                attachStateAndAction(t0());
                C2268221DjV.LIZ().LJJJJLI().updateInspireRepo((C0GWT) this.i.getValue());
                AbstractC2274651Dts abstractC2274651Dts3 = this.b;
                if (abstractC2274651Dts3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentScene");
                } else {
                    abstractC2274651Dts = abstractC2274651Dts3;
                }
                abstractC2274651Dts.add(this.c, t0(), "Record_Inspire");
                return;
            }
            C2268221DjV.LIZ().LJJJJLI().updateInspireRepo((C0GWT) this.i.getValue());
            AbstractC2274651Dts abstractC2274651Dts4 = this.b;
            if (abstractC2274651Dts4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentScene");
            } else {
                abstractC2274651Dts = abstractC2274651Dts4;
            }
            abstractC2274651Dts.show(t0());
            return;
        }
        AbstractC2274651Dts abstractC2274651Dts5 = this.b;
        if (abstractC2274651Dts5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentScene");
            abstractC2274651Dts5 = null;
        }
        if (!abstractC2274651Dts5.isAdded(t0())) {
            return;
        }
        AbstractC2274651Dts abstractC2274651Dts6 = this.b;
        if (abstractC2274651Dts6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentScene");
        } else {
            abstractC2274651Dts = abstractC2274651Dts6;
        }
        abstractC2274651Dts.hide(t0());
    }

    public final void u0(int i, String str, List list) {
        this.l.add(BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new InspireUIComponent$updateUnreadRecordInfo$job$1(this, list, str, i, null), 2, null));
    }
}
