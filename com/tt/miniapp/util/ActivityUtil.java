package com.tt.miniapp.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.helper.BdpAppHelper;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.tt.miniapp.activity.MoveHostFrontActivity;
import com.tt.miniapp.activity.OpenSchemaHostStackRelayActivity;
import com.tt.miniapp.activity.OpenSchemaRelayActivity;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.container.BaseContainerActivity;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsActivity;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class ActivityUtil {
    public static final String[] MINI_PROGRAM_ACTIVITY_PACKAGE_NAME_ARRAY = {getPackageName(MiniAppChildProcessMultiInsActivity.class.getName())};

    public static class OpenSchemaExtraConfig {
        public static final OpenSchemaExtraConfig DEFAULT = new OpenSchemaExtraConfig();
        public int delayTime = LivePhotoEditExperiments.DEFAULT;
        public boolean ignoreMultiJump;
        public String launchFlag;
        public boolean waitSnapshot;
    }

    public static List<Activity> getActivitiesByReflect() {
        Map map;
        ArrayList arrayList = new ArrayList();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("currentActivityThread", new Class[0]), null, new Object[0]);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            map = (Map) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.uti.act52", "getActivitiesByReflect", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("ActivityUtil", "getActivitiesByReflect", th);
        }
        if (map == null) {
            BdpLogger.e("ActivityUtil", "activityMap is null");
            return arrayList;
        }
        for (Object obj : map.values()) {
            Field declaredField2 = obj.getClass().getDeclaredField("activity");
            declaredField2.setAccessible(true);
            arrayList.add((Activity) declaredField2.get(obj));
        }
        return arrayList;
    }

    public static String getTopActivityName() {
        List<Activity> activitiesByReflect = getActivitiesByReflect();
        if (activitiesByReflect.isEmpty()) {
            return null;
        }
        try {
            for (Activity activity : activitiesByReflect) {
                Method declaredMethod = Activity.class.getDeclaredMethod("isResumed", new Class[0]);
                declaredMethod.setAccessible(true);
                if (((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[0])).booleanValue()) {
                    return activity.getClass().getName();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.uti.act52", "getTopActivityName", "java/lang/Throwable", ProfileManager.VERSION);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("ActivityUtil", "getTopActivityName", th);
            }
        }
        return null;
    }

    public static void changeToSilentHideActivityAnimation(Activity activity) {
        activity.overridePendingTransition(R.anim.microapp_i_slide_no_special_over_23, R.anim.microapp_i_slide_no_special_over_23);
    }

    public static String getPackageName(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf < 0) {
            return str;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static boolean isActivityAtHostStackTop(Activity activity) {
        if (activity == HostActivityManager.getHostTopActivity()) {
            return true;
        }
        return isActivityAtStackTop(activity);
    }

    public static boolean isActivityAtStackTop(Activity activity) {
        return checkActivityAtStackTopOver23(activity, activity.getClass());
    }

    public static boolean isMoveActivityToFrontSilentIntent(Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.getBooleanExtra("MoveActivityToFrontSilent", false);
    }

    public static String getBaseIntentComponentName(ActivityManager.AppTask appTask) {
        ComponentName component;
        if (appTask == null || (component = appTask.getTaskInfo().baseIntent.getComponent()) == null) {
            return null;
        }
        return component.getClassName();
    }

    public static boolean isFullScreen(Activity activity) {
        if ((activity.getWindow().getAttributes().flags & 1024) == 1024) {
            return true;
        }
        return false;
    }

    public static boolean isMiniProgramActivity(String str) {
        for (String str2 : MINI_PROGRAM_ACTIVITY_PACKAGE_NAME_ARRAY) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static void setFullScreen(Activity activity) {
        if (activity != null && !isFullScreen(activity)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), 2822);
        }
    }

    public static List<ActivityManager.AppTask> getAppTasks(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                return activityManager.getAppTasks();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.act52", "getAppTasks", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ActivityUtil", e);
            return null;
        }
    }

    public static boolean isMiniAppStackAtTop(Context context) {
        List<ActivityManager.AppTask> appTasks = getAppTasks(context);
        if (appTasks != null && appTasks.size() > 0) {
            try {
                String baseIntentComponentName = getBaseIntentComponentName(appTasks.get(0));
                if (baseIntentComponentName != null) {
                    return isMiniProgramActivity(baseIntentComponentName);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.uti.act52", "isMiniAppStackAtTop", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("ActivityUtil", "isHostStackAtTop", th);
            }
        }
        return false;
    }

    public static boolean isTaskSingleActivity(Activity activity) {
        List<ActivityManager.AppTask> appTasks = getAppTasks(activity);
        if (appTasks != null && appTasks.size() > 0) {
            try {
                Iterator<ActivityManager.AppTask> it = appTasks.iterator();
                while (it.hasNext()) {
                    ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
                    if (taskInfo.id == activity.getTaskId()) {
                        if (taskInfo.numActivities != 1) {
                            return false;
                        }
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.uti.act52", "isTaskSingleActivity", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ActivityUtil", "tryJumpMiniApp checkTopActivity", e);
            }
        }
        return false;
    }

    public static void launchMoveHostFrontActivity(Activity activity, boolean z) {
        BdpLogger.i("ActivityUtil", "launchMoveHostFrontActivity");
        Intent intent = new Intent(activity, (Class<?>) MoveHostFrontActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        if (z) {
            intent.putExtra("MoveActivityToFrontSilent", true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    public static boolean checkActivityAtStackTopOver23(Context context, Class cls) {
        if (context == null || cls == null) {
            return false;
        }
        List<ActivityManager.AppTask> appTasks = getAppTasks(context);
        if (appTasks != null && appTasks.size() > 0) {
            try {
                Iterator<ActivityManager.AppTask> it = appTasks.iterator();
                while (it.hasNext()) {
                    ComponentName componentName = it.next().getTaskInfo().topActivity;
                    if (componentName != null) {
                        return TextUtils.equals(componentName.getClassName(), cls.getName());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.uti.act52", "checkActivityAtStackTopOver23", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ActivityUtil", "tryJumpMiniApp checkTopActivity", e);
            }
        }
        return true;
    }

    public static ActivityManager.AppTask getMiniAppActivityTask(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            BdpLogger.i("ActivityUtil", "getMiniAppActivityTask", str);
            List<ActivityManager.AppTask> appTasks = getAppTasks(context);
            if (appTasks != null && appTasks.size() > 0) {
                try {
                    for (ActivityManager.AppTask appTask : appTasks) {
                        if (TextUtils.equals(getBaseIntentComponentName(appTask), str)) {
                            return appTask;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.uti.act52", "getMiniAppActivityTask", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("ActivityUtil", "moveMiniAppActivityToFront checkMatchTask", e);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean moveTargetTaskToFront(android.content.Context r10, android.app.ActivityManager.AppTask r11) {
        /*
            r9 = 0
            if (r11 != 0) goto L4
            return r9
        L4:
            java.lang.String r0 = "activity"
            java.lang.Object r1 = r10.getSystemService(r0)
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1
            java.lang.String r6 = "ActivityUtil"
            r7 = 2
            r8 = 1
            if (r1 == 0) goto L46
            android.app.ActivityManager$RecentTaskInfo r2 = r11.getTaskInfo()     // Catch: java.lang.Throwable -> L2c
            int r0 = r2.id     // Catch: java.lang.Throwable -> L2c
            r1.moveTaskToFront(r0, r7)     // Catch: java.lang.Throwable -> L2c
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = "activityManager.moveTaskToFront recentTaskInfo.baseIntent:"
            r1[r9] = r0     // Catch: java.lang.Throwable -> L29
            android.content.Intent r0 = r2.baseIntent     // Catch: java.lang.Throwable -> L29
            r1[r8] = r0     // Catch: java.lang.Throwable -> L29
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r6, r1)     // Catch: java.lang.Throwable -> L29
            return r8
        L29:
            r5 = move-exception
            r4 = 1
            goto L2e
        L2c:
            r5 = move-exception
            r4 = 0
        L2e:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.uti.act52"
            java.lang.String r0 = "moveTargetTaskToFront"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.String r0 = "activityManager.moveTaskToFront"
            r1[r9] = r0
            r1[r8] = r5
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r6, r1)
            if (r4 != 0) goto L54
        L46:
            r11.moveToFront()
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.String r0 = "matchAppTask.moveToFront targetAppTask:"
            r1[r9] = r0
            r1[r8] = r11
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r6, r1)
        L54:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.util.ActivityUtil.moveTargetTaskToFront(android.content.Context, android.app.ActivityManager$AppTask):boolean");
    }

    public static boolean moveHostActivityTaskToFront(Activity activity, boolean z) {
        boolean z2 = false;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ActivityUtil", "moveHostActivityTaskToFront activity:", activity);
        }
        if (activity == null) {
            BdpLogger.e("ActivityUtil", "moveHostActivityTaskToFront activity == null");
            return false;
        }
        List<ActivityManager.AppTask> appTasks = getAppTasks(activity);
        ActivityManager.AppTask appTask = null;
        if (appTasks != null && appTasks.size() > 0) {
            try {
                ArrayList arrayList = new ArrayList();
                for (ActivityManager.AppTask appTask2 : appTasks) {
                    String baseIntentComponentName = getBaseIntentComponentName(appTask2);
                    if (baseIntentComponentName != null && !isMiniProgramActivity(baseIntentComponentName)) {
                        arrayList.add(appTask2);
                    }
                }
                int size = arrayList.size();
                if (size == 1) {
                    ActivityManager.AppTask appTask3 = (ActivityManager.AppTask) arrayList.get(0);
                    try {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("ActivityUtil", "getMatchAppTask");
                        }
                        appTask = appTask3;
                    } catch (Exception e) {
                        e = e;
                        appTask = appTask3;
                        CatcherTrace.reportThrowable(e, "c.tt.m.uti.act52", "moveHostActivityTaskToFront", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("ActivityUtil", "moveHostActivityTaskToFront checkMatchTask", e);
                        if (!moveTargetTaskToFront(activity, appTask)) {
                            launchMoveHostFrontActivity(activity, z);
                        }
                        return true;
                    }
                } else if (size > 1) {
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        if (!moveTargetTaskToFront(activity, appTask) && !z2) {
            launchMoveHostFrontActivity(activity, z);
        }
        return true;
    }

    public static boolean moveMiniAppActivityToFront(Activity activity, String str) {
        BdpLogger.i("ActivityUtil", "moveMiniAppActivityToFront activity:", activity);
        if (activity != null && str != null) {
            LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(str);
            if (bindLaunchInfo == null) {
                BdpLogger.e("ActivityUtil", "can't find bind launchInfo, return");
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getProcessInfo= ");
            sb.append(bindLaunchInfo.getProcessType());
            sb.append(", isProcessExist = ");
            sb.append(ProcessUtil.checkProcessExist(activity, bindLaunchInfo.getProcessMonitor().processName));
            BdpLogger.i("ActivityUtil", StringBuilderCache.release(sb));
            LaunchBindInfo curBindInfo = bindLaunchInfo.getCurBindInfo();
            if (curBindInfo == null) {
                BdpLogger.e("ActivityUtil", "bindInfo == null");
                return false;
            }
            Class<? extends Activity> cls = curBindInfo.bindActivityClass;
            if (cls == null) {
                BdpLogger.e("ActivityUtil", "bindActivityClass == null");
                return false;
            }
            if (bindLaunchInfo.getLaunchActivity().isHostStack) {
                BdpLogger.i("ActivityUtil", "hostStack type, use moveHostActivityTaskToFront");
                return moveHostActivityTaskToFront(activity, true);
            }
            if (!TextUtils.equals(bindLaunchInfo.getLaunchActivity().activityClz.getName(), cls.getName())) {
                BdpLogger.e("ActivityUtil", "bindActivityClass not match launchActivity");
            }
            if (!moveTargetTaskToFront(activity, getMiniAppActivityTask(activity, cls.getName()))) {
                SchemaInfo bindSchema = bindLaunchInfo.getBindSchema();
                MiniAppLaunchConfig bindLaunchConfig = bindLaunchInfo.getBindLaunchConfig();
                if (bindLaunchConfig != null && bindSchema != null) {
                    try {
                        SafeBundle safeBundleBuildIPCBundle = bindLaunchConfig.buildIPCBundle();
                        safeBundleBuildIPCBundle.putString("bdp_open_route_id", BdpAppHelper.createRouteId());
                        safeBundleBuildIPCBundle.putLong("bdp_open_start_timestamp", System.currentTimeMillis());
                        safeBundleBuildIPCBundle.putLong("bdp_open_start_uptime", SystemClock.uptimeMillis());
                        safeBundleBuildIPCBundle.putLong("bdp_open_start_uptime", SystemClock.uptimeMillis());
                        safeBundleBuildIPCBundle.putBoolean("mp_open_activity_move_to_front", true);
                        launchMiniAppActivity(activity, cls.getName(), bindSchema.toUri(), safeBundleBuildIPCBundle.getBundle());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.uti.act52", "moveMiniAppActivityToFront", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return false;
            }
            changeToSilentHideActivityAnimation(activity);
            return true;
        }
        BdpLogger.e("ActivityUtil", "moveMiniAppActivityToFront activity == null");
        return false;
    }

    public static void startOpenSchemaActivity(final Activity activity, final Intent intent, String str) {
        if (str != null) {
            BdpLogger.i("ActivityUtil", "hasPreloadSnapshot");
            intent.putExtra("ss_file_path", str);
        }
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.util.ActivityUtil.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                ActivityUtil.changeToSilentHideActivityAnimation(activity);
            }
        });
    }

    public static void startOpenSchemaActivityWithWaitSnapshot(final Activity activity, final Intent intent, String str) {
        String strStartSnapshot = str;
        if (strStartSnapshot == null) {
            BdpLogger.e("ActivityUtil", "snapshot failed before, try again");
            strStartSnapshot = SnapshotManager.startSnapshot(activity, true);
        }
        SnapshotManager.getSnapShotFilePath(new SnapshotManager.AbsSnapshotFetcher(strStartSnapshot, 500L) { // from class: com.tt.miniapp.util.ActivityUtil.4
            @Override // com.tt.miniapp.manager.SnapshotManager.AbsSnapshotFetcher
            public void onTimeout() {
                BdpLogger.e("ActivityUtil", "startOpenSchemaActivityWithSnapshot time out");
                ActivityUtil.startOpenSchemaActivity(activity, intent, null);
            }

            @Override // com.tt.miniapp.manager.SnapshotManager.AbsSnapshotFetcher
            public void onSuccess(String str2) {
                ActivityUtil.startOpenSchemaActivity(activity, intent, str2);
            }

            @Override // com.tt.miniapp.manager.SnapshotManager.AbsSnapshotFetcher
            public void onError(String str2) {
                BdpLogger.e("ActivityUtil", "startOpenSchemaActivityWithSnapshot ", str2);
                ActivityUtil.startOpenSchemaActivity(activity, intent, null);
            }
        });
    }

    public static void launchMiniAppActivity(Context context, String str, Uri uri, Bundle bundle) {
        BdpLogger.i("ActivityUtil", "launchMiniAppActivity miniAppActivityClass:", str);
        ComponentName componentName = new ComponentName(context, str);
        Intent intent = new Intent();
        intent.setComponent(componentName);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (uri != null) {
            intent.putExtra("schema_entity", uri);
        }
        if (bundle != null) {
            intent.putExtra("mp_launch_extra", bundle);
        }
        intent.putExtra(StartProcessKey.TriggerProcessId.key, Process.myPid());
        intent.putExtra(StartProcessKey.StartTime.key, System.currentTimeMillis());
        intent.putExtra("MoveActivityToFrontSilent", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public static void startOpenSchemaActivity(final BdpAppContext bdpAppContext, final Activity activity, String str, OpenSchemaExtraConfig openSchemaExtraConfig) {
        final String strStartSnapshot;
        final Intent intent;
        if (openSchemaExtraConfig == null) {
            openSchemaExtraConfig = OpenSchemaExtraConfig.DEFAULT;
        }
        ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).setOpenedSchema(true);
        String str2 = openSchemaExtraConfig.launchFlag;
        boolean z = false;
        String string = SettingsDAO.getString(activity, "", Settings.TT_TMA_SWITCH, Settings.TmaSwitch.LAUNCH_FLAG);
        if (TextUtils.isEmpty(str2)) {
            str2 = string;
        }
        if ("currentTask".equalsIgnoreCase(str2)) {
            intent = new Intent(activity, (Class<?>) OpenSchemaRelayActivity.class);
            strStartSnapshot = null;
        } else {
            strStartSnapshot = SnapshotManager.startSnapshot(activity, true);
            intent = new Intent(activity, (Class<?>) OpenSchemaHostStackRelayActivity.class);
            intent.addFlags(268435456);
            z = true;
        }
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        intent.putExtra("schema", str);
        intent.putExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, activity.getClass().getName());
        intent.putExtra("ignore_multi_jump", openSchemaExtraConfig.ignoreMultiJump);
        intent.putExtra("from_app_id", appInfo.getAppId());
        intent.putExtra("from_unique_id", bdpAppContext.getUniqueId());
        if (activity instanceof BaseContainerActivity) {
            intent.putExtra("is_from_app_in_host_stack", ((BaseContainerActivity) activity).isInHostStack());
        }
        intent.putExtra("launch_flag", str2);
        intent.putExtra("delay_time", openSchemaExtraConfig.delayTime);
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.util.ActivityUtil.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpTitleBar topTitleBar = ((BdpTitleBarService) bdpAppContext.getService(BdpTitleBarService.class)).getTopTitleBar();
                if (topTitleBar != null) {
                    intent.putExtra("status_bar_use_dark_resource", topTitleBar.isLightBackground());
                }
            }
        });
        if (z && openSchemaExtraConfig.waitSnapshot) {
            ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.util.ActivityUtil.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ActivityUtil.startOpenSchemaActivityWithWaitSnapshot(activity, intent, strStartSnapshot);
                }
            }, ThreadPools.defaults());
        } else {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.util.ActivityUtil.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                    ActivityUtil.changeToSilentHideActivityAnimation(activity);
                }
            });
        }
    }
}
