package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.presenter;

import X.AbstractC20844716ao;
import X.C20738715yo;
import X.C2325971FuS;
import X.C863003Ir;
import X.InterfaceC20739115ys;
import X.InterfaceC20844416al;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.ECShoppingGuideFragmentAbilityProxy;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.ShoppingAIGuideAggrFragmentViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AggrFragmentSwitchPresenter extends C20738715yo {
    public FrameLayout LIZ;
    public final Map<AbstractC20844716ao, InterfaceC20739115ys> LIZIZ = new LinkedHashMap();
    public final List<AbstractC20844716ao> LIZJ = new ArrayList();
    public int LIZLLL;

    @Override // X.C20738715yo, X.InterfaceC20738815yp
    public final boolean onBackPressed() {
        Iterator it = ((LinkedHashMap) this.LIZIZ).values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((InterfaceC20844416al) it.next()).onBackPressed()) {
                z = true;
            }
        }
        return z;
    }

    @Override // X.C20738715yo, X.InterfaceC20738815yp
    public final void LLILIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Iterator it = ((LinkedHashMap) this.LIZIZ).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC20844416al) it.next()).LLILIL(outState);
        }
    }

    public final void LIZIZ(View view, ShoppingAIGuideAggrFragmentViewModel viewModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZJ).addAll((List) viewModel.f.getValue());
        this.LIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hkp);
        viewModel.j.observe(viewModel.Yk1().getViewLifecycleOwner(), new C863003Ir(new ALambdaS515S0200000_42(this, viewModel, 37)));
        AbstractC20844716ao abstractC20844716ao = (AbstractC20844716ao) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ);
        if (abstractC20844716ao != null) {
            LIZ(null, abstractC20844716ao, viewModel);
        }
    }

    public final InterfaceC20739115ys LIZJ(AbstractC20844716ao abstractC20844716ao, ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel) {
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParamsCopy;
        ECShoppingGuideFragmentAbilityProxy eCShoppingGuideFragmentAbilityProxy = new ECShoppingGuideFragmentAbilityProxy(shoppingAIGuideAggrFragmentViewModel, Intrinsics.areEqual(abstractC20844716ao, CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ)), abstractC20844716ao);
        InterfaceC20739115ys interfaceC20739115ysLIZ = (InterfaceC20739115ys) ((LinkedHashMap) this.LIZIZ).get(abstractC20844716ao);
        if (interfaceC20739115ysLIZ == null) {
            String strLIZ = C2325971FuS.LIZ("ec_perf_duration_shopping_guide_ai_bot");
            ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams = null;
            if (eCShoppingGuideFragmentAbilityProxy.b) {
                ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams2 = eCShoppingGuideFragmentAbilityProxy.a.a;
                if (eCShoppingGuideFragmentParams2 != null) {
                    eCShoppingGuideFragmentParams = eCShoppingGuideFragmentParams2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("params");
                }
                ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams3 = eCShoppingGuideFragmentParams;
                eCShoppingGuideFragmentParamsCopy = eCShoppingGuideFragmentParams3.copy(eCShoppingGuideFragmentParams.enterFrom, eCShoppingGuideFragmentParams.previousPage, eCShoppingGuideFragmentParams.enterBotMethod, eCShoppingGuideFragmentParams.enterFromSecond, eCShoppingGuideFragmentParams.tracker, eCShoppingGuideFragmentParams.queryText, eCShoppingGuideFragmentParams.queryId, eCShoppingGuideFragmentParams.backgroundImage, eCShoppingGuideFragmentParams.iconImage, eCShoppingGuideFragmentParams.queryExtra, strLIZ, eCShoppingGuideFragmentParams.requestBizDynamicData, eCShoppingGuideFragmentParams.disableLoadHistoryData, eCShoppingGuideFragmentParams.showSwitchBtn, eCShoppingGuideFragmentAbilityProxy.c.LIZJ, eCShoppingGuideFragmentParams.sourceBtmToken);
            } else {
                ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams4 = eCShoppingGuideFragmentAbilityProxy.a.a;
                if (eCShoppingGuideFragmentParams4 != null) {
                    eCShoppingGuideFragmentParams = eCShoppingGuideFragmentParams4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("params");
                }
                ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams5 = eCShoppingGuideFragmentParams;
                eCShoppingGuideFragmentParamsCopy = eCShoppingGuideFragmentParams5.copy(eCShoppingGuideFragmentParams.enterFrom, eCShoppingGuideFragmentParams.previousPage, eCShoppingGuideFragmentParams.enterBotMethod, eCShoppingGuideFragmentParams.enterFromSecond, eCShoppingGuideFragmentParams.tracker, null, null, eCShoppingGuideFragmentParams.backgroundImage, eCShoppingGuideFragmentParams.iconImage, null, strLIZ, false, eCShoppingGuideFragmentParams.disableLoadHistoryData, eCShoppingGuideFragmentParams.showSwitchBtn, eCShoppingGuideFragmentAbilityProxy.c.LIZJ, eCShoppingGuideFragmentParams.sourceBtmToken);
            }
            interfaceC20739115ysLIZ = abstractC20844716ao.LIZ(eCShoppingGuideFragmentParamsCopy, eCShoppingGuideFragmentAbilityProxy);
        }
        this.LIZIZ.put(abstractC20844716ao, interfaceC20739115ysLIZ);
        return interfaceC20739115ysLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(AbstractC20844716ao abstractC20844716ao, AbstractC20844716ao abstractC20844716ao2, ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel) {
        String str;
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager = shoppingAIGuideAggrFragmentViewModel.Yk1().getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        if (childFragmentManager.findFragmentByTag(abstractC20844716ao2.LIZIZ) == null) {
            InterfaceC20739115ys interfaceC20739115ysLIZJ = LIZJ(abstractC20844716ao2, shoppingAIGuideAggrFragmentViewModel);
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            Intrinsics.checkNotNull(interfaceC20739115ysLIZJ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            Fragment fragment = (Fragment) interfaceC20739115ysLIZJ;
            fragmentTransactionBeginTransaction.add(R.id.hkp, fragment, abstractC20844716ao2.LIZIZ);
            fragmentTransactionBeginTransaction.setMaxLifecycle(fragment, Lifecycle.State.RESUMED);
            if (abstractC20844716ao != null && (str = abstractC20844716ao.LIZIZ) != null && (fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(str)) != null) {
                fragmentTransactionBeginTransaction.hide(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.setMaxLifecycle(fragmentFindFragmentByTag, Lifecycle.State.STARTED);
            }
            fragmentTransactionBeginTransaction.commit();
            shoppingAIGuideAggrFragmentViewModel.d = interfaceC20739115ysLIZJ;
            return true;
        }
        return false;
    }
}
