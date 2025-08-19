package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input;

import X.C1201420hGD;
import X.C1201600hGV;
import X.C873503Ms;
import Y.ACListenerS63S0100000_26;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.BaseAiPauseMiddlePresenter;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class HandleSendBtnPresenter extends BaseAiPauseMiddlePresenter {
    public View b;

    public final String U() {
        C1201420hGD c1201420hGD;
        NextLiveData<String> nextLiveData;
        String value;
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT == null || (nextLiveData = c1201600hGVT.f) == null || (value = nextLiveData.getValue()) == null || value.length() == 0) {
            C1201600hGV c1201600hGVT2 = T();
            if (c1201600hGVT2 == null || (c1201420hGD = c1201600hGVT2.a) == null) {
                return null;
            }
            return c1201420hGD.LIZ;
        }
        return value;
    }

    public final void V(String str) {
        if (str != null && str.length() != 0) {
            View view = this.b;
            if (view != null) {
                view.setAlpha(1.0f);
                return;
            }
            return;
        }
        View view2 = this.b;
        if (view2 == null) {
            return;
        }
        view2.setAlpha(0.5f);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<String> nextLiveData;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xrz);
        V(U());
        View view = this.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS63S0100000_26(this, 47));
        }
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null && (nextLiveData = c1201600hGVT.f) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C873503Ms(new ALambdaS885S0100000_1(this, 262)));
        }
    }
}
