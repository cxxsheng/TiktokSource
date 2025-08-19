package com.bytedance.user.engagement.service;

import X.C462890Hym;
import X.C462990Hyw;
import X.C463000Hyx;
import X.C463140HzB;
import X.InterfaceC462950Hys;
import X.InterfaceC462960Hyt;
import android.app.Application;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface WidgetService extends InterfaceC462960Hyt {

    public enum IconWidgetAbilityStatus {
        NOT_ENABLE,
        SETTINGS_NOT_READY,
        ICON_START_INTENT_NOT_INJECT,
        NOT_SUPPORT,
        SUPPORT
    }

    void applicationOnCreate(Application application);

    C462890Hym buildIconWidget(Bitmap bitmap, String str, PendingIntent pendingIntent, C462990Hyw c462990Hyw, C463000Hyx c463000Hyx);

    IconWidgetAbilityStatus getIconWidgetAbilityStatus();

    /* synthetic */ List<WidgetAddAbilityType> getSupportWidgetAddAbility();

    void injectIconStartIntent(Intent intent, C463140HzB c463140HzB, boolean z);

    void onGetAppWidgetManager(AppWidgetManager appWidgetManager);

    void onHostSettingsInject();

    @Override // X.InterfaceC462960Hyt
    /* synthetic */ void onWidgetAddDialogClickEvent(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject);

    @Override // X.InterfaceC462960Hyt
    /* synthetic */ void onWidgetAddDialogShowEvent(String str, String str2, String str3, String str4, JSONObject jSONObject);

    /* synthetic */ void onWidgetInstall(int i, String str, String str2, long j, String str3);

    @Override // X.InterfaceC462960Hyt
    /* synthetic */ void onWidgetUnInstallEvent(int i, String str, String str2, long j);

    @Override // X.InterfaceC462960Hyt
    /* synthetic */ void onWidgetUpdateEvent(int i, String str, long j, boolean z);

    void registerSettingsReadyResultListener(Function1<? super Boolean, Unit> function1);

    /* synthetic */ void reportWidgetStatusEvent(HashMap<String, Integer> map);

    /* synthetic */ boolean requestAddWidget(ComponentName componentName, String str, String str2, JSONObject jSONObject, boolean z, Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3, WidgetAddAbilityType widgetAddAbilityType, boolean z2);

    void setIconWidgetAbilityStatusListener(InterfaceC462950Hys interfaceC462950Hys);
}
