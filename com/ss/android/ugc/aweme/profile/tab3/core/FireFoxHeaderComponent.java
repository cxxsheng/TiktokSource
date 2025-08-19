package com.ss.android.ugc.aweme.profile.tab3.core;

import X.C039G;
import X.C0O4K;
import X.C10Z4;
import X.InterfaceC2262671DaY;
import X.InterfaceC2263141DbJ;
import X.InterfaceC2263781DcL;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes44.dex */
public final class FireFoxHeaderComponent extends AbsTabComponent implements InterfaceC2263781DcL {
    public static final /* synthetic */ Collection g;
    public FrameLayout e;
    public final Map<Integer, InterfaceC2263141DbJ> f = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList(2);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxHeaderComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        InterfaceC2262671DaY interfaceC2262671DaY;
        Map<Integer, InterfaceC2263141DbJ> mapLJJJJL;
        C10Z4 c10z4;
        if (i == 101) {
            FrameLayout frameLayout = null;
            if ((c039g instanceof C10Z4) && (c10z4 = (C10Z4) c039g) != null) {
                View view = c10z4.LIZ;
                if (view != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p6);
                }
                this.e = frameLayout;
                return;
            }
            return;
        }
        if (i == 102 && (interfaceC2262671DaY = this.d) != null && (mapLJJJJL = interfaceC2262671DaY.LJJJJL(this)) != null) {
            this.f.putAll(mapLJJJJL);
        }
    }
}
