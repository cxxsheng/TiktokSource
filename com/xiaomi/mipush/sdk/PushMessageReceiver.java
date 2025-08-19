package com.xiaomi.mipush.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MessageHandleService;
import com.xiaomi.push.ds;

/* loaded from: classes3.dex */
public abstract class PushMessageReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;

    public final void com_xiaomi_mipush_sdk_PushMessageReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_xiaomi_mipush_sdk_PushMessageReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    public void onCommandResult(Context context, MiPushCommandMessage miPushCommandMessage) {
    }

    public void onNotificationMessageArrived(Context context, MiPushMessage miPushMessage) {
    }

    public void onNotificationMessageClicked(Context context, MiPushMessage miPushMessage) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_xiaomi_mipush_sdk_PushMessageReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void onReceiveMessage(Context context, MiPushMessage miPushMessage) {
    }

    public void onReceivePassThroughMessage(Context context, MiPushMessage miPushMessage) {
    }

    public void onReceiveRegisterResult(Context context, MiPushCommandMessage miPushCommandMessage) {
    }

    public void onRequirePermissions(Context context, String[] strArr) {
    }

    public final void com_xiaomi_mipush_sdk_PushMessageReceiver__onReceive$___twin___(Context context, Intent intent) {
        if (intent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[CRcv] receive a msg broadcast: ");
            sb.append(intent.getAction());
            com.xiaomi.channel.commonutils.logger.b.e(StringBuilderCache.release(sb));
        }
        MessageHandleService.addJob(context.getApplicationContext(), new MessageHandleService.a(intent, this));
        try {
            int intExtra = intent.getIntExtra("eventMessageType", -1);
            if (intExtra == 2000) {
                ds.a(context.getApplicationContext()).a(context.getPackageName(), intent, 2003, (String) null);
            } else if (intExtra == 6000) {
                ds.a(context.getApplicationContext()).a(context.getPackageName(), intent, 6005, (String) null);
            }
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("meet error in PushMessageReceiver. ");
            sb2.append(e);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb2));
        }
    }

    public static void com_xiaomi_mipush_sdk_PushMessageReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(PushMessageReceiver pushMessageReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        pushMessageReceiver.com_xiaomi_mipush_sdk_PushMessageReceiver__onReceive$___twin___(context, intent);
    }
}
