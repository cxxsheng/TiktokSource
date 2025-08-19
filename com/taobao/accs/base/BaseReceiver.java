package com.taobao.accs.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.internal.ReceiverImpl;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public abstract class BaseReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;
    public IBaseReceiver baseReceiver;

    public void com_taobao_accs_base_BaseReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_taobao_accs_base_BaseReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_taobao_accs_base_BaseReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void com_taobao_accs_base_BaseReceiver__onReceive$___twin___(final Context context, final Intent intent) {
        try {
            if (this.baseReceiver == null) {
                this.baseReceiver = new ReceiverImpl();
            }
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.base.BaseReceiver.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BaseReceiver.this.baseReceiver.onReceive(context, intent);
                }
            });
        } catch (Throwable th) {
            ALog.e("BaseReceiver", "build ReceiverImpl error", th.getMessage());
        }
    }

    public static void com_taobao_accs_base_BaseReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(BaseReceiver baseReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        baseReceiver.com_taobao_accs_base_BaseReceiver__onReceive$___twin___(context, intent);
    }
}
