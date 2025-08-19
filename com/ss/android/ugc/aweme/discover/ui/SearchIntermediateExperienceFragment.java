package com.ss.android.ugc.aweme.discover.ui;

import X.C1162600gFb;
import X.C1165660gKX;
import X.C1168140gOX;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchIntermediateExperienceFragment extends C1165660gKX {
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, NitaOptAB.OPEN_ALL));

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final boolean dW() {
        return false;
    }

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchIntermediateExperienceFragment";
    }

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchIntermediateExperienceFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final String JV() {
        C1162600gFb c1162600gFb;
        if (C1168140gOX.LJII(C1168140gOX.LJIJI(getActivity()).a) && (c1162600gFb = (C1162600gFb) this.G.getValue()) != null && c1162600gFb.a) {
            return "experience";
        }
        return super.JV();
    }

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, X.InterfaceC1164900gJJ
    public final void Tp(SearchSugEntity entity, String requestId, int i, Function1<? super SearchResultParam, Unit> function1, long j, View view) {
        View view2;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        ContainerIntermediateFragment containerIntermediateFragmentGW = gW();
        if (containerIntermediateFragmentGW != null) {
            view2 = containerIntermediateFragmentGW.getView();
        } else {
            view2 = null;
        }
        BtmSDK.INSTANCE.createJumpSourceBtmToken("a1128.b06089.c89405", PageFinder.via(view2), null);
        super.Tp(entity, requestId, i, function1, j, view);
    }
}
