package com.ss.android.ugc.aweme.homepage.basebusiness.component;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1345620l0n;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1005800cAh;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MRIMComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_ACTIVITY_RESULT, false, "onActivityResult"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MRIMComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            int i2 = bundle.getInt("onActivityResult_requestCode");
            int i3 = bundle.getInt("onActivityResult_resultCode");
            Intrinsics.checkNotNull(c039g, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tetris.model.ActivityResultModel");
            C1345620l0n c1345620l0n = (C1345620l0n) c039g;
            if (i2 == 1 && i3 == 2) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = getActivity();
                c788130Up6.getClass();
                IAbility iAbilityLJFF = C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
                Intrinsics.checkNotNull(iAbilityLJFF);
                if (((IScrollSwitchAbility) iAbilityLJFF).getViewPager() != null) {
                    TabRouteConfig tabRouteConfig = new TabRouteConfig("mr_im_component", "auto", "MRIMComponent_onActivityResult", 0);
                    C565630M0g c565630M0g = AbstractC21647719h2.w;
                    FragmentActivity activity2 = getActivity();
                    c565630M0g.getClass();
                    C565630M0g.LIZ(activity2).Hl1(tabRouteConfig, "page_profile", false);
                    return;
                }
                return;
            }
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity activity3 = getActivity();
            c788130Up62.getClass();
            IAbility iAbilityLJFF2 = C788130Up6.LJFF(InterfaceC1005800cAh.class, activity3);
            Intrinsics.checkNotNull(iAbilityLJFF2);
            ((InterfaceC1005800cAh) iAbilityLJFF2).callSuperOnActivityResult(i2, i3, c1345620l0n.LIZ);
        }
    }
}
