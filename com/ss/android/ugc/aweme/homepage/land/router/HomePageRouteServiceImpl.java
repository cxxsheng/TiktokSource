package com.ss.android.ugc.aweme.homepage.land.router;

import X.C1BRG;
import X.C1BSI;
import X.C1BT2;
import X.C1BT3;
import X.C1BTK;
import X.C1DEU;
import X.C20199513u2;
import X.C2256691DEi;
import X.C788130Up6;
import X.InterfaceC1146810fq8;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomePageRouteServiceImpl implements IHomePageRouteService {
    public static volatile HomePageRouteServiceImpl LJ;
    public final List<IRouteListener> LIZ = new ArrayList();
    public boolean LIZIZ;
    public String LIZJ;
    public C20199513u2 LIZLLL;

    public static HomePageRouteServiceImpl LJIIIZ() {
        if (LJ == null) {
            synchronized (HomePageRouteServiceImpl.class) {
                if (LJ == null) {
                    LJ = new HomePageRouteServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final Class<? extends C1BSI> LIZIZ() {
        return C2256691DEi.class;
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final C20199513u2 LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final List<IRouteListener> LIZ() {
        return CollectionsKt___CollectionsKt.toList(this.LIZ);
    }

    public static IHomePageRouteService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageRouteService.class, false);
        if (serviceFromMap != null) {
            return (IHomePageRouteService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final boolean LIZJ() {
        if (!this.LIZIZ) {
            return false;
        }
        if (Intrinsics.areEqual(this.LIZJ, "homepage_home")) {
            return true;
        }
        if (!Intrinsics.areEqual("homepage_home", "homepage_home") || !(this.LIZLLL instanceof C1BTK)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final Bundle getRouteParams() {
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, mainActivityLifecycleOwner);
            if (interfaceC1146810fq8 != null) {
                return interfaceC1146810fq8.getRouteParams();
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final C1BRG LJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new C1DEU(activity);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final void LJI(boolean z) {
        this.LIZIZ = z;
        C1BT3 c1bt3 = C1BT2.LIZ;
        C1BT2.LIZ.LJ("land_by_route_ability", z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final void addRouteListener(IRouteListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJFF(null, listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final void removeRouteListener(IRouteListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZ).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final void LJII(String str, C20199513u2 c20199513u2) {
        this.LIZJ = str;
        this.LIZLLL = c20199513u2;
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final void LJFF(final LifecycleOwner lifecycleOwner, final IRouteListener listener) {
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState != Lifecycle.State.DESTROYED && !((ArrayList) this.LIZ).contains(listener)) {
            ((ArrayList) this.LIZ).add(listener);
            if (lifecycleOwner != null) {
                lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this, lifecycleOwner, listener) { // from class: X.14M2
                    public final LifecycleOwner a;
                    public final IRouteListener b;
                    public final /* synthetic */ HomePageRouteServiceImpl c;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                            this.c.removeRouteListener(this.b);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "mOwner");
                        Intrinsics.checkNotNullParameter(listener, "mWrapped");
                        this.c = this;
                        this.a = lifecycleOwner;
                        this.b = listener;
                    }
                });
            }
        }
    }
}
