package com.bytedance.push.event;

import X.C0HZ3;
import X.C0HZA;
import X.C447300HZd;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alliance.SmpProcessInitCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushImpl;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class BaseSignalReceiver extends BroadcastReceiver {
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

    public final void LIZ(Context context, final Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onReceive]");
        sb.append(intent.getAction());
        C0HZA.LIZIZ("BaseSignalReceiver", StringBuilderCache.release(sb));
        if (ToolUtils.LJJIIZ(context)) {
            PushImpl pushImpl = C447300HZd.LIZ;
            SmpProcessInitCallback smpProcessInitCallback = new SmpProcessInitCallback() { // from class: com.bytedance.push.event.BaseSignalReceiver.1
                @Override // com.bytedance.android.service.manager.alliance.SmpProcessInitCallback
                public void onFinishInit() {
                    C0HZ3.LJIJJLI.LJIILL().onReceiveSignal(intent);
                }
            };
            pushImpl.getClass();
            PushServiceManager.get().getIAllianceService().onSmpProcessStart(context, this, "signal", smpProcessInitCallback);
            return;
        }
        C0HZ3.LJIJJLI.LJIILL().onReceiveSignal(intent);
    }
}
