package com.ss.android.ugc.aweme.search.widget.appwidget;

import X.C1118690f6m;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.aweme.search.widget.appwidget.actions.DySearchWidgetWordWithToolsAction2;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes19.dex */
public final class DySearchWidgetWordWithToolsProvider2 extends DySearchWidgetWordWithToolsProvider {
    public final String LJ = "SearchWidgetToolPvd2";
    public final AppWidgetKey LJFF = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
    public AsyncContext _async_context;

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider, com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJII() {
        return "white_circle";
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider, X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return DySearchWidgetWordWithToolsAction2.g;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider, com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final AppWidgetKey LIZLLL() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider, com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJI() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider, com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final int LJ() {
        return C1118690f6m.LIZIZ();
    }
}
