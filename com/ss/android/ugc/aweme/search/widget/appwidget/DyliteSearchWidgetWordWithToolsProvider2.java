package com.ss.android.ugc.aweme.search.widget.appwidget;

import X.AbstractC1118160f5v;
import X.C1118690f6m;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes19.dex */
public final class DyliteSearchWidgetWordWithToolsProvider2 extends DyliteSearchWidgetWordWithToolsProvider {
    public final AppWidgetKey LJ = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
    public AsyncContext _async_context;

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.DyliteSearchWidgetWordWithToolsProvider, com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJII() {
        return "white_circle";
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.DyliteSearchWidgetWordWithToolsProvider, X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return new AbstractC1118160f5v() { // from class: X.0f66
            @Override // X.AbstractC1118160f5v
            public final String LJJJJ() {
                return "black_circle";
            }

            @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
            public final AppWidgetKey LJJIIZ() {
                return AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
            }

            @Override // X.AbstractC1118160f5v
            public final int LJJJ() {
                return C1118690f6m.LIZJ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.DyliteSearchWidgetWordWithToolsProvider, com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final AppWidgetKey LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.DyliteSearchWidgetWordWithToolsProvider, com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final int LJ() {
        return C1118690f6m.LIZJ();
    }
}
