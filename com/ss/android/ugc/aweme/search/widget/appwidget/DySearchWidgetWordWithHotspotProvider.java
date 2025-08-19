package com.ss.android.ugc.aweme.search.widget.appwidget;

import X.C1118220f61;
import X.C1118690f6m;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes19.dex */
public final class DySearchWidgetWordWithHotspotProvider extends AbsCommonSearchWidgetProvider {
    public final AppWidgetKey LIZJ = AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET;
    public AsyncContext _async_context;

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJIIIIZZ() {
        return "widget_recom";
    }

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return C1118220f61.g;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final AppWidgetKey LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final int LJ() {
        return C1118690f6m.LIZ();
    }
}
