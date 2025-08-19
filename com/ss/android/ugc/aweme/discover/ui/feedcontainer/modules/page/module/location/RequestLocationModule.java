package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location;

import X.AbstractC887860YlZ;
import X.C0YZ5;
import X.C0ZHL;
import X.C874120YAt;
import X.C883830Yf4;
import X.InterfaceC1178520gfH;
import X.InterfaceC883840Yf5;
import X.InterfaceC894620YwT;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tips.DuxTips;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.location.SearchLifeLocationRequest;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class RequestLocationModule extends BaseModule {
    public InterfaceC894620YwT d;
    public AbstractC887860YlZ<Object> e;
    public C0YZ5 f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 678));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 679));
    public final C883830Yf4 i = new InterfaceC1178520gfH() { // from class: X.0Yf4
        @Override // X.InterfaceC1178520gfH
        public final void onWindowFocusChanged(boolean z) {
            InterfaceC883840Yf5 interfaceC883840Yf5K0;
            DuxTips duxTips;
            PageConfig pageConfig;
            String str;
            C0Z2H c0z2h;
            if (z && this.LIZ.K0() != null && (interfaceC883840Yf5K0 = this.LIZ.K0()) != null && (duxTips = interfaceC883840Yf5K0.get()) != null && duxTips.getVisibility() == 0 && SimpleLocationHelper.Companion.isLocationEnabled()) {
                boolean z2 = SearchLifeLocationRequest.LIZ;
                C0ZHL c0zhlB0 = this.LIZ.B0();
                DuxTips duxTips2 = null;
                if (c0zhlB0 != null) {
                    pageConfig = c0zhlB0.LJ;
                } else {
                    pageConfig = null;
                }
                if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZLLL) == null) {
                    str = "default";
                }
                InterfaceC883840Yf5 interfaceC883840Yf5K02 = this.LIZ.K0();
                if (interfaceC883840Yf5K02 != null) {
                    duxTips2 = interfaceC883840Yf5K02.get();
                }
                SearchLifeLocationRequest.LIZJ(str, duxTips2, false);
            }
        }
    };

    public abstract boolean L0();

    public final View J0() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final InterfaceC883840Yf5 K0() {
        return (InterfaceC883840Yf5) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        FragmentActivity fragmentActivity;
        super.onDetach();
        C0ZHL c0zhlB0 = B0();
        FragmentActivity fragmentActivity2 = null;
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity instanceof SearchResultActivity) {
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                fragmentActivity2 = c0zhlB02.LIZJ;
            }
            Intrinsics.checkNotNull(fragmentActivity2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.activity.SearchResultActivity");
            ((SearchResultActivity) fragmentActivity2).LLLII(this.i);
        }
    }

    public final View I0() {
        ViewGroup viewGroup;
        Fragment fragment;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (fragment = c0zhlB0.LIZIZ) == null || (view = fragment.getView()) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.og1)) == null) {
            ViewParent parent = J0().getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, J0());
            }
            C0YZ5 c0yz5 = this.f;
            if (c0yz5 != null) {
                c0yz5.addView(J0());
            }
            J0().getLayoutParams().width = -1;
            return J0();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void setUserVisibleHint(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        if (fragmentActivity instanceof SearchResultActivity) {
            Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.activity.SearchResultActivity");
            ((SearchResultActivity) fragmentActivity).e(this.i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        InterfaceC894620YwT interfaceC894620YwT;
        AbstractC887860YlZ<Object> abstractC887860YlZ;
        ?? next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        C0YZ5 c0yz5 = null;
        if (c874120YAt != null) {
            Iterator it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    if (next3 == null || (next3 instanceof InterfaceC894620YwT)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof InterfaceC894620YwT)) {
                next3 = null;
            }
            interfaceC894620YwT = (InterfaceC894620YwT) next3;
        } else {
            interfaceC894620YwT = null;
        }
        this.d = interfaceC894620YwT;
        C874120YAt c874120YAt2 = moduleContext.LIZLLL;
        if (c874120YAt2 != null) {
            Iterator it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 == null || (next2 instanceof AbstractC887860YlZ)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof AbstractC887860YlZ)) {
                next2 = null;
            }
            abstractC887860YlZ = (AbstractC887860YlZ) next2;
        } else {
            abstractC887860YlZ = null;
        }
        this.e = abstractC887860YlZ;
        C874120YAt c874120YAt3 = moduleContext.LIZLLL;
        if (c874120YAt3 != null) {
            Iterator it3 = c874120YAt3.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (next == 0 || (next instanceof C0YZ5)) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            if (next instanceof C0YZ5) {
                c0yz5 = next;
            }
            c0yz5 = c0yz5;
        }
        this.f = c0yz5;
    }
}
