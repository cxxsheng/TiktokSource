package com.ss.android.ugc.aweme.tools.external.mf;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1BN0;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MFPageChangeComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFPageChangeComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        FragmentActivity activity;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (activity = getActivity()) != null) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity2 = getActivity();
            c565630M0g.getClass();
            final AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity2);
            C788130Up6.LIZ.getClass();
            C1BN0 c1bn0 = (C1BN0) C788130Up6.LJFF(C1BN0.class, activity);
            if (c1bn0 != null) {
                c1bn0.yV(new InterfaceC1234520i7b() { // from class: X.0i7a
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        Integer numValueOf;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (abstractC21647719h2LIZ.dl1("page_feed") instanceof InterfaceC1339640kr9) {
                            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                            if (iMFPageAbility == null || (numValueOf = Integer.valueOf(iMFPageAbility.gc1(otherTabChangeInfo.LIZ, true))) == null || (numValueOf.intValue() != 0 && numValueOf.intValue() != 1 && numValueOf.intValue() != 22)) {
                                C788130Up6.LIZ.getClass();
                                InterfaceC1232240i3v interfaceC1232240i3v = (InterfaceC1232240i3v) C788130Up6.LJI(InterfaceC1232240i3v.class, "PublishStickerViewAbility");
                                if (interfaceC1232240i3v != null) {
                                    interfaceC1232240i3v.lu0(false);
                                }
                            }
                        }
                    }
                }, "homepage_home");
            }
        }
    }
}
