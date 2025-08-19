package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape;

import X.AbstractC1071370dsS;
import X.C1071660dsv;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class LandscapeTopBackPresenter extends AbstractC1071370dsS {
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 146), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        View viewLJJII = LJJII(R.id.n7v);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJII, new ACListenerS18S0200000_4(viewLJJII, this, 57));
        ViewExKt.LIZJ(StatusBarUtil.getStatusBarHeight(), viewLJJII);
    }
}
