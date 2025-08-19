package com.bytedance.android.ug.expore.widget;

import X.AbstractC1113390eyE;
import X.AbstractC464630I3u;
import X.C1112940exV;
import X.C1113350eyA;
import X.C1116220f2n;
import X.C1117000f43;
import X.C398180Fcb;
import X.C464450I3c;
import X.C464600I3r;
import X.InterfaceC1117050f48;
import X.InterfaceC464590I3q;
import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.android.ug.expore.widget.CameraWidgetAction;
import com.bytedance.android.ug.expore.widget.experiment.CameraAppWidgetEffectPathAvailableForCertainUsers;
import com.bytedance.android.ug.expore.widget.experiment.CameraAppWidgetOpenSlipInNonEffectPath;
import com.bytedance.android.ug.expore.widget.experiment.CameraAppWidgetSettings;
import com.bytedance.android.ug.expore.widget.experiment.CameraAppWidgetSettingsModel;
import com.bytedance.android.ug.expore.widget.experiment.UGCameraIconAdapterExperiment;
import com.bytedance.android.ug.expore.widget.guide.CameraAppWidgetFacade;
import com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetKeva;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.ALambdaS5S0110100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class CameraWidgetAction extends AbstractC1113390eyE {
    public static boolean i;
    public static final C1116220f2n k;
    public static final Function0<String> l;
    public static final CameraWidgetAction g = new CameraWidgetAction();
    public static final AppWidgetKey h = AppWidgetKey.CAMERA_APP_WIDGET;
    public static final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(33));

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return k;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.CAMERA_APP_WIDGET;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0f2n] */
    static {
        if (!WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0f27
                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onTeenModeStatusChange(boolean z) {
                    CameraWidgetAction.i = z;
                }

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onReceiveServerStatus(boolean z) {
                    C464620I3t.LIZ(AppContextManager.INSTANCE.getApplicationContext(), null, CameraWidgetAction.h);
                }
            }, true);
        }
        k = new C398180Fcb() { // from class: X.0f2n
            {
                CameraWidgetAction cameraWidgetAction = CameraWidgetAction.g;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void onReceive(final Context context, Intent intent) {
                final boolean z;
                boolean z2;
                boolean z3;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual(intent.getAction(), "com.bytedance.android.ug.expore.widget.APPWIDGET_CLICK")) {
                    final String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    int intExtra = intent.getIntExtra("app_widget_id", -1);
                    boolean zAreEqual = Intrinsics.areEqual(CameraAppWidgetKeva.LIZIZ(intExtra), "effect");
                    CameraWidgetAction.g.getClass();
                    final Uri uriLJJJ = CameraWidgetAction.LJJJ();
                    String str = "prop_shortcut";
                    if (uriLJJJ != null) {
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        User curUser = AccountProxyService.userService().getCurUser();
                        Lazy lazy = CameraWidgetAction.j;
                        if (((IAvOutsideAbService) lazy.getValue()).abCameraAppWidgetEffectPathEnabled() && ((((IAvOutsideAbService) lazy.getValue()).abCameraAppWidgetEffectPathExitSettings().getMaxCount() == 0 || CameraAppWidgetKeva.LIZJ().getInt("camera_widget_effect_path_exit_camera_count", 0) < ((IAvOutsideAbService) lazy.getValue()).abCameraAppWidgetEffectPathExitSettings().getMaxCount()) && (Intrinsics.areEqual(CameraAppWidgetKeva.LIZIZ(intExtra), "effect") || ((Boolean) CameraAppWidgetOpenSlipInNonEffectPath.LIZ.getValue()).booleanValue() || (((Boolean) CameraAppWidgetEffectPathAvailableForCertainUsers.LIZ.getValue()).booleanValue() && curUser != null && curUser.recommendAgeStage <= 3)))) {
                            z = true;
                        } else {
                            z = false;
                        }
                        final Intent intent2 = new Intent();
                        intent2.setAction(context.getPackageName());
                        intent2.setData(uriLJJJ);
                        intent2.putExtra("creation_id", string);
                        intent2.putExtra("extra_start_record_time", jCurrentTimeMillis);
                        intent2.putExtra("enter_from", "shortcut");
                        if (z) {
                            z2 = true;
                            intent2.putExtra("show_effect_panel", true);
                            intent2.putExtra("shoot_way", "prop_shortcut");
                        } else {
                            z2 = true;
                            intent2.putExtra("shoot_way", "shortcut");
                        }
                        Activity activityLIZJ = ActivityUtil.INSTANCE.LIZJ();
                        MainTabPreferences mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(context, MainTabPreferences.class);
                        if (mainTabPreferences != null && !mainTabPreferences.getShouldShowPrivacyPolicyDialog(z2) && !ComplianceServiceProvider.businessService().isGuestMode()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            SmartRouter.buildRoute(context, "aweme://main").open();
                        } else if (activityLIZJ == null) {
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://main");
                            smartRouteBuildRoute.addFlags(335544320);
                            smartRouteBuildRoute.open();
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.android.ug.expore.widget.CameraWidgetAction$startRecordActivity$1
                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityCreated(Activity activity, Bundle bundle) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityDestroyed(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityPaused(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    Intrinsics.checkNotNullParameter(outState, "outState");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityStarted(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityStopped(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityResumed(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    if (!(activity instanceof IMainActivity)) {
                                        if (CameraWidgetAction.i && !booleanRef.element) {
                                            DuxToast.showText(activity.getApplicationContext(), R.string.__res_0x7f1188ce);
                                            booleanRef.element = true;
                                        }
                                        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                                        return;
                                    }
                                    AsyncService asyncServiceFrom = AsyncService.Companion.from(IExternalService.class);
                                    asyncServiceFrom.withDialog(activity);
                                    asyncServiceFrom.execute(new ALambdaS5S0110100_12(activity, jCurrentTimeMillis, z, 0));
                                    ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                                }
                            });
                        } else if (AccountProxyService.userService().isLogin()) {
                            IExternalService.Companion.asyncSpi(context).execute(new ALambdaS44S1300000_12(context, uriLJJJ, string, intent2, 0));
                        } else {
                            AccountProxyService.showLogin(activityLIZJ, "", "schema_record", new Bundle(), new AccountProxyService.OnLoginCallback() { // from class: com.bytedance.android.ug.expore.widget.CameraWidgetAction$jumpToActivity$2
                                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                public final void onResultCancelled(Bundle bundle) {
                                }

                                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                public final void onResultOK() {
                                    ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null).then(new ALambdaS44S1300000_12(context, uriLJJJ, string, intent2, 2));
                                }
                            });
                        }
                    }
                    if (ActivityUtil.INSTANCE.LIZJ() != null) {
                        if (!zAreEqual) {
                            str = "shortcut";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("shoot_way", str);
                        eventMapBuilderNewBuilder.appendParam("creation_id", string);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "mobIconClickShoot", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                    AppWidgetKey appWidgetKey = CameraWidgetAction.h;
                    C0I3S.LJIILIIL(appWidgetKey, "", new Bundle());
                    C0I3S.LJI(appWidgetKey, CameraWidgetAction.l.invoke());
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i2, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZJ(context, i2, bundle);
                if (Intrinsics.areEqual(CameraAppWidgetKeva.LIZIZ(i2), "effect")) {
                    CameraAppWidgetKeva.LIZJ().storeInt("camera_widget_effect_path_show_count", ((IAvOutsideSettingService) CameraAppWidgetKeva.LIZIZ.getValue()).cameraAppWidgetEffectPathGuideFrequency().getMaxCount() - 1);
                    CameraAppWidgetKeva.LIZJ().storeLong("camera_widget_effect_path_show_last_time", 0L);
                    C1115980f2P.LIZ("prop_shortcut");
                    return;
                }
                Keva kevaLIZJ = CameraAppWidgetKeva.LIZJ();
                CameraAppWidgetSettingsModel cameraAppWidgetSettingsModel = (CameraAppWidgetSettingsModel) CameraAppWidgetSettings.LIZIZ.getValue();
                if (cameraAppWidgetSettingsModel == null) {
                    cameraAppWidgetSettingsModel = CameraAppWidgetSettings.LIZ;
                }
                kevaLIZJ.storeInt("camera_widget_show_count", cameraAppWidgetSettingsModel.getWidgetMaxPopCount() - 1);
                CameraAppWidgetKeva.LIZJ().storeLong("camera_widget_show_last_time", 0L);
                Keva kevaLIZJ2 = CameraAppWidgetKeva.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append("_add_from");
                kevaLIZJ2.erase(StringBuilderCache.release(sb));
                C1115980f2P.LIZ("camera_shortcut");
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                super.LJIIIIZZ(i2, context, bundle, addWidgetType);
                if (Intrinsics.areEqual(addWidgetType, "auth_pop")) {
                    str = "in_app";
                } else {
                    str = "widget";
                }
                if (Intrinsics.areEqual(CameraAppWidgetKeva.LIZIZ(i2), "effect")) {
                    str2 = "prop";
                } else {
                    str2 = "camera";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("banner_type", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("camera_shortcut_install", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "mobCameraShortcutInstall", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        };
        l = AFLambdaS309S0000000_12.get$arr$(12);
    }

    public static Uri LJJJ() {
        StringBuilder sb = StringBuilderCache.get();
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZJ().getClass();
        sb.append(C464450I3c.LIZIZ());
        sb.append("://studio/create");
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = CameraAppWidgetFacade.LIZ;
        if (!CameraAppWidgetFacade.LIZ(key, AppContextManager.INSTANCE.getApplicationContext(), bundle)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (ABManager.getInstance().getIntValue(true, "camera_app_widget_style", 31744, 0) == 1) {
            C1112940exV c1112940exV = new C1112940exV();
            c1112940exV.LIZ(key);
            c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f2M
                @Override // X.InterfaceC1117050f48
                public final void LIZ(Bundle bundle2) {
                    CameraWidgetAction.g.LJJIJIIJI("click", "add_pop", "close", null, null, null);
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZIZ(Bundle bundle2) {
                    String string;
                    String string2;
                    String str = "default";
                    if (bundle2 != null && (string2 = bundle2.getString("show_from", "default")) != null) {
                        str = string2;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(str, "effect");
                    if (bundle2 == null || (string = bundle2.getString("enter_from")) == null) {
                        string = "";
                    }
                    if (zAreEqual) {
                        CameraAppWidgetKeva.LIZJ().storeInt("camera_widget_effect_path_show_count", CameraAppWidgetKeva.LIZJ().getInt("camera_widget_effect_path_show_count", 0) + 1);
                        CameraAppWidgetKeva.LIZJ().storeLong("camera_widget_effect_path_show_last_time", System.currentTimeMillis());
                        C1115980f2P.LIZJ(string, "prop");
                    } else {
                        CameraAppWidgetKeva.LIZJ().storeLong("camera_widget_show_last_time", System.currentTimeMillis());
                        CameraAppWidgetKeva.LIZJ().storeInt("camera_widget_show_count", CameraAppWidgetKeva.LIZ() + 1);
                        C1115980f2P.LIZJ(string, "camera");
                    }
                    CameraWidgetAction.g.LJJIJIIJI("show", "add_pop", "", null, null, null);
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZJ(Bundle bundle2) {
                    String string;
                    if (bundle2 == null || (string = bundle2.getString("show_from", "default")) == null) {
                        string = "default";
                    }
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    AppWidgetUtils.LIZ.getClass();
                    InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                    AppWidgetKey appWidgetKey = CameraWidgetAction.h;
                    installStatusUtilLIZIZ.getClass();
                    int[] iArrLJ = InstallStatusUtil.LJ(applicationContext, appWidgetKey);
                    int length = iArrLJ.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        int i3 = iArrLJ[i2];
                        if (Intrinsics.areEqual(CameraAppWidgetKeva.LIZIZ(i3), "default")) {
                            Keva kevaLIZJ = CameraAppWidgetKeva.LIZJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(i3);
                            sb.append("_show_from");
                            kevaLIZJ.storeString(StringBuilderCache.release(sb), string);
                            break;
                        }
                        i2++;
                    }
                    CameraWidgetAction.g.LJJIJIIJI("click", "add_pop", "confirm", null, null, null);
                }
            };
            return CollectionsKt__CollectionsJVMKt.listOf(new C1117000f43(new C1113350eyA(c1112940exV)));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) {
        RemoteViews remoteViews;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        if (((Boolean) UGCameraIconAdapterExperiment.LIZ.getValue()).booleanValue()) {
            Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f08003e, null);
            if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                ALog.i("CameraWidgetActionNew", "getRemoteViews: drawable is not null, use new icon ui");
                CameraWidgetAction cameraWidgetAction = g;
                cameraWidgetAction.getClass();
                AppWidgetKey appWidgetKey = AppWidgetKey.CAMERA_APP_WIDGET;
                String string = context.getString(R.string.__res_0x7f110011);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return AbstractC1113390eyE.LJJIL(cameraWidgetAction, context, appWidgetKey, bitmap, string, i2, "", "", null, null, null, 896);
            }
        }
        ALog.i("CameraWidgetActionNew", "getRemoteViews, use old icon ui");
        if (DeviceUtils.isEmui()) {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d000b);
        } else {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d000a);
        }
        Uri uriLJJJ = LJJJ();
        Lazy lazy = CameraAppWidgetFacade.LIZ;
        AppWidgetUtils.LIZ.getClass();
        AppWidgetMappingsUtil appWidgetMappingsUtilLIZLLL = AppWidgetUtils.LIZLLL();
        AppWidgetKey appWidgetKey2 = h;
        appWidgetMappingsUtilLIZLLL.getClass();
        Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(appWidgetKey2);
        if (clsLIZIZ == null) {
            return remoteViews;
        }
        ComponentName componentName = new ComponentName(context, (Class<?>) clsLIZIZ);
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setAction("com.bytedance.android.ug.expore.widget.APPWIDGET_CLICK");
        intent.setComponent(componentName);
        intent.setData(uriLJJJ);
        intent.putExtra("app_widget_id", i2);
        if (C464600I3r.LIZ()) {
            LJIILIIL(i2, intent, appWidgetKey2, "", "desktop_widget11", l.invoke());
        }
        remoteViews.setOnClickPendingIntent(R.id.root_view, PendingIntent.getBroadcast(context, remoteViews.hashCode(), intent, 335544320));
        return remoteViews;
    }

    @Override // X.AbstractC1113390eyE, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final PendingIntent LJIILLIIL(int i2, Context context, AppWidgetKey key, String schema, String clickTarget, String launchMode, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        if (!((Boolean) UGCameraIconAdapterExperiment.LIZ.getValue()).booleanValue()) {
            ALog.i("CameraWidgetActionNew", "getClickPendingIntent: use old icon ui");
            super.LJIILLIIL(i2, context, key, schema, clickTarget, launchMode, str, str2);
        }
        Lazy lazy = CameraAppWidgetFacade.LIZ;
        AppWidgetUtils.LIZ.getClass();
        AppWidgetMappingsUtil appWidgetMappingsUtilLIZLLL = AppWidgetUtils.LIZLLL();
        AppWidgetKey appWidgetKey = h;
        appWidgetMappingsUtilLIZLLL.getClass();
        Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(appWidgetKey);
        if (clsLIZIZ == null) {
            return super.LJIILLIIL(i2, context, key, schema, clickTarget, launchMode, str, str2);
        }
        ComponentName componentName = new ComponentName(context, (Class<?>) clsLIZIZ);
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setAction("com.bytedance.android.ug.expore.widget.APPWIDGET_CLICK");
        intent.setComponent(componentName);
        g.getClass();
        intent.setData(LJJJ());
        intent.putExtra("app_widget_id", i2);
        if (C464600I3r.LIZ()) {
            LJIILIIL(i2, intent, appWidgetKey, "", "desktop_widget11", null);
        }
        ALog.i("CameraWidgetActionNew", "getClickPendingIntent: use new icon ui");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i2, intent, 335544320);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }
}
