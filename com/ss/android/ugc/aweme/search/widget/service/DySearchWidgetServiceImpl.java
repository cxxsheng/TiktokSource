package com.ss.android.ugc.aweme.search.widget.service;

import X.C1118210f60;
import X.C1118220f61;
import X.C1118250f64;
import X.C1118380f6H;
import X.C1118470f6Q;
import X.C1118860f73;
import X.InterfaceC1252720iax;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.LruCache;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.model.suggest.SearchWidgetToastRecordResponse;
import com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService;
import com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithHotspotProvider;
import com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider;
import com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider2;
import com.ss.android.ugc.aweme.search.widget.appwidget.actions.DySearchWidgetWordWithToolsAction2;
import com.ss.android.ugc.aweme.search.widget.helper.AbsSearchWidgetHelper;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DySearchWidgetServiceImpl implements ISearchWidgetService {
    public static volatile DySearchWidgetServiceImpl LIZ;

    public static DySearchWidgetServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DySearchWidgetServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DySearchWidgetServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final InterfaceC1252720iax getSearchWidgetBizLaunchModeInfoGetter() {
        return new InterfaceC1252720iax() { // from class: X.0f83
            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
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

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                String action;
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                if (Intrinsics.areEqual(launchInfo.LJII, DySearchWidgetWordWithHotspotProvider.class.getName()) || Intrinsics.areEqual(launchInfo.LJII, DySearchWidgetWordWithToolsProvider.class.getName()) || Intrinsics.areEqual(launchInfo.LJII, DySearchWidgetWordWithToolsProvider2.class.getName())) {
                    Intent intent = launchInfo.LJI;
                    if (intent != null) {
                        action = intent.getAction();
                    } else {
                        action = null;
                    }
                    if (Intrinsics.areEqual(action, "com.ss.android.ugc.aweme.search.widget.APPWIDGET_CLICK")) {
                        return new C1148920ftX("desktop_widget");
                    }
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final boolean isBaseMode() {
        LruCache<Integer, Boolean> lruCache = C1118470f6Q.LIZ;
        return C1118470f6Q.LJ();
    }

    public static ISearchWidgetService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchWidgetService.class, false);
        if (serviceFromMap != null) {
            return (ISearchWidgetService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final boolean isAppWidgetInstalled() {
        C1118380f6H c1118380f6H = C1118380f6H.LJFF;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        c1118380f6H.getClass();
        return c1118380f6H.LIZ(applicationContext, C1118380f6H.LJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final void setFirstClickOpenApp(boolean z) {
        C1118210f60.LIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final void refreshSearchWidgetsOpt(Bundle bundle) {
        C1118380f6H.LJFF.LJII(bundle);
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final void refreshSearchWidgets(Bundle bundle) {
        C1118380f6H.LJFF.getClass();
        AbsSearchWidgetHelper.LJI(bundle);
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final Object getSearchAppWidgetAction(String keyValue) {
        Intrinsics.checkNotNullParameter(keyValue, "keyValue");
        if (keyValue == "search_widget_with_hotspot_widget") {
            return C1118220f61.g;
        }
        if (keyValue == "search_widget_with_tools_widget") {
            return C1118250f64.g;
        }
        if (keyValue == "search_widget_with_tools_widget_v2") {
            return DySearchWidgetWordWithToolsAction2.g;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final void updateAppWidgetRedPoint(FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1118470f6Q.LJI(activity, i);
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final boolean checkAppWidgetInstalled(Context context, AppWidgetKey appWidgetKey) {
        boolean z;
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        C1118380f6H c1118380f6H = C1118380f6H.LJFF;
        c1118380f6H.getClass();
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(appWidgetKey);
        if (clsLIZIZ == null) {
            return false;
        }
        try {
            if (c1118380f6H.LIZLLL(new ComponentName(context, (Class<?>) clsLIZIZ), context).length != 0) {
                z = false;
            } else {
                z = true;
            }
            return false | (!z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.h.abs105", "chappwidins3", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final boolean checkLibraCanShow(String str, String str2) {
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        return DesktopAppManager.LIZIZ(desktopAppManager, new DesktopRequestData("search_business", "search_result_page", "none_guide", "passAll", "0", StringBuilderCache.release(sb), null));
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final void requestWidgetToastRecord(String str, int i, Function1<? super SearchWidgetToastRecordResponse, Unit> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        C1118860f73.LIZIZ(str, 1, consumer);
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final void updateStyleV2AppWidgetByBroadCast(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1118380f6H.LJFF.LJIIJ(context, "type_task_click", "click");
    }

    @Override // com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService
    public final void updateAppWidget(Context context, int i, int i2, Map<String, ? extends Object> mobParams, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        C1118380f6H.LJFF.LJIIIIZZ(context, i, i2, mobParams, "click");
    }
}
