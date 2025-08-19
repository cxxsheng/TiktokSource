package com.bytedance.ott.sourceui.api.plugin.loader;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastSourceUIControllerProxy implements InvocationHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    private final Object getReturnValue(Method method, DefaultValueWith defaultValueWith) {
        PlayState playStatePlayStateValue;
        String strJsonObjectValue;
        String strStringValue;
        double dDoubleValue;
        float fFloatValue;
        long jLongValue;
        int iIntValue;
        Class<?> returnType = method.getReturnType();
        if (Intrinsics.areEqual(returnType, Boolean.TYPE)) {
            if (defaultValueWith != null) {
                return Boolean.valueOf(defaultValueWith.boolValue());
            }
            return Boolean.FALSE;
        }
        if (Intrinsics.areEqual(returnType, Integer.TYPE)) {
            if (defaultValueWith != null) {
                iIntValue = defaultValueWith.intValue();
            } else {
                iIntValue = 0;
            }
            return Integer.valueOf(iIntValue);
        }
        if (Intrinsics.areEqual(returnType, Long.TYPE)) {
            if (defaultValueWith != null) {
                jLongValue = defaultValueWith.longValue();
            } else {
                jLongValue = 0;
            }
            return Long.valueOf(jLongValue);
        }
        if (Intrinsics.areEqual(returnType, Float.TYPE)) {
            if (defaultValueWith != null) {
                fFloatValue = defaultValueWith.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
        if (Intrinsics.areEqual(returnType, Double.TYPE)) {
            if (defaultValueWith != null) {
                dDoubleValue = defaultValueWith.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            return Double.valueOf(dDoubleValue);
        }
        if (Intrinsics.areEqual(returnType, String.class)) {
            if (defaultValueWith != null && (strStringValue = defaultValueWith.stringValue()) != null) {
                return strStringValue;
            }
            return "";
        }
        if (Intrinsics.areEqual(returnType, JSONObject.class)) {
            if (defaultValueWith != null && (strJsonObjectValue = defaultValueWith.jsonObjectValue()) != null && (!StringsKt__StringsKt.isBlank(strJsonObjectValue))) {
                try {
                    return new JSONObject(defaultValueWith.jsonObjectValue());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.plu.loa.CastSourceUIControllerProxy", "getReturnValue", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            return new JSONObject();
        }
        if (Intrinsics.areEqual(returnType, PlayState.class)) {
            if (defaultValueWith != null && (playStatePlayStateValue = defaultValueWith.playStateValue()) != null) {
                return playStatePlayStateValue;
            }
            return PlayState.UNKNOWN;
        }
        return method.getDefaultValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0081 A[PHI: r3
      0x0081: PHI (r3v7 com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction) = 
      (r3v0 com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction)
      (r3v8 com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction)
     binds: [B:49:0x00ab, B:35:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087 A[PHI: r3 r5
      0x0087: PHI (r3v6 com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction) = 
      (r3v1 com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction)
      (r3v7 com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction)
     binds: [B:52:0x00b0, B:37:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r5v2 com.bytedance.ott.sourceui.api.plugin.view.base.CastPluginLoadAction) = 
      (r5v0 com.bytedance.ott.sourceui.api.plugin.view.base.CastPluginLoadAction)
      (r5v3 com.bytedance.ott.sourceui.api.plugin.view.base.CastPluginLoadAction)
     binds: [B:52:0x00b0, B:37:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae A[PHI: r3
      0x00ae: PHI (r3v1 com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction) = 
      (r3v0 com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction)
      (r3v7 com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction)
     binds: [B:49:0x00ab, B:37:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(java.lang.Object r11, java.lang.reflect.Method r12, java.lang.Object[] r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIControllerProxy.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }
}
