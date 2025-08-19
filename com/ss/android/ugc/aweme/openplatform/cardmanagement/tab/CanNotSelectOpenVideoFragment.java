package com.ss.android.ugc.aweme.openplatform.cardmanagement.tab;

import X.C0BOG;
import X.C1469205iJ;
import X.C19517211Hj;
import X.C535900KtF;
import Y.ACListenerS40S0100000_2;
import com.GlobalProxyLancet;
import com.bytedance.dux.tips.DuxTips;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS933S0100000_49;

/* loaded from: classes46.dex */
public final class CanNotSelectOpenVideoFragment extends BaseOpenVideoLoadMoreFragment {
    public boolean s;

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/cardmanagement/tab/CanNotSelectOpenVideoFragment";
    }

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CanNotSelectOpenVideoFragment";
    }

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment
    public final C19517211Hj vV() {
        return new C19517211Hj("single_page");
    }

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment
    public final void refresh() {
        uV().sendRequest(4, vV());
    }

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment
    public final void BV() {
        uV().sendRequest(1);
        xV().q.observe(getViewLifecycleOwner(), new C1469205iJ(new ALambdaS933S0100000_49(this, 221)));
    }

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment
    public final void zV() {
        DuxTips duxTips = (DuxTips) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.uu8);
        duxTips.getLeftIcon().setVisibility(8);
        duxTips.setVisibility(0);
        duxTips.setTipsText("查看不可选择原因");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTips, new ACListenerS40S0100000_2(this, 3293));
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        List<C0BOG> value;
        super.setUserVisibleHint(z);
        if (z) {
            if (!this.s && (((value = xV().q.getValue()) == null || value.isEmpty()) && xV().Yk1().h)) {
                getStatusView().showLoading();
                uV().sendRequest(4, vV());
            }
            this.s = true;
            C535900KtF.LJ("CanNotSelectOpenVideoFragment", "setUserVisibleHint true");
        }
    }
}
