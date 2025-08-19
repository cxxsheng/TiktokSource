package com.bytedance.android.ug.expore.widget;

import X.C1111090euW;
import X.C1117470f4o;
import X.C1117480f4p;
import X.C1117500f4r;
import X.C1117550f4w;
import X.C1117590f50;
import X.C1117620f53;
import X.C398180Fcb;
import X.C464620I3t;
import X.InterfaceC464590I3q;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.TypedValue;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetActionNew;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideManage;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.experiment.CoinWidgetRefreshOptExp;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes19.dex */
public final class TaskPageAppWidgetActionNew extends BaseDesktopWidgetAction {
    public static volatile boolean h;
    public static boolean k;
    public static long l;

    /* renamed from: m, reason: collision with root package name */
    public static volatile long f7302m;
    public static final TaskPageAppWidgetActionNew f = new TaskPageAppWidgetActionNew();
    public static final AppWidgetKey g = AppWidgetKey.TASK_PAGE_APP_WIDGET;
    public static final C1117550f4w i = new C398180Fcb() { // from class: X.0f4w
        {
            TaskPageAppWidgetActionNew taskPageAppWidgetActionNew = TaskPageAppWidgetActionNew.f;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
        public final void LIZ(Context context) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("alarm_");
            AppWidgetKey appWidgetKey = TaskPageAppWidgetActionNew.g;
            sb.append(appWidgetKey);
            String strRelease = StringBuilderCache.release(sb);
            boolean z = AppWidgetKevaHelper.LIZ().getBoolean(strRelease, false);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (!z) {
                    C464550I3m.LIZIZ(context, appWidgetKey);
                    AppWidgetUtils.LIZ.getClass();
                    AppWidgetUtils.LIZ().getClass();
                    C0I3G.LIZIZ(context, appWidgetKey);
                    AppWidgetUtils.LIZ().getClass();
                    C0I3G.LIZ(context, appWidgetKey, true);
                    AppWidgetKevaHelper.LIZ().storeBoolean(strRelease, true);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }

        /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJJI(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            AppWidgetKey appWidgetKey = TaskPageAppWidgetActionNew.g;
            C464550I3m.LIZIZ(context, appWidgetKey);
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZ().getClass();
            C0I3G.LIZIZ(context, appWidgetKey);
            Keva kevaLIZ = AppWidgetKevaHelper.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("alarm_");
            sb.append(appWidgetKey);
            kevaLIZ.erase(StringBuilderCache.release(sb));
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            String uninstallType = appWidgetKey.getValue();
            Intrinsics.checkNotNullParameter(uninstallType, "uninstallType");
            TaskPageAppWidgetHelper.LIZ.storeString("task_page_app_widget_uninstall_type", uninstallType);
            TaskPageAppWidgetHelper.LIZJ(appWidgetKey);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJ(Context context, Bundle bundle) {
            boolean z;
            Intrinsics.checkNotNullParameter(context, "context");
            if (C464520I3j.LIZ) {
                String string = bundle.getString("click_target");
                if (string == null) {
                    string = "";
                }
                if (string.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ALog.i("TaskPageWidgetMobUtils", "clickArea is null or empty.");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clickArea = ");
                sb.append(string);
                sb.append('.');
                ALog.i("TaskPageWidgetMobUtils", StringBuilderCache.release(sb));
                int iHashCode = string.hashCode();
                if (iHashCode != -1826099939) {
                    if (iHashCode != 50323862) {
                        if (iHashCode != 958350250 || !string.equals("task_page_widget_click_background")) {
                            return;
                        }
                        int iLIZ = TaskPageWidgetGuideManage.LIZ();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("type", 3);
                        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, iLIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("widget_bubble_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "mobSmallPopClickEvent", "(II)V", "0");
                        C1117710f5C.LIZIZ("blank_area", String.valueOf(TaskPageWidgetGuideManage.LIZ()));
                        return;
                    }
                    if (!string.equals("task_page_widget_click_big_pop")) {
                        return;
                    }
                    int iLIZ2 = TaskPageWidgetGuideManage.LIZ();
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("type", 1);
                    eventMapBuilderNewBuilder2.appendParam(MiPushMessage.KEY_CONTENT, iLIZ2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("widget_bubble_click", eventMapBuilderNewBuilder2.builder(), "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "mobBackGroundClickEvent", "(II)V", "0");
                    C1117710f5C.LIZIZ("big_pop", String.valueOf(TaskPageWidgetGuideManage.LIZ()));
                    return;
                }
                if (!string.equals("task_page_widget_click_small_pop")) {
                    return;
                }
                int iLIZ3 = TaskPageWidgetGuideManage.LIZ();
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("type", 2);
                eventMapBuilderNewBuilder3.appendParam(MiPushMessage.KEY_CONTENT, iLIZ3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("widget_bubble_click", eventMapBuilderNewBuilder3.builder(), "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "mobBigPopClickEvent", "(II)V", "0");
                C1117710f5C.LIZIZ("small_pop", String.valueOf(TaskPageWidgetGuideManage.LIZ()));
            }
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i2, bundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteAppWidget is called, widgetIds= ");
            sb.append(i2);
            ALog.i("TaskPageAppWidgetActionNew", StringBuilderCache.release(sb));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String str = TaskPageWidgetGuideManage.LIZ;
            C1117710f5C.LIZLLL(jElapsedRealtime - TaskPageWidgetGuideManage.LIZIZ().getLong("enable_app_widget_start_time", SystemClock.elapsedRealtime()));
            TaskPageWidgetGuideManage.LIZIZ().clear();
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            TaskPageAppWidgetActionNew taskPageAppWidgetActionNew = TaskPageAppWidgetActionNew.f;
            TaskPageAppWidgetActionNew.h = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableAppWidget is called, widgetIds= ");
            sb.append(widgetIds);
            ALog.i("TaskPageAppWidgetActionNew", StringBuilderCache.release(sb));
            TaskPageAppWidgetActionNew.j = SystemClock.elapsedRealtime();
            String str = TaskPageWidgetGuideManage.LIZ;
            TaskPageWidgetGuideManage.LIZIZ().storeLong("enable_app_widget_start_time", TaskPageAppWidgetActionNew.j);
            C1117710f5C.LIZ("any", "success");
            LIZ(context);
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x01e1  */
        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJIIIZ(final android.content.Context r28, android.os.Bundle r29, final int[] r30) {
            /*
                Method dump skipped, instructions count: 620
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1117550f4w.LJIIIZ(android.content.Context, android.os.Bundle, int[]):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, android.os.Bundle] */
        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                Keva keva = TaskPageAppWidgetHelper.LIZ;
                callResult.value = TaskPageAppWidgetHelper.LJ(TaskPageAppWidgetActionNew.g);
            }
            TaskPageAppWidgetActionNew.f.LJJIJ((Bundle) callScope.getCallResult().value, "install");
        }
    };
    public static long j = -1;
    public static volatile String n = "";
    public static final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(40));
    public static final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(39));
    public static final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(41));

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return i;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.TASK_PAGE_APP_WIDGET;
    }

    /* JADX WARN: Removed duplicated region for block: B:363:0x0b22 A[PHI: r26
      0x0b22: PHI (r26v11 java.lang.String) = (r26v6 java.lang.String), (r26v12 java.lang.String) binds: [B:362:0x0b20, B:360:0x0b1c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0b28 A[PHI: r26
      0x0b28: PHI (r26v10 java.lang.String) = (r26v6 java.lang.String), (r26v11 java.lang.String) binds: [B:362:0x0b20, B:364:0x0b26] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0b2c A[PHI: r26 r27
      0x0b2c: PHI (r26v7 java.lang.String) = (r26v10 java.lang.String), (r26v11 java.lang.String) binds: [B:366:0x0b2a, B:364:0x0b26] A[DONT_GENERATE, DONT_INLINE]
      0x0b2c: PHI (r27v6 java.lang.String) = (r27v9 java.lang.String), (r27v10 java.lang.String) binds: [B:366:0x0b2a, B:364:0x0b26] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0b32 A[PHI: r26 r27
      0x0b32: PHI (r26v9 java.lang.String) = (r26v7 java.lang.String), (r26v10 java.lang.String) binds: [B:368:0x0b30, B:366:0x0b2a] A[DONT_GENERATE, DONT_INLINE]
      0x0b32: PHI (r27v8 java.lang.String) = (r27v6 java.lang.String), (r27v9 java.lang.String) binds: [B:368:0x0b30, B:366:0x0b2a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0b48 A[PHI: r32
      0x0b48: PHI (r32v11 java.lang.String) = (r32v7 java.lang.String), (r32v12 java.lang.String) binds: [B:375:0x0b46, B:373:0x0b42] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0b4e A[PHI: r32
      0x0b4e: PHI (r32v10 java.lang.String) = (r32v7 java.lang.String), (r32v11 java.lang.String) binds: [B:375:0x0b46, B:377:0x0b4c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0b52 A[PHI: r32 r33
      0x0b52: PHI (r32v8 java.lang.String) = (r32v10 java.lang.String), (r32v11 java.lang.String) binds: [B:379:0x0b50, B:377:0x0b4c] A[DONT_GENERATE, DONT_INLINE]
      0x0b52: PHI (r33v2 java.lang.String) = (r33v4 java.lang.String), (r33v5 java.lang.String) binds: [B:379:0x0b50, B:377:0x0b4c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v88, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v90, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v30, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r4v12, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIJLIJ(final android.content.Context r37, final int[] r38, boolean r39, X.C1117590f50 r40, final java.lang.String r41) {
        /*
            Method dump skipped, instructions count: 3124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.TaskPageAppWidgetActionNew.LJJIJLIJ(android.content.Context, int[], boolean, X.0f50, java.lang.String):void");
    }

    public final String LJJIJL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult();
        return "click_schema_lhft_50576730a";
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        long jLIZIZ = ((C1117620f53) CoinWidgetRefreshOptExp.LIZIZ.getValue()).LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPeriodTime is called, refreshPeriod= ");
        sb.append(jLIZIZ);
        ALog.i("TaskPageAppWidgetActionNew", StringBuilderCache.release(sb));
        return jLIZIZ;
    }

    public static void LJJJI(Context context, int[] iArr) {
        for (int i2 : iArr) {
            C464620I3t.LJ(i2, TaskPageWidgetStyleUtil.LJ(context, i2, g), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[PHI: r3
      0x0028: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:13:0x0026, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC464630I3u> LJIL(com.example.ug.explore.api.widget.AppWidgetKey r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List r1 = super.LJIL(r6, r7)
            X.0etW r0 = r5.c
            if (r0 == 0) goto L19
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L19
            r0 = 0
            r5.c = r0
            return r1
        L19:
            java.lang.String r4 = ""
            if (r7 == 0) goto L25
            java.lang.String r0 = "trigger_enter_from"
            java.lang.String r3 = r7.getString(r0)
            if (r3 != 0) goto L28
        L25:
            r3 = r4
            if (r7 == 0) goto L31
        L28:
            java.lang.String r0 = "event_enter_from"
            java.lang.String r0 = r7.getString(r0)
            if (r0 == 0) goto L31
            r4 = r0
        L31:
            X.0f43 r2 = new X.0f43
            X.0exV r1 = new X.0exV
            r1.<init>()
            com.example.ug.explore.api.widget.AppWidgetKey r0 = com.bytedance.android.ug.expore.widget.TaskPageAppWidgetActionNew.g
            r1.LIZ(r0)
            X.0f52 r0 = new X.0f52
            r0.<init>()
            r1.LIZIZ = r0
            X.0eyA r0 = new X.0eyA
            r0.<init>(r1)
            r2.<init>(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.TaskPageAppWidgetActionNew.LJIL(com.example.ug.explore.api.widget.AppWidgetKey, android.os.Bundle):java.util.List");
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i2, Bundle bundle, Uri uri) {
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        return TaskPageAppWidgetHelper.LJI(uri, "TaskPageAppWidgetActionNew");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, android.widget.RemoteViews] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, android.widget.RemoteViews] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static void LJJIZ(Context context, int[] iArr, C1117590f50 response) {
        ?? remoteViews;
        String strLJIIJJI;
        List<C1117500f4r> listLJII;
        C1117500f4r c1117500f4r;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < length) {
            int i4 = iArr[i3];
            AppWidgetKey widgetKey = g;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = TaskPageWidgetStyleUtil.LIZIZ(context, i4, widgetKey);
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (TaskPageWidgetStyleUtil.LJII()) {
                    remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e4);
                } else if (DeviceUtils.isVivo()) {
                    remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e5);
                } else {
                    remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0077);
                }
                if (!C1117470f4o.LIZIZ(response) || (listLJII = response.LJII()) == null || (c1117500f4r = (C1117500f4r) CollectionsKt___CollectionsKt.getOrNull(listLJII, i2)) == null || (strLJIIJJI = c1117500f4r.LJIIJJI()) == null) {
                    strLJIIJJI = "snssdk2329://router/proxy?_proxy_id_=luckycat_task_page&enter_from=task_page_widget&bdx_launch_mode=remove_same_page";
                }
                TaskPageAppWidgetActionNew taskPageAppWidgetActionNew = f;
                taskPageAppWidgetActionNew.LJJIJL();
                PendingIntent pendingIntentLJIILLIIL = taskPageAppWidgetActionNew.LJIILLIIL(i4, context, widgetKey, strLJIIJJI, "unlogin", "widget", "click_schema_lhft_50576730a", null);
                remoteViews.setViewVisibility(R.id.bc, 8);
                remoteViews.setViewVisibility(R.id.bd, 0);
                remoteViews.setViewVisibility(R.id.be, 8);
                remoteViews.setOnClickPendingIntent(R.id.bd, pendingIntentLJIILLIIL);
                callResult.value = remoteViews;
            }
            C464620I3t.LJ(i4, (RemoteViews) callScope.getCallResult().value, null);
            i3++;
            i2 = 0;
        }
    }

    public static void LJJJ(final Context context, int[] iArr, final C1117590f50 response, final String str) {
        C1117500f4r c1117500f4r;
        final String strLJIIJJI;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < length) {
            final int i4 = iArr[i3];
            final AppWidgetKey widgetKey = g;
            final Function1<RemoteViews, Unit> function1 = new Function1<RemoteViews, Unit>() { // from class: com.bytedance.android.ug.expore.widget.TaskPageAppWidgetActionNew$showPictureStyle$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(RemoteViews remoteViews) {
                    RemoteViews remoteViews2 = remoteViews;
                    if (remoteViews2 != null) {
                        try {
                            C464620I3t.LJ(i4, remoteViews2, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.TaskPageAppWidgetActionNew$showPictureStyle$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("showPictureStyle, ");
                            sb.append(e.getMessage());
                            ALog.e("TaskPageAppWidgetActionNew", StringBuilderCache.release(sb));
                            Keva keva = TaskPageAppWidgetHelper.LIZ;
                            String value = TaskPageAppWidgetActionNew.g.getValue();
                            C1117480f4p c1117480f4pLJI = response.LJI();
                            String str2 = str;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            TaskPageAppWidgetHelper.LJIIZILJ(value, "picture", c1117480f4pLJI, str2, message);
                        }
                    } else {
                        ALog.e("TaskPageAppWidgetActionNew", "showPictureStyle, bitmap is null");
                        Keva keva2 = TaskPageAppWidgetHelper.LIZ;
                        TaskPageAppWidgetHelper.LJIIZILJ(TaskPageAppWidgetActionNew.g.getValue(), "picture", response.LJI(), str, "bitmap is null");
                    }
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
            Intrinsics.checkNotNullParameter(response, "response");
            final RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35eb);
            List<C1117500f4r> listLJII = response.LJII();
            if (listLJII != null && (c1117500f4r = (C1117500f4r) CollectionsKt___CollectionsKt.getOrNull(listLJII, i2)) != null && (strLJIIJJI = c1117500f4r.LJIIJJI()) != null && strLJIIJJI.length() != 0) {
                final String strLIZIZ = c1117500f4r.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                C1111090euW.LIZ(c1117500f4r.LJIIJ(), new Function2<Bitmap, Drawable, Unit>() { // from class: com.bytedance.android.ug.expore.widget.TaskPageWidgetStyleUtil$getPictureStyle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Drawable drawable) {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            try {
                                Keva keva = TaskPageAppWidgetHelper.LIZ;
                                remoteViews.setImageViewBitmap(R.id.no6, TaskPageAppWidgetHelper.LIZLLL("TaskPageAppWidgetActionNew", bitmap2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                                TaskPageAppWidgetActionNew taskPageAppWidgetActionNew = TaskPageAppWidgetActionNew.f;
                                Context context2 = context;
                                AppWidgetKey appWidgetKey = widgetKey;
                                String str2 = strLJIIJJI;
                                String str3 = strLIZIZ;
                                int i5 = i4;
                                taskPageAppWidgetActionNew.LJJIJL();
                                remoteViews.setOnClickPendingIntent(R.id.ixl, taskPageAppWidgetActionNew.LJIILLIIL(i5, context2, appWidgetKey, str2, str3, "widget", "click_schema_lhft_50576730a", null));
                                function1.invoke(remoteViews);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.TaskPageWidgetStyleUtil$getPictureStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                function1.invoke(null);
                            }
                        } else {
                            function1.invoke(null);
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                function1.invoke(null);
            }
            i3++;
            i2 = 0;
        }
    }
}
