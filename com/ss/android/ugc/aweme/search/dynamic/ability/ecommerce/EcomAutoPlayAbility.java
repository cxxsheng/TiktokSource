package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import X.AbstractC892640YtH;
import X.C890430Ypi;
import X.C893710Yv0;
import X.C893720Yv1;
import X.InterfaceC873680Y9b;
import X.InterfaceC889820Yoj;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class EcomAutoPlayAbility extends AbstractC892640YtH {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 952));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 950));
    public final AObjectS159S0100000_21 e = new AObjectS159S0100000_21(this, 339);
    public final C893720Yv1 f = new InterfaceC873680Y9b() { // from class: X.0Yv1
        @Override // X.InterfaceC873680Y9b
        public final void LJIIIZ() {
        }

        @Override // X.InterfaceC873680Y9b
        public final void LJJLI() {
        }

        @Override // X.InterfaceC873680Y9b
        public final void LJJLIIIJLJLI() {
        }

        @Override // X.InterfaceC873680Y9b
        public final View LJJLIIIJLLLLLLLZ() {
            return null;
        }

        @Override // X.InterfaceC873680Y9b
        public final void LLIFFJFJJ() {
        }

        @Override // X.InterfaceC873680Y9b
        public final String M1() {
            return "defaultString";
        }

        @Override // X.InterfaceC873680Y9b
        public final void releaseMedia() {
        }

        @Override // X.InterfaceC873680Y9b
        public final void LJIIIIZZ() {
            this.a.LJIJ(1);
        }
    };
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 951));
    public final AObjectS159S0100000_21 h = new AObjectS159S0100000_21(this, 338);

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "EcomAutoPlayAbility";
    }

    public final FragmentActivity LJIILL() {
        C890430Ypi c890430YpiLJII;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null) {
            c890430YpiLJII = interfaceC889820YojLJIIJ.LJII();
        } else {
            c890430YpiLJII = null;
        }
        Activity activity = ViewUtils.getActivity(c890430YpiLJII);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) activity;
    }

    public final void LJIILLIIL() {
        SearchResultActivity searchResultActivity;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) currentActivity) != null) {
            searchResultActivity.e((C893710Yv0) this.g.getValue());
        }
        ((LiveData) this.d.getValue()).observe(LJIILL(), this.h);
        SearchMediaCenter.LIZ.LJIILJJIL(this.f);
    }

    public final void LJIJI() {
        SearchResultActivity searchResultActivity;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) currentActivity) != null) {
            searchResultActivity.LLLII((C893710Yv0) this.g.getValue());
        }
        ((LiveData) this.d.getValue()).removeObserver(this.h);
        SearchMediaCenter.LIZ.LJIJ(this.f);
    }

    public final void LJIJ(int i) {
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null) {
            interfaceC889820YojLJIIJ.sendEvent("didResignActive", new JSONObject());
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LJIILLIIL();
        ((LiveData) this.c.getValue()).observe(LJIILL(), this.e);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LJIJI();
        ((LiveData) this.c.getValue()).removeObserver(this.e);
    }
}
