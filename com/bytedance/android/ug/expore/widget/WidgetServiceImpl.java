package com.bytedance.android.ug.expore.widget;

import X.C0I3S;
import X.C1110230et8;
import X.C1110250etA;
import X.C1110260etB;
import X.C1110300etF;
import X.C1110470etW;
import X.C1112760exD;
import X.C462990Hyw;
import X.C463000Hyx;
import X.C463090Hz6;
import X.C463200HzH;
import X.C464470I3e;
import X.C464620I3t;
import X.InterfaceC1112950exW;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.android.ug.expore.widget.guide.pip.VideoPipActivity;
import com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager;
import com.bytedance.android.ug.expore.widget.tool.InitWidgetBasicTask;
import com.bytedance.android.ug.expore.widget.tool.InitWidgetTask;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.user.engagement.service.WidgetService;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.AwemeAppWidgetProvider;
import com.example.ug.explore.api.widget.IWidgetService;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class WidgetServiceImpl implements IWidgetService {
    public static volatile WidgetServiceImpl LIZ;

    public static WidgetServiceImpl LJIILL() {
        if (LIZ == null) {
            synchronized (WidgetServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new WidgetServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final InitWidgetBasicTask LJIIIIZZ() {
        return new InitWidgetBasicTask();
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final InitWidgetTask LJIIJJI() {
        return new InitWidgetTask();
    }

    public static IWidgetService LJIILJJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWidgetService.class, false);
        if (serviceFromMap != null) {
            return (IWidgetService) serviceFromMap;
        }
        return LJIILL();
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    @Deprecated(message = "已废弃，后续删除此方法")
    public final C464470I3e LJIIJ(AwemeAppWidgetProvider originProvider) {
        Intrinsics.checkNotNullParameter(originProvider, "originProvider");
        return new C464470I3e(originProvider);
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LIZJ(Context context) {
        AppCompatActivity appCompatActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        WeakReference<AppCompatActivity> weakReference = VideoPipActivity.g;
        if (weakReference != null && (appCompatActivity = weakReference.get()) != null) {
            appCompatActivity.finishAndRemoveTask();
        }
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        C0I3S.LIZIZ = !ToolUtils.isApplicationForeground(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getPackageName());
        long j = AppWidgetKevaHelper.LIZ().getLong("report_time_ug_widget_status", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j < 86400000) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new WidgetServiceImpl$reportWidgetStatus$1(jCurrentTimeMillis, null), 2, null);
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LIZIZ(String mobType, String clickTarget) {
        Intrinsics.checkNotNullParameter(mobType, "mobType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        DesktopAppServiceImpl.LJIIZILJ().LIZIZ(mobType, clickTarget);
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LJI(Context context, C1112760exD config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        if (FloatGuideVideoPlayerManager.LJJIII == null) {
            FloatGuideVideoPlayerManager.LJJIII = new FloatGuideVideoPlayerManager(context, config);
        }
        FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = FloatGuideVideoPlayerManager.LJJIII;
        if (floatGuideVideoPlayerManager != null) {
            floatGuideVideoPlayerManager.LJIIJ();
        }
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LJIILIIL(Intent intent, Map bizReportParams) {
        Intrinsics.checkNotNullParameter(bizReportParams, "bizReportParams");
        Intrinsics.checkNotNullParameter(intent, "intent");
        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
        routeOutCertDataHelper.injectRouteOutCertIdToIntent("89872130", intent);
        routeOutCertDataHelper.injectBizReportParamsToIntent(intent, bizReportParams);
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LJII(Context context, C1112760exD config) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        VideoPipActivity.f = config;
        Intent intent = new Intent(ActivityStack.getValidTopActivity(), (Class<?>) VideoPipActivity.class);
        Function0<String> function0 = config.LIZIZ.LIZLLL;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        intent.putExtra("video_url", strInvoke);
        intent.putExtra("width", config.LIZIZ.LIZ);
        intent.putExtra("height", config.LIZIZ.LIZIZ);
        intent.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LIZLLL(AppWidgetKey widgetKey, String eventType, Bundle bundle) {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String string4 = null;
        C1110300etF c1110300etF = new C1110300etF(null, "widget", widgetKey.getValue(), eventType, "user_operation", System.currentTimeMillis(), 65);
        String string5 = null;
        if (bundle != null) {
            string4 = bundle.getString("install_type");
            string = bundle.getString("pop_type");
            string2 = bundle.getString("guide_mid_type");
            string3 = bundle.getString("scene_name");
            string5 = bundle.getString("enter_from");
        } else {
            string = null;
            string2 = null;
            string3 = null;
        }
        C1110260etB c1110260etB = new C1110260etB(widgetKey.getValue(), string4, string, string2, string3, string5, 192);
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIILLIIL(c1110300etF, c1110260etB);
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LJIIL(Context context, AppWidgetKey key, C1110470etW installGuideConfig, Bundle bundle) {
        BaseDesktopWidgetAction baseDesktopWidgetAction;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(installGuideConfig, "installGuideConfig");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(key);
        if ((baseAppWidgetActionLIZ instanceof BaseDesktopWidgetAction) && (baseDesktopWidgetAction = (BaseDesktopWidgetAction) baseAppWidgetActionLIZ) != null) {
            baseDesktopWidgetAction.c = installGuideConfig;
            C464620I3t.LIZIZ(context, key, bundle, null);
            return;
        }
        new Bundle().putString("errorMsg", "not exit widget");
        InterfaceC1112950exW interfaceC1112950exW = installGuideConfig.LIZJ;
        if (interfaceC1112950exW != null) {
            interfaceC1112950exW.onFailed();
        }
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LIZ(String mobKey, String toastPopupType, String tutorialType, String midUiType, String isAuthorizedBeforeGuide, String guideMidType) {
        Intrinsics.checkNotNullParameter(mobKey, "mobKey");
        Intrinsics.checkNotNullParameter(toastPopupType, "toastPopupType");
        Intrinsics.checkNotNullParameter(tutorialType, "tutorialType");
        Intrinsics.checkNotNullParameter(midUiType, "midUiType");
        Intrinsics.checkNotNullParameter(isAuthorizedBeforeGuide, "isAuthorizedBeforeGuide");
        Intrinsics.checkNotNullParameter(guideMidType, "guideMidType");
        DesktopAppServiceImpl.LJIIZILJ().LIZ(mobKey, toastPopupType, tutorialType, midUiType, isAuthorizedBeforeGuide, guideMidType);
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final RemoteViews LJ(Context context, Bitmap bitmap, String widgetName, PendingIntent clickIntent, String redBadgeCount, C463000Hyx c463000Hyx) {
        Bitmap bitmapLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(clickIntent, "clickIntent");
        Intrinsics.checkNotNullParameter(redBadgeCount, "redBadgeCount");
        int i = UserEngagementManager.LIZ;
        WidgetService widgetServiceLIZJ = C463200HzH.LIZJ();
        boolean z = true;
        if (redBadgeCount.length() > 0) {
            bitmapLIZ = C463090Hz6.LIZ(redBadgeCount);
        } else {
            bitmapLIZ = null;
        }
        RemoteViews remoteViews = widgetServiceLIZJ.buildIconWidget(bitmap, widgetName, clickIntent, new C462990Hyw(bitmapLIZ, 2), c463000Hyx).LIZ;
        if (remoteViews != null) {
            return remoteViews;
        }
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d000f);
        remoteViews2.setImageViewBitmap(R.id.iv_icon, bitmap);
        if (redBadgeCount.length() <= 0) {
            z = false;
        }
        if (z) {
            remoteViews2.setViewVisibility(R.id.b9, 0);
            remoteViews2.setImageViewBitmap(R.id.b9, C463090Hz6.LIZ(redBadgeCount));
        } else {
            remoteViews2.setViewVisibility(R.id.b9, 8);
        }
        remoteViews2.setTextViewText(R.id.tv_name, widgetName);
        remoteViews2.setOnClickPendingIntent(R.id.root_view, clickIntent);
        return remoteViews2;
    }

    @Override // com.example.ug.explore.api.widget.IWidgetService
    public final void LJIIIZ(AppWidgetKey appWidgetKey, String eventType, String guideType, String clickTarget, String str, String str2, String str3) {
        String str4 = str2;
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        String str5 = "none_guide";
        String str6 = "default";
        if (Intrinsics.areEqual(eventType, "show")) {
            IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
            String value = appWidgetKey.getValue();
            if (str3 != null) {
                str5 = str3;
            }
            if (str4 == null) {
                str4 = "default";
            }
            if (str != null) {
                str6 = str;
            }
            iDesktopAppServiceLJIIZILJ.LJIIIZ("show", null, new C1110230et8("widget", value, str5, guideType, str4, str6, null), null);
            return;
        }
        if (!Intrinsics.areEqual(eventType, "click")) {
            return;
        }
        IDesktopAppService iDesktopAppServiceLJIIZILJ2 = DesktopAppServiceImpl.LJIIZILJ();
        String value2 = appWidgetKey.getValue();
        if (str3 != null) {
            str5 = str3;
        }
        if (str4 == null) {
            str4 = "default";
        }
        if (str != null) {
            str6 = str;
        }
        iDesktopAppServiceLJIIZILJ2.LJIIIZ(eventType, null, null, new C1110250etA("widget", value2, clickTarget, str5, guideType, str4, str6, null));
    }
}
