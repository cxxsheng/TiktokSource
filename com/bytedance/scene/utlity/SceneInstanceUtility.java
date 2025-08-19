package com.bytedance.scene.utlity;

import O.O;
import android.content.Context;
import android.os.Bundle;
import androidx.collection.RenamedSimpleArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;

/* loaded from: classes46.dex */
public final class SceneInstanceUtility {
    public static final RenamedSimpleArrayMap<String, Class<?>> LIZ = new RenamedSimpleArrayMap<>();

    public static boolean LIZJ(Scene scene) throws SecurityException {
        Class<?> cls = scene.getClass();
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return false;
        }
        int modifiers = cls.getModifiers();
        if (!Modifier.isPublic(modifiers)) {
            return false;
        }
        if (cls.isMemberClass() && !Modifier.isStatic(modifiers)) {
            return false;
        }
        for (Constructor<?> constructor : cls.getConstructors()) {
            if (constructor.getParameterTypes().length > 0) {
                return false;
            }
        }
        return true;
    }

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static Scene LIZ(Class<?> cls, Bundle bundle) {
        try {
            Scene scene = (Scene) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(scene.getClass().getClassLoader());
                scene.setArguments(bundle);
            }
            return scene;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.sce.utlity.SceneInstanceUtility", "getInstanceFromClass", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new InstantiationException("Unable to instantiate scene " + cls + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (java.lang.InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sce.utlity.SceneInstanceUtility", "getInstanceFromClass", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new InstantiationException("Unable to instantiate scene " + cls + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.sce.utlity.SceneInstanceUtility", "getInstanceFromClass", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            throw new InstantiationException("Unable to instantiate scene " + cls + ": could not find Scene constructor", e3);
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.sce.utlity.SceneInstanceUtility", "getInstanceFromClass", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            throw new InstantiationException("Unable to instantiate scene " + cls + ": calling Scene constructor caused an exception", e4);
        }
    }

    public static Scene LIZIZ(Context context, Bundle bundle, String str) {
        RenamedSimpleArrayMap<String, Class<?>> renamedSimpleArrayMap = LIZ;
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = renamedSimpleArrayMap.get(str);
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass == null) {
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), str);
                renamedSimpleArrayMap.put(str, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass);
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.sce.utlity.SceneInstanceUtility", "getInstanceFromClassName", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                throw new InstantiationException(O.C("Unable to instantiate scene ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
            }
        }
        return LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, bundle);
    }
}
