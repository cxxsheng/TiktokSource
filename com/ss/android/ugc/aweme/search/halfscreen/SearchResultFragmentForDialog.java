package com.ss.android.ugc.aweme.search.halfscreen;

import X.C0K2Z;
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
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchResultFragmentForDialog extends SearchResultFragment {
    public static final /* synthetic */ int M4 = 0;
    public Map<Integer, View> K4 = new LinkedHashMap();
    public final Lazy L4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 911));

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d2ff5;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/halfscreen/SearchResultFragmentForDialog";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchResultFragmentForDialog";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void _$_clearFindViewByIdCache() {
        this.K4.clear();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final View _$_findCachedViewById(int i) {
        if (this.K4 == null) {
            this.K4 = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.K4.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.K4.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void bY(boolean z) {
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

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<ViewStatus> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1163440gGx c1163440gGx = (C1163440gGx) this.L4.getValue();
        if (c1163440gGx != null && (mutableLiveData = c1163440gGx.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C0K2Z(new ALambdaS499S0200000_26(this, view, 87)));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.gip);
        if (view_$_findCachedViewById != null) {
            C0YN2.LJIIJ(view_$_findCachedViewById, 4, true, true, true, true);
        }
        ImageView imageView = this.f9480m;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        bY(true);
    }
}
