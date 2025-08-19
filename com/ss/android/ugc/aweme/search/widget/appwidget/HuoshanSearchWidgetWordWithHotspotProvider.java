package com.ss.android.ugc.aweme.search.widget.appwidget;

import X.AbstractC1118160f5v;
import X.C1118690f6m;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes19.dex */
public final class HuoshanSearchWidgetWordWithHotspotProvider extends AbsCommonSearchWidgetProvider {
    public final String LIZJ = "SearchWidgetHotspotPvd";
    public final AppWidgetKey LIZLLL = AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET;
    public AsyncContext _async_context;

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJIIIIZZ() {
        return "widget_recom";
    }

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return new AbstractC1118160f5v() { // from class: X.0f65
            @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
            public final AppWidgetKey LJJIIZ() {
                return AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET;
            }

            @Override // X.AbstractC1118160f5v
            public final int LJJJ() {
                return C1118690f6m.LIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final AppWidgetKey LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJI() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final int LJ() {
        return C1118690f6m.LIZ();
    }
}
