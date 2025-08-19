package com.ss.android.ugc.aweme.search.api.appwidget;

import X.InterfaceC1252720iax;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.discover.model.suggest.SearchWidgetToastRecordResponse;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchWidgetServiceFakeImpl implements ISearchWidgetService {
    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public boolean checkAppWidgetInstalled(Context context, AppWidgetKey appWidgetKey) {
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public boolean checkLibraCanShow(String sceneName, String enterFrom) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return false;
    }

    public AppWidgetKey getAppWidgetKey(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public Object getSearchAppWidgetAction(String keyValue) {
        Intrinsics.checkNotNullParameter(keyValue, "keyValue");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public boolean isAppWidgetInstalled() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public boolean isBaseMode() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public void refreshSearchWidgets(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public void refreshSearchWidgetsOpt(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public void requestWidgetToastRecord(String str, int i, Function1<? super SearchWidgetToastRecordResponse, Unit> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public void setFirstClickOpenApp(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public void updateAppWidget(Context context, int i, int i2, Map<String, ? extends Object> mobParams, String reason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public void updateAppWidgetRedPoint(FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public void updateStyleV2AppWidgetByBroadCast(Context context, String str, String reason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public InterfaceC1252720iax getSearchWidgetBizLaunchModeInfoGetter() {
        return new InterfaceC1252720iax() { // from class: X.0f82
            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZLLL(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final String getName() {
                return "SearchWidgetBizLaunchModeInfoGetter";
            }
        };
    }
}
