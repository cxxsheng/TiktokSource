package com.ss.android.ugc.aweme.search.api.appwidget;

import X.InterfaceC1252720iax;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.discover.model.suggest.SearchWidgetToastRecordResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface ISearchWidgetService {
    boolean checkAppWidgetInstalled(Context context, AppWidgetKey appWidgetKey);

    boolean checkLibraCanShow(String str, String str2);

    Object getSearchAppWidgetAction(String str);

    InterfaceC1252720iax getSearchWidgetBizLaunchModeInfoGetter();

    boolean isAppWidgetInstalled();

    boolean isBaseMode();

    void refreshSearchWidgets(Bundle bundle);

    void refreshSearchWidgetsOpt(Bundle bundle);

    void requestWidgetToastRecord(String str, int i, Function1<? super SearchWidgetToastRecordResponse, Unit> function1);

    void setFirstClickOpenApp(boolean z);

    void updateAppWidget(Context context, int i, int i2, Map<String, ? extends Object> map, String str);

    void updateAppWidgetRedPoint(FragmentActivity fragmentActivity, int i);

    void updateStyleV2AppWidgetByBroadCast(Context context, String str, String str2);
}
