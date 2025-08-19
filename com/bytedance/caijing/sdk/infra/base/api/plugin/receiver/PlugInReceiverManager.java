package com.bytedance.caijing.sdk.infra.base.api.plugin.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class PlugInReceiverManager {
    public static final PlugInReceiverManager INSTANCE = new PlugInReceiverManager();
    public static final HashMap<PlugInReceiver, HostReceiver> receiverMap = new HashMap<>();

    public interface PlugInReceiver {
        void onReceive(Context context, Intent intent);
    }

    public static final class HostReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;
        public final Context context;
        public final PlugInReceiver plugin;

        public void com_bytedance_caijing_sdk_infra_base_api_plugin_receiver_PlugInReceiverManager$HostReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_bytedance_caijing_sdk_infra_base_api_plugin_receiver_PlugInReceiverManager$HostReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_caijing_sdk_infra_base_api_plugin_receiver_PlugInReceiverManager$HostReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final Context getContext() {
            return this.context;
        }

        public HostReceiver(PlugInReceiver plugInReceiver, Context context) {
            this.plugin = plugInReceiver;
            this.context = context;
        }

        public void com_bytedance_caijing_sdk_infra_base_api_plugin_receiver_PlugInReceiverManager$HostReceiver__onReceive$___twin___(Context context, Intent intent) {
            PlugInReceiver plugInReceiver = this.plugin;
            if (plugInReceiver != null) {
                plugInReceiver.onReceive(context, intent);
            }
        }

        public static void com_bytedance_caijing_sdk_infra_base_api_plugin_receiver_PlugInReceiverManager$HostReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(HostReceiver hostReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_caijing_sdk_infra_base_api_plugin_receiver_PlugInReceiverManager$HostReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(hostReceiver, context, intent);
        }

        public static void com_bytedance_caijing_sdk_infra_base_api_plugin_receiver_PlugInReceiverManager$HostReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(HostReceiver hostReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            hostReceiver.com_bytedance_caijing_sdk_infra_base_api_plugin_receiver_PlugInReceiverManager$HostReceiver__onReceive$___twin___(context, intent);
        }
    }

    public final void unregisterReceiver(PlugInReceiver plugInReceiver) {
        Context context;
        HostReceiver hostReceiverRemove = receiverMap.remove(plugInReceiver);
        if (hostReceiverRemove != null && (context = hostReceiverRemove.getContext()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, hostReceiverRemove);
        }
    }

    public final void registerReceiver(Context context, PlugInReceiver plugInReceiver, IntentFilter intentFilter, String str, Handler handler) {
        HostReceiver hostReceiver = new HostReceiver(plugInReceiver, context);
        receiverMap.put(plugInReceiver, hostReceiver);
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, hostReceiver, intentFilter, str, handler);
        }
    }
}
