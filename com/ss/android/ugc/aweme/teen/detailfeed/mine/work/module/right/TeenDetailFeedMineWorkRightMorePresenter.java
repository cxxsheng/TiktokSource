package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.right;

import X.C0XUE;
import X.C2203208dP;
import X.C2203508dS;
import X.C2203608dT;
import Y.ACListenerS18S0200000_4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes45.dex */
public final class TeenDetailFeedMineWorkRightMorePresenter extends QPresenter {
    public final Lazy a = C0XUE.LIZJ(C2203608dT.class, new ALambdaS835S0100000_4(this, 675));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C2203508dS c2203508dS;
        Aweme aweme;
        if ((qModel instanceof C2203508dS) && (c2203508dS = (C2203508dS) qModel) != null && (aweme = c2203508dS.a) != null) {
            C2203208dP.LIZ(getView(), C2203208dP.LIZJ(new ALambdaS888S0100000_4(aweme, 731)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS18S0200000_4(this, aweme, 341));
        }
    }
}
