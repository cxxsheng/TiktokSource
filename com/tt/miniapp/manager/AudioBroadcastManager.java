package com.tt.miniapp.manager;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AudioBroadcastManager {
    public static final AudioBroadcastManager INSTANCE = new AudioBroadcastManager();
    public static final String TAG = "AudioBroadcastManager";
    public static final Lazy becomingNoisyBroadcastReceivers$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(294));
    public static final Lazy realBecomingNoisyBroadcastReceiver$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(295));

    private final AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1 getRealBecomingNoisyBroadcastReceiver() {
        return (AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1) realBecomingNoisyBroadcastReceiver$delegate.getValue();
    }

    public final ArrayList<BroadcastReceiver> getBecomingNoisyBroadcastReceivers() {
        return (ArrayList) becomingNoisyBroadcastReceivers$delegate.getValue();
    }

    public final void registerBecomingNoisyListener(BroadcastReceiver receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        synchronized (this) {
            AudioBroadcastManager audioBroadcastManager = INSTANCE;
            if (audioBroadcastManager.getBecomingNoisyBroadcastReceivers().isEmpty()) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), audioBroadcastManager.getRealBecomingNoisyBroadcastReceiver(), new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            }
            if (!audioBroadcastManager.getBecomingNoisyBroadcastReceivers().contains(receiver)) {
                audioBroadcastManager.getBecomingNoisyBroadcastReceivers().add(receiver);
            }
        }
    }

    public final void unregister(BroadcastReceiver receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        synchronized (this) {
            AudioBroadcastManager audioBroadcastManager = INSTANCE;
            audioBroadcastManager.getBecomingNoisyBroadcastReceivers().remove(receiver);
            if (audioBroadcastManager.getBecomingNoisyBroadcastReceivers().isEmpty()) {
                try {
                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), audioBroadcastManager.getRealBecomingNoisyBroadcastReceiver());
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.man.aud61", "unr1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                }
            }
        }
    }
}
