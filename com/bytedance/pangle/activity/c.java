package com.bytedance.pangle.activity;

import O.O;
import X.C2233141CLt;
import android.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.ComponentManager;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.pangle.transform.ZeusTransformUtils;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.pangle.util.j;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* loaded from: classes3.dex */
public final class c {
    public static Class a() {
        Class<?> cls = null;
        for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
            if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                cls = cls2;
            }
        }
        return cls;
    }

    public static void a(Activity activity) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(MethodUtils.getAccessibleMethod(Activity.class, "convertToTranslucent", a(), ActivityOptions.class), activity, new Object[]{null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(MethodUtils.getAccessibleMethod(Activity.class, "getActivityOptions", new Class[0]), activity, new Object[0])});
        } catch (Throwable unused) {
        }
    }

    public static void a(Activity activity, View view) {
        Object field;
        if (view == null) {
            return;
        }
        try {
            Object field2 = FieldUtils.readField(view, "mListenerInfo");
            if (field2 != null && (field = FieldUtils.readField(field2, "mOnClickListener")) != null) {
                String name = field.getClass().getName();
                if (name.startsWith(C2233141CLt.class.getName()) || name.startsWith(View.class.getName())) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new a(activity, view.getId(), (String) FieldUtils.readField(field, "mMethodName")));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.act.c", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/activity_pangle", "checkOnClickListener failed!".concat(String.valueOf(view)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i < viewGroup.getChildCount()) {
                    a(activity, viewGroup.getChildAt(i));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(b bVar, Bundle bundle) {
        String strConcat;
        List<String> list;
        if (!Zeus.hasInit()) {
            bVar.zeusSuperOnCreate(null);
            bVar.finish();
            return;
        }
        Intent intent = bVar.getIntent();
        String pluginPkgName = bVar.getPluginPkgName();
        Plugin plugin = bVar.getPlugin();
        intent.setExtrasClassLoader(plugin.mClassLoader);
        IntentUtils.a(intent);
        String stringExtra = intent.getStringExtra("targetPlugin");
        if (TextUtils.isEmpty(stringExtra) && (list = ComponentManager.stubActivity2TargetActivities.get(bVar.getClass().getName())) != null && list.size() == 1) {
            stringExtra = list.get(0);
            intent.putExtra("targetPlugin", stringExtra);
        }
        if (plugin.isLoaded() && !TextUtils.isEmpty(stringExtra)) {
            ActivityInfo activityInfo = plugin.pluginActivities.get(stringExtra);
            if (activityInfo == null) {
                ZeusLogger.w("Zeus/activity_pangle", O.C("Have you declared ", stringExtra, " in plugin's AndroidManifest.xml!"));
                bVar.zeusSuperOnCreate(null);
                bVar.finish();
            }
            int i = -1;
            try {
                IPluginActivity iPluginActivity = (IPluginActivity) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(plugin.mClassLoader, stringExtra).newInstance();
                FieldUtils.writeField(iPluginActivity, "mApplication", bVar.getApplication());
                bVar.setTargetActivity(iPluginActivity);
                iPluginActivity.setPluginProxyActivity(bVar, plugin);
                i = activityInfo.theme;
                bVar.zeusSuperSetTheme(i);
                TypedArray typedArrayObtainStyledAttributes = ((Activity) bVar).getTheme().obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent});
                if (typedArrayObtainStyledAttributes.getBoolean(typedArrayObtainStyledAttributes.getIndex(0), false)) {
                    a((Activity) bVar);
                }
                typedArrayObtainStyledAttributes.recycle();
                iPluginActivity.attachBaseContext(bVar.getBaseContext());
                try {
                    int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation((Activity) bVar);
                    int i2 = activityInfo.screenOrientation;
                    if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != i2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation((Activity) bVar, i2);
                    }
                } catch (IllegalStateException unused) {
                }
                iPluginActivity.onCreate(bundle);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.act.c", "a", "java/lang/Exception", ProfileManager.VERSION);
                if (e instanceof IllegalStateException) {
                    strConcat = "activityTheme:".concat(String.valueOf(i));
                } else {
                    strConcat = "";
                }
                throw new RuntimeException(strConcat, e);
            }
        }
        try {
            bVar.zeusSuperOnCreate(null);
            ZeusLogger.w("Zeus/activity_pangle", O.C("Cant start pluginActivity, plugin load failed! pluginPkgName: ", pluginPkgName, " targetActivity: ", stringExtra));
            bVar.finish();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pan24.act.c", "a", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e2);
        }
    }

    public static void a(b bVar, Context context) {
        if (!Zeus.hasInit()) {
            bVar.zeusSuperAttachBaseContext(context);
            return;
        }
        String pluginPkgName = bVar.getPluginPkgName();
        boolean zLoadPlugin = PluginManager.getInstance().loadPlugin(pluginPkgName);
        try {
            bVar.setPlugin(PluginManager.getInstance().getPlugin(pluginPkgName));
            if (zLoadPlugin) {
                bVar.zeusSuperAttachBaseContext(ZeusTransformUtils.wrapperContext(context, pluginPkgName));
                FieldUtils.writeField(bVar, "mResources", (Object) null);
            } else {
                bVar.zeusSuperAttachBaseContext(context);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.act.c", "a", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void a(Resources.Theme theme, int i, Throwable th) {
        throw new RuntimeException(O.C("Res: ", theme.getResources().getClass().getName(), " path:", j.b(theme.getResources().getAssets()), " resId:", Integer.valueOf(i)), th);
    }
}
