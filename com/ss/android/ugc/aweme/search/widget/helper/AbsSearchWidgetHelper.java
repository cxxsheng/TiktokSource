package com.ss.android.ugc.aweme.search.widget.helper;

import X.C1117860f5R;
import X.C1118380f6H;
import X.C1118460f6P;
import X.C1118470f6Q;
import X.C1118480f6R;
import X.C1118500f6T;
import X.C1118860f73;
import X.C1181130gjU;
import X.C175900fC;
import X.C227200nT;
import X.C2319031FjG;
import X.C464620I3t;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.LruCache;
import android.widget.RemoteViews;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetRefactorToUGExperiment;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithToolsProvider2;
import com.ss.android.ugc.aweme.search.widget.experiment.SearchTeenModeRefreshFixSettings;
import com.ss.android.ugc.aweme.search.widget.experiment.SearchWidgetUpdateIntervalExperiment;
import com.ss.android.ugc.aweme.search.widget.experiment.SearchWidgetUpdateIntervalTimeExperiment;
import com.ss.android.ugc.aweme.search.widget.helper.AbsSearchWidgetHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public abstract class AbsSearchWidgetHelper {
    public WeakReference<Activity> LIZ;
    public Runnable LIZIZ;
    public final TransmitHandler LIZJ;
    public volatile boolean LIZLLL;
    public final Lazy LJ;

    public static boolean LJFF() {
        if (C227200nT.LIZ != 0 && AppMonitor.INSTANCE.getForegroundActivityCount() > 0) {
            return true;
        }
        return false;
    }

    public AbsSearchWidgetHelper() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsSearchWidgetHelper_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZJ = transmitHandler2;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(894));
        transmitHandler2.post(new Runnable() { // from class: X.0f6L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.0f6G] */
    public final void LIZIZ() {
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            appMonitor.getActivityStartedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 179), 106));
            appMonitor.getActivityStoppedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 180), 106));
            appMonitor.getActivityDestoryedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 178), 106));
            final ?? r4 = new Runnable() { // from class: X.0f6G
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity fragmentActivity;
                    final AbsSearchWidgetHelper absSearchWidgetHelper = this.a;
                    absSearchWidgetHelper.getClass();
                    ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0f6F
                        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                        public final void onReceiveServerStatus(boolean z) {
                            FragmentActivity fragmentActivity2;
                            if (z) {
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) currentActivity) != null) {
                                    C1118470f6Q.LJI(fragmentActivity2, 0);
                                }
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                        public final void onTeenModeStatusChange(boolean z) {
                            FragmentActivity fragmentActivity2;
                            AbsSearchWidgetHelper absSearchWidgetHelper2 = absSearchWidgetHelper;
                            Bundle bundle = new Bundle();
                            bundle.putString("refresh_type", "type_task_base_mode");
                            absSearchWidgetHelper2.getClass();
                            AbsSearchWidgetHelper.LJI(bundle);
                            if (z) {
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) currentActivity) != null) {
                                    C1118470f6Q.LJI(fragmentActivity2, 0);
                                }
                            }
                        }
                    }, false);
                    final AbsSearchWidgetHelper absSearchWidgetHelper2 = this.a;
                    absSearchWidgetHelper2.getClass();
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                        C1118470f6Q.LJI(fragmentActivity, 0);
                    }
                    ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(new C18NZ() { // from class: X.0f6E
                        @Override // X.C18NZ
                        public final void LJJLL(boolean z) {
                            FragmentActivity fragmentActivity2;
                            AbsSearchWidgetHelper absSearchWidgetHelper3 = absSearchWidgetHelper2;
                            Bundle bundle = new Bundle();
                            bundle.putString("refresh_type", "type_task_base_mode");
                            absSearchWidgetHelper3.getClass();
                            AbsSearchWidgetHelper.LJI(bundle);
                            if (z) {
                                Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                                if ((currentActivity2 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) currentActivity2) != null) {
                                    C1118470f6Q.LJI(fragmentActivity2, 0);
                                }
                            }
                        }
                    });
                }
            };
            if (((Number) SearchTeenModeRefreshFixSettings.LIZ.getValue()).intValue() == 1) {
                r4.run();
                return;
            }
            if (!C2319031FjG.LIZLLL() && !ABManager.getInstance().getBooleanValue(true, "search_widget_monitor_delay_opt", 31744, false)) {
                r4.run();
                return;
            }
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.search.widget.helper.AbsSearchWidgetHelper$checkMonitorInit$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    r4.run();
                }
            });
            transaction.commit();
        }
    }

    public static void LJI(Bundle bundle) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        for (Class<?> cls : C1118380f6H.LJIIIIZZ) {
            Intrinsics.checkNotNullParameter(cls, "cls");
            if (applicationContext != null) {
                Intent intent = new Intent(applicationContext, cls);
                if (SearchWidgetRefactorToUGExperiment.LIZ()) {
                    intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
                } else {
                    intent.setAction("com.ss.android.ugc.aweme.search.widget.APPWIDGET_REFRESH_NOW");
                }
                Bundle bundle2 = new Bundle();
                bundle2.putAll(bundle);
                intent.putExtras(bundle2);
                applicationContext.sendBroadcast(intent);
            }
        }
    }

    public final void LJIIJJI(int i) {
        ((Map) this.LJ.getValue()).put(String.valueOf(i), Long.valueOf(System.currentTimeMillis()));
        AppWidgetKevaHelper.LIZ().storeString("search_widegt_update_time_map", this.LJ.getValue().toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.os.Bundle r9) {
        /*
            r8 = this;
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r7 = r0.getApplicationContext()
            java.lang.Class<?>[] r6 = X.C1118380f6H.LJIIIIZZ
            int r5 = r6.length
            r4 = 0
        La:
            if (r4 >= r5) goto L70
            r2 = r6[r4]
            boolean r0 = X.C175900fC.LIZ
            if (r0 == 0) goto L36
            java.lang.String r1 = r2.getSimpleName()
            java.lang.String r0 = "getSimpleName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.example.ug.explore.api.widget.AppWidgetKey r1 = X.C1117860f5R.LIZ(r1)
            if (r1 == 0) goto L36
            com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ
            r0.getClass()
            com.example.ug.explore.api.widget.utils.InstallStatusUtil r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
            r0.getClass()
            boolean r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJIIIIZZ(r1)
            if (r0 != 0) goto L36
        L33:
            int r4 = r4 + 1
            goto La
        L36:
            android.content.Intent r3 = new android.content.Intent
            r3.<init>(r7, r2)
            java.lang.String r0 = r7.getPackageName()
            r3.setPackage(r0)
            android.content.ComponentName r1 = new android.content.ComponentName
            r1.<init>(r7, r2)
            r3.setComponent(r1)
            java.lang.String r0 = "android.appwidget.action.APPWIDGET_UPDATE"
            r3.setAction(r0)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            int[] r1 = r8.LIZLLL(r1, r7)
            java.lang.String r0 = "appWidgetIds"
            r2.putIntArray(r0, r1)
            if (r9 == 0) goto L62
            r2.putAll(r9)
        L62:
            r3.putExtras(r2)
            java.lang.String r1 = "origin_data"
            java.lang.String r0 = "app_active_update"
            r3.putExtra(r1, r0)
            r7.sendBroadcast(r3)
            goto L33
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.widget.helper.AbsSearchWidgetHelper.LJII(android.os.Bundle):void");
    }

    public static String LJ(List queryList, List queryIdList) {
        Intrinsics.checkNotNullParameter(queryList, "queryList");
        Intrinsics.checkNotNullParameter(queryIdList, "queryIdList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!queryList.isEmpty()) {
            linkedHashMap.put("query_list", queryList);
        }
        if (!queryIdList.isEmpty()) {
            linkedHashMap.put("query_id_list", queryIdList);
        }
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final boolean LIZ(Context context, Class<?>[] clzs) {
        boolean z;
        Intrinsics.checkNotNullParameter(clzs, "clzs");
        if (context == null) {
            return false;
        }
        try {
            boolean z2 = false;
            for (Class<?> cls : clzs) {
                if (cls == null) {
                    return true;
                }
                int[] iArrLIZLLL = LIZLLL(new ComponentName(context, cls), context);
                for (int i = 0; i < iArrLIZLLL.length; i++) {
                }
                if (iArrLIZLLL.length != 0) {
                    z = false;
                } else {
                    z = true;
                }
                z2 |= !z;
            }
            return z2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.h.abs105", "chappwidins3", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    @Deprecated(message = "后续重构实验开启无问题后下掉此处实现")
    public final int[] LIZLLL(ComponentName componentName, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        try {
            int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(componentName);
            Intrinsics.checkNotNull(appWidgetIds);
            return appWidgetIds;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.h.abs105", "gappwidids", "java/lang/Exception", ProfileManager.VERSION);
            return new int[0];
        }
    }

    public static void LJIIIZ(Activity activity, Class cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        if (activity == null) {
            return;
        }
        if (C175900fC.LIZ) {
            String simpleName = cls.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            AppWidgetKey appWidgetKeyLIZ = C1117860f5R.LIZ(simpleName);
            if (appWidgetKeyLIZ != null) {
                AppWidgetUtils.LIZ.getClass();
                AppWidgetUtils.LIZIZ().getClass();
                if (!InstallStatusUtil.LJIIIIZZ(appWidgetKeyLIZ)) {
                    String str = C1118380f6H.LJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appwidgetKey is ");
                    sb.append(appWidgetKeyLIZ);
                    sb.append(", check is not installed");
                    C1181130gjU.LIZJ(str, StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        Intent intent = new Intent(activity, (Class<?>) cls);
        intent.setAction("com.ss.android.ugc.aweme.search.widget.APPWIDGET_RESET_ALARM");
        activity.sendBroadcast(intent);
    }

    public final boolean LIZJ(int i, String reason) {
        long jLongValue;
        boolean z;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Long l = (Long) ((Map) this.LJ.getValue()).get(String.valueOf(i));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Lazy lazy = SearchWidgetUpdateIntervalTimeExperiment.LIZ;
        if (((Number) lazy.getValue()).longValue() != 0 && System.currentTimeMillis() - jLongValue < ((Number) lazy.getValue()).longValue()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notUpdate is ");
        sb.append(z);
        sb.append(" updateAppWidget: reason is ");
        sb.append(reason);
        sb.append(" ,appWidgetId: ");
        sb.append(i);
        sb.append(", lastUpdateTimes: ");
        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(jLongValue)));
        sb.append(" currentTime: ");
        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(System.currentTimeMillis())));
        CrashlyticsWrapper.log(4, "SearchUpdateCheck", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(reason, "click") && z) {
            return false;
        }
        return true;
    }

    public final void LJIIJ(Context context, String str, String reason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intent intent = new Intent(context, (Class<?>) SearchWidgetWordWithToolsProvider2.class);
        intent.setPackage(context.getPackageName());
        ComponentName componentName = new ComponentName(context, (Class<?>) SearchWidgetWordWithToolsProvider2.class);
        intent.setComponent(componentName);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        Bundle bundle = new Bundle();
        bundle.putIntArray("appWidgetIds", LIZLLL(componentName, context));
        if (StringExtKt.isNotNullOrEmpty(str)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("refresh_type", str);
            bundle.putAll(bundle2);
        }
        bundle.putString(MiPushCommandMessage.KEY_REASON, reason);
        intent.putExtras(bundle);
        intent.putExtra("origin_data", "app_active_update");
        context.sendBroadcast(intent);
    }

    public final void LJIIIIZZ(final Context context, final int i, final int i2, Map<String, ? extends Object> mobParams, String reason) {
        String str;
        String str2;
        String str3;
        AppWidgetProviderInfo appWidgetInfo;
        ComponentName componentName;
        String className;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String str4 = C1118380f6H.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAppWidget: appWidgetId: ");
        sb.append(i);
        C1181130gjU.LIZJ(str4, StringBuilderCache.release(sb));
        if (!LIZJ(i, reason)) {
            return;
        }
        final RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i2);
        if (i2 == R.layout.__res_0x7f0d0068 || i2 == R.layout.__res_0x7f0d3241) {
            if (C1118500f6T.LIZJ(i, context)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("appWidgetId: ");
                sb2.append(i);
                sb2.append(", updateAppWidget: 命中新样式，不走老的更新逻辑");
                C1181130gjU.LIZJ(str4, StringBuilderCache.release(sb2));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("appWidgetId: ");
            sb3.append(i);
            sb3.append(", updateAppWidget: 命中老样式，走老的更新逻辑");
            C1181130gjU.LIZJ(str4, StringBuilderCache.release(sb3));
            remoteViews.setViewVisibility(R.id.lj, 0);
            remoteViews.setViewVisibility(R.id.lk, 8);
        }
        LruCache<Integer, Boolean> lruCache = C1118470f6Q.LIZ;
        String str5 = "";
        if (C1118470f6Q.LJ()) {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            if (appWidgetManager != null && (appWidgetInfo = appWidgetManager.getAppWidgetInfo(i)) != null && (componentName = appWidgetInfo.provider) != null && (className = componentName.getClassName()) != null) {
                try {
                    if (!ArraysKt___ArraysKt.contains(LIZLLL(new ComponentName(context, className), context), i)) {
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.h.abs105", "cleappwid", "java/lang/Exception", ProfileManager.VERSION);
                }
                LruCache<Integer, Boolean> lruCache2 = C1118470f6Q.LIZ;
                C1118470f6Q.LIZIZ(i, context, remoteViews);
                LinkedHashMap linkedHashMap = (LinkedHashMap) mobParams;
                Object obj = linkedHashMap.get("widget_type");
                if (!(obj instanceof String) || obj == null) {
                    obj = "";
                }
                Object obj2 = linkedHashMap.get("add_widget_type");
                if (!(obj2 instanceof String) || obj2 == null) {
                    obj2 = "";
                }
                Object obj3 = linkedHashMap.get("widget_tool_type");
                if (!(obj3 instanceof String) || obj3 == null) {
                    obj3 = "";
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("widget_id", String.valueOf(i));
                linkedHashMap2.put("widget_type", obj);
                linkedHashMap2.put("add_widget_type", obj2);
                linkedHashMap2.put("widget_tool_type", obj3);
                linkedHashMap2.put("words_content", "");
                String strLJ = LJ(new ArrayList(), new ArrayList());
                String str6 = C1118380f6H.LJII;
                StringsKt__StringsKt.isBlank("");
                StringsKt__StringsKt.isBlank("");
                C1118460f6P.LIZ(context, remoteViews, "", strLJ, linkedHashMap2, null, str6, "", "", i);
                C464620I3t.LJ(i, remoteViews, null);
                return;
            }
            return;
        }
        String strValueOf = String.valueOf(i);
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("last_request_time_");
        sb4.append(strValueOf);
        if (System.currentTimeMillis() - kevaLIZ.getLong(StringBuilderCache.release(sb4), 0L) <= ((Number) SearchWidgetUpdateIntervalExperiment.LIZ.getValue()).longValue()) {
            String str7 = C1118380f6H.LJI;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("updateAppWidget: appWidgetId: ");
            sb5.append(i);
            sb5.append(", 命中连续请求拦截");
            C1181130gjU.LIZJ(str7, StringBuilderCache.release(sb5));
            return;
        }
        String strValueOf2 = String.valueOf(i);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva kevaLIZ2 = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("last_request_time_");
        sb6.append(strValueOf2);
        kevaLIZ2.storeLong(StringBuilderCache.release(sb6), jCurrentTimeMillis);
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) mobParams;
        Object obj4 = linkedHashMap3.get("widget_type");
        if (!(obj4 instanceof String) || (str = (String) obj4) == null) {
            str = "";
        }
        Object obj5 = linkedHashMap3.get("add_widget_type");
        if (!(obj5 instanceof String) || (str2 = (String) obj5) == null) {
            str2 = "";
        }
        Object obj6 = linkedHashMap3.get("widget_tool_type");
        if ((obj6 instanceof String) && (str3 = (String) obj6) != null) {
            str5 = str3;
        }
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final StringBuilder sb7 = new StringBuilder();
        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("widget_id", String.valueOf(i)));
        C1118480f6R.LIZ(null, "start", str, str5, null);
        final String str8 = str;
        final String str9 = str5;
        final String str10 = str2;
        C1118860f73.LIZ(new Function2<List<Word>, SuggestWordResponse, Unit>() { // from class: com.ss.android.ugc.aweme.search.widget.helper.AbsSearchWidgetHelper$updateAppWidget$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x0419  */
            /* JADX WARN: Removed duplicated region for block: B:114:0x0441  */
            /* JADX WARN: Removed duplicated region for block: B:117:0x045a  */
            /* JADX WARN: Removed duplicated region for block: B:129:0x04f1  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x04fe  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x0541  */
            /* JADX WARN: Removed duplicated region for block: B:136:0x055e  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x0564  */
            /* JADX WARN: Removed duplicated region for block: B:167:0x0649  */
            /* JADX WARN: Removed duplicated region for block: B:169:0x064f  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x0677  */
            /* JADX WARN: Removed duplicated region for block: B:217:0x07e5  */
            /* JADX WARN: Removed duplicated region for block: B:218:0x07e9  */
            /* JADX WARN: Removed duplicated region for block: B:219:0x07ed  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.util.List<com.ss.android.ugc.aweme.discover.model.suggest.Word> r40, com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse r41) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 2218
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.widget.helper.AbsSearchWidgetHelper$updateAppWidget$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }
}
