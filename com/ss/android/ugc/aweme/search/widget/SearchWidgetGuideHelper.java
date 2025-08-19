package com.ss.android.ugc.aweme.search.widget;

import X.InterfaceC1110430etS;
import android.app.Activity;
import android.view.View;
import androidx.core.app.ComponentActivity;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import com.example.ug.explore.api.widget.signal.config.SignalInfo;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetDefaultCheckInactiveFlagExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetDefaultInactiveFlagExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetDefaultInstallStyleExp;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.model.widget.SearchWidgetEntranceData;
import com.ss.android.ugc.aweme.search.model.widget.SearchWidgetEntranceItem;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchWidgetGuideHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("search_business", "search_page", new InterfaceC1110430etS() { // from class: X.0fBN
            @Override // X.InterfaceC1110430etS
            public final void LJIILIIL(C1110350etK sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK c1110350etK, String str) {
                C1105450elQ.LJFF(c1110350etK, str);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZ(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                ComponentActivity componentActivity;
                View viewLIZ;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                C1105450elQ.LIZJ(sceneInfo, desktopAppStrategyInfo);
                boolean zAreEqual = Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "search_business");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sceneInfo:");
                sb.append(sceneInfo);
                sb.append(", strategyInfo:");
                sb.append(desktopAppStrategyInfo);
                C1181120gjT.LIZLLL("search_widget", StringBuilderCache.release(sb));
                if (zAreEqual) {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if ((validTopActivity instanceof SearchResultActivity) && (componentActivity = (ComponentActivity) validTopActivity) != null) {
                        C788130Up6.LIZ.getClass();
                        C1163210gGa c1163210gGa = (C1163210gGa) C788130Up6.LJFF(C1163210gGa.class, componentActivity);
                        InterfaceC1163310gGk interfaceC1163310gGk = (InterfaceC1163310gGk) C788130Up6.LJFF(InterfaceC1163310gGk.class, componentActivity);
                        if (c1163210gGa != null && (viewLIZ = c1163210gGa.LIZ(R.id.et_search_kw)) != null && interfaceC1163310gGk != null) {
                            interfaceC1163310gGk.RH0(viewLIZ, "miui_widget_guide_popup");
                        }
                    }
                }
                if (SearchWidgetDefaultInstallStyleExp.LIZ()) {
                    boolean zAreEqual2 = Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "search_business");
                    boolean zAreEqual3 = Intrinsics.areEqual(sceneInfo.LIZLLL.getEnterFrom(), "search_page");
                    if (zAreEqual2 && zAreEqual3) {
                        SearchApi.LIZ().searchWidgetEntrance("middle_page", "default_entrances").onSuccessTask(new Continuation() { // from class: X.0f74
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                SearchWidgetEntranceData searchWidgetEntranceData;
                                List<SearchWidgetEntranceItem> data;
                                if (task != null && (searchWidgetEntranceData = (SearchWidgetEntranceData) task.getResult()) != null && (data = searchWidgetEntranceData.getData()) != null) {
                                    int i = 0;
                                    SearchWidgetEntranceItem searchWidgetEntranceItem = (SearchWidgetEntranceItem) CollectionsKt___CollectionsKt.getOrNull(data, 0);
                                    if (searchWidgetEntranceItem != null) {
                                        ArrayList arrayList = new ArrayList();
                                        List<C1118540f6X> widgetInfoList = searchWidgetEntranceItem.getWidgetInfoList();
                                        if (widgetInfoList != null) {
                                            for (Object obj : widgetInfoList) {
                                                int i2 = i + 1;
                                                if (i < 0) {
                                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                }
                                                String strLIZIZ = C20437514rK.LIZIZ(obj);
                                                if (strLIZIZ == null) {
                                                    strLIZIZ = "";
                                                }
                                                arrayList.add(new DesktopSignal("search_business", new SignalInfo("from_search_page_net", strLIZIZ)));
                                                i = i2;
                                            }
                                        }
                                        C1118830f70.LIZJ("new", arrayList, "set");
                                    }
                                }
                                return task;
                            }
                        });
                    }
                }
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("search_business", "search_page", "none_guide", "", "0", StringBuilderCache.release(sb), null);
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        ALambdaS962S0100000_25 aLambdaS962S0100000_25 = new ALambdaS962S0100000_25(desktopRequestData, 18);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, false, null, aLambdaS962S0100000_25);
    }

    public static boolean LIZ() {
        boolean z;
        AppWidgetKey[] appWidgetKeyArr = {AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET, AppWidgetKey.SEARCH_WORDS_WITH_TOOLS_WIDGET, AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2, AppWidgetKey.SEARCH_MIUI_WIDGET};
        int i = 0;
        while (true) {
            AppWidgetKey appWidgetKey = appWidgetKeyArr[i];
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZIZ().getClass();
            if (InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
                z = true;
                break;
            }
            i++;
            if (i >= 4) {
                z = false;
                break;
            }
        }
        boolean z2 = !z;
        if (SearchWidgetDefaultInstallStyleExp.LIZ() && ((Boolean) SearchWidgetDefaultInactiveFlagExp.LIZ.getValue()).booleanValue() && ((Boolean) SearchWidgetDefaultCheckInactiveFlagExp.LIZ.getValue()).booleanValue()) {
            if (!z2) {
                AppWidgetUtils.LIZ.getClass();
                InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                AppWidgetKey appWidgetKey2 = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
                installStatusUtilLIZIZ.getClass();
                if (InstallStatusUtil.LJIIIIZZ(appWidgetKey2)) {
                    return false;
                }
                AppWidgetKey[] appWidgetKeyArr2 = {AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET, AppWidgetKey.SEARCH_WORDS_WITH_TOOLS_WIDGET};
                int i2 = 0;
                do {
                    AppWidgetKey appWidgetKey3 = appWidgetKeyArr2[i2];
                    AppWidgetUtils.LIZ.getClass();
                    AppWidgetUtils.LIZIZ().getClass();
                    if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey3)) {
                        i2++;
                    }
                } while (i2 < 2);
                return false;
            }
            return true;
        }
        return z2;
    }
}
