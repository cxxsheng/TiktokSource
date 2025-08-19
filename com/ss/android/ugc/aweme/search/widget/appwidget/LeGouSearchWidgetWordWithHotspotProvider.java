package com.ss.android.ugc.aweme.search.widget.appwidget;

import X.AbstractC1118160f5v;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LeGouSearchWidgetWordWithHotspotProvider extends AbsCommonSearchWidgetProvider {
    public final String LIZJ = "SearchWidgetHotspotPvd";
    public final AppWidgetKey LIZLLL = AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET;
    public AsyncContext _async_context;

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final int LJ() {
        return R.layout.__res_0x7f0d0066;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJIIIIZZ() {
        return "widget_recom";
    }

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return new AbstractC1118160f5v() { // from class: X.0f5x
            @Override // X.AbstractC1118160f5v
            public final int LJJJ() {
                return R.layout.__res_0x7f0d0066;
            }

            @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
            public final AppWidgetKey LJJIIZ() {
                return AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET;
            }

            @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
            public final void LJJI(Context context, Uri uri) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.LJJI(context, uri);
            }

            @Override // X.AbstractC1118160f5v, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
            public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(key, "key");
                super.LJIJJ(context, key, i, bundle);
                return null;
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
}
