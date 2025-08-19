package com.ss.android.downloadlib.core.download;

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
public class DownloadReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;

    public void com_ss_android_downloadlib_core_download_DownloadReceiver__onReceive$___twin___(Context context, Intent intent) {
    }

    public void com_ss_android_downloadlib_core_download_DownloadReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_ss_android_downloadlib_core_download_DownloadReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_android_downloadlib_core_download_DownloadReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void com_ss_android_downloadlib_core_download_DownloadReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(DownloadReceiver downloadReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_ss_android_downloadlib_core_download_DownloadReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(downloadReceiver, context, intent);
    }

    public static void com_ss_android_downloadlib_core_download_DownloadReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(DownloadReceiver downloadReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        downloadReceiver.com_ss_android_downloadlib_core_download_DownloadReceiver__onReceive$___twin___(context, intent);
    }
}
