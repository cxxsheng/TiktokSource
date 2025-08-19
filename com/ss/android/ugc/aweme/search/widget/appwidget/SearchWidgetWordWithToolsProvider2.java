package com.ss.android.ugc.aweme.search.widget.appwidget;

import android.content.Context;
import android.content.Intent;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class SearchWidgetWordWithToolsProvider2 extends AbsCommonSearchWidgetProvider {
    public final AbsCommonSearchWidgetProvider LIZJ;
    public final String LIZLLL;
    public final AppWidgetKey LJ;
    public AsyncContext _async_context;

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final AppWidgetKey LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJI() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZJ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider
    public final int LJ() {
        return this.LIZJ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJII() {
        return this.LIZJ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider
    public final String LJIIIIZZ() {
        return this.LIZJ.LJIIIIZZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider2] */
    public SearchWidgetWordWithToolsProvider2() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new DySearchWidgetWordWithToolsProvider2();
        }
        this.LIZJ = (AbsCommonSearchWidgetProvider) callScope.getCallResult().value;
        this.LIZLLL = "SearchWidgetToolPvd2";
        this.LJ = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
    }

    @Override // com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider, com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider, X.AbstractC464440I3b, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZJ.onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
