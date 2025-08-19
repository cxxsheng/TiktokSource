package com.ss.android.ugc.aweme.lancet.live;

import com.bytedance.ies.sdk.widgets.Widget;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes46.dex */
public class WidgetLancet {
    public void setWidgetCallback(Widget.WidgetCallback widgetCallback) {
        Origin.callVoid();
        Object obj = This.get();
        if ((obj instanceof Widget) && widgetCallback != null) {
            KitHolder.INSTANCE.add((Widget) obj);
        }
    }
}
