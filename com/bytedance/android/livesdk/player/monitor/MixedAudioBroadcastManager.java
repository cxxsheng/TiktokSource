package com.bytedance.android.livesdk.player.monitor;

import X.C0ZZQ;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class MixedAudioBroadcastManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(550));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(549));

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ() {
        Context context;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (!((C0ZZQ) livePlayerService.getConfig(C0ZZQ.class)).LJ()) {
            return;
        }
        livePlayerService.getEventObserver().add(LIZ.getValue());
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService != null && (context = iLivePlayerHostServiceHostService.context()) != null) {
            LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(context);
            BroadcastReceiver broadcastReceiver = (BroadcastReceiver) LIZIZ.getValue();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.bytedance.android.vodsdk.player.monitor.ACTION_CROSSTALK_DIDHAPPEN");
            localBroadcastManager.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    public static void LIZJ(ILivePlayerClient iLivePlayerClient) {
        Context context;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null && (context = iLivePlayerHostServiceHostService.context()) != null) {
            LocalBroadcastManager.getInstance(context).sendBroadcast(LIZ(context, "com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_STOP_OR_RELEASE", iLivePlayerClient));
        }
    }

    public static Intent LIZ(Context context, String str, ILivePlayerClient iLivePlayerClient) {
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        intent.putExtra("player_hash", iLivePlayerClient.hashCode());
        intent.putExtra("tag", iLivePlayerClient.context().LIZJ.LIZ());
        intent.putExtra("volume", iLivePlayerClient.curPlayerVolume());
        intent.putExtra("mute", iLivePlayerClient.isMute());
        return intent;
    }
}
