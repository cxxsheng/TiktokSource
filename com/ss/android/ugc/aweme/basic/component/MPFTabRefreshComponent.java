package com.ss.android.ugc.aweme.basic.component;

import X.C039G;
import X.C0O4K;
import X.C2210121BVf;
import X.C2401111IsM;
import Y.AObjectS141S0100000_1;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabBubble;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFTabRefreshComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public FrameLayout a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFTabRefreshComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        FrameLayout frameLayout;
        View view;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            MainPageExperimentServiceImpl.LJI().LIZJ();
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qd__res_0x7f0a6d04);
            } else {
                frameLayout = null;
            }
            this.a = frameLayout;
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            Fragment fragment2 = getFragment();
            Intrinsics.checkNotNull(fragment2);
            FragmentActivity activity = fragment2.getActivity();
            Intrinsics.checkNotNull(activity);
            MutableLiveData<Boolean> mutableLiveData = c2401111IsM.LJIILL(activity).b;
            Fragment fragment3 = getFragment();
            Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe(fragment3, new AObjectS141S0100000_1(this, 14));
            return;
        }
        if (i == 102) {
            C2210121BVf.LIZJ(MultiTabBubble.NEARBY_GUIDE_DOUBLE_LINE);
        }
    }
}
