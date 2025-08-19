package com.ss.android.ugc.gamora.recorder.control;

import X.AbstractC2274651Dts;
import X.C0GR3;
import X.C0GX3;
import X.C2274291DtI;
import X.C677430Qaw;
import X.C680300QfZ;
import X.C680590Qg2;
import X.C681320QhD;
import X.C681340QhF;
import X.C704130Rcu;
import X.InterfaceC677460Qaz;
import X.InterfaceC680210QfQ;
import X.InterfaceC681350QhG;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import android.content.ComponentCallbacks2;
import android.view.KeyEvent;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.control.LiveDuetPanelUIComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class LiveDuetPanelUIComponent extends UIStateComponent<InterfaceC677460Qaz, LiveDuetPanelState, Unit> implements InterfaceC677460Qaz, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final ShortVideoContext c;
    public final C680590Qg2 d;
    public final InterfaceC687550QrG e;
    public final C681320QhD f;
    public final C680300QfZ g;
    public final Lazy h;
    public final C681340QhF i;
    public final Function0<LiveDuetPanelState> j;
    public final Function0<Unit> k;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<LiveDuetPanelState> getDefaultStates() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<Unit> getSceneActions() {
        return this.k;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        attachStateAndAction(s0());
        super.onCreate();
    }

    public final C677430Qaw s0() {
        return (C677430Qaw) this.h.getValue();
    }

    public final InterfaceC688550Qss t0() {
        return (InterfaceC688550Qss) this.g.getValue(this, l[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LiveDuetPanelUIComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LiveDuetPanelUIComponent.class, "maskApiComponent", "getMaskApiComponent()Lcom/ss/android/ugc/gamora/recorder/mask/MaskApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LiveDuetPanelUIComponent.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void u0() {
        this.e.gR(new C704130Rcu(true, false, false));
        InterfaceC681350QhG interfaceC681350QhG = (InterfaceC681350QhG) this.f.getValue(this, l[1]);
        if (interfaceC681350QhG != null) {
            interfaceC681350QhG.Q51(true);
        }
        if (C2274291DtI.LJ(this) instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(componentCallbacks2LJ, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2LJ).LJJIJIIJIL(this.i);
        } else if (t0() instanceof C0GX3) {
            InterfaceC688550Qss interfaceC688550QssT0 = t0();
            Intrinsics.checkNotNull(interfaceC688550QssT0, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            interfaceC688550QssT0.LJJIJIIJIL(this.i);
        }
        this.a.hide(s0());
    }

    @Override // X.InterfaceC677460Qaz
    public final void LLLLIIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) this.d.getValue(this, l[0]);
        if (interfaceC688630Qt0 != null) {
            interfaceC688630Qt0.LLLLIIL(path);
        }
    }

    @Override // X.InterfaceC677460Qaz
    public final void LLIILII(boolean z) {
        if (z) {
            if (!this.a.isAdded(s0())) {
                this.a.add(R.id.voj, s0(), "LiveDuetPanelScene");
            }
            this.e.gR(new C704130Rcu(false, false, false));
            InterfaceC681350QhG interfaceC681350QhG = (InterfaceC681350QhG) this.f.getValue(this, l[1]);
            if (interfaceC681350QhG != null) {
                interfaceC681350QhG.Q51(false);
            }
            if (C2274291DtI.LJ(this) instanceof C0GX3) {
                ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
                Intrinsics.checkNotNull(componentCallbacks2LJ, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
                ((C0GX3) componentCallbacks2LJ).LJJLIL(this.i);
            } else if (t0() instanceof C0GX3) {
                InterfaceC688550Qss interfaceC688550QssT0 = t0();
                Intrinsics.checkNotNull(interfaceC688550QssT0, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
                interfaceC688550QssT0.LJJLIL(this.i);
            }
            this.a.show(s0());
            return;
        }
        u0();
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0QhF] */
    public LiveDuetPanelUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        Object objLJII = diContainer.LJII(null, ShortVideoContext.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.c = (ShortVideoContext) objLJII;
        this.d = new C680590Qg2(diContainer);
        this.e = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.f = new C681320QhD(diContainer);
        this.g = new C680300QfZ(diContainer);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1212));
        this.i = new C0GR3() { // from class: X.0QhF
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    LiveDuetPanelUIComponent liveDuetPanelUIComponent = this.a;
                    if (liveDuetPanelUIComponent.a.isAdded(liveDuetPanelUIComponent.s0())) {
                        this.a.u0();
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.j = AFLambdaS314S0000000_16.get$arr$(848);
        this.k = AFLambdaS314S0000000_16.get$arr$(849);
    }
}
