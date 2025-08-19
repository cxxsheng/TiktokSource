package com.ss.android.ugc.aweme.teen.base.fragment;

import X.InterfaceC1403770mWa;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class TeenBaseComponentFragment extends TeenAmeBaseFragment {
    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/base/fragment/TeenBaseComponentFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenBaseComponentFragment";
    }

    public Integer zV() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        SparseArray<InterfaceC1403770mWa> components = getComponents();
        Intrinsics.checkNotNullExpressionValue(components, "getComponents(...)");
        ModelExtKt.LJ(components, AFLambdaS386S0000000_28.get$arr$(BalanceExecutionNormalLow.ID));
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SparseArray<InterfaceC1403770mWa> components = getComponents();
        Intrinsics.checkNotNullExpressionValue(components, "getComponents(...)");
        ModelExtKt.LJ(components, new ALambdaS501S0200000_28(view, bundle, 80));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Integer numZV = zV();
        if (numZV != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, numZV.intValue(), viewGroup, false);
        }
        return null;
    }
}
