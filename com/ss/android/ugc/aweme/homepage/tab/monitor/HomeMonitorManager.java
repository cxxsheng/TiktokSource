package com.ss.android.ugc.aweme.homepage.tab.monitor;

import X.C790400Usl;
import X.InterfaceC790410Usm;
import X.InterfaceC790530Usy;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.homepage.tab.monitor.HomeMonitorManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class HomeMonitorManager implements InterfaceC790530Usy {
    public final InterfaceC790410Usm LIZIZ;
    public Fragment LIZJ;
    public final HashMap<String, WeakReference<Fragment>> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final C790400Usl LJI;

    @Override // X.InterfaceC790530Usy
    public final void onDestroy() {
        FragmentManager childFragmentManager;
        Fragment fragment = this.LIZJ;
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            childFragmentManager.unregisterFragmentLifecycleCallbacks(this.LJI);
        }
        this.LIZJ = null;
        LIZIZ(null);
    }

    @Override // X.InterfaceC790530Usy
    public final void init(Fragment containerFragment) {
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        this.LIZJ = containerFragment;
        containerFragment.getChildFragmentManager().registerFragmentLifecycleCallbacks(this.LJI, false);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Usl] */
    public HomeMonitorManager(InterfaceC790410Usm idCreator) {
        Intrinsics.checkNotNullParameter(idCreator, "idCreator");
        this.LIZIZ = idCreator;
        this.LIZLLL = new HashMap<>();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 492));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(562));
        this.LJI = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0Usl
            public final Map<Integer, Boolean> a = new LinkedHashMap();

            public final boolean LIZ(Fragment fragment) {
                return Intrinsics.areEqual(((LinkedHashMap) this.a).get(Integer.valueOf(fragment.hashCode())), Boolean.TRUE);
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fm, Fragment fragment) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (Intrinsics.areEqual(fragment, this.b.LIZJ)) {
                    return;
                }
                this.a.remove(Integer.valueOf(fragment.hashCode()));
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentResumed(FragmentManager fm, Fragment fragment) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (!Intrinsics.areEqual(fragment, this.b.LIZJ) && !LIZ(fragment)) {
                    HomeMonitorManager homeMonitorManager = this.b;
                    homeMonitorManager.LIZ(24, homeMonitorManager.LIZIZ.LIZ(fragment));
                    this.a.put(Integer.valueOf(fragment.hashCode()), Boolean.TRUE);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentStarted(FragmentManager fm, Fragment fragment) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (!Intrinsics.areEqual(fragment, this.b.LIZJ) && !LIZ(fragment)) {
                    HomeMonitorManager homeMonitorManager = this.b;
                    homeMonitorManager.LIZ(23, homeMonitorManager.LIZIZ.LIZ(fragment));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentActivityCreated(FragmentManager fm, Fragment fragment, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (!Intrinsics.areEqual(fragment, this.b.LIZJ) && !LIZ(fragment)) {
                    HomeMonitorManager homeMonitorManager = this.b;
                    homeMonitorManager.LIZ(22, homeMonitorManager.LIZIZ.LIZ(fragment));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentAttached(FragmentManager fm, Fragment fragment, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(context, "context");
                if (Intrinsics.areEqual(fragment, this.b.LIZJ)) {
                    return;
                }
                HomeMonitorManager homeMonitorManager = this.b;
                homeMonitorManager.LIZ(18, homeMonitorManager.LIZIZ.LIZ(fragment));
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentCreated(FragmentManager fm, Fragment fragment, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (Intrinsics.areEqual(fragment, this.b.LIZJ)) {
                    return;
                }
                HomeMonitorManager homeMonitorManager = this.b;
                homeMonitorManager.LIZ(20, homeMonitorManager.LIZIZ.LIZ(fragment));
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPreAttached(FragmentManager fm, Fragment fragment, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(context, "context");
                if (Intrinsics.areEqual(fragment, this.b.LIZJ)) {
                    return;
                }
                String strLIZ = this.b.LIZIZ.LIZ(fragment);
                HomeMonitorManager homeMonitorManager = this.b;
                homeMonitorManager.LIZ(17, strLIZ);
                homeMonitorManager.LIZLLL.put(strLIZ, new WeakReference<>(fragment));
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPreCreated(FragmentManager fm, Fragment fragment, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (Intrinsics.areEqual(fragment, this.b.LIZJ)) {
                    return;
                }
                HomeMonitorManager homeMonitorManager = this.b;
                homeMonitorManager.LIZ(19, homeMonitorManager.LIZIZ.LIZ(fragment));
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment fragment, View v, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(v, "v");
                if (Intrinsics.areEqual(fragment, this.b.LIZJ)) {
                    return;
                }
                HomeMonitorManager homeMonitorManager = this.b;
                homeMonitorManager.LIZ(21, homeMonitorManager.LIZIZ.LIZ(fragment));
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(String str) {
        if (str == null) {
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
            ((Map) this.LJFF.getValue()).clear();
            return;
        }
        Handler handler = (Handler) this.LJ.getValue();
        Object obj = ((Map) this.LJFF.getValue()).get(str);
        if (obj == 0) {
            ((Map) this.LJFF.getValue()).put(str, str);
        } else {
            str = obj;
        }
        QmiHandler.removeMessages2(handler, 1, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0202 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012c  */
    @Override // X.InterfaceC790530Usy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final int r19, final java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 1298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.monitor.HomeMonitorManager.LIZ(int, java.lang.String):void");
    }
}
