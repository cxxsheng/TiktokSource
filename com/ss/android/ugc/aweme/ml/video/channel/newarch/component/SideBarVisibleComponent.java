package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1686770tt2;
import X.C1B8J;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;

/* loaded from: classes28.dex */
public final class SideBarVisibleComponent extends C1B8J {
    public final C1686770tt2 b = new InterfaceC565180LzN() { // from class: X.0tt2
        @Override // X.InterfaceC565180LzN
        public final void onClose() {
            this.a.LJIILIIL().M70(new InterfaceC534800KrT() { // from class: X.0tss
            }, IDispatcher.EventType.NONE);
        }

        @Override // X.InterfaceC565180LzN
        public final void onOpen() {
            this.a.LJIILIIL().M70(new InterfaceC534800KrT() { // from class: X.0tst
            }, IDispatcher.EventType.NONE);
        }
    };

    @Override // X.C1B8J
    public final void onDestroy() {
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJJJJZ(this.b);
        }
    }

    @Override // X.C1B8J
    public final void LJIJJLI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJIJJLI(LJIILIIL().getFragment().getViewLifecycleOwner(), this.b);
        }
    }
}
