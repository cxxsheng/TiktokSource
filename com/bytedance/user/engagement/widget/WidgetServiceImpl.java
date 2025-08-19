package com.bytedance.user.engagement.widget;

import X.C443000HIp;
import X.C447680HaF;
import X.C451950Hh8;
import X.C453060Hiv;
import X.C462870Hyk;
import X.C462880Hyl;
import X.C462910Hyo;
import X.C462970Hyu;
import X.C463080Hz5;
import X.C463110Hz8;
import X.C463140HzB;
import X.InterfaceC462950Hys;
import android.app.Application;
import android.appwidget.AppWidgetManager;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.settings.LocalSettings;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.bytedance.user.engagement.service.WidgetService;
import com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl;
import com.bytedance.user.engagement.widget.service.impl.WidgetSettingsServiceImpl;
import com.bytedance.user.engagement.widget.service.interfaze.IWidgetMonitorService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class WidgetServiceImpl implements WidgetService {
    public static final WidgetServiceImpl INSTANCE = new WidgetServiceImpl();

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void onHostSettingsInject() {
        WidgetSettingsServiceImpl.LIZ.LIZ(false, false);
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public WidgetService.IconWidgetAbilityStatus getIconWidgetAbilityStatus() throws JSONException {
        WidgetService.IconWidgetAbilityStatus iconWidgetAbilityStatusLIZIZ = C462970Hyu.LIZIZ();
        C462880Hyl.a.onIconWidgetStatusEvent(IWidgetMonitorService.IconWidgetStatusSource.ICON_WIDGET_STATUS_SOURCE_GET_STATUS, iconWidgetAbilityStatusLIZIZ, C443000HIp.LIZ());
        return iconWidgetAbilityStatusLIZIZ;
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public List<WidgetAddAbilityType> getSupportWidgetAddAbility() {
        C462870Hyk.a.getClass();
        C453060Hiv c453060HivLJJIJIIJI = SettingsServiceImpl.LIZ.LIZIZ().LJJIJIIJI();
        C462870Hyk.c = c453060HivLJJIJIIJI;
        Intrinsics.checkNotNull(c453060HivLJJIJIIJI);
        List<Integer> listLJI = c453060HivLJJIJIIJI.LJI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJI, 10));
        Iterator<T> it = listLJI.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            WidgetAddAbilityType.Companion.getClass();
            arrayList.add(C462910Hyo.LIZ(iIntValue));
        }
        return arrayList;
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void setIconWidgetAbilityStatusListener(InterfaceC462950Hys statusListener) {
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void reportWidgetStatusEvent(HashMap<String, Integer> widgetInstallSizeMap) {
        Intrinsics.checkNotNullParameter(widgetInstallSizeMap, "widgetInstallSizeMap");
        WidgetEventServiceImpl.a.LJJIII(widgetInstallSizeMap);
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void applicationOnCreate(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        C463110Hz8.LJ(application);
        application.registerActivityLifecycleCallbacks(C451950Hh8.f.get(new Object[0]));
        WidgetEventServiceImpl.a.LJJ(application);
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void registerSettingsReadyResultListener(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (TextUtils.equals("0.3.4-alpha.39", SettingsServiceImpl.LIZ.LIZ().LLLLLILLIL())) {
            listener.invoke(Boolean.TRUE);
        } else {
            ((HashSet) WidgetSettingsServiceImpl.LIZIZ).add(listener);
        }
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void onGetAppWidgetManager(AppWidgetManager appWidgetManager) {
        boolean z;
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        WidgetEventServiceImpl widgetEventServiceImpl = WidgetEventServiceImpl.a;
        widgetEventServiceImpl.getClass();
        C447680HaF.LIZIZ().getClass();
        ((HashSet) C447680HaF.LIZJ).add(widgetEventServiceImpl);
        C447680HaF c447680HaFLIZIZ = C447680HaF.LIZIZ();
        synchronized (c447680HaFLIZIZ.LIZ) {
            Iterator it = ((HashSet) c447680HaFLIZIZ.LIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((WeakReference) it.next()).get() == appWidgetManager) {
                        C463080Hz5.LIZ("AppWidgetManagerHooker", "[hookTargetAppWidgetManager]mHasHookAppWidgetManagerSet contains cur appWidgetManager,do nothing");
                        break;
                    }
                } else if (C447680HaF.LIZ(appWidgetManager)) {
                    ((HashSet) c447680HaFLIZIZ.LIZ).add(new WeakReference(appWidgetManager));
                } else {
                    z = false;
                }
            }
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onGetAppWidgetManager]hook ");
        sb.append(appWidgetManager);
        sb.append(" result:");
        sb.append(z);
        C463080Hz5.LIZ("WidgetEventServiceImpl", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void injectIconStartIntent(Intent intent, C463140HzB deviceInfo, boolean z) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        C463110Hz8.LIZ.LJFF(deviceInfo);
        WidgetSettingsServiceImpl.LIZ.LIZ(false, z);
        Rect sourceBounds = intent.getSourceBounds();
        if (sourceBounds != null) {
            int i = sourceBounds.right - sourceBounds.left;
            int i2 = sourceBounds.bottom - sourceBounds.top;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[injectIconStartIntent]sourceBounds is ");
            sb.append((Object) sourceBounds.toShortString());
            sb.append(" width:");
            sb.append(i);
            sb.append(" height:");
            sb.append(i2);
            C463080Hz5.LIZ("IconWidgetServiceImpl", StringBuilderCache.release(sb));
            LocalSettings localSettingsLIZ = SettingsServiceImpl.LIZ.LIZ();
            localSettingsLIZ.LJJJLIIL(i);
            localSettingsLIZ.LJJJJIZL(i2);
            return;
        }
        C463080Hz5.LJ("IconWidgetServiceImpl", "sourceBounds is null");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService, X.InterfaceC462960Hyt
    public void onWidgetUpdateEvent(int i, String widgetType, long j, boolean z) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        WidgetEventServiceImpl.a.onWidgetUpdateEvent(i, widgetType, j, z);
    }

    @Override // com.bytedance.user.engagement.service.WidgetService, X.InterfaceC462960Hyt
    public void onWidgetUnInstallEvent(int i, String widgetType, String widgetSource, long j) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetSource, "widgetSource");
        WidgetEventServiceImpl.a.onWidgetUnInstallEvent(i, widgetType, widgetSource, j);
    }

    @Override // com.bytedance.user.engagement.service.WidgetService, X.InterfaceC462960Hyt
    public void onWidgetAddDialogShowEvent(String widgetType, String popType, String dialogType, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        WidgetEventServiceImpl.a.onWidgetAddDialogShowEvent(widgetType, popType, dialogType, str, jSONObject);
    }

    @Override // com.bytedance.user.engagement.service.WidgetService
    public void onWidgetInstall(int i, String widgetName, String widgetSource, long j, String str) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(widgetSource, "widgetSource");
        WidgetEventServiceImpl.a.LJJII(i, widgetName, widgetSource, j, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ec A[LOOP:0: B:25:0x00e6->B:27:0x00ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0102  */
    @Override // com.bytedance.user.engagement.service.WidgetService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C462890Hym buildIconWidget(android.graphics.Bitmap r25, java.lang.String r26, android.app.PendingIntent r27, X.C462990Hyw r28, X.C463000Hyx r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.user.engagement.widget.WidgetServiceImpl.buildIconWidget(android.graphics.Bitmap, java.lang.String, android.app.PendingIntent, X.0Hyw, X.0Hyx):X.0Hym");
    }

    @Override // com.bytedance.user.engagement.service.WidgetService, X.InterfaceC462960Hyt
    public void onWidgetAddDialogClickEvent(String widgetType, String popType, String dialogType, String str, String clickTarget, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        WidgetEventServiceImpl.a.onWidgetAddDialogClickEvent(widgetType, popType, dialogType, clickTarget, str, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d8 A[Catch: all -> 0x00ee, TryCatch #0 {, blocks: (B:4:0x0013, B:6:0x0024, B:8:0x0028, B:10:0x0036, B:12:0x004c, B:15:0x007e, B:18:0x0089, B:27:0x00c5, B:29:0x00c9, B:32:0x00da, B:31:0x00d8, B:33:0x00e1, B:19:0x0093, B:21:0x00a4, B:22:0x00b0, B:16:0x0083, B:25:0x00ba), top: B:40:0x0013 }] */
    @Override // com.bytedance.user.engagement.service.WidgetService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean requestAddWidget(android.content.ComponentName r20, java.lang.String r21, java.lang.String r22, org.json.JSONObject r23, boolean r24, kotlin.jvm.functions.Function3<? super com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType, ? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> r25, com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType r26, boolean r27) {
        /*
            r19 = this;
            java.lang.String r0 = "widgetComponent"
            r6 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "widgetType"
            r5 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0Hyk r2 = X.C462870Hyk.a
            monitor-enter(r2)
            long r10 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lee
            android.content.Context r0 = X.C463110Hz8.LIZIZ()     // Catch: java.lang.Throwable -> Lee
            boolean r0 = com.ss.android.common.util.ToolUtils.isMainProcess(r0)     // Catch: java.lang.Throwable -> Lee
            r13 = 1
            r9 = r25
            if (r0 == 0) goto Lba
            X.0Hiv r0 = X.C462870Hyk.c     // Catch: java.lang.Throwable -> Lee
            if (r0 != 0) goto L34
            com.bytedance.user.engagement.common.service.SettingsServiceImpl r0 = com.bytedance.user.engagement.common.service.SettingsServiceImpl.LIZ     // Catch: java.lang.Throwable -> Lee
            com.bytedance.user.engagement.common.settings.OnlineSettings r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Lee
            X.0Hiv r0 = r0.LJJIJIIJI()     // Catch: java.lang.Throwable -> Lee
            X.C462870Hyk.c = r0     // Catch: java.lang.Throwable -> Lee
        L34:
            if (r27 == 0) goto L7a
            X.0Hyo r1 = com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType.Companion     // Catch: java.lang.Throwable -> Lee
            X.0Hiv r0 = X.C462870Hyk.c     // Catch: java.lang.Throwable -> Lee
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> Lee
            int r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Lee
            r1.getClass()     // Catch: java.lang.Throwable -> Lee
            com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType r1 = X.C462910Hyo.LIZ(r0)     // Catch: java.lang.Throwable -> Lee
            com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType r0 = com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType.UNKNOWN     // Catch: java.lang.Throwable -> Lee
            if (r1 != r0) goto L7a
            java.lang.String r1 = "WidgetAddServiceImpl"
            java.lang.String r0 = "[requestAddWidget]defaultWidgetAddAbilityType is unknown ,force request settings now"
            X.C463080Hz5.LIZ(r1, r0)     // Catch: java.lang.Throwable -> Lee
            com.bytedance.user.engagement.widget.service.impl.WidgetSettingsServiceImpl r0 = com.bytedance.user.engagement.widget.service.impl.WidgetSettingsServiceImpl.LIZ     // Catch: java.lang.Throwable -> Lee
            r0.LIZ(r13, r13)     // Catch: java.lang.Throwable -> Lee
            com.bytedance.user.engagement.common.service.SettingsServiceImpl r0 = com.bytedance.user.engagement.common.service.SettingsServiceImpl.LIZ     // Catch: java.lang.Throwable -> Lee
            com.bytedance.user.engagement.common.settings.OnlineSettings r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Lee
            X.0Hiv r0 = r0.LJJIJIIJI()     // Catch: java.lang.Throwable -> Lee
            X.C462870Hyk.c = r0     // Catch: java.lang.Throwable -> Lee
            java.lang.String r3 = "WidgetAddServiceImpl"
            java.lang.String r1 = "[requestAddWidget]after settings request defaultWidgetAddAbilityType is "
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> Lee
            int r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Lee
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r0)     // Catch: java.lang.Throwable -> Lee
            X.C463080Hz5.LIZ(r3, r0)     // Catch: java.lang.Throwable -> Lee
        L7a:
            r0 = r26
            if (r0 == 0) goto L83
            X.0Hyz r4 = r2.LIZIZ(r0)     // Catch: java.lang.Throwable -> Lee
            goto L87
        L83:
            X.0Hyz r4 = r2.LIZ()     // Catch: java.lang.Throwable -> Lee
        L87:
            if (r4 != 0) goto L93
            java.lang.String r1 = "WidgetAddServiceImpl"
            java.lang.String r0 = "[requestAddWidget]requestAddWidget failed because cur device no support IWidgetAddAbility"
            X.C463080Hz5.LIZ(r1, r0)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r3 = "no available widget add ability"
            goto Lc3
        L93:
            java.lang.String r3 = "WidgetAddServiceImpl"
            java.lang.String r1 = "[requestAddWidget]add widget by "
            java.lang.String r0 = r4.LJ()     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r0)     // Catch: java.lang.Throwable -> Lee
            X.C463080Hz5.LIZ(r3, r0)     // Catch: java.lang.Throwable -> Lee
            if (r24 == 0) goto Lb0
            java.lang.String r1 = "WidgetAddServiceImpl"
            java.lang.String r0 = "[requestAddWidget]hook ActivityThread for monitor widget add result"
            X.C463080Hz5.LIZ(r1, r0)     // Catch: java.lang.Throwable -> Lee
            com.bytedance.user.engagement.common.helper.ComponentLaunchMonitorHelper r0 = com.bytedance.user.engagement.common.helper.ComponentLaunchMonitorHelper.a     // Catch: java.lang.Throwable -> Lee
            r0.LIZ(r2)     // Catch: java.lang.Throwable -> Lee
        Lb0:
            r8 = r23
            r7 = r22
            boolean r0 = r4.LJIIL(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lee
            monitor-exit(r2)
            return r0
        Lba:
            java.lang.String r1 = "WidgetAddServiceImpl"
            java.lang.String r0 = "[requestAddWidget]cur ability only support for main process"
            X.C463080Hz5.LIZ(r1, r0)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r3 = "cur ability only support in main process"
        Lc3:
            if (r9 == 0) goto Le1
            X.0Hiv r0 = X.C462870Hyk.c     // Catch: java.lang.Throwable -> Lee
            if (r0 == 0) goto Ld8
            int r1 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Lee
            X.0Hyo r0 = com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType.Companion     // Catch: java.lang.Throwable -> Lee
            r0.getClass()     // Catch: java.lang.Throwable -> Lee
            com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType r1 = X.C462910Hyo.LIZ(r1)     // Catch: java.lang.Throwable -> Lee
            if (r1 != 0) goto Lda
        Ld8:
            com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType r1 = com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType.UNKNOWN     // Catch: java.lang.Throwable -> Lee
        Lda:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)     // Catch: java.lang.Throwable -> Lee
            r9.invoke(r1, r0, r3)     // Catch: java.lang.Throwable -> Lee
        Le1:
            X.0Hyl r12 = X.C462880Hyl.a     // Catch: java.lang.Throwable -> Lee
            r16 = -1
            r14 = r10
            r18 = r3
            r12.LJJ(r13, r14, r16, r18)     // Catch: java.lang.Throwable -> Lee
            monitor-exit(r2)
            r0 = 0
            return r0
        Lee:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.user.engagement.widget.WidgetServiceImpl.requestAddWidget(android.content.ComponentName, java.lang.String, java.lang.String, org.json.JSONObject, boolean, kotlin.jvm.functions.Function3, com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType, boolean):boolean");
    }
}
