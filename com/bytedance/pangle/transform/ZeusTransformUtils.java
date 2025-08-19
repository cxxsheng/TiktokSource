package com.bytedance.pangle.transform;

import O.O;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.ComponentManager;
import com.bytedance.pangle.FileProvider;
import com.bytedance.pangle.PluginContext;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.activity.GenerateProxyActivity;
import com.bytedance.pangle.activity.GenerateProxyAppCompatActivity;
import com.bytedance.pangle.activity.IPluginActivity;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.pangle.receiver.PluginBroadcastReceiver;
import com.bytedance.pangle.res.PluginResources;
import com.bytedance.pangle.service.PluginIntentService;
import com.bytedance.pangle.service.PluginService;
import com.bytedance.pangle.service.client.ServiceManagerNative;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.pangle.wrapper.GenerateActivityWrapper;
import com.bytedance.pangle.wrapper.PluginActivityWrapper;
import com.bytedance.pangle.wrapper.PluginApplicationWrapper;
import com.bytedance.pangle.wrapper.PluginFragmentActivityWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
public class ZeusTransformUtils {
    public static Class fragmentClazz;
    public static HashMap<String, WeakReference<Context>> contextCache = new HashMap<>();
    public static boolean hasEnsure = false;
    public static HashMap<String, Constructor<View>> sConstructorMap = null;

    public static void ensureFragmentActivity() {
        if (hasEnsure) {
            return;
        }
        try {
            try {
                fragmentClazz = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(Zeus.class.getClassLoader(), "androidx.fragment.app.FragmentActivity");
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            fragmentClazz = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(Zeus.class.getClassLoader(), "androidx.fragment.app.FragmentActivity");
        }
        hasEnsure = true;
    }

    public static void clearConstructorCache() {
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                if (sConstructorMap == null) {
                    sConstructorMap = (HashMap) FieldUtils.readStaticField(LayoutInflater.class, "sConstructorMap");
                }
                Iterator it = new HashSet(sConstructorMap.keySet()).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!str.startsWith("android.view.") && !str.startsWith("android.widget.") && !str.startsWith("android.webkit.") && str.contains(".")) {
                        sConstructorMap.remove(str);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean equalsFragmentActivity(Class cls) {
        ensureFragmentActivity();
        Class cls2 = fragmentClazz;
        if (cls2 == null || cls != cls2) {
            return false;
        }
        return true;
    }

    public static int[] handleAttrBefore(int[] iArr) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        Arrays.sort(iArrCopyOf);
        return iArrCopyOf;
    }

    public static boolean instanceOfFragmentActivity(Object obj) {
        ensureFragmentActivity();
        Class cls = fragmentClazz;
        if (cls == null) {
            return false;
        }
        return cls.isInstance(obj);
    }

    public static boolean isSupportLibIso(String str) {
        try {
            return PluginManager.getInstance().getPlugin(str).mIsSupportLibIso;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Context convertProxy2PluginActivity(Context context) {
        try {
            if ((context instanceof GenerateProxyActivity) || (context instanceof GenerateProxyAppCompatActivity)) {
                return (Activity) FieldUtils.readField(context, "mTargetActivity");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.tra5.ZeusTransformUtils", "convertProxy2PluginActivity", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/load_pangle", "convertProxy2PluginActivity failed.", th);
        }
        return context;
    }

    public static String getAssetPaths(AssetManager assetManager) {
        StringBuilder sb = new StringBuilder();
        if (assetManager == null) {
            return "";
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 || (i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                Object[] objArr = (Object[]) MethodUtils.invokeMethod(assetManager, "getApkAssets", new Object[0]);
                if (objArr != null && objArr.length > 0) {
                    for (Object obj : objArr) {
                        sb.append((String) MethodUtils.invokeMethod(obj, "getAssetPath", new Object[0]));
                    }
                }
            } else {
                int iIntValue = ((Integer) MethodUtils.invokeMethod(assetManager, "getStringBlockCount", new Object[0])).intValue();
                for (int i2 = 0; i2 < iIntValue; i2++) {
                    try {
                        String str = (String) MethodUtils.invokeMethod(assetManager, "getCookieName", Integer.valueOf(i2 + 1));
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(str);
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.tra5.ZeusTransformUtils", "getAssetPaths", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/resources_pangle", "TransformUtils GetAssetsPaths error. ", th);
        }
        return sb.toString();
    }

    public static Activity getActivity(Object obj, String str) {
        return _getActivity(obj, str);
    }

    public static boolean instanceOf(Class cls, Object obj) {
        return instanceOf(obj, cls);
    }

    public static Context wrapperContext(Object obj, String str) {
        return wrapperContext(obj, str, null);
    }

    public static Class forName(String str, String str2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(Zeus.getPlugin(str2).mClassLoader, str);
    }

    public static Activity _getActivity(Object obj, String str) {
        try {
            Object objInvokeMethod = MethodUtils.invokeMethod(obj, "getActivity", new Object[0]);
            Activity activity = (Activity) wrapperContext(objInvokeMethod, str);
            if (activity instanceof GenerateProxyActivity) {
                return ((GenerateProxyActivity) activity).mTargetActivity;
            }
            if (!isSupportLibIso(str) && (activity instanceof GenerateProxyAppCompatActivity)) {
                return ((GenerateProxyAppCompatActivity) activity).mTargetActivity;
            }
            return (Activity) wrapperContext(objInvokeMethod, str);
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (NoSuchMethodException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        } catch (InvocationTargetException e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return null;
        }
    }

    public static Window getWindow(Activity activity, String str) {
        Window window = activity.getWindow();
        if (window == null) {
            try {
                return (Window) MethodUtils.invokeMethod(activity, "getWindow", new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.tra5.ZeusTransformUtils", "getWindow", "java/lang/Throwable", ProfileManager.VERSION);
                throw new RuntimeException(th);
            }
        }
        return window;
    }

    public static Context getWrapperFromCache(Object obj, String str) {
        HashMap<String, WeakReference<Context>> map = contextCache;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(System.identityHashCode(obj));
        WeakReference<Context> weakReference = map.get(StringBuilderCache.release(sb));
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static Context getContext(Object obj, String str) {
        try {
            Context context = (Context) MethodUtils.invokeMethod(obj, "getContext", new Object[0]);
            if (!isSupportLibIso(str) && instanceOfFragmentActivity(context)) {
                return wrapperContext(context, str);
            }
            if (context instanceof Activity) {
                return wrapperContext(context, str);
            }
            if (context instanceof Application) {
                return wrapperContext(context, str);
            }
            if (context instanceof PluginContext) {
                return context;
            }
            return wrapperContext(context, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "getContext", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Resources getResources(Object obj, String str) {
        try {
            Resources resources = (Resources) MethodUtils.invokeMethod(obj, "getResources", new Object[0]);
            if (resources == null) {
                return null;
            }
            if (resources instanceof PluginResources) {
                String str2 = (String) FieldUtils.readField(resources, "pluginPkg");
                if (TextUtils.isEmpty(str2)) {
                    if (getAssetPaths(resources.getAssets()).contains(O.C("/", str, "/version"))) {
                        return resources;
                    }
                } else if (TextUtils.equals(str2, str)) {
                    return resources;
                }
            }
            return PluginManager.getInstance().getPlugin(str).mResources;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "getResources", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static boolean instanceOf(Object obj, Class cls) {
        Object field;
        if (obj instanceof PluginContext) {
            return cls.isInstance(((PluginContext) obj).mOriginContext);
        }
        if (obj instanceof PluginActivityWrapper) {
            return cls.isInstance(((GenerateActivityWrapper) obj).mOriginActivity);
        }
        if (obj instanceof PluginFragmentActivityWrapper) {
            try {
                try {
                    field = ((PluginFragmentActivityWrapper) obj).getOriginActivity();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pan24.tra5.ZeusTransformUtils", "instanceOf", "java/lang/Throwable", ProfileManager.VERSION);
                    throw new RuntimeException(th);
                }
            } catch (Throwable unused) {
                field = FieldUtils.readField(obj, "mOriginActivity");
            }
            return cls.isInstance(field);
        }
        if (obj instanceof PluginApplicationWrapper) {
            return cls.isInstance(((PluginApplicationWrapper) obj).mOriginApplication);
        }
        if (obj instanceof GenerateProxyActivity) {
            return cls.isInstance(((GenerateProxyActivity) obj).mTargetActivity);
        }
        return cls.isInstance(obj);
    }

    public static Activity wrapperContext2Activity(Object obj, String str) {
        while (obj != null) {
            StringBuilder sb = new StringBuilder();
            Context contextWrapperContext = wrapperContext(obj, str, sb);
            if (contextWrapperContext instanceof Activity) {
                return (Activity) contextWrapperContext;
            }
            if (contextWrapperContext instanceof PluginContext) {
                obj = ((PluginContext) contextWrapperContext).mOriginContext;
            } else {
                throw new RuntimeException("强转失败 context:" + obj + " wrapperContext:" + contextWrapperContext + " log:" + ((Object) sb));
            }
        }
        return null;
    }

    public static Application wrapperContext2Application(Object obj, String str) {
        while (obj != null) {
            StringBuilder sb = new StringBuilder();
            Context contextWrapperContext = wrapperContext(obj, str, sb);
            if (contextWrapperContext instanceof Application) {
                return (Application) contextWrapperContext;
            }
            if (contextWrapperContext instanceof PluginContext) {
                obj = ((PluginContext) contextWrapperContext).mOriginContext;
            } else {
                throw new RuntimeException("强转失败 context:" + obj + " wrapperContext:" + contextWrapperContext + " log:" + ((Object) sb));
            }
        }
        return null;
    }

    public static Object wrapperContext2FragmentActivity(Object obj, String str) {
        while (obj != null) {
            StringBuilder sb = new StringBuilder();
            Context contextWrapperContext = wrapperContext(obj, str, sb);
            if (!isSupportLibIso(str) && instanceOfFragmentActivity(contextWrapperContext)) {
                return contextWrapperContext;
            }
            if (contextWrapperContext instanceof PluginContext) {
                obj = ((PluginContext) contextWrapperContext).mOriginContext;
            } else {
                throw new RuntimeException("强转失败 context:" + obj + " wrapperContext:" + contextWrapperContext + " log:" + ((Object) sb));
            }
        }
        return null;
    }

    public static void registerZeusActivityStub(String str, String[] strArr, String str2) {
        ComponentManager.registerActivity(str2, str, strArr);
    }

    public static void startActivity(Object obj, Intent intent, String str) {
        startActivity(obj, intent, null, str);
    }

    public static Object wrapperContextForParams(Object obj, Class cls, String str) {
        if (!(obj instanceof PluginService) && !(obj instanceof PluginIntentService) && (obj instanceof Context)) {
            Context contextConvertProxy2PluginActivity = convertProxy2PluginActivity(wrapperContext(obj, str));
            if (cls.isInstance(contextConvertProxy2PluginActivity)) {
                return contextConvertProxy2PluginActivity;
            }
        }
        return obj;
    }

    public static ComponentName startService(Object obj, Intent intent, String str) {
        if (obj instanceof Context) {
            return ServiceManagerNative.getInstance().startServiceNative((Context) obj, intent, str);
        }
        try {
            return (ComponentName) MethodUtils.invokeMethod(obj, "startService", intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "stser", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static boolean stopService(Object obj, Intent intent, String str) {
        if (obj instanceof Context) {
            return ServiceManagerNative.getInstance().stopServiceNative((Context) obj, intent, str);
        }
        try {
            return ((Boolean) MethodUtils.invokeMethod(obj, "stopService", intent)).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "stoser", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void unbindService(Object obj, ServiceConnection serviceConnection, String str) {
        if (obj instanceof Context) {
            ServiceManagerNative.getInstance().unbindServiceNative(serviceConnection);
            return;
        }
        try {
            MethodUtils.invokeMethod(obj, "unbindService", serviceConnection);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "unbser", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void unregisterReceiver(Object obj, PluginBroadcastReceiver pluginBroadcastReceiver, String str) {
        if (obj instanceof Context) {
            ComponentManager.unregisterReceiver((Context) obj, pluginBroadcastReceiver);
            return;
        }
        try {
            MethodUtils.invokeMethod(obj, "unregisterReceiver", pluginBroadcastReceiver);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "unr1rec4", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static int mapRes(int i, String str, String str2) {
        if (i < 2130706432) {
            return i;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(Zeus.getAppApplication().getResources(), str2, str, Zeus.getAppApplication().getPackageName());
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0 && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(Zeus.getAppApplication().getResources(), str2.replace("_", "."), str, Zeus.getAppApplication().getPackageName())) == 0) {
            ZeusLogger.d("Zeus/resources_pangle", "Cant find res, resName = " + str2 + ", pluginResId = " + i);
        }
        return iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
    }

    public static Object preCheckCast(Object obj, Class cls, String str) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Context)) {
            return obj;
        }
        boolean z = !cls.isInstance(obj);
        if (equalsFragmentActivity(cls)) {
            return wrapperContext2FragmentActivity(obj, str);
        }
        if (cls == Activity.class) {
            return wrapperContext2Activity(obj, str);
        }
        if (cls == Application.class) {
            return wrapperContext2Application(obj, str);
        }
        if ((obj instanceof PluginContext) && z) {
            return ((PluginContext) obj).mOriginContext;
        }
        if ((obj instanceof PluginFragmentActivityWrapper) && z) {
            try {
                try {
                    return ((PluginFragmentActivityWrapper) obj).getOriginActivity();
                } catch (Throwable unused) {
                    return FieldUtils.readField(obj, "mOriginActivity");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.tra5.ZeusTransformUtils", "preCheckCast", "java/lang/Throwable", ProfileManager.VERSION);
                throw new RuntimeException(th);
            }
        }
        if ((obj instanceof PluginActivityWrapper) && z) {
            return ((GenerateActivityWrapper) obj).mOriginActivity;
        }
        if ((obj instanceof PluginApplicationWrapper) && z) {
            return ((PluginApplicationWrapper) obj).mOriginApplication;
        }
        if ((obj instanceof GenerateProxyActivity) && z) {
            return ((GenerateProxyActivity) obj).mTargetActivity;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static Context getContextIfNeedWrap(Context context, Context context2, String str) {
        Object field;
        while (context2 != 0) {
            if (context2 instanceof IPluginActivity) {
                if (TextUtils.equals(((IPluginActivity) context2).getPluginPkgName(), str)) {
                    return null;
                }
                return context;
            }
            if (context2 instanceof PluginContext) {
                PluginContext pluginContext = (PluginContext) context2;
                if (TextUtils.equals(pluginContext.mPlugin.mPkgName, str)) {
                    return null;
                }
                return pluginContext.mOriginContext;
            }
            if (context2 instanceof PluginActivityWrapper) {
                GenerateActivityWrapper generateActivityWrapper = (GenerateActivityWrapper) context2;
                if (TextUtils.equals(generateActivityWrapper.pluginContext.mPlugin.mPkgName, str)) {
                    return null;
                }
                return generateActivityWrapper.mOriginActivity;
            }
            if (!isSupportLibIso(str) && (context2 instanceof PluginFragmentActivityWrapper)) {
                if (TextUtils.equals(context2.pluginContext.mPlugin.mPkgName, str)) {
                    return null;
                }
                try {
                    try {
                        field = context2.getOriginActivity();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pan24.tra5.ZeusTransformUtils", "getContextIfNeedWrap", "java/lang/Throwable", ProfileManager.VERSION);
                        throw new RuntimeException(th);
                    }
                } catch (Throwable unused) {
                    field = FieldUtils.readField(context2, "mOriginActivity");
                }
                return (Context) field;
            }
            if (context2 instanceof PluginApplicationWrapper) {
                PluginApplicationWrapper pluginApplicationWrapper = (PluginApplicationWrapper) context2;
                if (TextUtils.equals(pluginApplicationWrapper.mPluginContext.mPlugin.mPkgName, str)) {
                    return null;
                }
                return pluginApplicationWrapper.mOriginApplication;
            }
            if (context2.getResources() instanceof PluginResources) {
                Resources resources = context2.getResources();
                try {
                    String str2 = (String) FieldUtils.readField(resources, "pluginPkg");
                    if (TextUtils.isEmpty(str2)) {
                        if (!getAssetPaths(resources.getAssets()).contains(O.C("/", str, "/version"))) {
                            return context;
                        }
                    } else if (!TextUtils.equals(str2, str)) {
                        return context;
                    }
                } catch (Throwable th2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                return null;
            }
            if (context2 instanceof ContextWrapper) {
                try {
                    context2 = (Context) FieldUtils.readField(context2, "mBase");
                } catch (Throwable unused2) {
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            } else {
                return context;
            }
        }
        return null;
    }

    public static void handleAttrAfter(TypedArray typedArray, int[] iArr, int[] iArr2) {
        if (Arrays.equals(iArr, iArr2)) {
            return;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < iArr.length; i++) {
            map.put(Integer.valueOf(iArr[i]), Integer.valueOf(i));
        }
        HashMap map2 = new HashMap();
        for (int i2 = 0; i2 < iArr2.length; i2++) {
            map2.put(map.get(Integer.valueOf(iArr2[i2])), Integer.valueOf(i2));
        }
        try {
            int[] iArr3 = (int[]) FieldUtils.readField(typedArray, "mData");
            int[] iArrCopyOf = Arrays.copyOf(iArr3, iArr3.length);
            for (Integer num : map2.keySet()) {
                Integer num2 = (Integer) map2.get(num);
                if (!num.equals(num2)) {
                    System.arraycopy(iArr3, num.intValue() * 7, iArrCopyOf, num2.intValue() * 7, 7);
                }
            }
            System.arraycopy(iArrCopyOf, 0, iArr3, 0, iArr3.length);
        } catch (IllegalAccessException unused) {
            ZeusLogger.errReport("Zeus/resources_pangle", "read mData failed.");
        }
    }

    public static void setResult(Object obj, int i, String str) {
        if (obj instanceof Activity) {
            try {
                Object field = FieldUtils.readField(obj, "mProxyActivity");
                if (field != null) {
                    MethodUtils.invokeMethod(field, "setResult", Integer.valueOf(i));
                    return;
                }
            } catch (Exception unused) {
                ZeusLogger.d("Zeus/activity_pangle", "Cant find mProxyActivity, obj = ".concat(String.valueOf(obj)));
            }
        }
        try {
            MethodUtils.invokeMethod(obj, "setResult", Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "setResult", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static TypedArray obtainStyledAttributes(Object obj, int[] iArr, String str) {
        if (obj instanceof Context) {
            int[] iArrHandleAttrBefore = handleAttrBefore(iArr);
            TypedArray typedArrayObtainStyledAttributes = ((Context) obj).obtainStyledAttributes(iArrHandleAttrBefore);
            handleAttrAfter(typedArrayObtainStyledAttributes, iArrHandleAttrBefore, iArr);
            return typedArrayObtainStyledAttributes;
        }
        if (obj instanceof Resources.Theme) {
            int[] iArrHandleAttrBefore2 = handleAttrBefore(iArr);
            TypedArray typedArrayObtainStyledAttributes2 = ((Resources.Theme) obj).obtainStyledAttributes(iArrHandleAttrBefore2);
            handleAttrAfter(typedArrayObtainStyledAttributes2, iArrHandleAttrBefore2, iArr);
            return typedArrayObtainStyledAttributes2;
        }
        try {
            return (TypedArray) MethodUtils.invokeMethod(obj, "obtainStyledAttributes", iArr, new Class[]{int[].class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "obtainStyledAttributes", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Context wrapperContext(Object obj, String str, StringBuilder sb) {
        Context pluginContext;
        Application application;
        if (Zeus.getAppApplication() == null && (application = (Application) ((Context) obj).getApplicationContext()) != null) {
            Zeus.setAppContext(application);
        }
        if (obj == null) {
            if (sb != null) {
                sb.append("context1 == null");
                return null;
            }
            return null;
        }
        Context wrapperFromCache = getWrapperFromCache(obj, str);
        if (wrapperFromCache != null) {
            if (sb != null) {
                sb.append("cache1:");
                sb.append(wrapperFromCache);
            }
            return wrapperFromCache;
        }
        Context context = (Context) obj;
        Context contextIfNeedWrap = getContextIfNeedWrap(context, context, str);
        if (contextIfNeedWrap == null) {
            if (sb != null) {
                sb.append("context2 == null");
                sb.append(obj);
            }
            return context;
        }
        if (!isSupportLibIso(str) && instanceOfFragmentActivity(contextIfNeedWrap)) {
            if (Looper.myLooper() == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
            }
            try {
                try {
                    pluginContext = new PluginFragmentActivityWrapper((Activity) contextIfNeedWrap, new PluginContext(contextIfNeedWrap, PluginManager.getInstance().getPlugin(str), false));
                    if (sb != null) {
                        sb.append("new PluginFragmentActivityWrapper:");
                        sb.append(pluginContext);
                    }
                } catch (Throwable unused) {
                    pluginContext = (Context) MethodUtils.invokeConstructor(PluginFragmentActivityWrapper.class, new Object[]{contextIfNeedWrap, new PluginContext(contextIfNeedWrap, PluginManager.getInstance().getPlugin(str), false)}, new Class[]{fragmentClazz, PluginContext.class});
                    if (sb != null) {
                        sb.append("new invokeConstructor:");
                        sb.append(pluginContext);
                    }
                }
            } catch (Throwable unused2) {
                if (sb != null) {
                    sb.append("context3 == null");
                    sb.append(contextIfNeedWrap);
                }
                return contextIfNeedWrap;
            }
        } else if (contextIfNeedWrap instanceof Activity) {
            if (Looper.myLooper() == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
            }
            pluginContext = new PluginActivityWrapper((Activity) contextIfNeedWrap, new PluginContext(contextIfNeedWrap, PluginManager.getInstance().getPlugin(str), false));
            if (sb != null) {
                sb.append("new PluginActivityWrapper:");
                sb.append(pluginContext);
            }
        } else if (contextIfNeedWrap instanceof Application) {
            pluginContext = new PluginApplicationWrapper((Application) contextIfNeedWrap, new PluginContext(contextIfNeedWrap, PluginManager.getInstance().getPlugin(str), true));
            if (sb != null) {
                sb.append("new PluginApplicationWrapper:");
                sb.append(pluginContext);
            }
        } else {
            pluginContext = new PluginContext(contextIfNeedWrap, PluginManager.getInstance().getPlugin(str), false);
            if (sb != null) {
                sb.append("new PluginContext:");
                sb.append(pluginContext);
            }
        }
        if (pluginContext != null) {
            contextCache.put(str + System.identityHashCode(contextIfNeedWrap), new WeakReference<>(pluginContext));
        }
        if (sb != null) {
            sb.append("cache2:");
            sb.append(pluginContext);
        }
        return pluginContext;
    }

    public static void setComponentEnabledSetting(PackageManager packageManager, ComponentName componentName, int i, int i2) {
        try {
            packageManager.setComponentEnabledSetting(componentName, i, i2);
        } catch (Throwable unused) {
        }
    }

    public static void startActivityForResult(Object obj, Intent intent, int i, String str) {
        startActivityForResult(obj, intent, i, null, str);
    }

    public static Uri getUriForFile(Context context, String str, File file, String str2) {
        try {
            return FileProvider.getUriForFile(file);
        } catch (NoClassDefFoundError unused) {
            return Uri.parse("");
        }
    }

    public static View inflate(LayoutInflater layoutInflater, XmlPullParser xmlPullParser, ViewGroup viewGroup, String str) {
        boolean z;
        if (viewGroup != null) {
            z = true;
        } else {
            z = false;
        }
        return inflate(layoutInflater, xmlPullParser, viewGroup, z, str);
    }

    public static View inflate(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, String str) {
        boolean z;
        if (viewGroup != null) {
            z = true;
        } else {
            z = false;
        }
        return inflate(layoutInflater, i, viewGroup, z, str);
    }

    public static View inflate(Context context, int i, ViewGroup viewGroup, String str) {
        if (!(context instanceof PluginContext) && !(context instanceof PluginActivityWrapper) && ((isSupportLibIso(str) || !(context instanceof PluginFragmentActivityWrapper)) && !(context instanceof PluginApplicationWrapper))) {
            context = wrapperContext(context, str);
        }
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        clearConstructorCache();
        View viewInflate = layoutInflater.inflate(i, viewGroup);
        clearConstructorCache();
        return viewInflate;
    }

    public static TypedArray obtainAttributes(Object obj, AttributeSet attributeSet, int[] iArr, String str) {
        if (obj instanceof Resources) {
            int[] iArrHandleAttrBefore = handleAttrBefore(iArr);
            TypedArray typedArrayObtainAttributes = ((Resources) obj).obtainAttributes(attributeSet, iArrHandleAttrBefore);
            handleAttrAfter(typedArrayObtainAttributes, iArrHandleAttrBefore, iArr);
            return typedArrayObtainAttributes;
        }
        try {
            return (TypedArray) MethodUtils.invokeMethod(obj, "obtainAttributes", attributeSet, iArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "obtainAttributes", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static TypedArray obtainStyledAttributes(Object obj, AttributeSet attributeSet, int[] iArr, String str) {
        if (obj instanceof Context) {
            int[] iArrHandleAttrBefore = handleAttrBefore(iArr);
            TypedArray typedArrayObtainStyledAttributes = ((Context) obj).obtainStyledAttributes(attributeSet, iArrHandleAttrBefore);
            handleAttrAfter(typedArrayObtainStyledAttributes, iArrHandleAttrBefore, iArr);
            return typedArrayObtainStyledAttributes;
        }
        try {
            return (TypedArray) MethodUtils.invokeMethod(obj, "obtainStyledAttributes", attributeSet, iArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "obtainStyledAttributes", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Intent registerReceiver(Object obj, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, String str) {
        if (obj instanceof Context) {
            return ComponentManager.registerReceiver((Context) obj, pluginBroadcastReceiver, intentFilter, str);
        }
        try {
            return (Intent) MethodUtils.invokeMethod(obj, "registerReceiver", pluginBroadcastReceiver, intentFilter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void requestPermissions(Object obj, String[] strArr, int i, String str) throws NoSuchFieldException, SecurityException {
        if (obj instanceof IPluginActivity) {
            ((IPluginActivity) obj)._requestPermissions(strArr, i);
            return;
        }
        if (obj instanceof Activity) {
            try {
                Object field = FieldUtils.readField(obj, "mOriginActivity");
                if (field != null) {
                    obj = field;
                }
            } catch (IllegalAccessException unused) {
            }
        }
        try {
            MethodUtils.invokeMethod(obj, "requestPermissions", strArr, Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "reper4", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void startActivity(Object obj, Intent intent, Bundle bundle, String str) {
        try {
            ComponentManager.startActivity(obj, intent, bundle, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.tra5.ZeusTransformUtils", "stac", "java/lang/Throwable", ProfileManager.VERSION);
            if (obj instanceof Context) {
                ComponentManager.startActivity((Context) obj, intent, bundle, str);
                return;
            }
            try {
                MethodUtils.invokeMethod(obj, "startActivity", new Object[]{intent, bundle}, new Class[]{Intent.class, Bundle.class});
            } catch (Throwable th2) {
                th2.addSuppressed(th);
                throw new RuntimeException(th2);
            }
        }
    }

    public static TypedArray obtainStyledAttributes(Object obj, int i, int[] iArr, String str) throws Resources.NotFoundException {
        if (obj instanceof Context) {
            int[] iArrHandleAttrBefore = handleAttrBefore(iArr);
            TypedArray typedArrayObtainStyledAttributes = ((Context) obj).obtainStyledAttributes(i, iArrHandleAttrBefore);
            handleAttrAfter(typedArrayObtainStyledAttributes, iArrHandleAttrBefore, iArr);
            return typedArrayObtainStyledAttributes;
        }
        if (obj instanceof Resources.Theme) {
            int[] iArrHandleAttrBefore2 = handleAttrBefore(iArr);
            TypedArray typedArrayObtainStyledAttributes2 = ((Resources.Theme) obj).obtainStyledAttributes(i, iArrHandleAttrBefore2);
            handleAttrAfter(typedArrayObtainStyledAttributes2, iArrHandleAttrBefore2, iArr);
            return typedArrayObtainStyledAttributes2;
        }
        try {
            return (TypedArray) MethodUtils.invokeMethod(obj, "obtainStyledAttributes", Integer.valueOf(i), iArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "obtainStyledAttributes", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void setResult(Object obj, int i, Intent intent, String str) {
        if (obj instanceof Activity) {
            try {
                Object field = FieldUtils.readField(obj, "mProxyActivity");
                if (field != null || (field = FieldUtils.readField(obj, "mOriginActivity")) != null) {
                    MethodUtils.invokeMethod(field, "setResult", Integer.valueOf(i), intent);
                    return;
                }
            } catch (Exception unused) {
            }
        }
        try {
            MethodUtils.invokeMethod(obj, "setResult", Integer.valueOf(i), intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "setResult", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static int getIdentifier(Object obj, String str, String str2, String str3, String str4) {
        if (obj instanceof Resources) {
            Resources resources = (Resources) obj;
            if (!TextUtils.equals("android", str3)) {
                str3 = str4;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, str, str2, str3);
        }
        try {
            return ((Integer) MethodUtils.invokeMethod(obj, "getIdentifier", str, str2, str3)).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "gide", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static boolean bindService(Object obj, Intent intent, ServiceConnection serviceConnection, int i, String str) {
        if (obj instanceof Context) {
            return ServiceManagerNative.getInstance().bindServiceNative((Context) obj, intent, serviceConnection, i, str);
        }
        try {
            return ((Boolean) MethodUtils.invokeMethod(obj, "bindService", new Object[]{intent, serviceConnection, Integer.valueOf(i)}, new Class[]{Intent.class, ServiceConnection.class, Integer.TYPE})).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "biser", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static View inflate(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, String str) throws Throwable {
        Context context = layoutInflater.getContext();
        if (!(context instanceof PluginContext) && !(context instanceof PluginActivityWrapper) && ((isSupportLibIso(str) || !(context instanceof PluginFragmentActivityWrapper)) && !(context instanceof PluginApplicationWrapper))) {
            Context contextWrapperContext = wrapperContext(context, str);
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            LayoutInflater.Factory2 factory2 = layoutInflater.getFactory2();
            layoutInflater = (LayoutInflater) contextWrapperContext.getSystemService("layout_inflater");
            if (isSupportLibIso(str)) {
                if (factory != null) {
                    try {
                        FieldUtils.writeField(layoutInflater, "mFactory", factory);
                    } catch (Throwable unused) {
                        ZeusLogger.w("Zeus/resources_pangle", "set Factory failed.");
                    }
                }
                if (factory2 != null) {
                    try {
                        FieldUtils.writeField(layoutInflater, "mFactory2", factory2);
                    } catch (Throwable unused2) {
                        ZeusLogger.w("Zeus/resources_pangle", "set Factory2 failed.");
                    }
                }
            }
        }
        clearConstructorCache();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, i, viewGroup, z);
        clearConstructorCache();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void startActivityForResult(Object obj, Intent intent, int i, Bundle bundle, String str) {
        try {
            ComponentManager.startActivityForResult(obj, intent, i, bundle, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.tra5.ZeusTransformUtils", "startActivityForResult", "java/lang/Throwable", ProfileManager.VERSION);
            if (obj instanceof Activity) {
                ComponentManager.startActivityForResult((Activity) obj, intent, i, bundle, str);
                return;
            }
            try {
                MethodUtils.invokeMethod(obj, "startActivityForResult", new Object[]{intent, Integer.valueOf(i), bundle}, new Class[]{Intent.class, Integer.TYPE, Bundle.class});
            } catch (Throwable th2) {
                th2.addSuppressed(th);
                throw new RuntimeException(th2);
            }
        }
    }

    public static View inflate(LayoutInflater layoutInflater, XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z, String str) {
        Context context = layoutInflater.getContext();
        if (!(context instanceof PluginContext) && !(context instanceof PluginActivityWrapper) && ((isSupportLibIso(str) || !(context instanceof PluginFragmentActivityWrapper)) && !(context instanceof PluginApplicationWrapper))) {
            context = wrapperContext(context, str);
        }
        LayoutInflater layoutInflater2 = (LayoutInflater) context.getSystemService("layout_inflater");
        clearConstructorCache();
        View viewInflate = layoutInflater2.inflate(xmlPullParser, viewGroup, z);
        clearConstructorCache();
        return viewInflate;
    }

    public static Intent registerReceiver(Object obj, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, int i, String str) {
        if (obj instanceof Context) {
            return ComponentManager.registerReceiver((Context) obj, pluginBroadcastReceiver, intentFilter, i, str);
        }
        try {
            return (Intent) MethodUtils.invokeMethod(obj, "registerReceiver", pluginBroadcastReceiver, intentFilter, Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Intent registerReceiver(Object obj, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, String str, Handler handler, String str2) {
        if (obj instanceof Context) {
            ZeusLogger.d("Zeus/receiver_pangle", "ZeusTransformUtils-registerReceiver-execute[4 params]");
            return ComponentManager.registerReceiver((Context) obj, pluginBroadcastReceiver, intentFilter, str, handler, str2);
        }
        try {
            return (Intent) MethodUtils.invokeMethod(obj, "registerReceiver", pluginBroadcastReceiver, intentFilter, str, handler);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static TypedArray obtainStyledAttributes(Object obj, AttributeSet attributeSet, int[] iArr, int i, int i2, String str) {
        if (obj instanceof Context) {
            int[] iArrHandleAttrBefore = handleAttrBefore(iArr);
            TypedArray typedArrayObtainStyledAttributes = ((Context) obj).obtainStyledAttributes(attributeSet, iArrHandleAttrBefore);
            handleAttrAfter(typedArrayObtainStyledAttributes, iArrHandleAttrBefore, iArr);
            return typedArrayObtainStyledAttributes;
        }
        if (obj instanceof Resources.Theme) {
            int[] iArrHandleAttrBefore2 = handleAttrBefore(iArr);
            TypedArray typedArrayObtainStyledAttributes2 = ((Resources.Theme) obj).obtainStyledAttributes(attributeSet, iArrHandleAttrBefore2, i, i2);
            handleAttrAfter(typedArrayObtainStyledAttributes2, iArrHandleAttrBefore2, iArr);
            return typedArrayObtainStyledAttributes2;
        }
        try {
            return (TypedArray) MethodUtils.invokeMethod(obj, "obtainStyledAttributes", attributeSet, iArr, Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "obtainStyledAttributes", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Intent registerReceiver(Object obj, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i, String str2) {
        if (obj instanceof Context) {
            return ComponentManager.registerReceiver((Context) obj, pluginBroadcastReceiver, intentFilter, str, handler, i, str2);
        }
        try {
            return (Intent) MethodUtils.invokeMethod(obj, "registerReceiver", pluginBroadcastReceiver, intentFilter, str, handler, Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusTransformUtils", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
