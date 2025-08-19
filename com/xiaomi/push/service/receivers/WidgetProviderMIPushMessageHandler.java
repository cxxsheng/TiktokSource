package com.xiaomi.push.service.receivers;

import X.C0HZ3;
import X.C0HZA;
import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes3.dex */
public class WidgetProviderMIPushMessageHandler extends MIPushMessageHandler {
    public AsyncContext _async_context;

    @Override // com.xiaomi.push.service.receivers.MIPushMessageHandler, com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onCommandResult(Context context, MiPushCommandMessage miPushCommandMessage) {
        C0HZ3.LJIJJLI.LIZ.getClass();
        C0HZA.LJI(MIPushMessageHandler.TAG, "onCommandResult on widgetProvider");
        super.onCommandResult(context, miPushCommandMessage);
    }
}
