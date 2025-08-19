package com.bytedance.android.push.permission.boot.service.impl;

import X.C0HAY;
import X.C0HI4;
import X.C0HTK;
import X.C0HZA;
import X.C319990CZm;
import X.C440770HAa;
import X.C450960HfX;
import X.C450990Hfa;
import X.C451060Hfh;
import X.C451140Hfp;
import X.C451230Hfy;
import X.InterfaceC451100Hfl;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.push.permission.boot.model.DialogClickType;
import com.bytedance.android.push.permission.boot.model.DialogType;
import com.bytedance.android.push.permission.boot.model.SdkSupportType;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import com.bytedance.android.service.manager.push.PushExternalService;
import com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.support.IPushCommonSupport;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class PermissionBootEventServiceImpl implements InterfaceC451100Hfl {
    public static final PermissionBootEventServiceImpl LIZ = new PermissionBootEventServiceImpl();

    public static boolean LIZ(Activity activity) {
        if (HeliosOptimize.shouldSkip(102609, activity)) {
            return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
        }
        Object[] objArr = {"android.permission.POST_NOTIFICATIONS"};
        if (HeliosOptimize.shouldSkip(102609, activity, objArr)) {
            return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-255000560));
        extraInfo.setHashTokenValue(-255000560);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102609, "android/app/Activity", "shouldShowRequestPermissionRationale", activity, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static Map LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IPushCommonSupport pushCommonSupport = PushCommonSupport.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(pushCommonSupport, "PushCommonSupport.getInstance()");
        Map<String, String> httpCommonParams = pushCommonSupport.getPushCommonParamService().getHttpCommonParams(linkedHashMap);
        String str = httpCommonParams.get("os_version");
        if (str != null) {
            linkedHashMap.put("os_version", str);
        }
        String str2 = httpCommonParams.get("os_detail_type");
        if (str2 != null) {
            linkedHashMap.put("os_detail_type", str2);
        }
        String str3 = httpCommonParams.get("device_manufacturer");
        if (str3 != null) {
            linkedHashMap.put("device_manufacturer", str3);
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC451100Hfl
    public void onAuthKillAppEvent(C450990Hfa c450990Hfa) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("strategy_version", c450990Hfa.LJ());
        jSONObject.put("request_id", c450990Hfa.LIZIZ());
        jSONObject.put("scenes", c450990Hfa.LIZJ());
        jSONObject.put("category", c450990Hfa.LIZLLL());
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
        Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
        pushExternalService.getMultiProcessEventSenderService().onEventV3("bdpush_auth_kill_app", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, android.app.Activity] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Integer] */
    public static void LJII(Intent intent) {
        T t2;
        T t3;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Bundle extras = intent.getExtras();
        T t4 = 0;
        if (extras != null) {
            t2 = extras.get("enable_show_gif");
        } else {
            t2 = 0;
        }
        objectRef.element = t2;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Bundle extras2 = intent.getExtras();
        if (extras2 != null) {
            t3 = extras2.get("enable_clear_channel");
        } else {
            t3 = 0;
        }
        objectRef2.element = t3;
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        Bundle extras3 = intent.getExtras();
        if (extras3 != null) {
            t4 = extras3.get("scenes");
        }
        objectRef3.element = t4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onNotificationSettingsPageJump]enableShowGif:");
        sb.append(objectRef.element);
        C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb));
        if (objectRef.element == 0) {
            objectRef.element = 0;
        }
        if (objectRef2.element == 0) {
            objectRef2.element = 0;
        }
        if (objectRef3.element == 0) {
            objectRef3.element = "";
        }
        Object objLIZ = C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class);
        Intrinsics.checkExpressionValueIsNotNull(objLIZ, "SettingsManager.obtain(\n…ngs::class.java\n        )");
        C451140Hfp c451140HfpLJLIL = ((PushOnlineSettings) objLIZ).LJLIL();
        long j = c451140HfpLJLIL.LIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = 0L;
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        C451230Hfy c451230HfyLIZ = C451230Hfy.LIZ();
        Intrinsics.checkExpressionValueIsNotNull(c451230HfyLIZ, "SysDialogActivityLifecycleObserver.getIns()");
        objectRef4.element = c451230HfyLIZ.getTopActivity();
        final C450960HfX c450960HfX = new C450960HfX(jCurrentTimeMillis, longRef, j, objectRef3, objectRef, objectRef2, longRef2, c451140HfpLJLIL, objectRef4);
        C451230Hfy.LIZ().addObserver(c450960HfX);
        C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HfZ
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                if (longRef.element == 0) {
                    C0HZA.LJIIIZ("PermissionBootEventServiceImpl", "[onNotificationSettingsPageJump]jump settings page failed because timeout");
                    C451230Hfy.LIZ().deleteObserver(c450960HfX);
                    PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
                    String string = objectRef3.element.toString();
                    T t5 = objectRef.element;
                    if (t5 != 0) {
                        int iIntValue = ((Integer) t5).intValue();
                        T t6 = objectRef2.element;
                        if (t6 != 0) {
                            int iIntValue2 = ((Integer) t6).intValue();
                            permissionBootEventServiceImpl.getClass();
                            PermissionBootEventServiceImpl.LJI(0, iIntValue, iIntValue2, string);
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
            }
        }, c451140HfpLJLIL.LIZJ);
    }

    public final void LJIIIZ(final String str, final boolean z) {
        ThreadPlus.runOnChildThread(new Runnable() { // from class: X.0Hf1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                Map<String, String> uiAdaptationParams = C452680HiJ.LIZ(C0HAY.LIZ);
                Intrinsics.checkExpressionValueIsNotNull(uiAdaptationParams, "uiAdaptationParams");
                for (Map.Entry entry : ((HashMap) uiAdaptationParams).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                PermissionBootEventServiceImpl.LIZ.getClass();
                for (Map.Entry entry2 : ((LinkedHashMap) PermissionBootEventServiceImpl.LIZIZ()).entrySet()) {
                    jSONObject.put((String) entry2.getKey(), entry2.getValue());
                }
                jSONObject.put("result", z);
                jSONObject.put("msg", str);
                PushServiceManager pushServiceManager = PushServiceManager.get();
                Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
                PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
                Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
                pushExternalService.getMultiProcessEventSenderService().onEventV3("show_gif_permission_page_result", jSONObject);
            }
        });
    }

    @Override // X.InterfaceC451100Hfl
    public void onAuthStatusChangeEvent(C451060Hfh c451060Hfh, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("strategy_version", c451060Hfh.LJFF);
        jSONObject.put("request_id", c451060Hfh.LIZ);
        jSONObject.put("scenes", c451060Hfh.LIZIZ);
        jSONObject.put("category", c451060Hfh.LIZJ);
        jSONObject.put("notification_status_new", str);
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
        Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
        pushExternalService.getMultiProcessEventSenderService().onEventV3("bdpush_auth_status_change", jSONObject);
    }

    public final void LJIIIIZZ(Method method, Object[] objArr) {
        String name;
        String name2;
        Object obj;
        Object obj2;
        String action;
        Object obj3;
        Object obj4;
        Object action2 = null;
        if (method != null) {
            name = method.getName();
        } else {
            name = null;
        }
        int i = 0;
        if (Intrinsics.areEqual(name, "startActivity")) {
            if (objArr != null) {
                int length = objArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    obj2 = objArr[i2];
                    if (obj2 instanceof Intent) {
                        break;
                    }
                }
                obj2 = null;
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof Intent)) {
                obj2 = null;
            }
            Intent intent = (Intent) obj2;
            if (intent != null) {
                action = intent.getAction();
            } else {
                action = null;
            }
            if (Intrinsics.areEqual(action, "android.content.pm.action.REQUEST_PERMISSIONS")) {
                Bundle extras = intent.getExtras();
                if (extras != null && (obj3 = extras.get("android.content.pm.extra.REQUEST_PERMISSIONS_NAMES")) != null) {
                    if (ArraysKt___ArraysKt.contains((String[]) obj3, "android.permission.POST_NOTIFICATIONS")) {
                        if (objArr != null) {
                            int length2 = objArr.length;
                            while (i < length2) {
                                obj4 = objArr[i];
                                if (obj4 instanceof Integer) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                            obj4 = null;
                        } else {
                            obj4 = null;
                        }
                        if (obj4 instanceof Integer) {
                            action2 = obj4;
                        }
                        final Integer num = (Integer) action2;
                        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hfe
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int iIntValue;
                                PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
                                Integer num2 = num;
                                if (num2 != null) {
                                    iIntValue = num2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                permissionBootEventServiceImpl.getClass();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[onDynamicRequestNotificationPermission]find dynamic notification permission request,requestCode:");
                                sb.append(iIntValue);
                                C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb));
                                if (iIntValue == 61521) {
                                    C0HZA.LIZIZ("PermissionBootEventServiceImpl", "[onDynamicRequestNotificationPermission]do nothing because special requestCode");
                                    return;
                                }
                                C0HZA.LIZIZ("PermissionBootEventServiceImpl", "[onDynamicRequestNotificationPermission]listen app status update");
                                Object objLIZ = C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class);
                                Intrinsics.checkExpressionValueIsNotNull(objLIZ, "SettingsManager.obtain(\n…:class.java\n            )");
                                new C451180Hft(new C451050Hfg(iIntValue, ((PushOnlineSettings) objLIZ).LJLIL())).LIZ();
                            }
                        });
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<*>");
            }
            if (intent != null) {
                action2 = intent.getAction();
            }
            if (Intrinsics.areEqual(action2, "android.settings.APP_NOTIFICATION_SETTINGS")) {
                LJII(intent);
                return;
            }
            return;
        }
        if (method != null) {
            name2 = method.getName();
        } else {
            name2 = null;
        }
        if (Intrinsics.areEqual(name2, "startActivities")) {
            if (objArr != null) {
                int length3 = objArr.length;
                for (int i3 = 0; i3 < length3; i3++) {
                    obj = objArr[i3];
                    if ((obj instanceof Object[]) && (obj instanceof Intent[])) {
                        break;
                    }
                }
                obj = null;
            } else {
                obj = null;
            }
            if (!(obj instanceof Intent[])) {
                obj = null;
            }
            Intent[] intentArr = (Intent[]) obj;
            if (intentArr != null) {
                int length4 = intentArr.length;
                while (i < length4) {
                    final Intent intent2 = intentArr[i];
                    if (Intrinsics.areEqual(intent2.getAction(), "android.settings.APP_NOTIFICATION_SETTINGS")) {
                        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hfo
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
                                Intent intent3 = intent2;
                                permissionBootEventServiceImpl.getClass();
                                PermissionBootEventServiceImpl.LJII(intent3);
                            }
                        });
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public final void LJIIJ(final String str, final String str2, final boolean z) {
        ThreadPlus.runOnChildThread(new Runnable() { // from class: X.0Hf3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                Map<String, String> uiAdaptationParams = C452680HiJ.LIZ(C0HAY.LIZ);
                Intrinsics.checkExpressionValueIsNotNull(uiAdaptationParams, "uiAdaptationParams");
                for (Map.Entry entry : ((HashMap) uiAdaptationParams).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                PermissionBootEventServiceImpl.LIZ.getClass();
                for (Map.Entry entry2 : ((LinkedHashMap) PermissionBootEventServiceImpl.LIZIZ()).entrySet()) {
                    jSONObject.put((String) entry2.getKey(), entry2.getValue());
                }
                jSONObject.put("result", z);
                jSONObject.put("msg", str);
                jSONObject.put("extra_msg", str2);
                PushServiceManager pushServiceManager = PushServiceManager.get();
                Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
                PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
                Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
                pushExternalService.getMultiProcessEventSenderService().onEventV3("try_show_gif_permission_page", jSONObject);
            }
        });
    }

    @Override // X.InterfaceC451100Hfl
    public void onAuthClickEvent(C451060Hfh c451060Hfh, DialogType dialogType, DialogClickType dialogClickType) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("strategy_version", c451060Hfh.LJFF);
        jSONObject.put("request_id", c451060Hfh.LIZ);
        jSONObject.put("scenes", c451060Hfh.LIZIZ);
        jSONObject.put("category", c451060Hfh.LIZJ);
        jSONObject.put("show_type", dialogType);
        jSONObject.put("click_type", dialogClickType.getType());
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
        Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
        pushExternalService.getMultiProcessEventSenderService().onEventV3("bdpush_auth_click", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    @Override // X.InterfaceC451100Hfl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAuthRequestEvent(X.C451000Hfb r5, com.bytedance.android.push.permission.boot.model.FrequencyControlResult r6, X.C451060Hfh r7) throws org.json.JSONException {
        /*
            r4 = this;
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            int r1 = r7.LJFF
            java.lang.String r0 = "strategy_version"
            r2.put(r0, r1)
            java.lang.String r1 = r7.LIZ
            java.lang.String r0 = "request_id"
            r2.put(r0, r1)
            java.lang.String r1 = r7.LIZIZ
            java.lang.String r0 = "scenes"
            r2.put(r0, r1)
            java.lang.String r1 = r7.LIZJ
            java.lang.String r0 = "category"
            r2.put(r0, r1)
            java.lang.String r1 = r7.LIZLLL
            java.lang.String r0 = "notification_status"
            r2.put(r0, r1)
            java.lang.String r3 = "frequency_control"
            if (r5 == 0) goto L70
            int r0 = r5.LIZIZ()
            r2.put(r3, r0)
            float r0 = r5.LIZJ()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "model_score"
            r2.put(r0, r1)
            float r0 = r5.LJFF()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "threshold"
            org.json.JSONObject r0 = r2.put(r0, r1)
            if (r0 == 0) goto L70
        L54:
            com.bytedance.android.service.manager.PushServiceManager r1 = com.bytedance.android.service.manager.PushServiceManager.get()
            java.lang.String r0 = "PushServiceManager.get()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            com.bytedance.android.service.manager.push.PushExternalService r1 = r1.getPushExternalService()
            java.lang.String r0 = "PushServiceManager.get().pushExternalService"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            com.bytedance.android.service.manager.push.interfaze.IMultiProcessEventSenderService r1 = r1.getMultiProcessEventSenderService()
            java.lang.String r0 = "bdpush_auth_request"
            r1.onEventV3(r0, r2)
            return
        L70:
            if (r6 != 0) goto L75
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L75:
            int r0 = r6.getValue()
            r2.put(r3, r0)
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl.onAuthRequestEvent(X.0Hfb, com.bytedance.android.push.permission.boot.model.FrequencyControlResult, X.0Hfh):void");
    }

    public static void LJI(int i, int i2, int i3, String str) {
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("scenes", str);
            PushServiceManager pushServiceManager = PushServiceManager.get();
            Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
            PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
            Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
            jSONObject.put("is_new_user", pushExternalService.isNewUserLaunch());
            jSONObject.put("jump_result", i);
            jSONObject.put("enable_show_gif", i2);
            jSONObject.put("enable_clear_channel", i3);
            if (C0HI4.LJIIIIZZ()) {
                str2 = "harmony";
            } else {
                str2 = "android";
            }
            jSONObject.put("os_detail_type", str2);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("rom_version", C0HI4.LIZJ);
            String strLIZ = C0HI4.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                jSONObject.put("extra_rom_version", strLIZ);
            }
            String str3 = Build.MANUFACTURER;
            Intrinsics.checkExpressionValueIsNotNull(str3, "Build.MANUFACTURER");
            String lowerCase = str3.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            jSONObject.put("device_manufacturer", lowerCase);
            PushServiceManager pushServiceManager2 = PushServiceManager.get();
            Intrinsics.checkExpressionValueIsNotNull(pushServiceManager2, "PushServiceManager.get()");
            PushExternalService pushExternalService2 = pushServiceManager2.getPushExternalService();
            Intrinsics.checkExpressionValueIsNotNull(pushExternalService2, "PushServiceManager.get().pushExternalService");
            pushExternalService2.getMultiProcessEventSenderService().onEventV3("bdpush_jump_sys_settings_page_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.PermissionBootEventServiceImpl", "onNotificationPermissionSettingsPageJumpResult", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PermissionBootEventServiceImpl", "[onNotificationPermissionSettingsPageJumpResult]error ", th);
        }
    }

    @Override // X.InterfaceC451100Hfl
    public void onAuthShowEvent(PermissionBootRequestParam permissionBootRequestParam, DialogType dialogType, C451060Hfh c451060Hfh, SdkSupportType sdkSupportType, JSONObject jSONObject) throws JSONException {
        final JSONObject jSONObject2 = new JSONObject();
        if (c451060Hfh.LJFF == 1) {
            jSONObject2.put("layout_type", dialogType.getTypeIndex());
        } else {
            jSONObject2.put("show_type", dialogType);
        }
        jSONObject2.put("strategy_version", c451060Hfh.LJFF);
        jSONObject2.put("request_id", c451060Hfh.LIZ);
        jSONObject2.put("scenes", c451060Hfh.LIZIZ);
        jSONObject2.put("category", c451060Hfh.LIZJ);
        jSONObject2.put("notification_status", c451060Hfh.LIZLLL);
        jSONObject2.put("sdk_support_type", sdkSupportType);
        jSONObject2.put("context_feature", jSONObject);
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
        Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
        pushExternalService.getClientFeatureService().getClientFeatureAsync(new IFeatureCallBack() { // from class: com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl.onAuthShowEvent.1
            @Override // com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack
            public final void onFeatureCallBack(JSONObject jSONObject3) throws JSONException {
                if (jSONObject3 != null) {
                    jSONObject2.put("client_feature", jSONObject3);
                }
                PushServiceManager pushServiceManager2 = PushServiceManager.get();
                Intrinsics.checkExpressionValueIsNotNull(pushServiceManager2, "PushServiceManager.get()");
                PushExternalService pushExternalService2 = pushServiceManager2.getPushExternalService();
                Intrinsics.checkExpressionValueIsNotNull(pushExternalService2, "PushServiceManager.get().pushExternalService");
                pushExternalService2.getMultiProcessEventSenderService().onEventV3("bdpush_auth_show", jSONObject2);
            }
        }, "event_bdpush_auth_show");
    }

    public static void LJFF(int i, int i2, int i3, int i4, long j, String str) {
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("scenes", str);
            PushServiceManager pushServiceManager = PushServiceManager.get();
            Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
            PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
            Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
            jSONObject.put("is_new_user", pushExternalService.isNewUserLaunch());
            jSONObject.put("are_notification_enabled", i);
            jSONObject.put("success_return_app", i2);
            jSONObject.put("settings_page_duration", j);
            jSONObject.put("enable_show_gif", i3);
            jSONObject.put("enable_clear_channel", i4);
            if (C0HI4.LJIIIIZZ()) {
                str2 = "harmony";
            } else {
                str2 = "android";
            }
            jSONObject.put("os_detail_type", str2);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("rom_version", C0HI4.LIZJ);
            String strLIZ = C0HI4.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                jSONObject.put("extra_rom_version", strLIZ);
            }
            String str3 = Build.MANUFACTURER;
            Intrinsics.checkExpressionValueIsNotNull(str3, "Build.MANUFACTURER");
            String lowerCase = str3.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            jSONObject.put("device_manufacturer", lowerCase);
            PushServiceManager pushServiceManager2 = PushServiceManager.get();
            Intrinsics.checkExpressionValueIsNotNull(pushServiceManager2, "PushServiceManager.get()");
            PushExternalService pushExternalService2 = pushServiceManager2.getPushExternalService();
            Intrinsics.checkExpressionValueIsNotNull(pushExternalService2, "PushServiceManager.get().pushExternalService");
            pushExternalService2.getMultiProcessEventSenderService().onEventV3("bdpush_finish_sys_settings_page_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.PermissionBootEventServiceImpl", "onNotificationPermissionSettingsPageFinishResult", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PermissionBootEventServiceImpl", "[onNotificationPermissionSettingsPageJumpResult]error ", th);
        }
    }

    public final void LIZJ(int i, int i2, String str, boolean z, boolean z2, String str2, int i3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (Build.VERSION.SDK_INT >= 24) {
            jSONObject.put("securityPatch", Build.VERSION.SECURITY_PATCH);
        }
        jSONObject.put("user_click_sys_dialog_reject", z2);
        jSONObject.put("request_code", i3);
        LIZLLL(str, "google", 0, i, z, str2, i2, jSONObject);
    }

    public final void LJ(int i, int i2, String str, int i3, String str2, String str3, boolean z) {
        int i4;
        String str4;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("scenes", str);
            PushServiceManager pushServiceManager = PushServiceManager.get();
            Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
            PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
            Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
            jSONObject.put("is_new_user", pushExternalService.isNewUserLaunch());
            jSONObject.put("sys_alert_style", i);
            jSONObject.put("request_code", i3);
            jSONObject.put("dialog_type", str2);
            jSONObject.put("push_type", i2);
            if (z) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            jSONObject.put("result_value", i4);
            jSONObject.put("error_msg", str3);
            if (C0HI4.LJIIIIZZ()) {
                str4 = "harmony";
            } else {
                str4 = "android";
            }
            jSONObject.put("os_detail_type", str4);
            int i5 = Build.VERSION.SDK_INT;
            jSONObject.put("os_api", i5);
            jSONObject.put("rom_version", C0HI4.LIZJ);
            if (i5 >= 24) {
                jSONObject.put("securityPatch", Build.VERSION.SECURITY_PATCH);
            }
            String strLIZ = C0HI4.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                jSONObject.put("extra_rom_version", strLIZ);
            }
            String str5 = Build.MANUFACTURER;
            Intrinsics.checkExpressionValueIsNotNull(str5, "Build.MANUFACTURER");
            String lowerCase = str5.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            jSONObject.put("device_manufacturer", lowerCase);
            LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(C0HAY.LIZ, LocalSettings.class);
            Intrinsics.checkExpressionValueIsNotNull(localSettings, "localSettings");
            C319990CZm c319990CZmLLFZ = localSettings.LLFZ();
            Integer num = c319990CZmLLFZ.LIZ.get(str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onGooglePermissionDialogRequestResult]index for ");
            sb.append(str2);
            sb.append(" :");
            sb.append(num);
            sb.append(' ');
            C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb));
            if (num != null) {
                jSONObject.put("dialog_show_index", num.intValue());
                Map<String, Integer> map = c319990CZmLLFZ.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(map, "sysDialogShowHistoryModel.sysDialogShowIndex");
                map.put(str2, Integer.valueOf(num.intValue() + 1));
            } else {
                jSONObject.put("dialog_show_index", 1);
                Map<String, Integer> map2 = c319990CZmLLFZ.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(map2, "sysDialogShowHistoryModel.sysDialogShowIndex");
                map2.put(str2, 2);
            }
            localSettings.LJLLILLLL(c319990CZmLLFZ);
            PushServiceManager pushServiceManager2 = PushServiceManager.get();
            Intrinsics.checkExpressionValueIsNotNull(pushServiceManager2, "PushServiceManager.get()");
            PushExternalService pushExternalService2 = pushServiceManager2.getPushExternalService();
            Intrinsics.checkExpressionValueIsNotNull(pushExternalService2, "PushServiceManager.get().pushExternalService");
            pushExternalService2.getMultiProcessEventSenderService().onEventV3("bdpush_guide_request", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.PermissionBootEventServiceImpl", "onNotificationPermissionDialogRequestResult", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PermissionBootEventServiceImpl", "[onGooglePermissionDialogRequestResult]error ", th);
        }
    }

    public static void LIZLLL(String str, String str2, int i, int i2, boolean z, String str3, int i3, JSONObject jSONObject) {
        int i4;
        String str4;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("scenes", str);
            PushServiceManager pushServiceManager = PushServiceManager.get();
            Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
            PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
            Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
            jSONObject.put("is_new_user", pushExternalService.isNewUserLaunch());
            jSONObject.put("dialog_type", str2);
            jSONObject.put("push_type", i);
            jSONObject.put("sys_alert_style", i2);
            if (z) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            jSONObject.put("click_value", i4);
            jSONObject.put("click_reason", str3);
            jSONObject.put("are_notification_enabled", i3);
            if (C0HI4.LJIIIIZZ()) {
                str4 = "harmony";
            } else {
                str4 = "android";
            }
            jSONObject.put("os_detail_type", str4);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("rom_version", C0HI4.LIZJ);
            String strLIZ = C0HI4.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                jSONObject.put("extra_rom_version", strLIZ);
            }
            String str5 = Build.MANUFACTURER;
            Intrinsics.checkExpressionValueIsNotNull(str5, "Build.MANUFACTURER");
            String lowerCase = str5.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            jSONObject.put("device_manufacturer", lowerCase);
            PushServiceManager pushServiceManager2 = PushServiceManager.get();
            Intrinsics.checkExpressionValueIsNotNull(pushServiceManager2, "PushServiceManager.get()");
            PushExternalService pushExternalService2 = pushServiceManager2.getPushExternalService();
            Intrinsics.checkExpressionValueIsNotNull(pushExternalService2, "PushServiceManager.get().pushExternalService");
            pushExternalService2.getMultiProcessEventSenderService().onEventV3("bdpush_push_guide_click", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.PermissionBootEventServiceImpl", "onNotificationPermissionDialogClickResultInternal", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PermissionBootEventServiceImpl", "error ", th);
        }
    }
}
