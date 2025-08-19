package com.bytedance.common.device;

import X.C0HAY;
import X.C0HZA;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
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
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class DeviceKeyReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;
    public static Set<IMultiTaskListener> multiTaskListenerSet = new HashSet();
    public static DeviceKeyReceiver deviceKeyReceiver = new DeviceKeyReceiver();
    public static final AtomicBoolean mHasRegister = new AtomicBoolean(false);
    public final String TAG = "DeviceKeyReceiver";
    public final String REASON_MULTI_TASK_MI = "fs_gesture";
    public final String REASON_MULTI_TASK = "recentapps";
    public final String REASON_HOMEKEY = "homekey";
    public final String ACTION_MULTI_TASK = "android.intent.action.CLOSE_SYSTEM_DIALOGS";

    public interface IMultiTaskListener {
        void enterMultiTask();

        void onPressHomeKey();
    }

    public void com_bytedance_common_device_DeviceKeyReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_bytedance_common_device_DeviceKeyReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_common_device_DeviceKeyReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void unregisterMultiTaskListener(IMultiTaskListener iMultiTaskListener) {
        multiTaskListenerSet.remove(iMultiTaskListener);
    }

    public static void registerMultiTaskListener(IMultiTaskListener iMultiTaskListener) {
        if (mHasRegister.compareAndSet(false, true)) {
            PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(C0HAY.LIZ, deviceKeyReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        }
        multiTaskListenerSet.add(iMultiTaskListener);
    }

    public void com_bytedance_common_device_DeviceKeyReceiver__onReceive$___twin___(Context context, Intent intent) {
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
                int i = 0;
                if (!TextUtils.equals(stringExtra, "fs_gesture") && !TextUtils.equals(stringExtra, "recentapps")) {
                    if (TextUtils.equals(stringExtra, "homekey")) {
                        Object[] array = multiTaskListenerSet.toArray();
                        int length = array.length;
                        while (i < length) {
                            ((IMultiTaskListener) array[i]).onPressHomeKey();
                            i++;
                        }
                        return;
                    }
                    return;
                }
                Object[] array2 = multiTaskListenerSet.toArray();
                int length2 = array2.length;
                while (i < length2) {
                    ((IMultiTaskListener) array2[i]).enterMultiTask();
                    i++;
                }
            }
        }
    }

    public static void com_bytedance_common_device_DeviceKeyReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(DeviceKeyReceiver deviceKeyReceiver2, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_bytedance_common_device_DeviceKeyReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(deviceKeyReceiver2, context, intent);
    }

    public static void com_bytedance_common_device_DeviceKeyReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(DeviceKeyReceiver deviceKeyReceiver2, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        deviceKeyReceiver2.com_bytedance_common_device_DeviceKeyReceiver__onReceive$___twin___(context, intent);
    }
}
