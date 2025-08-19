package com.bytedance.user.engagement.widget.add.ability;

import X.C0HBG;
import X.C0WH4;
import X.C453060Hiv;
import X.C463040Hz1;
import X.C463050Hz2;
import X.C463060Hz3;
import X.C463070Hz4;
import X.C463080Hz5;
import X.C463110Hz8;
import Y.ACListenerS11S0300000_10;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl;
import com.bytedance.user.engagement.widget.view.BaseSysPermissionDialog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS233S0300000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class AppDialogAbility extends C463040Hz1 {
    public final String n;

    public static String LJIILL(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1541950281);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    @Override // X.C463040Hz1, X.AbstractC463020Hyz
    public final String LJ() {
        return "AppDialog";
    }

    @Override // X.C463040Hz1, X.AbstractC463020Hyz
    public final String LJFF() {
        return "app_dialog";
    }

    @Override // X.C463040Hz1, X.AbstractC463020Hyz
    public final WidgetAddAbilityType LJII() {
        return WidgetAddAbilityType.APP_DIALOG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppDialogAbility(C453060Hiv addConfig) {
        super(addConfig);
        Intrinsics.checkNotNullParameter(addConfig, "addConfig");
        this.n = "AppDialogAbility";
    }

    public final synchronized void LJIILLIIL(String str) {
        if (this.g) {
            return;
        }
        this.g = true;
        WidgetEventServiceImpl.a.onWidgetAddDialogClickEvent(this.c, "add_pop", "app_dialog", str, this.d, this.e);
    }

    @Override // X.C463040Hz1, X.AbstractC463020Hyz
    public final synchronized boolean LJIIL(String widgetType, ComponentName widgetComponent, String str, JSONObject jSONObject, Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3, long j) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetComponent, "widgetComponent");
        C463080Hz5.LIZ(this.n, Intrinsics.stringPlus("[requestAddWidget]", widgetComponent));
        this.j = j;
        if (Build.VERSION.SDK_INT < 26) {
            C463080Hz5.LIZ(this.n, "[requestAddWidget]cur ability only support after Android O");
            LIZJ(widgetComponent, 1, "os api too low", function3);
            return false;
        }
        if (!AppWidgetManager.getInstance(C463110Hz8.LIZIZ().getApplicationContext()).isRequestPinAppWidgetSupported()) {
            C463080Hz5.LIZ(this.n, "[requestAddWidget]isRequestPinAppWidgetSupported is false");
            LIZJ(widgetComponent, 1, "isRequestPinAppWidgetSupported is false", function3);
            return false;
        }
        Context contextLIZIZ = C463110Hz8.LIZIZ();
        List<AppWidgetProviderInfo> installedProviders = AppWidgetManager.getInstance(contextLIZIZ).getInstalledProviders();
        Intrinsics.checkNotNullExpressionValue(installedProviders, "getInstance(context).installedProviders");
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedProviders) {
            AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) obj;
            if (TextUtils.equals(LJIILL(appWidgetProviderInfo.provider), LJIILL(widgetComponent)) && TextUtils.equals(appWidgetProviderInfo.provider.getClassName(), widgetComponent.getClassName())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            C463080Hz5.LJ(this.n, "[requestAddWidget]failed to get cur widget provider info,please insure widgetComponent is current");
            LIZJ(widgetComponent, 5, "can't find valid widget provider info", function3);
            return false;
        }
        if (arrayList.size() > 1) {
            C463080Hz5.LJ(this.n, "[requestAddWidget]cur widget has more than one provider info,please ensure widgetComponent is current");
            LIZJ(widgetComponent, 5, "find more than one valid widget provider info", function3);
            return false;
        }
        C0HBG.LIZ().getClass();
        if (C0HBG.LIZLLL()) {
            C463080Hz5.LJ(this.n, "[requestAddWidget]top activity is null,please ensure app is in foreground");
            LIZJ(widgetComponent, 5, "app is not in foreground,can't show request dialog", function3);
            return false;
        }
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if (topActivity == null) {
            C463080Hz5.LJ(this.n, "[requestAddWidget]top activity is null,please ensure app is in foreground");
            LIZJ(widgetComponent, 5, "top activity is null,can't show dialog", function3);
            return false;
        }
        if (this.h) {
            C463080Hz5.LJ(this.n, "[requestAddWidget]cur is busy,please wait");
            LIZJ(widgetComponent, 6, "cur is busy,please wait", function3);
            return false;
        }
        LJIILIIL(widgetType, str, jSONObject, widgetComponent);
        LJIIJ(widgetComponent, function3, false);
        String string = contextLIZIZ.getResources().getString(R.string.__res_0x7f1122e5);
        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…default_add_widget_title)");
        Object obj2 = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(obj2, "curWidgetProviderInfo[0]");
        AppWidgetProviderInfo appWidgetProviderInfo2 = (AppWidgetProviderInfo) obj2;
        Intrinsics.checkNotNullParameter(appWidgetProviderInfo2, "appWidgetProviderInfo");
        String strLoadLabel = appWidgetProviderInfo2.loadLabel(C463110Hz8.LIZIZ().getPackageManager());
        Intrinsics.checkNotNullExpressionValue(strLoadLabel, "appWidgetProviderInfo.lo…Context().packageManager)");
        Object obj3 = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(obj3, "curWidgetProviderInfo[0]");
        String strLIZ = C463060Hz3.LIZ((AppWidgetProviderInfo) obj3);
        int i = ((AppWidgetProviderInfo) arrayList.get(0)).previewImage;
        String string2 = contextLIZIZ.getResources().getString(R.string.__res_0x7f110f9d);
        Intrinsics.checkNotNullExpressionValue(string2, "context.resources.getStr…R.string.cancel_btn_text)");
        String string3 = contextLIZIZ.getResources().getString(R.string.__res_0x7f1102aa);
        Intrinsics.checkNotNullExpressionValue(string3, "context.resources.getString(R.string.add_btn_text)");
        BaseSysPermissionDialog baseSysPermissionDialogLIZ = C463050Hz2.LIZ(new C0WH4(topActivity, string, strLoadLabel, strLIZ, i, new C463070Hz4[]{new C463070Hz4(string2, false, new ACListenerS11S0300000_10(this, widgetComponent, function3, 1)), new C463070Hz4(string3, true, new ACListenerS11S0300000_10(this, widgetComponent, function3, 2))}, this.a.LIZ(), this.a.LIZLLL(), new ALambdaS233S0300000_10(this, (AppDialogAbility) widgetComponent, (ComponentName) function3, (Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit>) 2)));
        if (baseSysPermissionDialogLIZ != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseSysPermissionDialogLIZ);
                WidgetEventServiceImpl.a.onWidgetAddDialogShowEvent(widgetType, "add_pop", "app_dialog", str, jSONObject);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.add25.abi.app89", "reawid", "java/lang/Throwable", ProfileManager.VERSION);
                C463080Hz5.LJ(this.n, "[requestAddWidget]failed to show app dialog");
                LIZ(widgetComponent, 7, Intrinsics.stringPlus("error when show app dialog:", th.getLocalizedMessage()), true);
                if (Unit.INSTANCE == null) {
                }
            }
        } else {
            C463080Hz5.LJ(this.n, "[requestAddWidget]failed to get available sys permission dialog");
            LIZ(widgetComponent, 1, "no available app permission dialog", true);
        }
        return false;
    }
}
