package com.lynx.tasm.behavior.utils;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.utils.CallStackUtil;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes26.dex */
public class LynxUIMethodsExecutor {
    public static final Map<Class<?>, LynxUIMethodInvoker<?>> LYNX_UI_METHOD_INVOKER_MAP = new HashMap();

    public static class FallbackLynxUIMethodInvoker<T extends LynxBaseUI> implements LynxUIMethodInvoker<T> {
        public Map<String, Method> mMethods;

        public FallbackLynxUIMethodInvoker(Class<? extends LynxBaseUI> cls) {
            this.mMethods = LynxUIMethodsCache.getNativeMethodsForLynxUIClass(cls);
        }

        @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
        public void invoke(T t2, String str, ReadableMap readableMap, Callback callback) {
            Method method = this.mMethods.get(str);
            if (method == null) {
                callback.invoke(3);
                return;
            }
            try {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t2, new Object[0]);
                    return;
                }
                if (parameterTypes.length == 1) {
                    Class<?> cls = parameterTypes[0];
                    if (cls == ReadableMap.class) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t2, new Object[]{readableMap});
                        return;
                    } else {
                        if (cls == Callback.class) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t2, new Object[]{callback});
                            return;
                        }
                        return;
                    }
                }
                if (parameterTypes[0] == ReadableMap.class && parameterTypes[1] == Callback.class) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t2, new Object[]{readableMap, callback});
                } else {
                    callback.invoke(4);
                    LLog.d("FallbackMethodInvoker", "invoke target method: params invalid");
                }
            } catch (Exception e) {
                callback.invoke(1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke target method exception,");
                sb.append(e.getMessage());
                LLog.d("FallbackMethodInvoker", StringBuilderCache.release(sb));
            }
        }
    }

    public static void registerMethodInvoker(LynxUIMethodInvoker lynxUIMethodInvoker) {
        LYNX_UI_METHOD_INVOKER_MAP.put(lynxUIMethodInvoker.getClass(), lynxUIMethodInvoker);
    }

    public static <T> T findGeneratedMethodInvoker(Class<?> cls) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls.getName());
        sb.append("$$MethodInvoker");
        String strRelease = StringBuilderCache.release(sb);
        try {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strRelease).newInstance();
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (IllegalAccessException e) {
            e = e;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unable to instantiate methods invoker for ");
            sb2.append(strRelease);
            throw new RuntimeException(StringBuilderCache.release(sb2), e);
        } catch (InstantiationException e2) {
            e = e2;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("Unable to instantiate methods invoker for ");
            sb22.append(strRelease);
            throw new RuntimeException(StringBuilderCache.release(sb22), e);
        }
    }

    public static <T extends LynxBaseUI> LynxUIMethodInvoker<T> findLynxUIMethodInvoker(Class<? extends LynxBaseUI> cls) {
        Map<Class<?>, LynxUIMethodInvoker<?>> map = LYNX_UI_METHOD_INVOKER_MAP;
        LynxUIMethodInvoker<T> fallbackLynxUIMethodInvoker = (LynxUIMethodInvoker) map.get(cls);
        if (fallbackLynxUIMethodInvoker == null) {
            fallbackLynxUIMethodInvoker = (LynxUIMethodInvoker) findGeneratedMethodInvoker(cls);
            if (fallbackLynxUIMethodInvoker == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MethodInvoker not generated for class: ");
                sb.append(cls.getName());
                sb.append(". You should add module lynxProcessor");
                String strRelease = StringBuilderCache.release(sb);
                LLog.e("MethodsExecutor", strRelease);
                if (LynxEnv.inst().isCheckPropsSetter() && LynxEnv.inst().isLynxDebugEnabled()) {
                    throw new IllegalStateException(strRelease);
                }
                fallbackLynxUIMethodInvoker = new FallbackLynxUIMethodInvoker<>(cls);
            }
            map.put(cls, fallbackLynxUIMethodInvoker);
        }
        return fallbackLynxUIMethodInvoker;
    }

    public static void invokeMethod(LynxBaseUI lynxBaseUI, String str, ReadableMap readableMap, Callback callback) {
        if (lynxBaseUI instanceof UIShadowProxy) {
            lynxBaseUI = ((UIShadowProxy) lynxBaseUI).getChild();
        }
        if (lynxBaseUI == null) {
            callback.invoke(2, "node does not have a LynxUI");
            return;
        }
        try {
            findLynxUIMethodInvoker(lynxBaseUI.getClass()).invoke(lynxBaseUI, str, readableMap, callback);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invoke method '");
            sb.append(str);
            sb.append("' error: ");
            sb.append(e.getMessage());
            LynxError lynxError = new LynxError(990100, StringBuilderCache.release(sb), "", "error");
            lynxError.setCallStack(CallStackUtil.getStackTraceStringWithLineTrimmed(e));
            lynxError.setUserDefineInfo(lynxBaseUI.getPlatformCustomInfo());
            lynxBaseUI.getLynxContext().handleLynxError(lynxError);
        }
    }
}
