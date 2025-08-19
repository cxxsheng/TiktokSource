package com.bytedance.common.push;

import X.C0HZA;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.bytedance.common.push.interfaze.IDeviceKeyListener;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
public class PushDeviceKeyReceiver extends BroadcastReceiver {
    public static volatile PushDeviceKeyReceiver sDeviceKeyReceiver;
    public AsyncContext _async_context;
    public boolean hasRegisterReceiver;
    public final String TAG = "DeviceKeyReceiver";
    public final String REASON_MULTI_TASK = "recentapps";
    public final String REASON_MULTI_TASK_MI = "fs_gesture";
    public final String ACTION_MULTI_TASK = "android.intent.action.CLOSE_SYSTEM_DIALOGS";
    public Set<IDeviceKeyListener> mIDeviceKeyListeners = new HashSet();

    public void com_bytedance_common_push_PushDeviceKeyReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_bytedance_common_push_PushDeviceKeyReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_common_push_PushDeviceKeyReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static PushDeviceKeyReceiver getInstance() {
        if (sDeviceKeyReceiver == null) {
            synchronized (PushDeviceKeyReceiver.class) {
                if (sDeviceKeyReceiver == null) {
                    sDeviceKeyReceiver = new PushDeviceKeyReceiver();
                }
            }
        }
        return sDeviceKeyReceiver;
    }

    public void registerDeviceKeyListener(Context context, IDeviceKeyListener iDeviceKeyListener) {
        if (!this.hasRegisterReceiver) {
            this.hasRegisterReceiver = true;
            PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(context, this, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        }
        this.mIDeviceKeyListeners.add(iDeviceKeyListener);
    }

    public void com_bytedance_common_push_PushDeviceKeyReceiver__onReceive$___twin___(Context context, Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra(MiPushCommandMessage.KEY_REASON);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceive:");
            sb.append(action);
            sb.append(" reason:");
            sb.append(stringExtra);
            C0HZA.LIZIZ("DeviceKeyReceiver", StringBuilderCache.release(sb));
            if (TextUtils.equals(action, "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                if (TextUtils.equals(stringExtra, "recentapps") || TextUtils.equals(stringExtra, "fs_gesture")) {
                    C0HZA.LIZIZ("DeviceKeyReceiver", "update app status for multi task action");
                    Iterator<IDeviceKeyListener> it = this.mIDeviceKeyListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onMultiTask();
                    }
                }
            }
        }
    }

    public static void com_bytedance_common_push_PushDeviceKeyReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(PushDeviceKeyReceiver pushDeviceKeyReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_bytedance_common_push_PushDeviceKeyReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(pushDeviceKeyReceiver, context, intent);
    }

    public static void com_bytedance_common_push_PushDeviceKeyReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(PushDeviceKeyReceiver pushDeviceKeyReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        pushDeviceKeyReceiver.com_bytedance_common_push_PushDeviceKeyReceiver__onReceive$___twin___(context, intent);
    }
}
