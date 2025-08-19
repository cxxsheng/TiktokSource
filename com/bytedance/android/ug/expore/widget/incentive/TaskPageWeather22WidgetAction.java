package com.bytedance.android.ug.expore.widget.incentive;

import X.AbstractC464630I3u;
import X.C1111090euW;
import X.C1112940exV;
import X.C1113350eyA;
import X.C1117000f43;
import X.C1117730f5E;
import X.C1117740f5F;
import X.C1117750f5G;
import X.C398180Fcb;
import X.C464620I3t;
import X.InterfaceC1117050f48;
import X.InterfaceC464590I3q;
import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageWeather22WidgetAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S0001000_8;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageWeather22WidgetAction extends BaseDesktopWidgetAction {
    public static final TaskPageWeather22WidgetAction f = new TaskPageWeather22WidgetAction();
    public static final AppWidgetKey g = AppWidgetKey.TASK_PAGE_WEATHER_WIDGET_22;
    public static final Keva h;
    public static volatile boolean i;
    public static volatile boolean j;
    public static long k;
    public static volatile long l;

    /* renamed from: m, reason: collision with root package name */
    public static final C1117740f5F f7307m;

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return f7307m;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.TASK_PAGE_WEATHER_WIDGET_22;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0f5F] */
    static {
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        h = keva;
        l = -1L;
        f7307m = new C398180Fcb() { // from class: X.0f5F
            {
                TaskPageWeather22WidgetAction taskPageWeather22WidgetAction = TaskPageWeather22WidgetAction.f;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJJI(Context context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                Keva keva2 = TaskPageAppWidgetHelper.LIZ;
                TaskPageAppWidgetHelper.LIZJ(TaskPageWeather22WidgetAction.g);
                TaskPageWeather22WidgetAction.f.getClass();
                Keva keva3 = TaskPageWeather22WidgetAction.h;
                keva3.erase("weather_widget_city_location");
                keva3.erase("weather_widget_distinct_location");
                keva3.erase("weather_widget_style");
                keva3.erase("weather_widget_location");
                keva3.erase("weather_widget_cur_condition");
                keva3.erase("weather_widget_bg_url");
                keva3.erase("weather_widget_temperature_range");
                keva3.erase("weather_widget_cur_temperature");
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                Keva keva2 = TaskPageAppWidgetHelper.LIZ;
                TaskPageWeather22WidgetAction.f.LJJIJ(TaskPageAppWidgetHelper.LJ(TaskPageWeather22WidgetAction.g), "install");
            }
        };
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        final String string;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle == null || (string = bundle.getString("event_enter_from")) == null) {
            string = "";
        }
        C1112940exV c1112940exV = new C1112940exV();
        c1112940exV.LIZ(key);
        c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f2J
            @Override // X.InterfaceC1117050f48
            public final void LIZ(Bundle bundle2) {
                TaskPageWeather22WidgetAction.f.LJJIJIIJI("click", "add_pop", "close", string, "ug_incentive", "half_screen");
            }

            @Override // X.InterfaceC1117050f48
            public final void LIZIZ(Bundle bundle2) {
                TaskPageWeather22WidgetAction.f.LJJIJIIJI("show", "add_pop", "", string, "ug_incentive", "half_screen");
            }

            @Override // X.InterfaceC1117050f48
            public final void LIZJ(Bundle bundle2) {
                TaskPageWeather22WidgetAction.f.LJJIJIIJI("click", "add_pop", "confirm", string, "ug_incentive", "half_screen");
            }
        };
        return CollectionsKt__CollectionsJVMKt.listOf(new C1117000f43(new C1113350eyA(c1112940exV)));
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i2, Bundle bundle, Uri uri) {
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        return TaskPageAppWidgetHelper.LJI(uri, "TaskPageWeather22WidgetAction");
    }

    public final void LJJIJLIJ(final int i2, Context context, final String str) {
        Function1<RemoteViews, Unit> function1 = new Function1<RemoteViews, Unit>() { // from class: com.bytedance.android.ug.expore.widget.incentive.TaskPageWeather22WidgetAction$showDefaultStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RemoteViews remoteViews) {
                RemoteViews remoteViews2 = remoteViews;
                if (remoteViews2 != null) {
                    try {
                        C464620I3t.LJ(i2, remoteViews2, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageWeather22WidgetAction$showDefaultStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showDefaultStyle, errMsg=");
                        sb.append(e.getMessage());
                        ALog.e("TaskPageWeather22WidgetAction", StringBuilderCache.release(sb));
                    }
                    boolean zIsLogin = AccountProxyService.userService().isLogin();
                    Keva keva = TaskPageAppWidgetHelper.LIZ;
                    TaskPageAppWidgetHelper.LJIILJJIL("default", "default", "default", str, TaskPageWeather22WidgetAction.g.getValue(), zIsLogin, "0", "0", "", "");
                }
                return Unit.INSTANCE;
            }
        };
        Keva keva = h;
        String string = keva.getString("weather_widget_location", "");
        int i3 = keva.getInt("weather_widget_cur_temperature", 0);
        String string2 = keva.getString("weather_widget_temperature_range", "");
        String string3 = keva.getString("weather_widget_cur_condition", "");
        String string4 = keva.getString("weather_widget_bg_url", "");
        Intrinsics.checkNotNull(string);
        if (string.length() != 0) {
            Intrinsics.checkNotNull(string2);
            if (string2.length() != 0) {
                Intrinsics.checkNotNull(string3);
                if (string3.length() != 0) {
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35df);
                    remoteViews.setTextViewText(R.id._3lb_res_0x7f0ac026, string);
                    remoteViews.setTextViewText(R.id._3le_res_0x7f0ac029, String.valueOf(i3));
                    remoteViews.setTextViewText(R.id._3k__res_0x7f0ac024, string3);
                    remoteViews.setTextViewText(R.id._3d1_res_0x7f0abef9, string2);
                    remoteViews.setViewVisibility(R.id.iv0, 8);
                    remoteViews.setOnClickPendingIntent(R.id.i9h, LJIILLIIL(i2, context, g, "snssdk2329://feed?from_widget=lite_coin_weather_widget_22", "feed_default", "widget", "click_schema_lhft_49119330a", null));
                    C1111090euW.LIZ(string4, new ALambdaS584S0200000_8(remoteViews, (RemoteViews) function1, (Function1<? super RemoteViews, Unit>) 14));
                    return;
                }
            }
        }
        function1.invoke(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0165  */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.RemoteViews LJIJJ(final android.content.Context r37, final com.example.ug.explore.api.widget.AppWidgetKey r38, final int r39, android.os.Bundle r40) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.incentive.TaskPageWeather22WidgetAction.LJIJJ(android.content.Context, com.example.ug.explore.api.widget.AppWidgetKey, int, android.os.Bundle):android.widget.RemoteViews");
    }

    public static void LJJIJL(Context context, int i2, C1117730f5E c1117730f5E, String str, int i3, String str2, String str3, PendingIntent pendingIntent, int i4) {
        RemoteViews remoteViews;
        Integer numLIZ;
        int iIntValue;
        String strLIZIZ;
        ALambdaS23S0001000_8 aLambdaS23S0001000_8 = new ALambdaS23S0001000_8(i2, 2);
        if (!Intrinsics.areEqual(c1117730f5E.LIZ(), Boolean.TRUE) && i4 != 0) {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e0);
        } else {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35df);
        }
        String strLIZIZ2 = c1117730f5E.LIZIZ();
        String str4 = "";
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        remoteViews.setTextViewText(R.id._3lb_res_0x7f0ac026, str3);
        remoteViews.setTextViewText(R.id._3le_res_0x7f0ac029, String.valueOf(i3));
        remoteViews.setTextViewText(R.id._3k__res_0x7f0ac024, str);
        remoteViews.setTextViewText(R.id._3d1_res_0x7f0abef9, str2);
        C1117750f5G c1117750f5GLJFF = c1117730f5E.LJFF();
        if (c1117750f5GLJFF != null) {
            numLIZ = c1117750f5GLJFF.LIZ();
        } else {
            numLIZ = null;
        }
        Integer numLJIIIIZZ = c1117730f5E.LJIIIIZZ();
        if (numLJIIIIZZ != null) {
            iIntValue = numLJIIIIZZ.intValue();
        } else {
            iIntValue = -1;
        }
        if (!i && !j && i4 != 0) {
            if (iIntValue == 0 && numLIZ != null && numLIZ.intValue() > 0) {
                remoteViews.setViewVisibility(R.id.pqd, 0);
                remoteViews.setTextViewText(R.id._26s_res_0x7f0abd35, numLIZ.toString());
                remoteViews.setViewVisibility(R.id._26y_res_0x7f0abd3b, 8);
                if (i4 == 2) {
                    remoteViews.setViewVisibility(R.id.m39, 0);
                } else {
                    remoteViews.setViewVisibility(R.id.m39, 8);
                }
            } else {
                remoteViews.setViewVisibility(R.id.pqd, 8);
                remoteViews.setViewVisibility(R.id._26y_res_0x7f0abd3b, 0);
                C1117750f5G c1117750f5GLJFF2 = c1117730f5E.LJFF();
                if (c1117750f5GLJFF2 != null && (strLIZIZ = c1117750f5GLJFF2.LIZIZ()) != null) {
                    str4 = strLIZIZ;
                }
                remoteViews.setTextViewText(R.id._26y_res_0x7f0abd3b, str4);
            }
            if (i4 == 2) {
                remoteViews.setImageViewResource(R.id.nf__res_0x7f0a5a74, R.drawable.__res_0x7f085d1a);
            } else {
                remoteViews.setImageViewResource(R.id.nf__res_0x7f0a5a74, R.drawable.__res_0x7f085d11);
            }
            remoteViews.setViewVisibility(R.id.iv0, 0);
        } else {
            remoteViews.setViewVisibility(R.id.iv0, 8);
        }
        remoteViews.setOnClickPendingIntent(R.id.i9h, pendingIntent);
        C1111090euW.LIZ(strLIZIZ2, new ALambdaS584S0200000_8(remoteViews, (RemoteViews) aLambdaS23S0001000_8, (Function1<? super RemoteViews, Unit>) 13));
    }
}
