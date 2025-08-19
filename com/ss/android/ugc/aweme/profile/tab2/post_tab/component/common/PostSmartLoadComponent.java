package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C039G;
import X.C098S;
import X.C0O4K;
import X.C19287610Rb;
import X.C1BN0;
import X.C2262701Dab;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.experiment.SmartPostLoadExp;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostSmartLoadComponent;
import com.ss.android.ugc.aweme.profile.util.SmartPostLoadCntHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PostSmartLoadComponent extends AbsPostTabComponent {
    public static final /* synthetic */ Collection f;
    public final C2262701Dab e = new InterfaceC1234520i7b() { // from class: X.1Dab
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            PostAwemeAdapter postAwemeAdapterLJIILIIL;
            PostSmartLoadComponent postSmartLoadComponent;
            InterfaceC2262901Dav interfaceC2262901DavYb;
            Aweme aweme;
            List<T> list;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_profile") && (postAwemeAdapterLJIILIIL = this.a.LJIILIIL()) != null && (interfaceC2262901DavYb = (postSmartLoadComponent = this.a).yb()) != null) {
                int iLLLZL = postAwemeAdapterLJIILIIL.C2 - postAwemeAdapterLJIILIIL.LLLZL();
                int iFindFirstVisibleItemPosition = interfaceC2262901DavYb.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = interfaceC2262901DavYb.findLastVisibleItemPosition();
                PostAwemeAdapter postAwemeAdapterLJIILIIL2 = postSmartLoadComponent.LJIILIIL();
                int size = 0;
                if (postAwemeAdapterLJIILIIL2 != null && (list = postAwemeAdapterLJIILIIL2.mItems) != 0) {
                    size = list.size();
                }
                boolean zLJIJJLI = postSmartLoadComponent.LJIJJLI();
                C2262381Da5 c2262381Da5LJIIJ = postSmartLoadComponent.LJIIJ();
                if (c2262381Da5LJIIJ != null) {
                    aweme = c2262381Da5LJIIJ.LJII;
                } else {
                    aweme = null;
                }
                SmartPostLoadCntHelper.LIZLLL(size, iLLLZL, zLJIJJLI, aweme, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        f = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(202, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostSmartLoadComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C1BN0 mPFTabChangeAbility;
        C1BN0 mPFTabChangeAbility2;
        if (i == 201) {
            if (LJIJJLI() && SmartPostLoadExp.LIZ() && C098S.LIZIZ(C19287610Rb.LIZLLL(this.b)) && LIZLLL() != null && (mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null)) != null) {
                mPFTabChangeAbility2.yV(this.e, "root");
                return;
            }
            return;
        }
        if (i == 202 && LJIJJLI() && SmartPostLoadExp.LIZ() && C098S.LIZIZ(C19287610Rb.LIZLLL(this.b)) && LIZLLL() != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.zM0(this.e, "root");
        }
    }
}
