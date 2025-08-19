package com.bytedance.user.engagement.service.p016default;

import X.C462890Hym;
import X.C462990Hyw;
import X.C463000Hyx;
import X.C463080Hz5;
import X.C463140HzB;
import X.InterfaceC462950Hys;
import android.app.Application;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.bytedance.user.engagement.service.WidgetService;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class DefaultWidgetService implements WidgetService {
    public static final DefaultWidgetService INSTANCE = new DefaultWidgetService();

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void onHostSettingsInject() {
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.onHostSettingsInject");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public WidgetService.IconWidgetAbilityStatus getIconWidgetAbilityStatus() {
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.getIconWidgetAbilityStatus");
        return WidgetService.IconWidgetAbilityStatus.NOT_SUPPORT;
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public List<WidgetAddAbilityType> getSupportWidgetAddAbility() {
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.getSupportWidgetAddAbility");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void applicationOnCreate(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.applicationOnCreate");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void onGetAppWidgetManager(AppWidgetManager appWidgetManager) {
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.onGetAppWidgetManager");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void registerSettingsReadyResultListener(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.registerSettingsReadyResultListener");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void reportWidgetStatusEvent(HashMap<String, Integer> widgetInstallSizeMap) {
        Intrinsics.checkNotNullParameter(widgetInstallSizeMap, "widgetInstallSizeMap");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.reportWidgetStatusEvent");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void setIconWidgetAbilityStatusListener(InterfaceC462950Hys statusListener) {
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.setIconWidgetAbilityStatusListener");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void injectIconStartIntent(Intent intent, C463140HzB deviceInfo, boolean z) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.injectIconStartIntent");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService, X.InterfaceC462960Hyt
    public void onWidgetUpdateEvent(int i, String widgetType, long j, boolean z) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.onWidgetUpdateEvent");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService, X.InterfaceC462960Hyt
    public void onWidgetUnInstallEvent(int i, String widgetType, String widgetSource, long j) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetSource, "widgetSource");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.onWidgetUnInstallEvent");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public C462890Hym buildIconWidget(Bitmap iconBitmap, String appName, PendingIntent clickIntent, C462990Hyw c462990Hyw, C463000Hyx c463000Hyx) {
        Intrinsics.checkNotNullParameter(iconBitmap, "iconBitmap");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(clickIntent, "clickIntent");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.buildIconWidget");
        return new C462890Hym("please add com.bytedance.user.engagement:widget dependencies");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService, X.InterfaceC462960Hyt
    public void onWidgetAddDialogShowEvent(String widgetType, String popType, String dialogType, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.onWidgetAddDialogShowEvent");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void onWidgetInstall(int i, String widgetName, String widgetSource, long j, String str) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(widgetSource, "widgetSource");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.onWidgetInstall");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService, X.InterfaceC462960Hyt
    public void onWidgetAddDialogClickEvent(String widgetType, String popType, String dialogType, String str, String clickTarget, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.onWidgetAddDialogClickEvent");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public boolean requestAddWidget(ComponentName widgetComponent, String widgetType, String str, JSONObject jSONObject, boolean z, Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3, WidgetAddAbilityType widgetAddAbilityType, boolean z2) {
        Intrinsics.checkNotNullParameter(widgetComponent, "widgetComponent");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        C463080Hz5.LJ("DefaultWidgetService", "com.bytedance.user.engagement.service.default.DefaultWidgetService.requestAddWidget");
        return false;
    }
}
