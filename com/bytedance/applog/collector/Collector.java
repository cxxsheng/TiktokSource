package com.bytedance.applog.collector;

import X.C20469814wX;
import X.C21664819jn;
import X.C21664919jo;
import X.C21667119kA;
import X.C21668519kO;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes41.dex */
public class Collector extends BroadcastReceiver {
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void LIZ(Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("K_DATA");
        if (stringArrayExtra != null && stringArrayExtra.length > 0) {
            Iterator it = ((CopyOnWriteArrayList) C21664919jo.LJJZ).iterator();
            while (it.hasNext()) {
                C21664919jo c21664919jo = (C21664919jo) it.next();
                String[] strArr = (String[]) stringArrayExtra.clone();
                c21664919jo.getClass();
                if (strArr.length != 0) {
                    for (int i = 0; i < strArr.length; i++) {
                    }
                    if (c21664919jo.LJIIL == null) {
                        C21667119kA c21667119kA = c21664919jo.LIZJ;
                        synchronized (c21667119kA.LIZIZ) {
                            if (c21667119kA.LIZIZ.size() > c21667119kA.LIZJ) {
                                String strPoll = c21667119kA.LIZIZ.poll();
                                c21667119kA.LIZLLL.LJJLIL.LJIIJ(0, C21667119kA.LJ, "AppLogCache overflow2 remove data: {}", strPoll);
                                c21667119kA.LIZLLL.LJJJJL.LJ(StatsCountKeys.CACHE_DROP_EVENT_COUNT, 1);
                                C20469814wX.LIZJ.LIZ(strPoll);
                            }
                            c21667119kA.LIZIZ.addAll(Arrays.asList(strArr));
                        }
                    } else {
                        C21664819jn c21664819jn = c21664919jo.LJIIL;
                        QmiHandler.removeMessages2(c21664819jn.f4543m, 4);
                        c21664819jn.f4543m.obtainMessage(4, strArr).sendToTarget();
                    }
                }
            }
            return;
        }
        C21668519kO.LJIJJ().LJIILIIL("Collector onReceive empty", new Object[0]);
    }
}
