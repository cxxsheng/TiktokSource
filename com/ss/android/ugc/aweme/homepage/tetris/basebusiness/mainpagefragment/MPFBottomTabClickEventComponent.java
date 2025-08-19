package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C1339660krB;
import X.InterfaceC1676930tdA;
import android.os.Bundle;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes22.dex */
public final class MPFBottomTabClickEventComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 10, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFBottomTabClickEventComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        String string;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (bundle != null) {
                string = bundle.getString("bottomTabName");
            } else {
                string = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MainBottomTabView click, tab is ");
            sb.append(string);
            CrashlyticsWrapper.log(4, "MainPage", StringBuilderCache.release(sb));
            CapabilityScheduler.requestOptimizedScene(CustomScene.COMMON_TAB_SWITCH, 3000);
            InterfaceC1676930tdA mFBarContainerAbility = EzHomePage.INSTANCE.getMFBarContainerAbility(getActivity());
            if (mFBarContainerAbility != null) {
                mFBarContainerAbility.JE0();
            }
            C1339660krB.LIZ = string;
        }
    }
}
