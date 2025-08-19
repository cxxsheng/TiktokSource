package com.bytedance.android.ug.expore.widget.incentive;

import X.C1111090euW;
import X.C1117480f4p;
import X.C1117500f4r;
import X.C1117510f4s;
import X.C1117590f50;
import X.C1117620f53;
import X.C1117640f55;
import X.C1117710f5C;
import X.C398180Fcb;
import X.C464620I3t;
import X.InterfaceC464590I3q;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.TaskPageWidgetRefreshApi;
import com.bytedance.android.ug.expore.widget.experiment.TaskPageWidgetSettings;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideManage;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageApp41WidgetAction;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.experiment.CoinWidgetRefreshOptExp;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.ALambdaS7S2101000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageApp41WidgetAction extends BaseDesktopWidgetAction {
    public static long h;
    public static volatile boolean i;
    public static final TaskPageApp41WidgetAction f = new TaskPageApp41WidgetAction();
    public static final AppWidgetKey g = AppWidgetKey.TASK_PAGE_APP_WIDGET_41;
    public static final C1117510f4s j = new C398180Fcb() { // from class: X.0f4s
        {
            TaskPageApp41WidgetAction taskPageApp41WidgetAction = TaskPageApp41WidgetAction.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJJI(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            AppWidgetKey appWidgetKey = TaskPageApp41WidgetAction.g;
            TaskPageAppWidgetHelper.LIZIZ(context, appWidgetKey);
            String uninstallType = appWidgetKey.getValue();
            Intrinsics.checkNotNullParameter(uninstallType, "uninstallType");
            TaskPageAppWidgetHelper.LIZ.storeString("task_page_app_widget_uninstall_type", uninstallType);
            TaskPageAppWidgetHelper.LIZJ(appWidgetKey);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i2, bundle);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZ(context, widgetIds);
            TaskPageApp41WidgetAction taskPageApp41WidgetAction = TaskPageApp41WidgetAction.f;
            TaskPageApp41WidgetAction.i = true;
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            TaskPageAppWidgetHelper.LJIJI(context, TaskPageApp41WidgetAction.g);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZJ(context, widgetIds);
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            TaskPageAppWidgetHelper.LJIJI(context, TaskPageApp41WidgetAction.g);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            Bundle bundle2 = new Bundle();
            bundle2.putString("pop_type", "none_guide");
            bundle2.putString("guide_mid_type", "add_pop");
            String str = TaskPageAppWidgetHelper.LIZIZ;
            if (str == null) {
                str = "";
            }
            bundle2.putString("enter_from", str);
            bundle2.putString("scene_name", "ug_incentive");
            TaskPageApp41WidgetAction.f.LJJIJ(bundle2, "install");
        }
    };

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return j;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.TASK_PAGE_APP_WIDGET_41;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        long jLIZIZ = ((C1117620f53) CoinWidgetRefreshOptExp.LIZIZ.getValue()).LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPeriodTime is called, refreshPeriod= ");
        sb.append(jLIZIZ);
        ALog.i("TaskPageApp41WidgetAction", StringBuilderCache.release(sb));
        return jLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014 A[PHI: r3
      0x0014: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:7:0x0012, B:5:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC464630I3u> LJIL(final com.example.ug.explore.api.widget.AppWidgetKey r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r4 = ""
            if (r7 == 0) goto L11
            java.lang.String r0 = "trigger_enter_from"
            java.lang.String r3 = r7.getString(r0)
            if (r3 != 0) goto L14
        L11:
            r3 = r4
            if (r7 == 0) goto L1d
        L14:
            java.lang.String r0 = "event_enter_from"
            java.lang.String r0 = r7.getString(r0)
            if (r0 == 0) goto L1d
            r4 = r0
        L1d:
            X.0f43 r2 = new X.0f43
            X.0exV r1 = new X.0exV
            r1.<init>()
            r1.LIZ(r6)
            X.0f4v r0 = new X.0f4v
            r0.<init>()
            r1.LIZIZ = r0
            X.0eyA r0 = new X.0eyA
            r0.<init>(r1)
            r2.<init>(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.incentive.TaskPageApp41WidgetAction.LJIL(com.example.ug.explore.api.widget.AppWidgetKey, android.os.Bundle):java.util.List");
    }

    public final void LJJJ(int i2, Context context) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35dc);
        remoteViews.setOnClickPendingIntent(R.id.r5__res_0x7f0a77b2, LJIILLIIL(i2, context, g, "snssdk2329://feed?from_widget=task_page_widget", "feed_default", "widget", "click_schema_lhft_47628551a", null));
        C464620I3t.LJ(i2, remoteViews, null);
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i2, Bundle bundle, Uri uri) {
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        return TaskPageAppWidgetHelper.LJI(uri, "TaskPageApp41WidgetAction");
    }

    public final void LJJIZ(final Context context, final int i2, final C1117590f50 c1117590f50, final String str) {
        final C1117500f4r c1117500f4r;
        List<C1117500f4r> listLJII = c1117590f50.LJII();
        if (listLJII != null && (c1117500f4r = (C1117500f4r) CollectionsKt___CollectionsKt.getOrNull(listLJII, 0)) != null) {
            final String strLJIIJJI = c1117500f4r.LJIIJJI();
            String strLJIIJ = c1117500f4r.LJIIJ();
            if (strLJIIJJI != null && strLJIIJJI.length() != 0 && strLJIIJ != null && strLJIIJ.length() != 0) {
                C1111090euW.LIZ(strLJIIJ, new ALambdaS601S0200000_25(context, (Context) new Function1<RemoteViews, Unit>() { // from class: com.bytedance.android.ug.expore.widget.incentive.TaskPageApp41WidgetAction$showPictureStyle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RemoteViews remoteViews) {
                        RemoteViews remoteViews2 = remoteViews;
                        String str2 = "";
                        if (remoteViews2 != null) {
                            try {
                                TaskPageApp41WidgetAction taskPageApp41WidgetAction = TaskPageApp41WidgetAction.f;
                                Context context2 = context;
                                AppWidgetKey appWidgetKey = TaskPageApp41WidgetAction.g;
                                String str3 = strLJIIJJI;
                                String strLIZIZ = c1117500f4r.LIZIZ();
                                if (strLIZIZ == null) {
                                    strLIZIZ = "";
                                }
                                remoteViews2.setOnClickPendingIntent(R.id.it2, taskPageApp41WidgetAction.LJIILLIIL(i2, context2, appWidgetKey, str3, strLIZIZ, "widget", "click_schema_lhft_47628551a", null));
                                C464620I3t.LJ(i2, remoteViews2, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageApp41WidgetAction$showPictureStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("showPictureStyle, errMsg=");
                                sb.append(e.getMessage());
                                ALog.e("TaskPageApp41WidgetAction", StringBuilderCache.release(sb));
                                Keva keva = TaskPageAppWidgetHelper.LIZ;
                                String value = TaskPageApp41WidgetAction.g.getValue();
                                C1117480f4p c1117480f4pLJI = c1117590f50.LJI();
                                String str4 = str;
                                String message = e.getMessage();
                                if (message != null) {
                                    str2 = message;
                                }
                                TaskPageAppWidgetHelper.LJIIZILJ(value, "picture", c1117480f4pLJI, str4, str2);
                            }
                        } else {
                            ALog.e("TaskPageApp41WidgetAction", "showPictureStyle, bitmap is null");
                            Keva keva2 = TaskPageAppWidgetHelper.LIZ;
                            TaskPageAppWidgetHelper.LJIIZILJ(TaskPageApp41WidgetAction.g.getValue(), "picture", c1117590f50.LJI(), str, "bitmap is null");
                        }
                        return Unit.INSTANCE;
                    }
                }, (Function1<? super RemoteViews, Unit>) 1));
                return;
            }
        }
        getClass();
        LJJIJLIJ(context, i2, null, null, null, null, null, null);
        ALog.e("TaskPageApp41WidgetAction", "showPictureStyle, imgUrl or jumpUrl is null");
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(final Context context, final AppWidgetKey key, final int i2, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        if (key != AppWidgetKey.TASK_PAGE_APP_WIDGET_41) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key = ");
            sb.append(key);
            sb.append(",is not 41 widget,return");
            ALog.i("TaskPageApp41WidgetAction", StringBuilderCache.release(sb));
            return null;
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        if (!InstallStatusUtil.LJIIIIZZ(key)) {
            ALog.i("TaskPageApp41WidgetAction", "widget not installed,return");
            return null;
        }
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        String strLJIIJJI = TaskPageAppWidgetHelper.LJIIJJI(key);
        if (bundle == null || (string = bundle.getString("data_from")) == null) {
            string = "onSystem";
        }
        if (TaskPageAppWidgetHelper.LIZ()) {
            LJJIJL(context, i2, true, null, string);
            C1117710f5C.LJFF(string, -104, key.getValue(), null, 0L, 0L, 56);
            ALog.i("TaskPageApp41WidgetAction", "is in basic scene,return");
            return null;
        }
        if (!TaskPageWidgetSettings.LIZ().getEnableUpdateAppWidgetTime()) {
            ALog.i("TaskPageApp41WidgetAction", "checkUpdateDuration is called, enableUpdateAppWidgetTime=false");
        } else {
            List<String> updateAppWidgetTimeScene = TaskPageWidgetSettings.LIZ().getUpdateAppWidgetTimeScene();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkUpdateDuration is called, updateAppWidgetTimeScene = ");
            sb2.append(updateAppWidgetTimeScene);
            sb2.append(", dataFrom = ");
            sb2.append(string);
            ALog.i("TaskPageApp41WidgetAction", StringBuilderCache.release(sb2));
            if (updateAppWidgetTimeScene != null && updateAppWidgetTimeScene.contains(string)) {
                ALog.i("TaskPageApp41WidgetAction", "checkUpdateDuration is called, start check update duration.");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = jCurrentTimeMillis - h;
                h = jCurrentTimeMillis;
                long updateAppWidgetTime = TaskPageWidgetSettings.LIZ().getUpdateAppWidgetTime();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("checkUpdateDuration is called, duration = ");
                sb3.append(j2);
                sb3.append(", updateAppWidgetTime = ");
                sb3.append(updateAppWidgetTime);
                sb3.append('.');
                ALog.i("TaskPageApp41WidgetAction", StringBuilderCache.release(sb3));
                if (j2 > 0 && j2 < updateAppWidgetTime) {
                    C1117710f5C.LJFF(string, -103, key.getValue(), null, 0L, 0L, 56);
                    ALog.i("TaskPageApp41WidgetAction", "is in interval,return");
                    return null;
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("checkUpdateDuration is called, updateAppWidgetTimeScene is not contains dataFrom = ");
                sb4.append(string);
                ALog.i("TaskPageApp41WidgetAction", StringBuilderCache.release(sb4));
            }
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        final String str = string;
        ((TaskPageWidgetRefreshApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(TaskPageWidgetRefreshApi.class)).getTaskPageWidgetRefreshResponse(TaskPageAppWidgetHelper.LJII(), TaskPageWidgetGuideManage.LIZ(), "four_multi_one", strLJIIJJI, key.getValue(), i, string, TaskPageAppWidgetHelper.LJIIIIZZ(key), TaskPageAppWidgetHelper.LJIIJ(key), TaskPageAppWidgetHelper.LJIIIZ(key), TaskPageAppWidgetHelper.LJFF(key)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1117640f55<C1117590f50>>() { // from class: X.0f4z
            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                TaskPageApp41WidgetAction taskPageApp41WidgetAction = TaskPageApp41WidgetAction.f;
                TaskPageApp41WidgetAction.i = false;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                TaskPageApp41WidgetAction taskPageApp41WidgetAction = TaskPageApp41WidgetAction.f;
                TaskPageApp41WidgetAction.i = false;
                String str2 = str;
                String value = key.getValue();
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C1117710f5C.LJFF(str2, -105, value, message, 0L, 0L, 48);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("request api onError ");
                sb5.append(e.getMessage());
                sb5.append('.');
                ALog.e("TaskPageApp41WidgetAction", StringBuilderCache.release(sb5));
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1117640f55<C1117590f50> c1117640f55) {
                C1117640f55<C1117590f50> response = c1117640f55;
                Intrinsics.checkNotNullParameter(response, "response");
                TaskPageApp41WidgetAction taskPageApp41WidgetAction = TaskPageApp41WidgetAction.f;
                TaskPageApp41WidgetAction.i = false;
                if (response.LIZJ()) {
                    TaskPageApp41WidgetAction.f.LJJIJL(context, i2, false, response.LIZ(), str);
                    C1117710f5C.LJFF(str, 100, key.getValue(), null, 0L, System.currentTimeMillis() - jCurrentTimeMillis2, 24);
                    ALog.i("TaskPageApp41WidgetAction", "request api isApiSuccess.");
                    return;
                }
                TaskPageApp41WidgetAction.f.LJJIJL(context, i2, true, null, str);
                String str2 = str;
                String value = key.getValue();
                String strLIZIZ = response.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                C1117710f5C.LJFF(str2, -106, value, strLIZIZ, 0L, 0L, 48);
                ALog.i("TaskPageApp41WidgetAction", "request api isApiFailed.");
            }
        });
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea A[PHI: r12
      0x00ea: PHI (r12v5 java.lang.String) = (r12v1 java.lang.String), (r12v6 java.lang.String) binds: [B:37:0x00e8, B:35:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f0 A[PHI: r12
      0x00f0: PHI (r12v4 java.lang.String) = (r12v1 java.lang.String), (r12v5 java.lang.String) binds: [B:37:0x00e8, B:39:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f3 A[PHI: r12 r13
      0x00f3: PHI (r12v2 java.lang.String) = (r12v4 java.lang.String), (r12v5 java.lang.String) binds: [B:41:0x00f1, B:39:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f3: PHI (r13v1 java.lang.String) = (r13v3 java.lang.String), (r13v4 java.lang.String) binds: [B:41:0x00f1, B:39:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c A[PHI: r18
      0x010c: PHI (r18v5 java.lang.String) = (r18v1 java.lang.String), (r18v6 java.lang.String) binds: [B:50:0x010a, B:48:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0122 A[PHI: r18
      0x0122: PHI (r18v2 java.lang.String) = (r18v1 java.lang.String), (r18v5 java.lang.String) binds: [B:50:0x010a, B:52:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(android.content.Context r31, int r32, boolean r33, X.C1117590f50 r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.incentive.TaskPageApp41WidgetAction.LJJIJL(android.content.Context, int, boolean, X.0f50, java.lang.String):void");
    }

    public static void LJJIJLIJ(Context context, int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        boolean z;
        boolean z2;
        boolean z3;
        ALambdaS7S2101000_25 aLambdaS7S2101000_25 = new ALambdaS7S2101000_25(str, str6, context, i2, 0);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35dd);
        remoteViews.setViewVisibility(R.id.dh, 8);
        if (str5 != null && str5.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            remoteViews.setTextViewText(R.id.cc__res_0x7f0a13c2, "去赚钱");
        } else {
            remoteViews.setTextViewText(R.id.cc__res_0x7f0a13c2, str5);
        }
        if (str3 != null && str3.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            remoteViews.setTextViewText(R.id.i9, "做任务赚钱");
        } else {
            remoteViews.setTextViewText(R.id.i9, str3);
        }
        if (str4 != null && str4.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            remoteViews.setTextViewText(R.id.jb, "红包福利 速来领取");
        } else {
            remoteViews.setTextViewText(R.id.jb, str4);
        }
        if (str2 != null && str2.length() != 0) {
            C1111090euW.LIZ(str2, new ALambdaS584S0200000_8(remoteViews, (RemoteViews) aLambdaS7S2101000_25, (Function1<? super RemoteViews, Unit>) 11));
        } else {
            remoteViews.setImageViewResource(R.id.cc, R.drawable.__res_0x7f085cfe);
            aLambdaS7S2101000_25.invoke(remoteViews);
        }
    }
}
