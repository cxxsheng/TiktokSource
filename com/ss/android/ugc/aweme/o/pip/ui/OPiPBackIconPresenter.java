package com.ss.android.ugc.aweme.o.pip.ui;

import X.C1683250tnM;
import Y.ACListenerS48S0200000_36;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OPiPBackIconPresenter extends OBasePlayerPresenter {
    public final Function0<C1683250tnM> b;

    public OPiPBackIconPresenter(Function0<C1683250tnM> configProvider) {
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        this.b = configProvider;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        View viewViewNullable = getQuery().viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS48S0200000_36(viewViewNullable, this, 25));
        }
    }
}
