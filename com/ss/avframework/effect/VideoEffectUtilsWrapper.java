package com.ss.avframework.effect;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.EarlyAVLog;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class VideoEffectUtilsWrapper {
    public static final Object[] NO_ARGS = new Object[0];
    public static VideoEffectUtilsWrapper mVideoEffectUtilsWrapper;
    public Class<?> mEffectABConfig;
    public Class<?> mEffectApplicationInfo;
    public Class<?> mEffectSdk;
    public final List<ListenerHandler> mListenerHandlerList;
    public Class<?> mMessageCenter;
    public Class<?> mMessageCenterListener;
    public Method mMethodEffectSdkFlushAlgorithmModelFiles;
    public Method mMethodMessageCenterAddListener;
    public Method mMethodMessageCenterRemoveListener;
    public Method mMethodRequestABInfoWithLicense;
    public Method mMethodSetAppContext;
    public Class<?> mResourceFinder;
    public Method mResourceFinderCreateNativeFinder;
    public Method mResourceFinderRelease;

    public class ListenerHandler implements InvocationHandler {
        public WeakReference<Object> mEffectListener;
        public IVideoEffectProcessor.EffectMsgListener mEffectMsgListener;

        public Object getEffectListener() {
            return this.mEffectListener.get();
        }

        public void setEffectListener(WeakReference<Object> weakReference) {
            this.mEffectListener = weakReference;
        }

        public boolean sameEffectMsgListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
            if (effectMsgListener == this.mEffectMsgListener) {
                return true;
            }
            return false;
        }

        public ListenerHandler(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
            this.mEffectMsgListener = effectMsgListener;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String str;
            boolean z = true;
            if (method.getName().equals("onMessageReceived")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke method:");
                sb.append(method);
                sb.append(" args ");
                sb.append(objArr.length);
                sb.append(" listener ");
                sb.append(this.mEffectMsgListener);
                AVLog.d("VideoEffectUtilsWrapper", StringBuilderCache.release(sb));
                int iIntValue = ((Integer) objArr[0]).intValue();
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                int iIntValue3 = ((Integer) objArr[2]).intValue();
                Object obj2 = objArr[3];
                if (obj2 == null) {
                    str = "";
                } else {
                    str = (String) obj2;
                }
                IVideoEffectProcessor.EffectMsgListener effectMsgListener = this.mEffectMsgListener;
                if (effectMsgListener != null) {
                    effectMsgListener.onMessageReceived(iIntValue, iIntValue2, iIntValue3, str);
                }
                return obj;
            }
            if (objArr == null) {
                objArr = VideoEffectUtilsWrapper.NO_ARGS;
            }
            if (objArr.length == 0 && method.getName().equals("hashCode")) {
                return Integer.valueOf(hashCode());
            }
            if (objArr.length == 1 && method.getName().equals("equals") && method.getParameterTypes()[0] == Object.class) {
                Object obj3 = objArr[0];
                if (obj3 == null) {
                    return Boolean.FALSE;
                }
                if (obj == obj3) {
                    return Boolean.TRUE;
                }
                if (!VideoEffectUtilsWrapper.isProxyOfSameInterfaces(obj3, obj.getClass()) || !equals(Proxy.getInvocationHandler(obj3))) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            if (objArr.length == 0 && method.getName().equals("toString")) {
                return toString();
            }
            return obj;
        }
    }

    public static boolean haveEffect() {
        return get().onHaveEffect();
    }

    private boolean onHaveEffect() {
        if (this.mEffectSdk != null && this.mMethodEffectSdkFlushAlgorithmModelFiles != null) {
            return true;
        }
        return false;
    }

    public static VideoEffectUtilsWrapper get() {
        if (mVideoEffectUtilsWrapper == null) {
            synchronized (VideoEffectUtilsWrapper.class) {
                if (mVideoEffectUtilsWrapper == null) {
                    mVideoEffectUtilsWrapper = new VideoEffectUtilsWrapper();
                }
            }
        }
        return mVideoEffectUtilsWrapper;
    }

    public static List<String> getEffectLibs() {
        try {
            return (List) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectSDKBuildConfig").getMethod("getEffectLibs", new Class[0]), null, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "getEffectLibs", "java/lang/Throwable", ProfileManager.VERSION);
            EarlyAVLog.println(6, "VideoEffectUtilsWrapper", Log.getStackTraceString(th), th);
            return null;
        }
    }

    public VideoEffectUtilsWrapper() {
        MediaEngineFactory.getVersion();
        this.mListenerHandlerList = new ArrayList();
        boolean z = false;
        try {
            this.mMessageCenter = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.message.MessageCenter");
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.AssetResourceFinder");
            this.mResourceFinder = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            Class<?> cls = Long.TYPE;
            this.mResourceFinderCreateNativeFinder = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("createNativeResourceFinder", cls);
            this.mResourceFinderRelease = this.mResourceFinder.getMethod(BuildConfig.BUILD_TYPE, cls);
            this.mEffectSdk = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectSDKUtils");
            this.mMessageCenterListener = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.message.MessageCenter$Listener");
            this.mEffectABConfig = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectABConfig");
            this.mEffectApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectApplicationInfo");
            this.mMethodMessageCenterAddListener = this.mMessageCenter.getMethod("addListener", this.mMessageCenterListener);
            this.mMethodMessageCenterRemoveListener = this.mMessageCenter.getMethod("removeListener", this.mMessageCenterListener);
            this.mMethodEffectSdkFlushAlgorithmModelFiles = this.mEffectSdk.getMethod("flushAlgorithmModelFiles", Context.class, String.class);
            this.mMethodRequestABInfoWithLicense = this.mEffectABConfig.getMethod("requestABInfoWithLicense", String.class);
            this.mMethodSetAppContext = this.mEffectApplicationInfo.getMethod("setAppContext", Context.class);
            z = true;
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ef.VideoEffectUtilsWrapper", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            AVLog.ioe("VideoEffectUtilsWrapper", Log.getStackTraceString(e));
        } catch (NoSuchMethodException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.av.ef.VideoEffectUtilsWrapper", "<i", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            AVLog.ioe("VideoEffectUtilsWrapper", Log.getStackTraceString(e2));
        }
        AVLog.ioi("VideoEffectUtilsWrapper", "Init EffectSDK class " + z);
        if (!z) {
            this.mMessageCenter = null;
            this.mResourceFinder = null;
            this.mEffectSdk = null;
            this.mMethodMessageCenterRemoveListener = null;
            this.mMethodMessageCenterAddListener = null;
            this.mMessageCenterListener = null;
            this.mMethodEffectSdkFlushAlgorithmModelFiles = null;
        }
    }

    public static void addMessageCenterListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        get().addListener(effectMsgListener);
    }

    public static void removeMessageCenterListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        get().removeListener(effectMsgListener);
    }

    private ListenerHandler popListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        ListenerHandler listenerHandlerFindListener = findListener(effectMsgListener);
        if (listenerHandlerFindListener != null) {
            synchronized (this.mListenerHandlerList) {
                this.mListenerHandlerList.remove(listenerHandlerFindListener);
            }
            return listenerHandlerFindListener;
        }
        return listenerHandlerFindListener;
    }

    private ListenerHandler findListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        synchronized (this.mListenerHandlerList) {
            for (ListenerHandler listenerHandler : this.mListenerHandlerList) {
                if (listenerHandler.sameEffectMsgListener(effectMsgListener)) {
                    return listenerHandler;
                }
            }
            return null;
        }
    }

    public static String requestABInfoWithLicense(String str) {
        try {
            if (get().mMethodRequestABInfoWithLicense != null) {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(get().mMethodRequestABInfoWithLicense, null, new Object[]{str});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "requestABInfoWithLicense", "java/lang/Throwable", ProfileManager.VERSION);
            EarlyAVLog.println(6, "VideoEffectUtilsWrapper", Log.getStackTraceString(th), th);
        }
        return null;
    }

    public static void setAppContext(Context context) {
        try {
            if (get().mMethodSetAppContext != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(get().mMethodSetAppContext, null, new Object[]{context});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "setAppContext", "java/lang/Throwable", ProfileManager.VERSION);
            EarlyAVLog.println(6, "VideoEffectUtilsWrapper", Log.getStackTraceString(th), th);
        }
    }

    public static void veSdkSetLogLevel(byte b) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.vesdk.VESDK").getDeclaredMethod("setLogLevel", Byte.TYPE), null, new Object[]{Byte.valueOf(b)});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "veSdkSetLogLevel", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private synchronized void removeListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        ListenerHandler listenerHandlerPopListener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Remove listener: ");
        sb.append(effectMsgListener);
        AVLog.ioi("VideoEffectUtilsWrapper", StringBuilderCache.release(sb));
        if (this.mMethodMessageCenterRemoveListener != null && (listenerHandlerPopListener = popListener(effectMsgListener)) != null) {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Remove listener ");
                sb2.append(listenerHandlerPopListener.getEffectListener());
                AVLog.ioi("VideoEffectUtilsWrapper", StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mMethodMessageCenterRemoveListener, null, new Object[]{listenerHandlerPopListener.getEffectListener()});
                listenerHandlerPopListener.setEffectListener(null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "remlis", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("RemoveListener failed ");
                sb3.append(Log.getStackTraceString(th));
                AVLog.ioi("VideoEffectUtilsWrapper", StringBuilderCache.release(sb3));
            }
        }
    }

    public static void veSdkSetResourceFinder(String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.vesdk.VESDK").getDeclaredMethod("setEffectResourceFinder", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.ResourceFinder")), null, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.FileResourceFinder").getConstructor(String.class).newInstance(str)});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "veSdkSetResourceFinder", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private synchronized void addListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        ListenerHandler listenerHandler;
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Add listener: ");
        sb.append(effectMsgListener);
        AVLog.iod("VideoEffectUtilsWrapper", StringBuilderCache.release(sb));
        if (findListener(effectMsgListener) != null) {
            AVLog.w("VideoEffectUtilsWrapper", "Already exist listener");
            return;
        }
        if (this.mMethodMessageCenterAddListener != null && effectMsgListener != null && (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(VideoEffectUtilsWrapper.class.getClassLoader(), new Class[]{this.mMessageCenterListener}, (listenerHandler = new ListenerHandler(effectMsgListener)))) != null) {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Add listener ");
                sb2.append(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
                AVLog.ioi("VideoEffectUtilsWrapper", StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mMethodMessageCenterAddListener, null, new Object[]{objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance});
                listenerHandler.setEffectListener(new WeakReference<>(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance));
                synchronized (this.mListenerHandlerList) {
                    this.mListenerHandlerList.add(listenerHandler);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "addListener", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("AddListener failed ");
                sb3.append(Log.getStackTraceString(th));
                AVLog.ioe("VideoEffectUtilsWrapper", StringBuilderCache.release(sb3));
            }
        }
    }

    public static void flushAlgorithmModelFiles(Context context, String str) {
        get().onFlushAlgorithmModelFiles(context, str);
    }

    public static Object createResourceFinder(AssetManager assetManager, String str) {
        return get().onCreateResourceFinder(assetManager, str);
    }

    public static boolean isProxyOfSameInterfaces(Object obj, Class<?> cls) {
        if (!cls.isInstance(obj)) {
            if (Proxy.isProxyClass(obj.getClass()) && Arrays.equals(obj.getClass().getInterfaces(), cls.getInterfaces())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void releaseFinder(Object obj, long j) {
        if (obj != null && get().mResourceFinderRelease != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(get().mResourceFinderRelease, obj, new Object[]{Long.valueOf(j)});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "releaseFinder", "java/lang/Throwable", ProfileManager.VERSION);
                AVLog.ioe("VideoEffectUtilsWrapper", Log.getStackTraceString(th));
            }
        }
    }

    public static long createNativeResourceFinder(Object obj, long j) {
        if (obj != null && get().mResourceFinderCreateNativeFinder != null) {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(get().mResourceFinderCreateNativeFinder, obj, new Object[]{Long.valueOf(j)});
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Long) {
                    return ((Long) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).longValue();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "createNativeResourceFinder", "java/lang/Throwable", ProfileManager.VERSION);
                AVLog.ioe("VideoEffectUtilsWrapper", Log.getStackTraceString(th));
            }
        }
        return 0L;
    }

    private Object onCreateResourceFinder(AssetManager assetManager, String str) {
        Throwable th;
        Class<?> cls = this.mResourceFinder;
        if (cls != null && assetManager != null) {
            try {
                return cls.getConstructor(AssetManager.class, String.class).newInstance(assetManager, str);
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "onCreateResourceFinder", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            th = null;
        }
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create effectsdk resourcefinder failed ");
            sb.append(Log.getStackTraceString(th));
            AVLog.ioe("VideoEffectUtilsWrapper", StringBuilderCache.release(sb));
        }
        return null;
    }

    private void onFlushAlgorithmModelFiles(Context context, String str) {
        Method method;
        if (context != null && (method = this.mMethodEffectSdkFlushAlgorithmModelFiles) != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{context, str});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.ef.VideoEffectUtilsWrapper", "onFlushAlgorithmModelFiles", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFlushAlgorithmModelFiles failed ctx ");
                sb.append(context);
                sb.append(" path ");
                sb.append(str);
                sb.append(" cause:");
                sb.append(Log.getStackTraceString(th));
                AVLog.ioe("VideoEffectUtilsWrapper", StringBuilderCache.release(sb));
            }
        }
    }
}
