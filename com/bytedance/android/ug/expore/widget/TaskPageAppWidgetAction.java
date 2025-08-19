package com.bytedance.android.ug.expore.widget;

import X.AbstractC464540I3l;
import X.C0I43;
import X.C1117590f50;
import X.C1117640f55;
import X.C1117710f5C;
import X.C464620I3t;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetAction;
import com.bytedance.android.ug.expore.widget.experiment.TaskPageWidgetSettings;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideManage;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageAppWidgetAction extends AbstractC464540I3l {
    public static boolean LJ;
    public static boolean LJFF;
    public static long LJI;
    public static final TaskPageAppWidgetAction LIZIZ = new TaskPageAppWidgetAction();
    public static final AppWidgetKey LIZJ = AppWidgetKey.TASK_PAGE_APP_WIDGET;
    public static long LIZLLL = -1;
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(36));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(35));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(37));

    @Override // X.AbstractC464540I3l
    public final AppWidgetKey LIZJ() {
        return LIZJ;
    }

    @Override // X.AbstractC464540I3l
    public final long LIZLLL() {
        long refreshPeriod = TaskPageWidgetSettings.LIZ().getRefreshPeriod();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPeriodTime is called, refreshPeriod= ");
        sb.append(refreshPeriod);
        ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb));
        return refreshPeriod;
    }

    @Override // X.AbstractC464540I3l
    public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        super.LIZIZ(context, bundle, widgetIds);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAppWidget is called, widgetIds= ");
        sb.append(widgetIds);
        ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb));
        LJ = true;
        LIZLLL = SystemClock.elapsedRealtime();
        String str = TaskPageWidgetGuideManage.LIZ;
        TaskPageWidgetGuideManage.LIZIZ().storeLong("enable_app_widget_start_time", LIZLLL);
        C1117710f5C.LIZ("any", "success");
    }

    @Override // X.AbstractC464540I3l
    public final void LIZ(Context context, Bundle bundle, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        super.LIZ(context, bundle, widgetIds);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteAppWidget is called, widgetIds= ");
        sb.append(widgetIds);
        ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb));
        LJ = false;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = TaskPageWidgetGuideManage.LIZ;
        C1117710f5C.LIZLLL(jElapsedRealtime - TaskPageWidgetGuideManage.LIZIZ().getLong("enable_app_widget_start_time", SystemClock.elapsedRealtime()));
        TaskPageWidgetGuideManage.LIZIZ().clear();
    }

    @Override // X.AbstractC464540I3l
    public final void LJFF(final Context context, Bundle bundle, final int[] widgetIds) {
        final String string;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAppWidget is called, widgetIds= ");
        sb.append(widgetIds);
        ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb));
        if (bundle == null || (string = bundle.getString("data_from")) == null) {
            string = "";
        }
        if (!TaskPageWidgetGuideManage.LIZLLL(context)) {
            C1117710f5C.LJFF(string, -101, "task_page_widget", null, 0L, 0L, 56);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("It's not installed widget, don't updateAppWidget, widgetIds= ");
            sb2.append(widgetIds);
            ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb2));
            return;
        }
        if (LJFF) {
            C1117710f5C.LJFF(string, -102, "task_page_widget", null, 0L, 0L, 56);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("It's refreshing, don't updateAppWidget, ");
            sb3.append(widgetIds);
            ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb3));
            return;
        }
        boolean enableUpdateAppWidgetTime = TaskPageWidgetSettings.LIZ().getEnableUpdateAppWidgetTime();
        if (!enableUpdateAppWidgetTime) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("checkUpdateDuration is called, enableUpdateAppWidgetTime= ");
            sb4.append(enableUpdateAppWidgetTime);
            ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb4));
        } else {
            List<String> updateAppWidgetTimeScene = TaskPageWidgetSettings.LIZ().getUpdateAppWidgetTimeScene();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("checkUpdateDuration is called, updateAppWidgetTimeScene = ");
            sb5.append(updateAppWidgetTimeScene);
            sb5.append(", dataFrom = ");
            sb5.append(string);
            ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb5));
            if (updateAppWidgetTimeScene != null && updateAppWidgetTimeScene.contains(string)) {
                ALog.i("TaskPageAppWidgetProvider", "checkUpdateDuration is called, start check update duration.");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis - LJI;
                LJI = jCurrentTimeMillis;
                long updateAppWidgetTime = TaskPageWidgetSettings.LIZ().getUpdateAppWidgetTime();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("checkUpdateDuration is called, duration = ");
                sb6.append(j);
                sb6.append(", updateAppWidgetTime = ");
                sb6.append(updateAppWidgetTime);
                sb6.append('.');
                ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb6));
                if (j > 0 && j < updateAppWidgetTime) {
                    C1117710f5C.LJFF(string, -103, "task_page_widget", null, 0L, 0L, 56);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("It's in duration, don't updateAppWidget, ");
                    sb7.append(widgetIds);
                    ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb7));
                    return;
                }
            } else {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("checkUpdateDuration is called, updateAppWidgetTimeScene is not contains dataFrom = ");
                sb8.append(string);
                ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb8));
            }
        }
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && AccountProxyService.userService().isLogin() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1117710f5C.LJFF(string, -104, "task_page_widget", null, 0L, 0L, 56);
            LJI(context, null, true, widgetIds);
            ALog.i("TaskPageAppWidgetProvider", "checkScenes is called.");
            return;
        }
        LJFF = true;
        if (LJ) {
            LJI(context, null, false, widgetIds);
        }
        LJ = false;
        TaskPageWidgetRefreshApi taskPageWidgetRefreshApi = (TaskPageWidgetRefreshApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(TaskPageWidgetRefreshApi.class);
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        taskPageWidgetRefreshApi.getTaskPageWidgetRefreshResponse(TaskPageAppWidgetHelper.LJII(), TaskPageWidgetGuideManage.LIZ(), "two_multi_two", "", LIZJ.getValue(), false, "", "", "", "", "0").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).timeout(3L, TimeUnit.SECONDS).subscribe(new Observer<C1117640f55<C1117590f50>>() { // from class: X.0f51
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("request api onError ");
                sb9.append(e.getMessage());
                sb9.append('.');
                ALog.e("TaskPageAppWidgetProvider", StringBuilderCache.release(sb9));
                TaskPageAppWidgetAction taskPageAppWidgetAction = TaskPageAppWidgetAction.LIZIZ;
                Context context2 = context;
                int[] iArr = widgetIds;
                taskPageAppWidgetAction.getClass();
                TaskPageAppWidgetAction.LJI(context2, null, false, iArr);
                TaskPageAppWidgetAction.LJFF = false;
                C1117710f5C.LJFF(string, -105, "task_page_widget", null, 0L, 0L, 56);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1117640f55<C1117590f50> c1117640f55) {
                C1117640f55<C1117590f50> response = c1117640f55;
                Intrinsics.checkNotNullParameter(response, "response");
                ALog.i("TaskPageAppWidgetProvider", "request api onNext.");
                if (response.LIZJ()) {
                    ALog.i("TaskPageAppWidgetProvider", "request api isApiSuccess.");
                    TaskPageAppWidgetAction taskPageAppWidgetAction = TaskPageAppWidgetAction.LIZIZ;
                    Context context2 = context;
                    int[] iArr = widgetIds;
                    C1117590f50 c1117590f50LIZ = response.LIZ();
                    taskPageAppWidgetAction.getClass();
                    TaskPageAppWidgetAction.LJI(context2, c1117590f50LIZ, false, iArr);
                    C1117710f5C.LJFF(string, 100, "task_page_widget", null, 0L, 0L, 56);
                } else {
                    ALog.i("TaskPageAppWidgetProvider", "request api isApiFailed.");
                    C1117710f5C.LJFF(string, -106, "task_page_widget", null, 0L, 0L, 56);
                }
                TaskPageAppWidgetAction.LJFF = false;
            }
        });
    }

    public static void LJI(Context context, C1117590f50 c1117590f50, boolean z, int[] iArr) {
        String strLJIIJJI;
        int iIntValue;
        String strLJ;
        int i;
        Integer numLJFF;
        String str = TaskPageWidgetGuideManage.LIZ;
        if (c1117590f50 == null || (strLJIIJJI = c1117590f50.LJIIJJI()) == null) {
            strLJIIJJI = "";
        }
        TaskPageWidgetGuideManage.LJ(strLJIIJJI);
        if (c1117590f50 != null && (numLJFF = c1117590f50.LJFF()) != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 5;
        }
        if (z) {
            iIntValue = 6;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentBubbleType = ");
        sb.append(iIntValue);
        ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb));
        AFLambdaS323S0000000_25 mobAction = AFLambdaS323S0000000_25.get$arr$(38);
        Intrinsics.checkNotNullParameter(mobAction, "mobAction");
        if (TaskPageWidgetGuideManage.LIZ() != iIntValue) {
            TaskPageWidgetGuideManage.LIZIZ = iIntValue;
            TaskPageWidgetGuideManage.LIZIZ().storeInt("dylite_task_page_widget_bubble_style", iIntValue);
            mobAction.invoke();
        }
        for (int i2 : iArr) {
            ALog.i("TaskPageAppWidgetProvider", "refresh task page widget view.");
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d007e);
            remoteViews.setImageViewBitmap(R.id.h__res_0x7f0a017e, BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f08015f));
            if (c1117590f50 == null || (strLJ = c1117590f50.LJ()) == null) {
                LIZIZ.getClass();
                strLJ = (String) LJII.getValue();
            }
            Map<AppWidgetKey, TaskPageAppWidgetAction> map = C0I43.LIZ;
            LIZIZ.getClass();
            AppWidgetKey appWidgetKey = LIZJ;
            remoteViews.setOnClickPendingIntent(R.id.h__res_0x7f0a017e, C0I43.LIZIZ(context, appWidgetKey, i2, strLJ, "task_page_widget_click_background"));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("task_page_widget_background schema=");
            Lazy lazy = LJII;
            sb2.append((String) lazy.getValue());
            sb2.append('.');
            ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("refreshBigPopViews is called, response = ");
            sb3.append(c1117590f50);
            ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb3));
            if (z) {
                String str2 = (String) LJIIIIZZ.getValue();
                remoteViews.setOnClickPendingIntent(R.id.c__res_0x7f0a009c, C0I43.LIZIZ(context, appWidgetKey, i2, str2, "task_page_widget_click_big_pop"));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ll_big_pop_container schema=");
                sb4.append(str2);
                sb4.append('.');
                ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb4));
                remoteViews.setViewVisibility(R.id._1_res_0x7f0a0018, 8);
                remoteViews.setViewVisibility(R.id._2_res_0x7f0a0019, 0);
                remoteViews.setViewVisibility(R.id._3_res_0x7f0a001a, 8);
                remoteViews.setTextViewTextSize(R.id._2_res_0x7f0a0019, 1, 11.0f);
                remoteViews.setTextViewText(R.id._2_res_0x7f0a0019, "去看视频");
                ALog.i("TaskPageAppWidgetProvider", "basicBigPopView is called.");
            } else if (c1117590f50 == null) {
                Lazy lazy2 = LJIIIIZZ;
                remoteViews.setOnClickPendingIntent(R.id.c__res_0x7f0a009c, C0I43.LIZIZ(context, appWidgetKey, i2, (String) lazy2.getValue(), "task_page_widget_click_big_pop"));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("ll_big_pop_container schema=");
                sb5.append((String) lazy2.getValue());
                sb5.append('.');
                ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb5));
                remoteViews.setViewVisibility(R.id._1_res_0x7f0a0018, 8);
                remoteViews.setViewVisibility(R.id._2_res_0x7f0a0019, 0);
                remoteViews.setViewVisibility(R.id._3_res_0x7f0a001a, 0);
                remoteViews.setTextViewTextSize(R.id._2_res_0x7f0a0019, 1, 11.0f);
                remoteViews.setTextViewText(R.id._2_res_0x7f0a0019, "去看视频");
                remoteViews.setTextViewTextSize(R.id._3_res_0x7f0a001a, 1, 14.0f);
                remoteViews.setTextViewText(R.id._3_res_0x7f0a001a, "赚金币");
                ALog.i("TaskPageAppWidgetProvider", "defaultBigPopView is called.");
            } else {
                String strLIZ = c1117590f50.LIZ();
                String strLIZIZ = c1117590f50.LIZIZ();
                String strLIZJ = c1117590f50.LIZJ();
                if (strLIZ != null && strLIZ.length() != 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append('+');
                    sb6.append(strLIZ);
                    String strRelease = StringBuilderCache.release(sb6);
                    remoteViews.setViewVisibility(R.id._1_res_0x7f0a0018, 0);
                    remoteViews.setTextViewText(R.id._2_res_0x7f0a0019, strRelease);
                    remoteViews.setTextViewTextSize(R.id._2_res_0x7f0a0019, 1, 13.0f);
                } else if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    remoteViews.setViewVisibility(R.id._1_res_0x7f0a0018, 8);
                    remoteViews.setViewVisibility(R.id._2_res_0x7f0a0019, 0);
                    remoteViews.setTextViewTextSize(R.id._2_res_0x7f0a0019, 1, 11.0f);
                    remoteViews.setTextViewText(R.id._2_res_0x7f0a0019, strLIZIZ);
                } else {
                    remoteViews.setViewVisibility(R.id._1_res_0x7f0a0018, 8);
                    remoteViews.setViewVisibility(R.id._2_res_0x7f0a0019, 0);
                    remoteViews.setTextViewTextSize(R.id._2_res_0x7f0a0019, 1, 11.0f);
                    remoteViews.setTextViewText(R.id._2_res_0x7f0a0019, "去看视频");
                }
                if (strLIZJ != null && strLIZJ.length() != 0 && !Intrinsics.areEqual(strLIZJ, "赚金币")) {
                    remoteViews.setViewVisibility(R.id._3_res_0x7f0a001a, 0);
                    remoteViews.setTextViewTextSize(R.id._3_res_0x7f0a001a, 1, 11.0f);
                    remoteViews.setTextViewText(R.id._3_res_0x7f0a001a, strLIZJ);
                } else {
                    remoteViews.setViewVisibility(R.id._3_res_0x7f0a001a, 0);
                    remoteViews.setTextViewTextSize(R.id._3_res_0x7f0a001a, 1, 14.0f);
                    remoteViews.setTextViewText(R.id._3_res_0x7f0a001a, "赚金币");
                }
                String strLIZLLL = c1117590f50.LIZLLL();
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    remoteViews.setOnClickPendingIntent(R.id.c__res_0x7f0a009c, C0I43.LIZIZ(context, appWidgetKey, i2, strLIZLLL, "task_page_widget_click_big_pop"));
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("ll_big_pop_container schema=");
                    sb7.append(strLIZLLL);
                    sb7.append('.');
                    ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb7));
                } else {
                    String str3 = (String) LJIIIIZZ.getValue();
                    remoteViews.setOnClickPendingIntent(R.id.c__res_0x7f0a009c, C0I43.LIZIZ(context, appWidgetKey, i2, str3, "task_page_widget_click_big_pop"));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("ll_big_pop_container schema=");
                    sb8.append(str3);
                    sb8.append('.');
                    ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb8));
                }
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("refreshSmallPopViews is called, response = ");
            sb9.append(c1117590f50);
            ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb9));
            if (z) {
                remoteViews.setOnClickPendingIntent(R.id.da, C0I43.LIZIZ(context, appWidgetKey, i2, (String) lazy.getValue(), "task_page_widget_click_small_pop"));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("ll_small_pop_container schema=");
                sb10.append((String) lazy.getValue());
                sb10.append('.');
                ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb10));
                remoteViews.setViewVisibility(R.id.hg, 0);
                remoteViews.setViewVisibility(R.id.hh, 8);
                remoteViews.setTextViewTextSize(R.id.hg, 1, 11.0f);
                remoteViews.setTextViewText(R.id.hg, "打开App");
                ALog.i("TaskPageAppWidgetProvider", "basicSmallPopView is called.");
            } else if (c1117590f50 == null) {
                Lazy lazy3 = LJIIIZ;
                remoteViews.setOnClickPendingIntent(R.id.da, C0I43.LIZIZ(context, appWidgetKey, i2, (String) lazy3.getValue(), "task_page_widget_click_small_pop"));
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("ll_small_pop_container schema=");
                sb11.append((String) lazy3.getValue());
                sb11.append('.');
                ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb11));
                remoteViews.setViewVisibility(R.id.hg, 0);
                remoteViews.setViewVisibility(R.id.hh, 0);
                remoteViews.setTextViewTextSize(R.id.hg, 1, 10.0f);
                remoteViews.setTextViewText(R.id.hg, "点击查看");
                remoteViews.setTextViewTextSize(R.id.hh, 1, 10.0f);
                remoteViews.setTextViewText(R.id.hh, "现金收益");
                ALog.i("TaskPageAppWidgetProvider", "defaultSmallPopView is called.");
            } else {
                String strLJIIL = c1117590f50.LJIIL();
                String strLJIIIIZZ = c1117590f50.LJIIIIZZ();
                if (strLJIIL != null && strLJIIL.length() != 0) {
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append(strLJIIL);
                    sb12.append((char) 20803);
                    String strRelease2 = StringBuilderCache.release(sb12);
                    SpannableString spannableString = new SpannableString(strRelease2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.sp2px(context, 13.0f)), 0, strLJIIL.length(), 33);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.sp2px(context, 10.0f)), strLJIIL.length(), strRelease2.length(), 33);
                    i = 0;
                    remoteViews.setViewVisibility(R.id.hg, 0);
                    remoteViews.setTextViewText(R.id.hg, spannableString);
                } else {
                    remoteViews.setViewVisibility(R.id.hg, 0);
                    remoteViews.setTextViewTextSize(R.id.hg, 1, 10.0f);
                    remoteViews.setTextViewText(R.id.hg, "点击查看");
                    i = 0;
                }
                if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
                    remoteViews.setViewVisibility(R.id.hh, i);
                    remoteViews.setTextViewTextSize(R.id.hh, 1, 10.0f);
                    remoteViews.setTextViewText(R.id.hh, strLJIIIIZZ);
                } else {
                    remoteViews.setViewVisibility(R.id.hh, i);
                    remoteViews.setTextViewTextSize(R.id.hh, 1, 10.0f);
                    remoteViews.setTextViewText(R.id.hh, "现金收益");
                }
                String strLJIIIZ = c1117590f50.LJIIIZ();
                if (strLJIIIZ == null) {
                    strLJIIIZ = (String) LJIIIZ.getValue();
                }
                remoteViews.setOnClickPendingIntent(R.id.da, C0I43.LIZIZ(context, appWidgetKey, i2, strLJIIIZ, "task_page_widget_click_small_pop"));
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append("ll_small_pop_container schema=");
                sb13.append(strLJIIIZ);
                sb13.append('.');
                ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb13));
            }
            C464620I3t.LJ(i2, remoteViews, null);
        }
    }
}
