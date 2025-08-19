package com.example.ug.explore.api.widget.utils;

import X.C00CK;
import X.C1117860f5R;
import android.app.Application;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.DesktopAppInfo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class InstallStatusUtil {
    public static final InstallStatusUtil LIZ = new InstallStatusUtil();
    public static final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();

    public static ContentProviderClient LIZJ(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(1287122842);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static String LIZLLL(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1651956279);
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

    public static SparseArray LJI() {
        SparseArray sparseArray;
        String string = AppWidgetKevaHelper.LIZ().getString("keep_live_widget_ids_map", "{}");
        try {
            sparseArray = (SparseArray) new Gson().fromJson(string, new TypeToken<SparseArray<String>>() { // from class: X.0Ap7
            }.getType());
        } catch (Exception unused) {
            sparseArray = new SparseArray();
        }
        if (sparseArray == null) {
            return new SparseArray();
        }
        return sparseArray;
    }

    public static Map LJII() {
        String className;
        int iIntValue;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(applicationContext);
        ArrayList arrayList = new ArrayList();
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                arrayList.addAll(appWidgetManager.getInstalledProvidersForPackage(applicationContext.getPackageName(), null));
            } else {
                List<AppWidgetProviderInfo> installedProviders = appWidgetManager.getInstalledProviders();
                Intrinsics.checkNotNullExpressionValue(installedProviders, "getInstalledProviders(...)");
                for (AppWidgetProviderInfo appWidgetProviderInfo : installedProviders) {
                    if (Intrinsics.areEqual(LIZLLL(appWidgetProviderInfo.provider), applicationContext.getPackageName())) {
                        arrayList.add(appWidgetProviderInfo);
                    }
                }
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get appwidget list failed, message: ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "InstallStatusUtil", StringBuilderCache.release(sb));
        }
        HashMap map = new HashMap();
        SparseArray sparseArray = new SparseArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AppWidgetProviderInfo appWidgetProviderInfo2 = (AppWidgetProviderInfo) it.next();
            String className2 = appWidgetProviderInfo2.provider.getClassName();
            Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
            AppWidgetKey appWidgetKeyLIZ = C1117860f5R.LIZ(className2);
            if (appWidgetKeyLIZ == null || (className = appWidgetKeyLIZ.getValue()) == null) {
                className = appWidgetProviderInfo2.provider.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            }
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(appWidgetProviderInfo2.provider);
            int length = appWidgetIds.length;
            Integer num = (Integer) map.get(className);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            map.put(className, Integer.valueOf(iIntValue + length));
            if (length > 0) {
                Intrinsics.checkNotNull(appWidgetIds);
                for (int i : appWidgetIds) {
                    className.toString();
                    sparseArray.put(i, className);
                }
            }
        }
        AppWidgetKevaHelper.LIZ().storeString("keep_live_widget_ids_map", FormatExtensionKtKt.toJSONString(sparseArray));
        if (sparseArray.size() > 0) {
            AppWidgetKevaHelper.LIZ().storeString("ug_custom_key_widget_has_install", ProfileManager.VERSION);
            return map;
        }
        AppWidgetKevaHelper.LIZ().storeString("ug_custom_key_widget_has_install", "0");
        return map;
    }

    public static boolean LJIIIIZZ(AppWidgetKey key) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        if (LJ(AppContextManager.INSTANCE.getApplicationContext(), key).length == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public static boolean LIZIZ(AppWidgetKey appWidgetKey) throws Throwable {
        if (LJIIIIZZ(appWidgetKey)) {
            return true;
        }
        String[] strArr = {"com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.lite", "com.ss.hmos.ugc.aweme"};
        int i = 0;
        do {
            String str = strArr[i];
            LIZ.getClass();
            try {
                String strLJFF = LJFF(appWidgetKey, str);
                if (strLJFF != null && strLJFF.length() != 0) {
                    Iterable<DesktopAppInfo> arrayList = (List) new Gson().fromJson(strLJFF, new TypeToken<List<? extends DesktopAppInfo>>() { // from class: X.0I1L
                    }.getType());
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (DesktopAppInfo desktopAppInfo : arrayList) {
                        if (desktopAppInfo != null && Intrinsics.areEqual(desktopAppInfo.getName(), appWidgetKey.getValue()) && desktopAppInfo.getCount() > 0) {
                            return true;
                        }
                    }
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkWidgetStatusFromOtherApp: ");
                sb.append(e.getMessage());
                CrashlyticsWrapper.log(6, "InstallStatusUtil", StringBuilderCache.release(sb));
            }
            i++;
        } while (i < 3);
        return false;
    }

    public static boolean LJIIIZ(AppWidgetKey key, Function1 function1) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (function1 == null) {
            return LIZIZ(key);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InstallStatusUtil$isWidgetInstalledFromOtherApp$1(key, function1, null), 3, null);
        return false;
    }

    public static void LIZ(AppWidgetKey key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(key);
        if (clsLIZIZ == null) {
            return;
        }
        try {
            if (z) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                PackageManager packageManager = appContextManager.getApplicationContext().getPackageManager();
                if (packageManager != null) {
                    packageManager.setComponentEnabledSetting(new ComponentName(appContextManager.getApplicationContext(), (Class<?>) clsLIZIZ), 1, 1);
                    return;
                }
                return;
            }
            AppContextManager appContextManager2 = AppContextManager.INSTANCE;
            PackageManager packageManager2 = appContextManager2.getApplicationContext().getPackageManager();
            if (packageManager2 != null) {
                packageManager2.setComponentEnabledSetting(new ComponentName(appContextManager2.getApplicationContext(), (Class<?>) clsLIZIZ), 2, 1);
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change widget enabled failed, message: ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "InstallStatusUtil", StringBuilderCache.release(sb));
        }
    }

    public static int[] LJ(Context context, AppWidgetKey key) {
        ComponentName componentName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(key);
        if (clsLIZIZ != null) {
            componentName = new ComponentName(context, (Class<?>) clsLIZIZ);
        } else {
            componentName = null;
        }
        try {
            int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(componentName);
            Intrinsics.checkNotNull(appWidgetIds);
            return appWidgetIds;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get widget ids failed, error message is ");
            sb.append(e.getMessage());
            sb.append('.');
            CrashlyticsWrapper.log(6, "InstallStatusUtil", StringBuilderCache.release(sb));
            return new int[0];
        }
    }

    public static String LJFF(AppWidgetKey key, String appPackageName) throws Throwable {
        boolean z;
        Bundle bundleCall;
        String string;
        Intrinsics.checkNotNullParameter(appPackageName, "appPackageName");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Application application = ApplicationUtil.INSTANCE.getApplication();
            if (!Intrinsics.areEqual(application.getPackageName(), appPackageName) && C00CK.LIZ) {
                StringBuilder sb = new StringBuilder("getOtherAppWidgetStatus: ");
                ConcurrentHashMap<String, String> concurrentHashMap = LIZIZ;
                sb.append(concurrentHashMap);
                ALog.i("InstallStatusUtil", sb.toString());
                String str = concurrentHashMap.get(appPackageName);
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(application.getPackageManager(), appPackageName, 0) == null) {
                        concurrentHashMap.put(appPackageName, "");
                        return "";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("widget_name", key.getValue());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_widget_provider_from_other_app", eventMapBuilderNewBuilder.builder(), "com.example.ug.explore.api.widget.utils.InstallStatusUtil", "com.example.ug.explore.api.widget.utils.InstallStatusUtil", "getOtherAppWidgetStatus", "(Ljava/lang/String;Lcom/example/ug/explore/api/widget/AppWidgetKey;)Ljava/lang/String;", "0");
                    ContentProviderClient contentProviderClient = null;
                    try {
                        ContentProviderClient contentProviderClientLIZJ = LIZJ(application.getContentResolver(), Uri.parse("content://" + appPackageName + ".AppWidgetInstallFromOther"));
                        if (contentProviderClientLIZJ != null) {
                            try {
                                bundleCall = contentProviderClientLIZJ.call("", "", new Bundle());
                            } catch (Throwable th) {
                                th = th;
                                contentProviderClient = contentProviderClientLIZJ;
                                if (Build.VERSION.SDK_INT >= 24) {
                                    if (contentProviderClient != null) {
                                        contentProviderClient.close();
                                    }
                                } else if (contentProviderClient != null) {
                                    contentProviderClient.release();
                                }
                                throw th;
                            }
                        } else {
                            bundleCall = null;
                        }
                        if (Build.VERSION.SDK_INT >= 24) {
                            if (contentProviderClientLIZJ != null) {
                                contentProviderClientLIZJ.close();
                            }
                        } else if (contentProviderClientLIZJ != null) {
                            contentProviderClientLIZJ.release();
                        }
                        if (bundleCall == null || (string = bundleCall.getString("desktop_app_install_status")) == null) {
                            return null;
                        }
                        ALog.i("InstallStatusUtil", "getOtherAppWidgetStatus: ".concat(string));
                        concurrentHashMap.put(appPackageName, string);
                        return string;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    return concurrentHashMap.get(appPackageName);
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }
}
