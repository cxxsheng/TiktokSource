package com.ss.android.ugc.aweme.common.net;

import X.C1297560jlH;
import X.C1326220kVV;
import Y.ACallableS60S0300000_28;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ab.EventBusBusinessLogicAB;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes22.dex */
public class NetworkReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int LIZ = 0;
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void LIZIZ(Context context, Intent intent) {
        NetworkUtils.NetworkType networkTypeLIZ = NetworkUtils.LIZ(context);
        C1326220kVV.LIZIZ = networkTypeLIZ;
        if (C1326220kVV.LIZ != null) {
            C1326220kVV.LIZ = networkTypeLIZ;
        }
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            if (!NetworkUtils.isNetworkAvailable(context)) {
                EventBus.getDefault().post(new C1297560jlH(0));
            } else if (NetworkUtils.LJFF(context)) {
                EventBus.getDefault().post(new C1297560jlH(2));
            } else {
                if (!NetworkUtils.LIZLLL(context)) {
                    return;
                }
                EventBus.getDefault().post(new C1297560jlH(1));
            }
        }
    }

    public final void LIZ(Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        if (((Boolean) EventBusBusinessLogicAB.LIZIZ.getValue()).booleanValue()) {
            Task.callInBackground(new ACallableS60S0300000_28(this, context, intent, 0));
        } else {
            LIZIZ(context, intent);
        }
    }
}
