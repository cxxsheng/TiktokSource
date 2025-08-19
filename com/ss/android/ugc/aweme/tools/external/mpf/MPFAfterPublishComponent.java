package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C039G;
import X.C0O4K;
import X.C1318760kJT;
import X.C1BN0;
import X.InterfaceC1234520i7b;
import Y.AObserverS258S0100000_28;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.main.landing.publish.PublishLandingServiceImpl;
import com.ss.android.ugc.aweme.service.PublishLandingHomeService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFAfterPublishComponent;
import com.ss.android.ugc.aweme.tools.external.publish.ToolsPublishServiceImpl;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MPFAfterPublishComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFAfterPublishComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C1BN0 mPFTabChangeAbility;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), getFragment()).al1("changeToTargetTabAfterPublish", new AObserverS258S0100000_28(this, 30), false);
            if (!PublishLandingServiceImpl.LJI().LJ() && PublishLandingServiceImpl.LJI().LIZJ() && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
                mPFTabChangeAbility.kf1(new InterfaceC1234520i7b() { // from class: X.1BS4
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (Intrinsics.areEqual(tabId, "homepage_home")) {
                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                            if (topTabAbility != null) {
                                tabId = topTabAbility.currentSelectTab(false);
                            } else {
                                tabId = null;
                            }
                        }
                        PublishLandingHomeService.LIZ.getClass();
                        PublishLandingHomeService.Companion.LIZ().LIZJ();
                        boolean zLIZ = PublishLandingServiceImpl.LJI().LIZ(tabId);
                        MPFAfterPublishComponent mPFAfterPublishComponent = this.a;
                        mPFAfterPublishComponent.getClass();
                        if (zLIZ) {
                            ToolsPublishServiceImpl.LIZIZ().tryShowPublishView(mPFAfterPublishComponent.getActivity());
                        } else {
                            ToolsPublishServiceImpl.LIZIZ().hidePublishView(mPFAfterPublishComponent.getActivity());
                        }
                    }
                });
            }
        }
    }
}
