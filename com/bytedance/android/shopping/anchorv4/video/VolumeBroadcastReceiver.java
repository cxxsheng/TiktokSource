package com.bytedance.android.shopping.anchorv4.video;

import X.InterfaceC329410Coy;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS22S0001000_7;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class VolumeBroadcastReceiver extends BroadcastReceiver {
    public final LinkedList<WeakReference<InterfaceC329410Coy>> LIZ = new LinkedList<>();
    public final Lazy LIZIZ;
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

    public VolumeBroadcastReceiver(Context context) {
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(context, 11));
    }

    public final void LIZIZ(Function1<? super WeakReference<InterfaceC329410Coy>, Boolean> function1) {
        Iterator<WeakReference<InterfaceC329410Coy>> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<InterfaceC329410Coy> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (function1.invoke(next).booleanValue()) {
                it.remove();
            }
        }
    }

    public final void LIZ(Intent intent) {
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
        String action = intent.getAction();
        if (action != null && Intrinsics.areEqual(action, "android.media.VOLUME_CHANGED_ACTION") && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
            try {
                AudioManager audioManager = (AudioManager) this.LIZIZ.getValue();
                if (audioManager != null) {
                    int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
                    if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume >= 0) {
                        LIZIZ(new ALambdaS22S0001000_7(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume, 0));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vi.vol9", "gcumuvo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
