package com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.exception.MethodExistException;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.MethodInfo;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.ParamInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class MethodUtil {
    public static void parseModule(IVBridgeModule iVBridgeModule, Map<String, MethodInfo> map) {
        for (Method method : iVBridgeModule.getClass().getDeclaredMethods()) {
            VBridgeMethod vBridgeMethod = (VBridgeMethod) method.getAnnotation(VBridgeMethod.class);
            if (vBridgeMethod != null) {
                MethodInfo methodInfo = new MethodInfo();
                methodInfo.setThreading(vBridgeMethod.threading());
                if (!TextUtils.isEmpty(vBridgeMethod.callName())) {
                    methodInfo.setCallName(vBridgeMethod.callName());
                } else {
                    methodInfo.setCallName(method.getName());
                }
                ArrayList arrayList = new ArrayList();
                Class<?>[] parameterTypes = method.getParameterTypes();
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                if (parameterAnnotations != null && parameterTypes != null) {
                    int i = 0;
                    for (Annotation[] annotationArr : parameterAnnotations) {
                        if (annotationArr != null) {
                            for (Annotation annotation : annotationArr) {
                                ParamInfo paramInfo = new ParamInfo();
                                VBridgeParam vBridgeParam = (VBridgeParam) annotation;
                                paramInfo.setName(vBridgeParam.value());
                                paramInfo.setOptional(vBridgeParam.optional());
                                paramInfo.setType(parameterTypes[i].getName());
                                paramInfo.setSimpleType(parameterTypes[i].getSimpleName());
                                arrayList.add(paramInfo);
                            }
                            i++;
                        }
                    }
                }
                methodInfo.setMethod(method);
                methodInfo.setObj(iVBridgeModule);
                methodInfo.setParams(arrayList);
                if (map.get(methodInfo.getCallName()) == null) {
                    map.put(methodInfo.getCallName(), methodInfo);
                    if (VBridgeLogger.DEBUG) {
                        StringBuilder sb = new StringBuilder("[");
                        sb.append(methodInfo.getCallName());
                        sb.append("]");
                        sb.append(method.getName());
                        sb.append("(");
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            ParamInfo paramInfo2 = (ParamInfo) arrayList.get(i2);
                            sb.append(paramInfo2.getName());
                            sb.append(Constants.COLON_SEPARATOR);
                            sb.append(paramInfo2.getSimpleType());
                            i2++;
                            if (i2 < arrayList.size()) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                        }
                        sb.append(")");
                        VBridgeLogger.d(sb.toString());
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Method:[");
                    sb2.append(methodInfo.getCallName());
                    sb2.append("] exist,Make sure every method have different name.");
                    throw new MethodExistException(StringBuilderCache.release(sb2));
                }
            }
        }
    }

    public static Object callMethod(Method method, Object obj, List<Object> list) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, list.toArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.MethodUtil", "calmet", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("callMethod", e);
            return null;
        }
    }
}
