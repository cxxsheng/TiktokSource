package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C1BRZ;
import X.C2209831BUc;
import X.InterfaceC1340580ksf;
import X.InterfaceC2207741BMb;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.app.util.DeeplinkVendorHelper;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes42.dex */
public final class MPFDeeplinkComponent extends BaseComponent<ViewModel> {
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
        return "MPFDeeplinkComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
            C1BRZ c1brz = new C1BRZ() { // from class: X.1BJe
                @Override // X.C1BRZ
                public final void onClick(View view) {
                    FragmentActivity activity = this.LIZ.getActivity();
                    DeeplinkVendorHelper deeplinkVendorHelper = DeeplinkVendorHelper.LIZ;
                    if (activity != null && (activity instanceof AmeActivity)) {
                        ((AmeActivity) activity).tryRemoveDeeplinkBackView();
                    }
                }
            };
            InterfaceC2207741BMb interfaceC2207741BMbLJFF = C2209831BUc.LJFF();
            if (interfaceC2207741BMbLJFF != null) {
                interfaceC2207741BMbLJFF.Wf1(c1brz);
            }
        }
    }
}
