package com.huawei.hms.support.api.push;

import O.O;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.g;
import com.huawei.hms.push.r;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class PushMsgReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;

    public void com_huawei_hms_support_api_push_PushMsgReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_huawei_hms_support_api_push_PushMsgReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_huawei_hms_support_api_push_PushMsgReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void a(Context context, Intent intent) {
        if (intent.hasExtra("selfshow_info")) {
            if (!g.a(context)) {
                new StringBuilder();
                HMSLog.i("PushMsgReceiver", O.C(context.getPackageName(), " disable display notification."));
                if (!intent.hasExtra("selfshow_event_id")) {
                    return;
                }
            }
            r.a(context, intent);
        }
    }

    public void com_huawei_hms_support_api_push_PushMsgReceiver__onReceive$___twin___(Context context, Intent intent) {
        if (intent != null && context != null) {
            HMSLog.i("PushMsgReceiver", O.C("push receive broadcast message, Intent:", intent.getAction(), " pkgName:", context.getPackageName()));
            try {
                intent.getStringExtra("TestIntent");
                String action = intent.getAction();
                if (ResourceLoaderUtil.getmContext() == null) {
                    ResourceLoaderUtil.setmContext(context.getApplicationContext());
                }
                if ("com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(action) || ("com.huawei.intent.action.PUSH".equals(action) && HwBuildEx.VERSION.EMUI_SDK_INT < 10)) {
                    a(context, intent);
                } else {
                    HMSLog.i("PushMsgReceiver", "message can't be recognised.");
                }
            } catch (Exception unused) {
                HMSLog.e("PushMsgReceiver", "intent has some error");
            }
        }
    }

    public static void com_huawei_hms_support_api_push_PushMsgReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(PushMsgReceiver pushMsgReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_huawei_hms_support_api_push_PushMsgReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(pushMsgReceiver, context, intent);
    }

    public static void com_huawei_hms_support_api_push_PushMsgReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(PushMsgReceiver pushMsgReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        pushMsgReceiver.com_huawei_hms_support_api_push_PushMsgReceiver__onReceive$___twin___(context, intent);
    }
}
