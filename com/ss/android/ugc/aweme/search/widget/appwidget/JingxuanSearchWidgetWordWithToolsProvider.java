package com.ss.android.ugc.aweme.search.widget.appwidget;

import X.AbstractC1118160f5v;
import X.C1118380f6H;
import android.content.Context;
import android.content.Intent;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class JingxuanSearchWidgetWordWithToolsProvider extends AbsCommonSearchWidgetProvider {
    public final String LIZJ = "SearchWidgetToolPvd";
    public final AppWidgetKey LIZLLL = AppWidgetKey.SEARCH_WORDS_WITH_TOOLS_WIDGET;
    public AsyncContext _async_context;

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public int LJ() {
        return R.layout.__res_0x7f0d3245;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public String LJII() {
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJIIIIZZ() {
        return "widget_recom_tool";
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider, com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider, X.AbstractC464440I3b, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LJIIL(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // X.AbstractC464440I3b
    public BaseAppWidgetAction LIZIZ() {
        return new AbstractC1118160f5v() { // from class: X.0f68
            @Override // X.AbstractC1118160f5v
            public final int LJJJ() {
                return R.layout.__res_0x7f0d3245;
            }

            @Override // X.AbstractC1118160f5v
            public final String LJJJJ() {
                return "white_circle";
            }

            @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
            public final AppWidgetKey LJJIIZ() {
                return AppWidgetKey.SEARCH_WORDS_WITH_TOOLS_WIDGET;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public AppWidgetKey LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public String LJI() {
        return this.LIZJ;
    }

    public final void LJIIL(Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        Intrinsics.checkNotNullParameter(context, "context");
        super.onReceive(context, intent);
        if (C1118380f6H.LJFF.LIZ(context, new Class[]{SearchWidgetWordWithToolsProvider.class}) && intent != null && Intrinsics.areEqual("com.ss.android.ugc.aweme.search.widget.NOTIFICATION", intent.getAction())) {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKeyLIZLLL = LIZLLL();
            installStatusUtilLIZIZ.getClass();
            for (int i : InstallStatusUtil.LJ(context, appWidgetKeyLIZLLL)) {
                LJIIJJI(i, intent.getIntExtra("count", 0), context);
            }
        }
    }
}
