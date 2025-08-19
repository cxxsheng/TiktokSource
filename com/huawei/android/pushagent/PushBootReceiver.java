package com.huawei.android.pushagent;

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
public class PushBootReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;

    public void com_huawei_android_pushagent_PushBootReceiver__onReceive$___twin___(Context context, Intent intent) {
    }

    public void com_huawei_android_pushagent_PushBootReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_huawei_android_pushagent_PushBootReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_huawei_android_pushagent_PushBootReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void com_huawei_android_pushagent_PushBootReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(PushBootReceiver pushBootReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_huawei_android_pushagent_PushBootReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(pushBootReceiver, context, intent);
    }

    public static void com_huawei_android_pushagent_PushBootReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(PushBootReceiver pushBootReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        pushBootReceiver.com_huawei_android_pushagent_PushBootReceiver__onReceive$___twin___(context, intent);
    }
}
