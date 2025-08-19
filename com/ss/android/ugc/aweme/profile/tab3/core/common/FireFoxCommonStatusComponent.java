package com.ss.android.ugc.aweme.profile.tab3.core.common;

import X.C098S;
import X.C0LQG;
import X.InterfaceC2262541DaL;
import X.InterfaceC2262671DaY;
import X.InterfaceC2263181DbN;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;

/* loaded from: classes44.dex */
public final class FireFoxCommonStatusComponent extends AbsTabComponent implements InterfaceC2263181DbN {
    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxCommonStatusComponent";
    }

    @Override // X.InterfaceC2263181DbN
    public final void showLoadEmpty() {
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null) {
            interfaceC2262671DaY.showEmptyView();
        }
    }

    @Override // X.InterfaceC2263181DbN
    public final void showLoadMoreLoading() {
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null) {
            interfaceC2262671DaY.showLoadMoreLoading();
        }
    }

    @Override // X.InterfaceC2263181DbN
    public final boolean GM() {
        Boolean boolValueOf;
        C0LQG c0lqgLJJJJJL;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
            boolValueOf = Boolean.valueOf(c0lqgLJJJJJL.LJ);
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // X.InterfaceC2263181DbN
    public final boolean hasMore() {
        Boolean boolValueOf;
        C0LQG c0lqgLJJJJJL;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
            boolValueOf = Boolean.valueOf(c0lqgLJJJJJL.LIZLLL);
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // X.InterfaceC2263181DbN
    public final boolean isLoading() {
        Boolean boolValueOf;
        C0LQG c0lqgLJJJJJL;
        boolean z;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
            if (!c0lqgLJJJJJL.LIZIZ && !c0lqgLJJJJJL.LIZJ) {
                z = false;
            } else {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // X.InterfaceC2263181DbN
    public final void showLoadError(Exception exc) {
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null) {
            interfaceC2262671DaY.showErrorView();
        }
    }

    @Override // X.InterfaceC2263181DbN
    public final void showLoadMoreError(Exception exc) {
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL != null) {
            interfaceC2262541DaL.wm0();
        }
    }
}
