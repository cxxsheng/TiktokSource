package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr;

import X.C618600O7z;
import X.InterfaceC20738815yp;
import X.InterfaceC20739115ys;
import X.InterfaceC2326571FvQ;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.presenter.AggrFragmentSwitchPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.presenter.AggrTopBarSwitchPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShoppingAIGuideAggrFragment extends AbsFragment implements InterfaceC20739115ys {
    public static final /* synthetic */ int h = 0;
    public ECShoppingGuideFragmentParams c;
    public InterfaceC2326571FvQ d;
    public boolean e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 133));
    public final Set<InterfaceC20738815yp> g = new LinkedHashSet();

    @Override // X.InterfaceC20739115ys
    public final View LLLLLLL() {
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/aiassistant/aggr/ShoppingAIGuideAggrFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShoppingAIGuideAggrFragment";
    }

    @Override // X.InterfaceC20739115ys
    public final View lr() {
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (!this.e) {
            return;
        }
        Iterator<InterfaceC20738815yp> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().unbind();
        }
    }

    @Override // X.InterfaceC20844416al
    public final boolean onBackPressed() {
        if (!this.e) {
            return false;
        }
        while (true) {
            boolean z = false;
            for (InterfaceC20738815yp interfaceC20738815yp : this.g) {
                if (z || interfaceC20738815yp.onBackPressed()) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // X.InterfaceC20844416al
    public final void LLILIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (!this.e) {
            return;
        }
        Iterator<InterfaceC20738815yp> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().LLILIL(outState);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!this.e) {
            return;
        }
        Set<InterfaceC20738815yp> set = this.g;
        AggrTopBarSwitchPresenter aggrTopBarSwitchPresenter = new AggrTopBarSwitchPresenter();
        aggrTopBarSwitchPresenter.LIZ(view, (ShoppingAIGuideAggrFragmentViewModel) this.f.getValue());
        set.add(aggrTopBarSwitchPresenter);
        Set<InterfaceC20738815yp> set2 = this.g;
        AggrFragmentSwitchPresenter aggrFragmentSwitchPresenter = new AggrFragmentSwitchPresenter();
        aggrFragmentSwitchPresenter.LIZIZ(view, (ShoppingAIGuideAggrFragmentViewModel) this.f.getValue());
        set2.add(aggrFragmentSwitchPresenter);
        int statusBarHeight = UIUtils.getStatusBarHeight(getContext());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._9g_res_0x7f0a05df);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin += statusBarHeight;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            return C618600O7z.LIZ(context, R.layout.__res_0x7f0d0744, viewGroup, false);
        }
        return null;
    }
}
