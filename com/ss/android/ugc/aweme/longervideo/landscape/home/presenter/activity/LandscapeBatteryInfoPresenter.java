package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C437850GzU;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes3.dex */
public final class LandscapeBatteryInfoPresenter extends LandscapeActivityBasePresenter {
    public C437850GzU g;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C437850GzU c437850GzU = this.g;
        if (c437850GzU != null) {
            c437850GzU.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c437850GzU.LIZ, c437850GzU.LIZJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        C437850GzU c437850GzU = new C437850GzU(getQContext().context());
        this.g = c437850GzU;
        c437850GzU.LIZIZ = new ALambdaS888S0100000_4(this, 468);
        C437850GzU c437850GzU2 = this.g;
        if (c437850GzU2 != null) {
            c437850GzU2.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(c437850GzU2.LIZ, c437850GzU2.LIZJ, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
        }
    }
}
