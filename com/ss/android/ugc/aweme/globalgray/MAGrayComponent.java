package com.ss.android.ugc.aweme.globalgray;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C565630M0g;
import X.InterfaceC2209471BSs;
import Y.AConsumerS89S0100000_1;
import Y.AObserverS235S0100000_1;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MAGrayComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public Disposable a;

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAGrayComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        GlobalGrayManager.INSTANCE.getClass();
        if (!GlobalGrayManager.LJI().LIZIZ() && !GlobalGrayManager.LJI().LIZJ()) {
            return;
        }
        C0M1D.LIZ(getActivity()).x7(new InterfaceC2209471BSs() { // from class: X.03oZ
            public final void LIZ(String str, String str2, boolean z, boolean z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("toBottomTab:");
                sb.append(str);
                ALog.i("GlobalGrayManager", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(str, "HOME")) {
                    GlobalGrayManager.INSTANCE.getClass();
                    GlobalGrayManager.LJII().LJI();
                    return;
                }
                GlobalGrayManager.INSTANCE.getClass();
                AbstractC21677719ls abstractC21677719lsLJII = GlobalGrayManager.LJII();
                if (!abstractC21677719lsLJII.LIZJ) {
                    return;
                }
                ALog.i("GlobalGrayManager", "exitMainTab, resetMainActivity");
                abstractC21677719lsLJII.LJIIJ();
            }

            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                LIZ(str, str2, z, z2);
            }
        });
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        abstractC21647719h2LIZ.Cl1(getActivity(), new Observer() { // from class: X.03oX
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String strCurrentSelectTab;
                ((Number) obj).intValue();
                ALog.i("GlobalGrayManager", "observeTopPageSelected");
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentSelectTab = topTabAbility.currentSelectTab(false);
                } else {
                    strCurrentSelectTab = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("toTopTab:");
                sb.append(strCurrentSelectTab);
                ALog.i("GlobalGrayManager", StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot") && !Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot_container")) {
                    GlobalGrayManager.INSTANCE.getClass();
                    GlobalGrayManager.LJ();
                    return;
                }
                GlobalGrayManager.INSTANCE.getClass();
                AbstractC21677719ls abstractC21677719lsLJII = GlobalGrayManager.LJII();
                if (!abstractC21677719lsLJII.LIZLLL()) {
                    return;
                }
                ALog.i("GlobalGrayManager", "enterRecommendTab, applyToMainActivity");
                abstractC21677719lsLJII.LIZ();
            }
        });
        abstractC21647719h2LIZ.ul1(getActivity(), new AObserverS235S0100000_1(abstractC21647719h2LIZ, 20));
        this.a = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(295), 12));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Disposable disposable;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (disposable = this.a) != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }
}
