package com.bytedance.pangle.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.pangle.d.e;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public final class a extends BroadcastReceiver {
    public AsyncContext _async_context;

    public final void com_bytedance_pangle_receiver_a_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_bytedance_pangle_receiver_a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_pangle_receiver_a_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void com_bytedance_pangle_receiver_a__onReceive$___twin___(final Context context, final Intent intent) {
        if (c.a().c.contains(Integer.valueOf(hashCode()))) {
            c.a().a(context, intent);
        } else {
            e.b(new Runnable() { // from class: com.bytedance.pangle.receiver.a.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c.a().a(context, intent);
                }
            });
        }
    }

    public static void com_bytedance_pangle_receiver_a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(a aVar, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_bytedance_pangle_receiver_a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(aVar, context, intent);
    }

    public static void com_bytedance_pangle_receiver_a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(a aVar, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        aVar.com_bytedance_pangle_receiver_a__onReceive$___twin___(context, intent);
    }
}
