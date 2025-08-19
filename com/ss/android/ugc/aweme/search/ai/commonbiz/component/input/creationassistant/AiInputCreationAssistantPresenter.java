package com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.creationassistant;

import X.C1201590hGU;
import X.C1202650hIC;
import X.C1203040hIp;
import X.C1203200hJ5;
import X.C1263704qG;
import X.C1511005p3;
import X.C515070K1u;
import Y.ACListenerS63S0100000_26;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import defpackage.q2;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class AiInputCreationAssistantPresenter extends BaseAiInputPresenter {
    public C1263704qG i;
    public C1203200hJ5 j;
    public C1511005p3 k;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<C1201590hGU> nextLiveData2;
        NextLiveData<q2> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS63S0100000_26(this, 35));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dwt), new ACListenerS63S0100000_26(this, 36));
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData4 = c1202650hICZ.o) != null) {
            nextLiveData4.observe(QPresenterKt.getActivity(this), new C515070K1u(new ALambdaS910S0100000_26(this, 259)));
        }
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (nextLiveData3 = c1203040hIpV.b) != null) {
            nextLiveData3.observe(QPresenterKt.getActivity(this), new C515070K1u(new ALambdaS910S0100000_26(this, 260)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData2 = c1202650hICZ2.r) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new C515070K1u(new ALambdaS910S0100000_26(this, 261)));
        }
        C1203040hIp c1203040hIpV2 = V();
        if (c1203040hIpV2 != null && (nextLiveData = c1203040hIpV2.a) != null) {
            nextLiveData.observe(QPresenterKt.getActivity(this), new C515070K1u(new ALambdaS910S0100000_26(this, 262)));
        }
    }
}
