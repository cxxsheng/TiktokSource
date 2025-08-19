package leakcanary.internal;

import X.C1269180j1V;
import X.InterfaceC1269410j1s;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NotificationReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int LIZ = 0;
    public AsyncContext _async_context;

    public enum Action {
        DUMP_HEAP,
        CANCEL_NOTIFICATION
    }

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
        InterfaceC1269410j1s interfaceC1269410j1s;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        String action = intent.getAction();
        if (Intrinsics.areEqual(action, Action.DUMP_HEAP.name())) {
            InternalLeakCanary.INSTANCE.onDumpHeapReceived();
            return;
        }
        if (Intrinsics.areEqual(action, Action.CANCEL_NOTIFICATION.name()) || (interfaceC1269410j1s = C1269180j1V.LIZ) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationReceiver received unknown intent action for ");
        sb.append(intent);
        interfaceC1269410j1s.d(StringBuilderCache.release(sb));
    }
}
