package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0R12;
import X.C0RIB;
import X.C0RIE;
import X.C0RII;
import X.C1G59;
import X.C429650GmG;
import X.C530450KkS;
import X.InterfaceC2274211DtA;
import X.InterfaceC2274241DtD;
import X.InterfaceC2274321DtL;
import X.InterfaceC2274331DtM;
import X.InterfaceC2274341DtN;
import X.InterfaceC2274351DtO;
import X.InterfaceC2274361DtP;
import X.InterfaceC2274371DtQ;
import X.InterfaceC2274381DtR;
import X.InterfaceC2274391DtS;
import X.InterfaceC2274401DtT;
import X.InterfaceC2274411DtU;
import X.InterfaceC2274421DtV;
import X.InterfaceC2274431DtW;
import X.InterfaceC383470Ety;
import X.InterfaceC429680GmJ;
import X.InterfaceC429690GmK;
import X.InterfaceC429700GmL;
import X.InterfaceC429710GmM;
import X.InterfaceC429720GmN;
import X.InterfaceC429730GmO;
import X.InterfaceC429750GmQ;
import X.InterfaceC429760GmR;
import X.InterfaceC688480Qsl;
import X.InterfaceC688530Qsq;
import X.InterfaceC694740R6v;
import X.InterfaceC697740RIj;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ActivityCallbackRegisterLogicComponent extends LogicComponent<InterfaceC688480Qsl> implements InterfaceC688480Qsl, InterfaceC2274241DtD {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$keyUpListenerLists$2(this));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$keyDownListenerLists$2(this));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$keyLongPressListenerLists$2(this));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityResultListenerLists$2(this));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityFinishListenerLists$2(this));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityOnNewIntentListenerLists$2(this));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityOnEnterAnimationCompleteListenerLists$2(this));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityOnConfigurationChangedListenerLists$2(this));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityOnRequestPermissionResultListenerLists$2(this));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activitydispatchTouchEventListenerList$2(this));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityOnBackPressedListenerLists$2(this));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityOnTouchEventListenerLists$2(this));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12556m = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityOnSaveInstanceStateListenerLists$2(this));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ActivityCallbackRegisterLogicComponent$activityOnTrimMemoryListenerLists$2(this));
    public final C530450KkS o = C530450KkS.LIZIZ;
    public Function0<? extends Object> p;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC688480Qsl
    public final C429650GmG<InterfaceC429710GmM> D20() {
        return (C429650GmG) this.c.getValue();
    }

    @Override // X.InterfaceC688480Qsl
    public final C429650GmG<InterfaceC697740RIj> DC() {
        return (C429650GmG) this.n.getValue();
    }

    @Override // X.InterfaceC688480Qsl
    public final C429650GmG<InterfaceC429750GmQ> O4() {
        return (C429650GmG) this.e.getValue();
    }

    @Override // X.InterfaceC688480Qsl
    public final C429650GmG<InterfaceC429700GmL> fX() {
        return (C429650GmG) this.b.getValue();
    }

    @Override // X.InterfaceC688480Qsl
    public final C429650GmG<InterfaceC429680GmJ> lI() {
        return (C429650GmG) this.d.getValue();
    }

    @Override // X.InterfaceC688480Qsl
    public final C429650GmG<InterfaceC429720GmN> mt() {
        return (C429650GmG) this.a.getValue();
    }

    @Override // X.InterfaceC688480Qsl
    public final C429650GmG<InterfaceC429690GmK> sy0() {
        return (C429650GmG) this.h.getValue();
    }

    @Override // X.InterfaceC688480Qsl
    public final C429650GmG<InterfaceC688530Qsq> wl0() {
        return (C429650GmG) this.l.getValue();
    }

    @Override // X.InterfaceC688480Qsl
    public final C429650GmG<InterfaceC429730GmO> xo() {
        return (C429650GmG) this.f.getValue();
    }

    @Override // X.C0R12
    public final void finish(C0R12 c0r12) {
        if (c0r12 != null) {
            c0r12.finish(null);
        }
        Iterator it = O4().LIZJ(null).iterator();
        while (it.hasNext()) {
            ((InterfaceC429750GmQ) it.next()).onFinish();
        }
    }

    @Override // X.InterfaceC2274411DtU
    public final void onEnterAnimationComplete(InterfaceC2274411DtU interfaceC2274411DtU) {
        if (interfaceC2274411DtU != null) {
            interfaceC2274411DtU.onEnterAnimationComplete(null);
        }
        Iterator it = ((C429650GmG) this.g.getValue()).LIZJ(null).iterator();
        while (it.hasNext()) {
            ((C0RII) it.next()).onEnterAnimationComplete();
        }
    }

    @Override // X.InterfaceC2274421DtV
    public final boolean onBackPressed(InterfaceC2274421DtV interfaceC2274421DtV) {
        List<InterfaceC429760GmR> listLIZJ = ((C429650GmG) this.k.getValue()).LIZJ(null);
        if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
            for (InterfaceC429760GmR interfaceC429760GmR : listLIZJ) {
                if (interfaceC429760GmR.onBackPressed()) {
                    C530450KkS c530450KkS = this.o;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ZAG-D onBackPressed: handed by ");
                    sb.append(interfaceC429760GmR.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(interfaceC429760GmR);
                    C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        if (interfaceC2274421DtV != null && interfaceC2274421DtV.onBackPressed(null)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2274331DtM
    public final void onConfigurationChanged(Configuration newConfig, InterfaceC2274331DtM interfaceC2274331DtM) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (interfaceC2274331DtM != null) {
            interfaceC2274331DtM.onConfigurationChanged(newConfig, null);
        }
        Iterator it = sy0().LIZJ(null).iterator();
        while (it.hasNext()) {
            ((InterfaceC429690GmK) it.next()).onConfigurationChanged(newConfig);
        }
    }

    @Override // X.InterfaceC2274381DtR
    public final void onNewIntent(Intent intent, InterfaceC2274381DtR interfaceC2274381DtR) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (interfaceC2274381DtR != null) {
            interfaceC2274381DtR.onNewIntent(intent, null);
        }
        Iterator it = xo().LIZJ(null).iterator();
        while (it.hasNext()) {
            ((InterfaceC429730GmO) it.next()).onNewIntent(intent);
        }
    }

    @Override // X.InterfaceC2274391DtS
    public final void onSaveInstanceState(Bundle outState, InterfaceC2274391DtS interfaceC2274391DtS) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (interfaceC2274391DtS != null) {
            interfaceC2274391DtS.onSaveInstanceState(outState, interfaceC2274391DtS);
        }
        Iterator it = ((C429650GmG) this.f12556m.getValue()).LIZJ(null).iterator();
        while (it.hasNext()) {
            ((InterfaceC694740R6v) it.next()).LLILIL(outState);
        }
    }

    @Override // X.InterfaceC2274431DtW
    public final void onTrimMemory(int i, InterfaceC2274431DtW interfaceC2274431DtW) {
        if (interfaceC2274431DtW != null) {
            interfaceC2274431DtW.onTrimMemory(i, null);
        }
        Iterator it = DC().LIZJ(null).iterator();
        while (it.hasNext()) {
            ((InterfaceC697740RIj) it.next()).onTrimMemory(i);
        }
    }

    @Override // X.InterfaceC2274341DtN
    public final boolean dispatchTouchEvent(MotionEvent ev, InterfaceC2274341DtN interfaceC2274341DtN) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        List<C0RIE> listLIZJ = ((C429650GmG) this.j.getValue()).LIZJ(null);
        if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
            for (C0RIE c0rie : listLIZJ) {
                if (c0rie.dispatchTouchEvent(ev)) {
                    C530450KkS c530450KkS = this.o;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ZAG-D dispatchTouchEvent: handed by ");
                    sb.append(c0rie.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(c0rie);
                    C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        if (interfaceC2274341DtN != null && interfaceC2274341DtN.dispatchTouchEvent(ev, null)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2274401DtT
    public final boolean onTouchEvent(MotionEvent ev, InterfaceC2274401DtT interfaceC2274401DtT) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Collection<InterfaceC688530Qsq> collectionLIZJ = wl0().LIZJ(null);
        if (!(collectionLIZJ instanceof Collection) || !collectionLIZJ.isEmpty()) {
            for (InterfaceC688530Qsq interfaceC688530Qsq : collectionLIZJ) {
                if (interfaceC688530Qsq.onTouchEvent(ev)) {
                    C530450KkS c530450KkS = this.o;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ZAG-D onTouchEvent: handed by ");
                    sb.append(interfaceC688530Qsq.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(interfaceC688530Qsq);
                    C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        if (interfaceC2274401DtT != null && interfaceC2274401DtT.onTouchEvent(ev, null)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2274351DtO
    public final boolean onKeyDown(int i, KeyEvent keyEvent, InterfaceC2274351DtO interfaceC2274351DtO) {
        Collection<InterfaceC429700GmL> collectionLIZJ = fX().LIZJ(null);
        if (!(collectionLIZJ instanceof Collection) || !collectionLIZJ.isEmpty()) {
            for (InterfaceC429700GmL interfaceC429700GmL : collectionLIZJ) {
                if (interfaceC429700GmL.onKeyDown(i, keyEvent)) {
                    C530450KkS c530450KkS = this.o;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ZAG-D onKeyDown: handed by ");
                    sb.append(interfaceC429700GmL.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(interfaceC429700GmL);
                    C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        if (interfaceC2274351DtO != null && interfaceC2274351DtO.onKeyDown(i, keyEvent, null)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2274361DtP
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent, InterfaceC2274361DtP interfaceC2274361DtP) {
        Collection<InterfaceC429710GmM> collectionLIZJ = D20().LIZJ(null);
        if (!(collectionLIZJ instanceof Collection) || !collectionLIZJ.isEmpty()) {
            for (InterfaceC429710GmM interfaceC429710GmM : collectionLIZJ) {
                if (interfaceC429710GmM.onKeyLongPress(i, keyEvent)) {
                    C530450KkS c530450KkS = this.o;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ZAG-D onKeyLongPress: handed by ");
                    sb.append(interfaceC429710GmM.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(interfaceC429710GmM);
                    C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        if (interfaceC2274361DtP != null && interfaceC2274361DtP.onKeyLongPress(i, keyEvent, null)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2274371DtQ
    public final boolean onKeyUp(int i, KeyEvent keyEvent, InterfaceC2274371DtQ interfaceC2274371DtQ) {
        Collection<InterfaceC429720GmN> collectionLIZJ = mt().LIZJ(null);
        if (!(collectionLIZJ instanceof Collection) || !collectionLIZJ.isEmpty()) {
            for (InterfaceC429720GmN interfaceC429720GmN : collectionLIZJ) {
                if (interfaceC429720GmN.onKeyUp(i, keyEvent)) {
                    C530450KkS c530450KkS = this.o;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ZAG-D onKeyUp: handed by ");
                    sb.append(interfaceC429720GmN.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(interfaceC429720GmN);
                    C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        if (interfaceC2274371DtQ != null && interfaceC2274371DtQ.onKeyUp(i, keyEvent, null)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2274321DtL
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults, InterfaceC2274321DtL interfaceC2274321DtL) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (interfaceC2274321DtL != null) {
            interfaceC2274321DtL.onRequestPermissionsResult(i, permissions, grantResults, interfaceC2274321DtL);
        }
        Iterator it = ((C429650GmG) this.i.getValue()).LIZJ(null).iterator();
        while (it.hasNext()) {
            ((C0RIB) it.next()).onRequestPermissionsResult(i, permissions, grantResults);
        }
    }

    @Override // X.InterfaceC2274211DtA
    public final void onActivityResult(int i, int i2, Intent intent, InterfaceC2274211DtA interfaceC2274211DtA, Object obj) {
        Collection collectionLIZJ = lI().LIZJ(obj);
        if (!(collectionLIZJ instanceof Collection) || !collectionLIZJ.isEmpty()) {
            Iterator it = collectionLIZJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC429680GmJ interfaceC429680GmJ = (InterfaceC429680GmJ) it.next();
                if (interfaceC429680GmJ.onActivityResult(i, i2, intent)) {
                    C530450KkS c530450KkS = this.o;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ZAG-D onActivityResult: handed by ");
                    sb.append(interfaceC429680GmJ.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(interfaceC429680GmJ);
                    C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                    break;
                }
            }
        }
        if (interfaceC2274211DtA != null) {
            interfaceC2274211DtA.onActivityResult(i, i2, intent, null, null);
        }
    }
}
