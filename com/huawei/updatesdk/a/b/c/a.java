package com.huawei.updatesdk.a.b.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public abstract class a extends BroadcastReceiver {
    public AsyncContext _async_context;

    public abstract void a(Context context, b bVar);

    public final void com_huawei_updatesdk_a_b_c_a__onReceive$___twin___(Context context, Intent intent) {
        a(context, b.a(intent));
    }

    public final void com_huawei_updatesdk_a_b_c_a_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_huawei_updatesdk_a_b_c_a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_huawei_updatesdk_a_b_c_a_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void com_huawei_updatesdk_a_b_c_a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(a aVar, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        aVar.com_huawei_updatesdk_a_b_c_a__onReceive$___twin___(context, intent);
    }
}
