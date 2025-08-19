package com.example.ug.explore.api.widget;

import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class AwemeAppWidgetProvider extends AppWidgetProvider {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 89));
    public AsyncContext _async_context;

    public abstract AppWidgetKey LIZ();

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            Intrinsics.checkNotNullParameter(context, "context");
            ((AppWidgetProvider) this.LIZ.getValue()).onReceive(context, intent);
            super.onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
