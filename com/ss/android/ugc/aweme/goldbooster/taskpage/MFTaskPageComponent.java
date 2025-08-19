package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.C039G;
import X.C0O4K;
import X.C2209671BTm;
import Y.AObjectS141S0100000_1;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MFTaskPageComponent extends BaseComponent<ViewModel> {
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
        return "MFTaskPageComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        ITopTabAbility topTabAbility;
        C2209671BTm viewModel;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (viewModel = topTabAbility.getViewModel()) != null) {
            FragmentActivity owner = getActivity();
            AObjectS141S0100000_1 aObjectS141S0100000_1 = new AObjectS141S0100000_1(this, 42);
            Intrinsics.checkNotNullParameter(owner, "owner");
            viewModel.e.observe(owner, aObjectS141S0100000_1);
        }
    }
}
