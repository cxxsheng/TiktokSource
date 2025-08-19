package com.ss.android.ugc.aweme.app.tea.deeplink_track;

import X.C01FV;
import X.C342901Eq;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ContextLancet {
    public static final Set<String> DEEPLINK_CATEGORIES = new HashSet();
    public static List<String> sIgnoreByFullNameList = Arrays.asList("androidx.fragment.app.FragmentActivity", "android.app.Activity", "com.bytedance.router.route.ActivityRoute", "com.bytedance.router.RouteManager", "com.bytedance.router.route.SysComponentRoute", "com.bytedance.router.SmartRoute", "androidx.core.content.ContextCompat");
    public static List<String> sIgnoreByContainsMethodList = Arrays.asList("_lancet_", "Lancet_");

    public static String toActivity(Intent intent) {
        if (intent == null) {
            return "";
        }
        ComponentName component = intent.getComponent();
        if (component != null && !TextUtils.isEmpty(component.getClassName())) {
            return component.getClassName();
        }
        return intent.getAction();
    }

    public void startActivity(Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            startActivityDelegate(intent, This.get(), "startActivity1");
            Origin.callVoid();
        }
    }

    public void startActivitySelf(Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            startActivityDelegate(intent, This.get(), "startActivitySelf1");
            Origin.callVoid();
        }
    }

    public static String collectionsToString(Collection<?> collection) {
        StringBuilder sb = new StringBuilder();
        if (collection == null) {
            return sb.toString();
        }
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append(";");
        }
        return sb.toString();
    }

    public static String getKeyContainerMd5(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(";");
        }
        return Md5Utils.hexDigest(sb.toString());
    }

    public void startActivity(Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            startActivityDelegate(intent, This.get(), "startActivity2");
            Origin.callVoid();
        }
    }

    public void startActivitySelf(Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            startActivityDelegate(intent, This.get(), "startActivitySelf2");
            Origin.callVoid();
        }
    }

    public static boolean canAppendStartInfo(Intent intent, String str) {
        if (intent == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.tea.dee1.con25", "canapsti", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(intent.resolveActivity(ApplicationHolder.getApplication().getPackageManager()).getClassName())) {
            intent.putExtra("key_d_in_out", "in");
            return true;
        }
        if (DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(str)) {
            intent.putExtra("key_d_in_out", "out");
            return true;
        }
        return false;
    }

    public static void logDeepLinkIntentIfNeeded(Intent intent, String str) throws JSONException {
        String stringExtra;
        C01FV c01fvLIZ;
        String string;
        if (!DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(str) || (c01fvLIZ = C342901Eq.LIZ((stringExtra = intent.getStringExtra("uri_string")))) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        TreeSet treeSet = new TreeSet();
        Bundle extras = intent.getExtras();
        try {
            for (String str2 : extras.keySet()) {
                Object obj = extras.get(str2);
                if (obj != null) {
                    treeSet.add(str2);
                    jSONObject.put(str2, obj);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.tea.dee1.con25", "ldeelinint2ifnee1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("uriString", stringExtra);
        eventMapBuilderNewBuilder.appendParam("bundle_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        eventMapBuilderNewBuilder.appendParam("categories", collectionsToString(intent.getCategories()));
        eventMapBuilderNewBuilder.appendParam("action", intent.getAction());
        eventMapBuilderNewBuilder.appendParam("data", intent.getData());
        eventMapBuilderNewBuilder.appendParam("flags", intent.getFlags());
        if (intent.getComponent() == null) {
            string = "";
        } else {
            string = intent.getComponent().toString();
        }
        eventMapBuilderNewBuilder.appendParam("component", string);
        eventMapBuilderNewBuilder.appendParam("package", intent.getPackage());
        eventMapBuilderNewBuilder.appendParam("scheme", intent.getScheme());
        eventMapBuilderNewBuilder.appendParam("type", intent.getType());
        eventMapBuilderNewBuilder.appendParam("key_md5", getKeyContainerMd5(treeSet));
        eventMapBuilderNewBuilder.appendParam("refactor_enable", c01fvLIZ.LIZJ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("deeplink_refactor_verify", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet", "com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet", "logDeepLinkIntentIfNeeded", "(Landroid/content/Intent;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void startActivityDelegate(Intent intent, Object obj, String str) {
        String name = obj.getClass().getName();
        if (canAppendStartInfo(intent, name)) {
            appendStartInfoIntoIntent(intent, ThreadMethodProxy.currentThread().getStackTrace(), name, obj);
        }
        logDeepLinkIntentIfNeeded(intent, name);
    }

    public static void appendStartInfoIntoIntent(Intent intent, StackTraceElement[] stackTraceElementArr, String str, Object obj) {
        if (intent != null && stackTraceElementArr != null) {
            for (int i = 3; i < stackTraceElementArr.length && i < 20; i++) {
                try {
                    StackTraceElement stackTraceElement = stackTraceElementArr[i];
                    String className = stackTraceElement.getClassName();
                    String methodName = stackTraceElement.getMethodName();
                    if (className != null && !sIgnoreByFullNameList.contains(className)) {
                        if (methodName != null) {
                            Iterator<String> it = sIgnoreByContainsMethodList.iterator();
                            while (it.hasNext()) {
                                if (methodName.contains(it.next())) {
                                    break;
                                }
                            }
                        }
                        String className2 = stackTraceElement.getClassName();
                        int lineNumber = stackTraceElement.getLineNumber();
                        String fileName = stackTraceElement.getFileName();
                        int iLastIndexOf = fileName.lastIndexOf(".");
                        String strSubstring = "";
                        if (iLastIndexOf > -1) {
                            strSubstring = fileName.substring(iLastIndexOf);
                        }
                        if (className2.contains("$")) {
                            className2 = className2.substring(0, className2.lastIndexOf("$"));
                        }
                        intent.putExtra("wrangler_activity_start_stack_info", className2 + strSubstring + Constants.COLON_SEPARATOR + lineNumber);
                        String activity = toActivity(intent);
                        String str2 = className2 + strSubstring + Constants.COLON_SEPARATOR + lineNumber;
                        String stackTraceString = Log.getStackTraceString(new RuntimeException());
                        if (stackTraceString.length() > 2048) {
                            stackTraceString = stackTraceString.substring(0, 2048);
                        }
                        intent.putExtra("key_d_to_which_activity", activity);
                        intent.putExtra("key_d_calling_point", str2);
                        intent.putExtra("key_d_calling_context", str);
                        intent.putExtra("key_d_calling_thread_name", ThreadMethodProxy.currentThread().getName());
                        intent.putExtra("key_d_calling_startactivity_call_stack", stackTraceString);
                        if (TextUtils.equals(intent.getStringExtra("key_d_in_out"), "out")) {
                            try {
                                Reflect.on(obj.getClass()).set("mContextLancetIntentOut", intent);
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.tea.dee1.con25", "apstiint7int2", "java/lang/Throwable", ProfileManager.VERSION);
                                return;
                            }
                        }
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ap.tea.dee1.con25", "apstiint7int2", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            }
        }
    }
}
