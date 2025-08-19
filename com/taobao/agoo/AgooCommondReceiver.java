package com.taobao.agoo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class AgooCommondReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;

    public void com_taobao_agoo_AgooCommondReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_taobao_agoo_AgooCommondReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_taobao_agoo_AgooCommondReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void com_taobao_agoo_AgooCommondReceiver__onReceive$___twin___(Context context, Intent intent) {
        try {
            String strA = com.taobao.accs.client.a.a();
            intent.setFlags(0);
            intent.setClassName(context, strA);
            com.taobao.accs.a.a.a(context, intent);
        } catch (Throwable unused) {
        }
    }

    public static void com_taobao_agoo_AgooCommondReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AgooCommondReceiver agooCommondReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_taobao_agoo_AgooCommondReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(agooCommondReceiver, context, intent);
    }

    public static void com_taobao_agoo_AgooCommondReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AgooCommondReceiver agooCommondReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        agooCommondReceiver.com_taobao_agoo_AgooCommondReceiver__onReceive$___twin___(context, intent);
    }
}
