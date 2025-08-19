package com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1BN0;
import X.C565630M0g;
import X.InterfaceC1234520i7b;
import Y.AConsumerS89S0100000_1;
import Y.AObserverS235S0100000_1;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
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
public final class MPFGrayOpComponent extends BaseComponent<ViewModel> {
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
        return "MPFGrayOpComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(getActivity());
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(new InterfaceC1234520i7b() { // from class: X.19m3
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    String strCurrentShowTab;
                    ITopTabAbility topTabAbility;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "root")) {
                        if (Intrinsics.areEqual(tabId, "homepage_home") && ((topTabAbility = EzHomePage.getTopTabAbility()) == null || (tabId = topTabAbility.currentShowTab(true)) == null)) {
                            tabId = "";
                        }
                    } else if (Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "homepage_home")) {
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null) {
                            strCurrentShowTab = bottomTabAbility.currentShowTab();
                        } else {
                            strCurrentShowTab = null;
                        }
                        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                            return;
                        }
                    }
                    C2208601BPj c2208601BPj = C2208601BPj.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTabChanged: ");
                    sb.append(tabId);
                    c2208601BPj.LIZLLL("Gray", StringBuilderCache.release(sb));
                    GlobalGrayManagerOp.INSTANCE.getClass();
                    AbstractC21678119lw abstractC21678119lwLJI = GlobalGrayManagerOp.LJI();
                    abstractC21678119lwLJI.getClass();
                    GlobalGrayDepend globalGrayDepend = GlobalGrayManagerOp.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onSwitchTab: ");
                    sb2.append(tabId);
                    globalGrayDepend.log(StringBuilderCache.release(sb2), null);
                    if (GlobalGrayManagerOp.LJII() && Intrinsics.areEqual(GlobalGrayManagerOp.LJ().getEffect(), "tabs") && !abstractC21678119lwLJI.LIZLLL) {
                        if (GlobalGrayManagerOp.LJ().LIZLLL(tabId)) {
                            abstractC21678119lwLJI.LIZ();
                        } else {
                            abstractC21678119lwLJI.LJ();
                        }
                    }
                }
            });
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        abstractC21647719h2LIZ.ul1(getActivity(), new AObserverS235S0100000_1(abstractC21647719h2LIZ, 21));
        this.a = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(301), 14));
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
