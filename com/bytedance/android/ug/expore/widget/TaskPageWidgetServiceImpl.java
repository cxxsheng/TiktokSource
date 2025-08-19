package com.bytedance.android.ug.expore.widget;

import X.C464520I3j;
import android.content.Context;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetFacade;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideManage;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.ITaskPageWidgetService;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageWidgetServiceImpl implements ITaskPageWidgetService {
    public static volatile TaskPageWidgetServiceImpl LIZ;

    public static TaskPageWidgetServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (TaskPageWidgetServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TaskPageWidgetServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.example.ug.explore.api.widget.ITaskPageWidgetService
    public final TaskPageWidgetLegoTask getLegoTask() {
        ALog.i("TaskPageWidgetServiceImpl", "getLegoTask is called.");
        return new TaskPageWidgetLegoTask();
    }

    @Override // com.example.ug.explore.api.widget.ITaskPageWidgetService
    public final String getTaskKey() {
        ALog.i("TaskPageWidgetServiceImpl", "getTaskKey is called.");
        return TaskPageWidgetGuideManage.LIZJ();
    }

    public static ITaskPageWidgetService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITaskPageWidgetService.class, false);
        if (serviceFromMap != null) {
            return (ITaskPageWidgetService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.example.ug.explore.api.widget.ITaskPageWidgetService
    public final String LIZIZ() {
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        String string = TaskPageAppWidgetHelper.LIZ.getString("task_page_app_widget_uninstall_type", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.example.ug.explore.api.widget.ITaskPageWidgetService
    public final void LIZLLL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        TaskPageAppWidgetHelper.LIZIZ = enterFrom;
    }

    @Override // com.example.ug.explore.api.widget.ITaskPageWidgetService
    @Deprecated(message = "功能已迁移，线上实验开启后无问题即可下掉实现")
    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshWidget is called, dataFrom = ");
        sb.append("luckycatWidgetReload");
        sb.append('.');
        ALog.i("TaskPageWidgetServiceImpl", StringBuilderCache.release(sb));
        TaskPageWidgetFacade.LIZIZ(context, "luckycatWidgetReload");
    }

    @Override // com.example.ug.explore.api.widget.ITaskPageWidgetService
    public final boolean LIZ(Context context) {
        boolean zLJIIIIZZ;
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.i("TaskPageWidgetServiceImpl", "hasWidgetInstalled is called.");
        if (C464520I3j.LIZ) {
            if (DeviceUtils.isMiui()) {
                AppWidgetUtils.LIZ.getClass();
                InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                AppWidgetKey appWidgetKey = AppWidgetKey.TASK_PAGE_MIUI_WIDGET;
                installStatusUtilLIZIZ.getClass();
                zLJIIIIZZ = InstallStatusUtil.LJIIIIZZ(appWidgetKey);
            } else {
                zLJIIIIZZ = false;
            }
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey2 = AppWidgetKey.TASK_PAGE_APP_WIDGET;
            installStatusUtilLIZIZ2.getClass();
            boolean zLJIIIIZZ2 = InstallStatusUtil.LJIIIIZZ(appWidgetKey2);
            InstallStatusUtil installStatusUtilLIZIZ3 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey3 = AppWidgetKey.TASK_PAGE_APP_WIDGET_11;
            installStatusUtilLIZIZ3.getClass();
            boolean zLJIIIIZZ3 = InstallStatusUtil.LJIIIIZZ(appWidgetKey3);
            InstallStatusUtil installStatusUtilLIZIZ4 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey4 = AppWidgetKey.TASK_PAGE_APP_WIDGET_41;
            installStatusUtilLIZIZ4.getClass();
            boolean zLJIIIIZZ4 = InstallStatusUtil.LJIIIIZZ(appWidgetKey4);
            if (!zLJIIIIZZ && !zLJIIIIZZ2 && !zLJIIIIZZ3 && !zLJIIIIZZ4) {
                return false;
            }
            return true;
        }
        return TaskPageWidgetGuideManage.LIZLLL(context);
    }

    @Override // com.example.ug.explore.api.widget.ITaskPageWidgetService
    public final void LIZJ(AppWidgetKey widgetKey, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        TaskPageAppWidgetHelper.LIZJ.put(widgetKey, enterFrom);
    }
}
