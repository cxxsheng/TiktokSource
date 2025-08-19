package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C039G;
import X.C03OH;
import X.C03VD;
import X.C0O4K;
import X.C1BN0;
import X.C788130Up6;
import X.InterfaceC1234520i7b;
import X.InterfaceC1656190t5i;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomepageStayTimeComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MFHomepageStayTimeComponent extends BaseComponent<ViewModel> implements InterfaceC1656190t5i {
    public static final /* synthetic */ Collection f;
    public long c;
    public String a = "";
    public long b = System.currentTimeMillis();
    public final C03VD d = new InterfaceC1234520i7b() { // from class: X.03VD
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            String tabId2 = null;
            if (Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "root")) {
                if (Intrinsics.areEqual(tabId, "homepage_home")) {
                    MFHomepageStayTimeComponent mFHomepageStayTimeComponent = this.a;
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        tabId2 = topTabAbility.currentShowTab(true);
                    }
                    mFHomepageStayTimeComponent.a = tabId2;
                } else {
                    MFHomepageStayTimeComponent mFHomepageStayTimeComponent2 = this.a;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        tabId2 = bottomTabAbility.currentShowTab();
                    }
                    mFHomepageStayTimeComponent2.a = tabId2;
                }
            } else if (Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "homepage_home")) {
                MFHomepageStayTimeComponent mFHomepageStayTimeComponent3 = this.a;
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 != null) {
                    tabId2 = topTabAbility2.getTabId(otherTabChangeInfo.LIZ, true);
                }
                mFHomepageStayTimeComponent3.a = tabId2;
            } else {
                this.a.a = tabId;
            }
            this.a.b = System.currentTimeMillis();
            this.a.c = 0L;
        }
    };
    public final C03OH e = new ActivityStack.OnAppBackGroundListener() { // from class: X.03OH
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            this.a.b = System.currentTimeMillis();
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            this.a.c += System.currentTimeMillis() - this.a.b;
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFHomepageStayTimeComponent";
    }

    @Override // X.InterfaceC1656190t5i
    public final long h61(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(tabId, this.a)) {
            return (System.currentTimeMillis() - this.b) + this.c;
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1656190t5i.class, this, activity);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.d);
            }
            ActivityStack.addAppBackGroundListener(this.e);
            return;
        }
        if (i == 102) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC1656190t5i.class, this);
        }
    }
}
