package com.ss.android.ugc.aweme.search.widget.base;

import X.AbstractC464440I3b;
import X.C1117190f4M;
import X.C1118200f5z;
import android.content.Context;
import android.content.Intent;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.google.common.base.Enums;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class BaseSearchAppWidgetProvider extends AbstractC464440I3b {
    public static final C1117190f4M Companion = new Object() { // from class: X.0f4M
    };
    public AsyncContext _async_context;

    public abstract AppWidgetKey LIZLLL();

    public int LJ() {
        return -1;
    }

    @Override // X.AbstractC464440I3b
    public final AppWidgetKey LIZJ() {
        Object next;
        String str;
        AppWidgetUtils.LIZ.getClass();
        AppWidgetMappingsUtil appWidgetMappingsUtilLIZLLL = AppWidgetUtils.LIZLLL();
        String name = C1118200f5z.LIZ(getClass()).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        appWidgetMappingsUtilLIZLLL.getClass();
        Iterator it = ((Map) AppWidgetMappingsUtil.LIZIZ.getValue()).entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Map.Entry) next).getValue(), name)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (str = (String) entry.getKey()) == null) {
            return null;
        }
        return (AppWidgetKey) Enums.getIfPresent(AppWidgetKey.class, str).get();
    }

    @Override // X.AbstractC464440I3b, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            Intrinsics.checkNotNullParameter(context, "context");
            super.onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
