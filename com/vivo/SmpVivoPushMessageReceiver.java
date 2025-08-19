package com.vivo;

import X.C0HZ3;
import X.C0HZA;
import X.C447270HZa;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class SmpVivoPushMessageReceiver extends VivoPushMessageReceiver {
    public AsyncContext _async_context;

    @Override // com.vivo.VivoPushMessageReceiver, com.vivo.push.sdk.OpenClientPushMessageReceiver, com.vivo.push.sdk.PushMessageCallback
    public final void onReceiveRegId(Context context, String str) {
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmpVivoPushMessageReceiver#onReceiveRegId token = ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJI("VivoPushMessageReceiver", strRelease);
        super.onReceiveRegId(context, str);
    }
}
