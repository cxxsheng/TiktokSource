package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C1790980wb7;
import X.C1791570wc4;
import X.C1BXY;
import X.C1BY3;
import X.C1BYD;
import X.C1BYH;
import X.C2208631BPm;
import X.C2254751D6w;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1790660wab;
import X.InterfaceC2209471BSs;
import X.InterfaceC829820Wa9;
import X.InterfaceC852450XPk;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.homepage.pizza.HomeBubblePzConsumeManager;
import com.ss.android.ugc.aweme.homepage.pizza.HomePizzaAbility;
import com.ss.android.ugc.aweme.homepage.pizza.HomeSideBarEntranceDotMigratePz;
import com.ss.android.ugc.aweme.homepage.pizza.HomeTabPzAbility;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes42.dex */
public final class MPFHomePizzaComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection d;
    public HomePizzaAbility a;
    public HomeTabPzAbility b;
    public C1BY3 c;

    static {
        ArrayList arrayList = new ArrayList(4);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onViewDestroy"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFHomePizzaComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C2208631BPm.LIZIZ.LIZLLL("MPFHomePizzaComponent", "onCreate");
            this.a = new HomePizzaAbility();
            HomePizzaAbility homePizzaAbility = this.a;
            if (homePizzaAbility != null) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = getActivity();
                c788130Up6.getClass();
                C788130Up6.LJ(IHomePizzaAbility.class, homePizzaAbility, activity);
            }
            HomeTabPzAbility homeTabPzAbility = new HomeTabPzAbility();
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity activity2 = getActivity();
            c788130Up62.getClass();
            C788130Up6.LJ(C1BXY.class, homeTabPzAbility, activity2);
            this.b = homeTabPzAbility;
            C1BY3 c1by3 = new C1BY3();
            FragmentActivity activity3 = getActivity();
            c788130Up62.getClass();
            C788130Up6.LJ(InterfaceC852450XPk.class, c1by3, activity3);
            this.c = c1by3;
            C2254751D6w.LIZIZ.LJIIIIZZ(C1790980wb7.class, "stay_time_limit");
            return;
        }
        if (i != 102) {
            if (i == 103) {
                HomeTabPzAbility homeTabPzAbility2 = this.b;
                if (homeTabPzAbility2 != null) {
                    C1791570wc4.LIZIZ.clear();
                    for (Map.Entry<String, C1BYD> entry : homeTabPzAbility2.a.entrySet()) {
                        IHomePizzaAbility homePizzaAbility2 = EzHomePage.INSTANCE.getHomePizzaAbility();
                        if (homePizzaAbility2 != null) {
                            homePizzaAbility2.Q4(entry.getValue().LIZ);
                        }
                    }
                    homeTabPzAbility2.a.clear();
                    HomeBubblePzConsumeManager homeBubblePzConsumeManager = homeTabPzAbility2.d;
                    if (homeBubblePzConsumeManager != null) {
                        ((LinkedHashMap) homeBubblePzConsumeManager.LIZIZ).clear();
                        homeBubblePzConsumeManager.LIZJ = false;
                        C0M1D.LIZ(homeBubblePzConsumeManager.LIZ).Wh((InterfaceC2209471BSs) homeBubblePzConsumeManager.LIZLLL.getValue());
                        C565630M0g c565630M0g = AbstractC21647719h2.w;
                        FragmentActivity fragmentActivity = homeBubblePzConsumeManager.LIZ;
                        c565630M0g.getClass();
                        C565630M0g.LIZ(fragmentActivity).Fl1((Observer) homeBubblePzConsumeManager.LJ.getValue());
                        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
                        if (homeSideBarAbility != null) {
                            homeSideBarAbility.LJJJJZ((C1BYH) homeBubblePzConsumeManager.LJFF.getValue());
                        }
                    }
                    homeTabPzAbility2.d = null;
                    homeTabPzAbility2.c = null;
                }
                C1BY3 c1by32 = this.c;
                if (c1by32 != null && HomeSideBarEntranceDotMigratePz.LIZ()) {
                    c1by32.a.clear();
                    c1by32.b.clear();
                    InterfaceC1790660wab interfaceC1790660wab = c1by32.d;
                    if (interfaceC1790660wab != null) {
                        c1by32.Zd(interfaceC1790660wab);
                    }
                    c1by32.d = null;
                    return;
                }
                return;
            }
            if (i == 104) {
                C2208631BPm.LIZIZ.LIZLLL("MPFHomePizzaComponent", "onDestroy");
                HomePizzaAbility homePizzaAbility3 = this.a;
                if (homePizzaAbility3 != null) {
                    C788130Up6.LIZ.getClass();
                    C788130Up6.LJIIIIZZ(IHomePizzaAbility.class, homePizzaAbility3);
                }
                HomeTabPzAbility homeTabPzAbility3 = this.b;
                if (homeTabPzAbility3 != null) {
                    C788130Up6.LIZ.getClass();
                    C788130Up6.LJIIIIZZ(C1BXY.class, homeTabPzAbility3);
                }
                C1BY3 c1by33 = this.c;
                if (c1by33 != null) {
                    C788130Up6.LIZ.getClass();
                    C788130Up6.LJIIIIZZ(InterfaceC852450XPk.class, c1by33);
                    return;
                }
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MPFHomePizzaComponent$onViewCreated$1(null), 2, null);
        C1BXY homeTabPzAbility4 = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility4 != null) {
            homeTabPzAbility4.LLFFF(getActivity());
        }
    }
}
