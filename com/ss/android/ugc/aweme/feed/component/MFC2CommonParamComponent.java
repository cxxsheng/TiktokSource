package com.ss.android.ugc.aweme.feed.component;

import X.C039G;
import X.C0O4K;
import X.C1BN0;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MFC2CommonParamComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final String[] a = {"homepage_square", "homepage_hangout"};

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFC2CommonParamComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.03VB
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        ITopTabAbility topTabAbility;
                        String strCurrentShowTab;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (Intrinsics.areEqual(tabId, "homepage_home") && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (strCurrentShowTab = topTabAbility.currentShowTab(true)) != null && ArraysKt___ArraysKt.contains(this.a.a, strCurrentShowTab)) {
                            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                            String str = otherTabChangeInfo.LIZJ;
                            c2VariableStore.getClass();
                            C2VariableStore.LJIJJLI(strCurrentShowTab, str);
                        }
                    }
                }, "root");
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.yV(new InterfaceC1234520i7b() { // from class: X.03VC
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        String tabId2;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        String tabId3 = null;
                        if (topTabAbility != null) {
                            tabId3 = topTabAbility.getTabId(otherTabChangeInfo.LIZ, true);
                        }
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        if (topTabAbility2 != null && (tabId2 = topTabAbility2.getTabId(otherTabChangeInfo.LIZIZ, true)) != null && tabId3 != null && ArraysKt___ArraysKt.contains(this.a.a, tabId3)) {
                            C2VariableStore.INSTANCE.getClass();
                            C2VariableStore.LJIJJLI(tabId3, tabId2);
                        }
                    }
                }, "homepage_home");
            }
            C1BN0 mPFTabChangeAbility3 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility3 != null) {
                mPFTabChangeAbility3.yV(new InterfaceC1234520i7b() { // from class: X.03VE
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (Intrinsics.areEqual(tabId, "homepage_square")) {
                            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                            String str = otherTabChangeInfo.LIZJ;
                            c2VariableStore.getClass();
                            C2VariableStore.LJIJJLI(tabId, str);
                        }
                    }
                }, "homepage_hot_container");
            }
        }
    }
}
