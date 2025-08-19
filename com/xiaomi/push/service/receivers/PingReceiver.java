package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.channel.commonutils.logger.b;
import com.xiaomi.push.dy;
import com.xiaomi.push.service.ServiceClient;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.an;

/* loaded from: classes3.dex */
public class PingReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;

    public void com_xiaomi_push_service_receivers_PingReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_xiaomi_push_service_receivers_PingReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_xiaomi_push_service_receivers_PingReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void com_xiaomi_push_service_receivers_PingReceiver__onReceive$___twin___(Context context, Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(intent.getPackage());
        sb.append(" is the package name");
        b.c(StringBuilderCache.release(sb));
        if (XMPushService.m1733e()) {
            return;
        }
        if (an.q.equals(intent.getAction())) {
            if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
                b.c("Ping XMChannelService on timer");
                try {
                    Intent intent2 = new Intent(context, (Class<?>) XMPushService.class);
                    intent2.putExtra("time_stamp", System.currentTimeMillis());
                    intent2.setAction("com.xiaomi.push.timer");
                    ServiceClient.getInstance(context).startServiceSafely(intent2);
                    return;
                } catch (Exception e) {
                    b.a(e);
                    return;
                }
            }
            return;
        }
        b.m1119a("cancel the old ping timer");
        dy.a();
    }

    public static void com_xiaomi_push_service_receivers_PingReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(PingReceiver pingReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_xiaomi_push_service_receivers_PingReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(pingReceiver, context, intent);
    }

    public static void com_xiaomi_push_service_receivers_PingReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(PingReceiver pingReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        pingReceiver.com_xiaomi_push_service_receivers_PingReceiver__onReceive$___twin___(context, intent);
    }
}
