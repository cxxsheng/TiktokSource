package com.ss.android.ugc.aweme.search.halfscreen;

import X.C0K2X;
import X.C0YN2;
import X.C1163440gGx;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchResultCommodityFragmentForDialog extends SearchResultCommodityFragment {
    public static final /* synthetic */ int W4 = 0;
    public final Lazy V4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 910));

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d2ff5;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/halfscreen/SearchResultCommodityFragmentForDialog";
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchResultCommodityFragmentForDialog";
    }

    public final void cY(boolean z) {
        int iDp2px;
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                if (z) {
                    iDp2px = (int) DuxUnitExtensionKt.dp2px(16.0f);
                } else {
                    iDp2px = 0;
                }
                layoutParams2.leftMargin = iDp2px;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<ViewStatus> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1163440gGx c1163440gGx = (C1163440gGx) this.V4.getValue();
        if (c1163440gGx != null && (mutableLiveData = c1163440gGx.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C0K2X(new ALambdaS499S0200000_26(view, this, 86)));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gip);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C0YN2.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 4, true, true, true, true);
        }
        ImageView imageView = this.f9480m;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        cY(true);
    }
}
