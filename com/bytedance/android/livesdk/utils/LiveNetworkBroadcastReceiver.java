package com.bytedance.android.livesdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class LiveNetworkBroadcastReceiver extends BroadcastReceiver {
    public WeakReference<Context> LIZ;
    public NetworkUtils.NetworkType LIZIZ = NetworkUtils.NetworkType.NONE;
    public final Map<WeakReference<OnNetworkChangeListener>, Cert> LIZJ = new HashMap();
    public AsyncContext _async_context;

    public interface OnNetworkChangeListener {
        void onNetworkTypeChange(NetworkUtils.NetworkType networkType);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    static {
        TokenCert.with("bpea-livenetworkbroadcastceceiver_get_network_type");
    }

    public void unBind() {
        WeakReference<Context> weakReference = this.LIZ;
        if (weakReference != null && weakReference.get() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.LIZ.get(), this);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.liv626", "unbi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void removeChangeListener(OnNetworkChangeListener onNetworkChangeListener) {
        for (Map.Entry entry : ((HashMap) this.LIZJ).entrySet()) {
            if (onNetworkChangeListener.equals(((Reference) entry.getKey()).get())) {
                ((HashMap) this.LIZJ).remove(entry.getKey());
                return;
            }
        }
    }

    public void addChangeListener(OnNetworkChangeListener onNetworkChangeListener, Cert cert) {
        ((HashMap) this.LIZJ).put(new WeakReference(onNetworkChangeListener), cert);
    }

    public void bind(Context context, Cert cert) {
        this.LIZ = new WeakReference<>(context);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this, intentFilter);
        this.LIZIZ = NetworkUtils.LIZIZ(context, cert);
    }

    public final void LIZ(Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground()) {
            if (intent != null) {
                if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
            } else {
                return;
            }
        } else if (intent == null) {
            return;
        }
        if (intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            NetworkUtils.NetworkType networkType = this.LIZIZ;
            for (Map.Entry entry : ((HashMap) this.LIZJ).entrySet()) {
                OnNetworkChangeListener onNetworkChangeListener = (OnNetworkChangeListener) ((Reference) entry.getKey()).get();
                if (onNetworkChangeListener != null) {
                    NetworkUtils.NetworkType networkTypeLIZIZ = NetworkUtils.LIZIZ(context, (Cert) entry.getValue());
                    this.LIZIZ = networkTypeLIZIZ;
                    if (networkType != networkTypeLIZIZ) {
                        onNetworkChangeListener.onNetworkTypeChange(networkTypeLIZIZ);
                    }
                }
            }
        }
    }
}
