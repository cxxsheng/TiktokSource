package com.ss.android.ugc.awemepushlib;

import X.AbstractC447610Ha8;
import X.C02ZK;
import X.C0HYE;
import X.C0HZ3;
import X.C0HZA;
import X.C447300HZd;
import X.C447390HZm;
import X.C447650HaC;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.lang.reflect.Method;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ActivityTaskManagerHookerForPushGifPermissionPage extends AbstractC447610Ha8 {
    public static volatile ActivityTaskManagerHookerForPushGifPermissionPage c;
    public boolean a;
    public C447390HZm b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    @Override // X.AbstractC447610Ha8
    public final C447650HaC LIZIZ(Object obj, Method method, Object[] objArr) {
        int i;
        final int iIntValue;
        C447650HaC c447650HaC = new C447650HaC();
        if (TextUtils.equals("startActivity", method.getName())) {
            int length = objArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                Object obj2 = objArr[i2];
                if (obj2 instanceof Intent) {
                    Intent intent = (Intent) obj2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[proxyMethodInvoke]startActivity intent#action:");
                    sb.append(intent.getAction());
                    C0HZA.LIZIZ("ActivityTaskManagerHookerForPushGifPermissionPage", StringBuilderCache.release(sb));
                    String strIntValue = "[proxyMethodInvoke]exception when parse requestCode :";
                    if (this.a && TextUtils.equals(intent.getAction(), "android.settings.APP_NOTIFICATION_SETTINGS")) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[proxyMethodInvoke]find push permission jump:");
                        sb2.append(Log.getStackTraceString(new Throwable()));
                        C0HZA.LJI("ActivityTaskManagerHookerForPushGifPermissionPage", StringBuilderCache.release(sb2));
                        final Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
                        try {
                            iIntValue = ((Integer) objArr[i3 + 4]).intValue();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.ActivityTaskManagerHookerForPushGifPermissionPage", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
                            C0HZA.LJFF("ActivityTaskManagerHookerForPushGifPermissionPage", "[proxyMethodInvoke]exception when parse requestCode :", th);
                            iIntValue = 0;
                        }
                        if (topActivity != null) {
                            PushImpl pushImpl = C447300HZd.LIZ;
                            ISysPermissionPageCallback iSysPermissionPageCallback = new ISysPermissionPageCallback() { // from class: com.ss.android.ugc.awemepushlib.ActivityTaskManagerHookerForPushGifPermissionPage.1
                                @Override // com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback
                                public void onUserDenied() {
                                    C0HZA.LJI("ActivityTaskManagerHookerForPushGifPermissionPage", "[proxyMethodInvoke]onUerDenied");
                                    if (iIntValue != 0) {
                                        try {
                                            Class cls = Integer.TYPE;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(Activity.class, "onActivityResult", cls, cls, Intent.class), topActivity, new Object[]{Integer.valueOf(iIntValue), 0, null});
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.s.a.u.awe.ActivityTaskManagerHookerForPushGifPermissionPage$1", "onUserDenied", "java/lang/Throwable", ProfileManager.VERSION);
                                            C0HZA.LJFF("ActivityTaskManagerHookerForPushGifPermissionPage", "[onUerGranted]exception when invoke startActivityForResult ", th2);
                                        }
                                    }
                                }

                                @Override // com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback
                                public void onUserGranted() {
                                    C0HZA.LJI("ActivityTaskManagerHookerForPushGifPermissionPage", "[proxyMethodInvoke]onUerGranted");
                                    if (iIntValue != 0) {
                                        try {
                                            Class cls = Integer.TYPE;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(Activity.class, "onActivityResult", cls, cls, Intent.class), topActivity, new Object[]{Integer.valueOf(iIntValue), 0, null});
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.s.a.u.awe.ActivityTaskManagerHookerForPushGifPermissionPage$1", "onUserGranted", "java/lang/Throwable", ProfileManager.VERSION);
                                            C0HZA.LJFF("ActivityTaskManagerHookerForPushGifPermissionPage", "[onUerGranted]exception when invoke startActivityForResult ", th2);
                                        }
                                    }
                                }
                            };
                            pushImpl.getClass();
                            c447650HaC.LIZ = PushServiceManager.get().getIPermissionBootExternalService().openSysPushSettingsPage("unknown", topActivity, iSysPermissionPageCallback);
                        }
                    }
                    if (this.b.LIZJ() && TextUtils.equals(intent.getAction(), "android.content.pm.action.REQUEST_PERMISSIONS")) {
                        try {
                            try {
                                strIntValue = ((Integer) objArr[i3 + 4]).intValue();
                                i = strIntValue;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.awe.ActivityTaskManagerHookerForPushGifPermissionPage", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
                                C0HZA.LJFF("ActivityTaskManagerHookerForPushGifPermissionPage", strIntValue, th2);
                                i = 0;
                            }
                            C0HZA.LJI("ActivityTaskManagerHookerForPushGifPermissionPage", "[proxyMethodInvoke]find permission request,requestCode:" + i);
                            Bundle extras = intent.getExtras();
                            if (extras != null && C0HYE.LIZIZ((String[]) extras.get("android.content.pm.extra.REQUEST_PERMISSIONS_NAMES"), "android.permission.POST_NOTIFICATIONS")) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[proxyMethodInvoke]find push permission request:");
                                sb3.append(Log.getStackTraceString(new Throwable()));
                                C0HZA.LJI("ActivityTaskManagerHookerForPushGifPermissionPage", StringBuilderCache.release(sb3));
                                if (this.b.LIZIZ().contains(Integer.valueOf(i))) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("[proxyMethodInvoke]find black requestCode:");
                                    sb4.append(i);
                                    C0HZA.LJI("ActivityTaskManagerHookerForPushGifPermissionPage", StringBuilderCache.release(sb4));
                                    c447650HaC.LIZ = true;
                                }
                                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                                JSONArray jSONArray = new JSONArray();
                                for (StackTraceElement stackTraceElement : stackTrace) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, stackTraceElement.getClassName());
                                    jSONObject.put("file_name", stackTraceElement.getFileName());
                                    jSONObject.put("method_name", stackTraceElement.getMethodName());
                                    jSONObject.put("line_number", stackTraceElement.getLineNumber());
                                    jSONArray.put(jSONObject);
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("request_code", i);
                                eventMapBuilderNewBuilder.appendParam("is_new_user", Boolean.valueOf(C0HZ3.LJIJJLI.LIZJ().LJJIIJZLJL));
                                eventMapBuilderNewBuilder.appendParam("stack_trace", jSONArray.toString());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("push_permission_dynamic_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.awemepushlib.ActivityTaskManagerHookerForPushGifPermissionPage", "com.ss.android.ugc.awemepushlib.ActivityTaskManagerHookerForPushGifPermissionPage", "proxyMethodInvoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Lcom/bytedance/push/proxy/MethodProxyResult;", "0");
                            }
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.awe.ActivityTaskManagerHookerForPushGifPermissionPage", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
                            C0HZA.LJII("ActivityTaskManagerHookerForPushGifPermissionPage", "[proxyMethodInvoke]error when parse push permission request ", th3);
                        }
                    }
                } else {
                    i3++;
                    i2++;
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[proxyMethodInvoke]intercept :");
            sb5.append(c447650HaC.LIZ);
            C0HZA.LJI("ActivityTaskManagerHookerForPushGifPermissionPage", StringBuilderCache.release(sb5));
        }
        return c447650HaC;
    }
}
