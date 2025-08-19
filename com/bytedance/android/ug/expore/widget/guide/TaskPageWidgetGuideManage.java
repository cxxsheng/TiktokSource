package com.bytedance.android.ug.expore.widget.guide;

import X.C464520I3j;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageWidgetGuideManage {
    public static String LIZ = "";
    public static int LIZIZ = -1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(58));

    public static Keva LIZIZ() {
        return (Keva) LIZJ.getValue();
    }

    public static int LIZ() {
        int i = LIZIZ().getInt("dylite_task_page_widget_bubble_style", LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubbleType = ");
        sb.append(i);
        ALog.i("TaskPageWidgetGuideManage", StringBuilderCache.release(sb));
        return i;
    }

    public static String LIZJ() {
        String string = LIZIZ().getString("dylite_task_page_widget_task_key", LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskKey=");
        sb.append(string);
        ALog.i("TaskPageWidgetGuideManage", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static void LJ(String taskKey) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        if (!Intrinsics.areEqual(LIZJ(), taskKey)) {
            LIZ = taskKey;
            LIZIZ().storeString("dylite_task_page_widget_task_key", LIZ);
        }
    }

    public static boolean LIZLLL(Context context) {
        int[] appWidgetIds;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C464520I3j.LIZ) {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey = AppWidgetKey.TASK_PAGE_APP_WIDGET;
            installStatusUtilLIZIZ.getClass();
            return InstallStatusUtil.LJIIIIZZ(appWidgetKey);
        }
        try {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            if (appWidgetManager == null || (appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) TaskPageAppWidgetProvider.class))) == null) {
                appWidgetIds = new int[0];
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.gu.tas33", "gwidids", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getWidgetIds is called, the error msg = ");
            sb.append(th.getMessage());
            ALog.e("TaskPageWidgetGuideManage", StringBuilderCache.release(sb));
            appWidgetIds = new int[0];
        }
        new LinkedHashSet().addAll(ArraysKt___ArraysKt.toList(appWidgetIds));
        return !r1.isEmpty();
    }
}
