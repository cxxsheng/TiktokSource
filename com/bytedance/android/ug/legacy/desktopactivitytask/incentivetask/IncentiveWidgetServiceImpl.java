package com.bytedance.android.ug.legacy.desktopactivitytask.incentivetask;

import com.bytedance.android.ug.legacy.api.desktopactivitytask.incentivetask.IIncentiveWidgetService;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IncentiveWidgetServiceImpl implements IIncentiveWidgetService {
    public static volatile IncentiveWidgetServiceImpl LIZJ;
    public final Map<String, AppWidgetKey> LIZ;
    public final Map<String, AppWidgetKey> LIZIZ;

    public static IncentiveWidgetServiceImpl LJI() {
        if (LIZJ == null) {
            synchronized (IncentiveWidgetServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new IncentiveWidgetServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public static IIncentiveWidgetService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIncentiveWidgetService.class, false);
        if (serviceFromMap != null) {
            return (IIncentiveWidgetService) serviceFromMap;
        }
        return LJI();
    }

    public IncentiveWidgetServiceImpl() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AppWidgetKey appWidgetKey = AppWidgetKey.FRIEND_WIDGET;
        linkedHashMap.put("mole_friend_widget_guide", appWidgetKey);
        linkedHashMap.put("friend_widget_guide", appWidgetKey);
        AppWidgetKey appWidgetKey2 = AppWidgetKey.DESKTOP_ICON_MESSAGE;
        linkedHashMap.put("mole_message_widget_guide", appWidgetKey2);
        linkedHashMap.put("message_widget_guide", appWidgetKey2);
        AppWidgetKey appWidgetKey3 = AppWidgetKey.DESKTOP_ICON_FOLLOW;
        linkedHashMap.put("mole_follow_widget_guide", appWidgetKey3);
        linkedHashMap.put("follow_widget_guide", appWidgetKey3);
        AppWidgetKey appWidgetKey4 = AppWidgetKey.DESKTOP_ICON_SHOPPING;
        linkedHashMap.put("mole_mall_widget_guide_create", appWidgetKey4);
        linkedHashMap.put("mall_widget_guide_create", appWidgetKey4);
        this.LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("mole_friend_widget_sign_in", appWidgetKey);
        linkedHashMap2.put("mole_message_widget_sign_in", appWidgetKey2);
        linkedHashMap2.put("mole_follow_widget_sign_in", appWidgetKey3);
        linkedHashMap2.put("friend_widget_sign_in", appWidgetKey);
        linkedHashMap2.put("message_widget_sign_in", appWidgetKey2);
        linkedHashMap2.put("follow_widget_sign_in", appWidgetKey3);
        linkedHashMap2.put("mole_mall_widget_guide_reopen", appWidgetKey4);
        linkedHashMap2.put("mall_widget_guide_reopen", appWidgetKey4);
        this.LIZIZ = linkedHashMap2;
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopactivitytask.incentivetask.IIncentiveWidgetService
    public final String LJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = AppWidgetKey.DESKTOP_ICON_FOLLOW;
        installStatusUtilLIZIZ.getClass();
        linkedHashMap.put("follow_small_widget", Boolean.valueOf(InstallStatusUtil.LJIIIIZZ(appWidgetKey)));
        InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey2 = AppWidgetKey.DESKTOP_ICON_MESSAGE;
        installStatusUtilLIZIZ2.getClass();
        linkedHashMap.put("message_small_widget", Boolean.valueOf(InstallStatusUtil.LJIIIIZZ(appWidgetKey2)));
        InstallStatusUtil installStatusUtilLIZIZ3 = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey3 = AppWidgetKey.FRIEND_WIDGET;
        installStatusUtilLIZIZ3.getClass();
        linkedHashMap.put("friend_message_widget", Boolean.valueOf(InstallStatusUtil.LJIIIIZZ(appWidgetKey3)));
        InstallStatusUtil installStatusUtilLIZIZ4 = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey4 = AppWidgetKey.SHOPPING_APP_WIDGET;
        installStatusUtilLIZIZ4.getClass();
        linkedHashMap.put("mall_guide_widget", Boolean.valueOf(InstallStatusUtil.LJIIIIZZ(appWidgetKey4)));
        return FormatExtensionKtKt.toJSONString(linkedHashMap);
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopactivitytask.incentivetask.IIncentiveWidgetService
    public final String LIZIZ(String str) {
        boolean z;
        AppWidgetKey appWidgetKey;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (appWidgetKey = (AppWidgetKey) ((LinkedHashMap) this.LIZ).get(str)) == null) {
            return null;
        }
        return appWidgetKey.getValue();
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopactivitytask.incentivetask.IIncentiveWidgetService
    public final String LIZJ(String str) {
        boolean z;
        AppWidgetKey appWidgetKey;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (appWidgetKey = (AppWidgetKey) ((LinkedHashMap) this.LIZIZ).get(str)) == null) {
            return null;
        }
        return appWidgetKey.getValue();
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopactivitytask.incentivetask.IIncentiveWidgetService
    public final boolean isWidgetInstalled(String widgetTaskType) {
        Intrinsics.checkNotNullParameter(widgetTaskType, "widgetTaskType");
        if (((LinkedHashMap) this.LIZ).get(widgetTaskType) != null) {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
            Object obj = ((LinkedHashMap) this.LIZ).get(widgetTaskType);
            Intrinsics.checkNotNull(obj);
            installStatusUtilLIZIZ.getClass();
            return InstallStatusUtil.LJIIIIZZ((AppWidgetKey) obj);
        }
        return false;
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopactivitytask.incentivetask.IIncentiveWidgetService
    public final boolean LIZ(String widgetType, String taskType) {
        String value;
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        AppWidgetKey appWidgetKey = (AppWidgetKey) ((LinkedHashMap) this.LIZIZ).get(taskType);
        if (appWidgetKey != null && (value = appWidgetKey.getValue()) != null && value.equals(widgetType)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopactivitytask.incentivetask.IIncentiveWidgetService
    public final boolean LIZLLL(String widgetType, String taskType) {
        String value;
        String value2;
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        AppWidgetKey appWidgetKey = (AppWidgetKey) ((LinkedHashMap) this.LIZ).get(taskType);
        if (appWidgetKey != null && (value2 = appWidgetKey.getValue()) != null && value2.equals(widgetType)) {
            return true;
        }
        AppWidgetKey appWidgetKey2 = (AppWidgetKey) ((LinkedHashMap) this.LIZIZ).get(taskType);
        if (appWidgetKey2 != null && (value = appWidgetKey2.getValue()) != null && value.equals(widgetType)) {
            return true;
        }
        return false;
    }
}
