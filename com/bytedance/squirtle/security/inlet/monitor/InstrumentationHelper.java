package com.bytedance.squirtle.security.inlet.monitor;

import X.InterfaceC2395571IjQ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.squirtle.security.inlet.PingInletInitialize;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public final class InstrumentationHelper implements InterfaceC2395571IjQ {
    public static final InstrumentationHelper LIZIZ = new InstrumentationHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((InstrumentationHelper$observers$2) new Function0<CopyOnWriteArrayList<InterfaceC2395571IjQ>>() { // from class: com.bytedance.squirtle.security.inlet.monitor.InstrumentationHelper$observers$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ CopyOnWriteArrayList<InterfaceC2395571IjQ> invoke() {
            CopyOnWriteArrayList<InterfaceC2395571IjQ> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(PingInletInitialize.LIZJ);
            return copyOnWriteArrayList;
        }
    });

    public static CopyOnWriteArrayList LJIIIIZZ() {
        return (CopyOnWriteArrayList) LIZ.getValue();
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LIZ(Activity activity) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).LIZ(activity);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LJ(Activity activity) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).LJ(activity);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void callActivityOnPause(Activity activity) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).callActivityOnPause(activity);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void callActivityOnResume(Activity activity) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).callActivityOnResume(activity);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void callActivityOnStop(Activity activity) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).callActivityOnStop(activity);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LIZLLL(Activity activity, Intent intent) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).LIZLLL(activity, intent);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LJI(Activity activity, Bundle bundle) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).LJI(activity, bundle);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LJII(Context context, Intent intent) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).LJII(context, intent);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LIZJ(Context context, Intent intent, Bundle bundle) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).LIZJ(context, intent, bundle);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LJFF(Context context, Intent intent, int i) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).LJFF(context, intent, i);
        }
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LIZIZ(Context context, Intent intent, int i, Bundle bundle) {
        Iterator it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC2395571IjQ) it.next()).LIZIZ(context, intent, i, bundle);
        }
    }
}
