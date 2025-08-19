package com.ss.android.ugc.aweme.homepage.tab.monitor.stat;

import X.C039G;
import X.C0O4K;
import X.C1BN0;
import X.C790580Ut3;
import X.C790690UtE;
import X.C793300UxR;
import X.InterfaceC790590Ut4;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MPFStateSeriesComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFStateSeriesComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        FragmentManager childFragmentManager;
        InterfaceC790590Ut4 interfaceC790590Ut4Remove;
        FragmentManager childFragmentManager2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            FragmentActivity lifecycleOwner = getActivity();
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(lifecycleOwner);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(C790690UtE.LIZIZ);
            }
            Fragment fragment = getFragment();
            if (fragment != null && (childFragmentManager2 = fragment.getChildFragmentManager()) != null) {
                C790580Ut3.LIZ(childFragmentManager2, new C793300UxR());
                return;
            }
            return;
        }
        if (i == 102) {
            FragmentActivity lifecycleOwner2 = getActivity();
            Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycleOwner");
            EzHomePage.getMPFTabChangeAbility(lifecycleOwner2);
            ((LinkedHashMap) C790690UtE.LIZ).clear();
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (childFragmentManager = fragment2.getChildFragmentManager()) != null && (interfaceC790590Ut4Remove = C790580Ut3.LIZ.remove(Integer.valueOf(childFragmentManager.hashCode()))) != null) {
                childFragmentManager.removeFragmentOnAttachListener(interfaceC790590Ut4Remove);
            }
        }
    }
}
