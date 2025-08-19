package com.bytedance.common.wschannel.server;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.server.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class WsChannelReceiver extends BroadcastReceiver {
    public static boolean sFrontierEnabled;
    public AsyncContext _async_context;
    public boolean mIsFirstTimeReceiveNetChangedAction = true;
    public ChannelManager mManager;
    public NetworkUtils.NetworkType mOnCreateNetworkType;

    public void com_bytedance_common_wschannel_server_WsChannelReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_bytedance_common_wschannel_server_WsChannelReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_common_wschannel_server_WsChannelReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public WsChannelReceiver() {
    }

    public void loadFrontierEnabled(Context context) {
        try {
            boolean zIsEnable = WsChannelSettings.inst(context).isEnable();
            if (zIsEnable != sFrontierEnabled) {
                sFrontierEnabled = zIsEnable;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelReceiver", "loadFrontierEnabled", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public WsChannelReceiver(Context context, ChannelManager channelManager) {
        this.mOnCreateNetworkType = NetworkUtils.getNetworkType(context);
        this.mManager = channelManager;
    }

    public void com_bytedance_common_wschannel_server_WsChannelReceiver__onReceive$___twin___(final Context context, Intent intent) {
        if (context == null || intent == null || this.mManager == null || TextUtils.isEmpty(intent.getAction()) || !"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            return;
        }
        if (this.mIsFirstTimeReceiveNetChangedAction) {
            this.mIsFirstTimeReceiveNetChangedAction = false;
            if (NetworkUtils.getNetworkType(context) == this.mOnCreateNetworkType) {
                return;
            }
        }
        ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.server.WsChannelReceiver.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WsChannelReceiver.this.loadFrontierEnabled(context);
                if (!WsChannelReceiver.sFrontierEnabled) {
                    return;
                }
                try {
                    Logger.debug();
                    int networkState = NetworkUtils.getNetworkState(context);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 3;
                    messageObtain.arg1 = networkState;
                    WsChannelReceiver.this.mManager.handleMsg(messageObtain);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.WsChannelReceiver$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void com_bytedance_common_wschannel_server_WsChannelReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(WsChannelReceiver wsChannelReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_bytedance_common_wschannel_server_WsChannelReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(wsChannelReceiver, context, intent);
    }

    public static void com_bytedance_common_wschannel_server_WsChannelReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(WsChannelReceiver wsChannelReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        wsChannelReceiver.com_bytedance_common_wschannel_server_WsChannelReceiver__onReceive$___twin___(context, intent);
    }
}
