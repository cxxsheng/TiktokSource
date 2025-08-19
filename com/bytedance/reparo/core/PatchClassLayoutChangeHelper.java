package com.bytedance.reparo.core;

import O.O;
import X.C2331391G7q;
import X.C638502Ui;
import X.C638602Uj;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class PatchClassLayoutChangeHelper {
    public static Map<String, Object> mAddedFieldMap = new HashMap();

    public static Object newInstanceWithoutConstruct(String str) {
        return WandTrick.allocObject(LIZ(str));
    }

    public static void classForName(String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.co.PatchClassLayoutChangeHelper", "classForName", "java/lang/Throwable", ProfileManager.VERSION);
            C2331391G7q.LIZJ(O.C("error classForName ", str), th);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Class LIZ(java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.reparo.core.PatchClassLayoutChangeHelper.LIZ(java.lang.String):java.lang.Class");
    }

    public static String LIZIZ(Object obj, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getName());
        sb.append("_");
        sb.append(obj.hashCode());
        sb.append("_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static Object getPrivateField(Object obj, String str, String str2) throws SecurityException {
        try {
            Field fieldLIZ = C638502Ui.LIZ(LIZ(str), str2);
            fieldLIZ.setAccessible(true);
            return fieldLIZ.get(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.PatchClassLayoutChangeHelper", "getPrivateField", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static synchronized void setInstanceField(Object obj, String str, Object obj2) {
        try {
            mAddedFieldMap.put(LIZIZ(obj, str), obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.co.PatchClassLayoutChangeHelper", "setInstanceField", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static Object newWithPrivateConstructor(String str, ArrayList<String> arrayList, ArrayList<Object> arrayList2) {
        try {
            Class clsLIZ = LIZ(str);
            Class<?>[] clsArr = new Class[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                clsArr[i] = LIZ(arrayList.get(i));
            }
            Constructor declaredConstructor = clsLIZ.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return WandTrick.createInstance(clsLIZ, declaredConstructor, arrayList.toArray(), arrayList2.toArray());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.co.PatchClassLayoutChangeHelper", "newWithPrivateConstructor", "java/lang/Throwable", ProfileManager.VERSION);
            C2331391G7q.LIZLLL(O.C("newWithPrivateConstructor ", str), th);
            return null;
        }
    }

    public static synchronized Object getInstanceField(Object obj, String str, String str2) {
        String strLIZIZ;
        Object objValueOf;
        try {
            strLIZIZ = LIZIZ(obj, str);
            if (!mAddedFieldMap.containsKey(strLIZIZ)) {
                Map<String, Object> map = mAddedFieldMap;
                str2.getClass();
                switch (str2) {
                    case "B":
                        objValueOf = (byte) 0;
                        break;
                    case "C":
                        objValueOf = (char) 0;
                        break;
                    case "D":
                        objValueOf = Double.valueOf(0.0d);
                        break;
                    case "F":
                        objValueOf = Float.valueOf(0.0f);
                        break;
                    case "I":
                        objValueOf = 0;
                        break;
                    case "J":
                        objValueOf = 0L;
                        break;
                    case "S":
                        objValueOf = (short) 0;
                        break;
                    case "Z":
                        objValueOf = Boolean.FALSE;
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
                map.put(strLIZIZ, objValueOf);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.co.PatchClassLayoutChangeHelper", "getInstanceField", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
        return mAddedFieldMap.get(strLIZIZ);
    }

    public static void setPrivateField(Object obj, String str, String str2, ArrayList<Object> arrayList) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            Field fieldLIZ = C638502Ui.LIZ(LIZ(str), str2);
            fieldLIZ.setAccessible(true);
            fieldLIZ.set(obj, arrayList.get(0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.PatchClassLayoutChangeHelper", "setPrivateField", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0086: INVOKE (r1v0 ?? I:java.lang.StringBuilder), (r4 I:java.lang.Object) VIRTUAL call: java.lang.StringBuilder.append(java.lang.Object):java.lang.StringBuilder A[MD:(java.lang.Object):java.lang.StringBuilder (c)] (LINE:84279430), block:B:17:0x0068 */
    public static Object invokePrivateMethod(Object obj, String str, String str2, ArrayList<String> arrayList, ArrayList<Object> arrayList2) throws Throwable {
        Object objAppend;
        try {
            Class clsLIZ = LIZ(str);
            Class<?>[] clsArr = new Class[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                clsArr[i] = LIZ(arrayList.get(i));
            }
            if (str2.equals("<init>")) {
                WandTrick.callMethodDirect(clsLIZ, clsLIZ.getDeclaredConstructor(clsArr), obj, arrayList.toArray(), arrayList2.toArray(), null, null);
                return null;
            }
            Method methodLIZJ = C638502Ui.LIZJ(clsLIZ, str2, clsArr);
            methodLIZJ.setAccessible(true);
            if (methodLIZJ.getParameterTypes().length == arrayList2.size() + 1) {
                arrayList2.add(0, obj);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZJ, obj, arrayList2.toArray());
        } catch (InvocationTargetException e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.PatchClassLayoutChangeHelper", "invokePrivateMethod", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            throw e.getCause();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.reparo.co.PatchClassLayoutChangeHelper", "invokePrivateMethod", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when cls: ");
            sb.append(str);
            sb.append(".");
            sb.append(str2);
            sb.append("(");
            sb.append(objAppend);
            C2331391G7q.LIZLLL(StringBuilderCache.release(sb), e2);
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0086: INVOKE (r1v0 ?? I:java.lang.StringBuilder), (r5 I:java.lang.Object) VIRTUAL call: java.lang.StringBuilder.append(java.lang.Object):java.lang.StringBuilder A[MD:(java.lang.Object):java.lang.StringBuilder (c)] (LINE:84279430), block:B:14:0x0068 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x007e: INVOKE (r1v0 ?? I:java.lang.StringBuilder), (r6 I:java.lang.String) VIRTUAL call: java.lang.StringBuilder.append(java.lang.String):java.lang.StringBuilder A[MD:(java.lang.String):java.lang.StringBuilder (c)] (LINE:84279422), block:B:14:0x0068 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0076: INVOKE (r1v0 ?? I:java.lang.StringBuilder), (r7 I:java.lang.String) VIRTUAL call: java.lang.StringBuilder.append(java.lang.String):java.lang.StringBuilder A[MD:(java.lang.String):java.lang.StringBuilder (c)] (LINE:84279414), block:B:14:0x0068 */
    public static Object invokePrivateSuperMethod(Object obj, String str, String str2, ArrayList<String> arrayList, ArrayList<Object> arrayList2) throws Throwable {
        String strAppend;
        String strAppend2;
        Object objAppend;
        try {
            Class clsLIZ = LIZ(str);
            Class[] clsArr = new Class[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                clsArr[i] = LIZ(arrayList.get(i));
            }
            Method methodLIZJ = C638502Ui.LIZJ(clsLIZ, str2, clsArr);
            methodLIZJ.setAccessible(true);
            if (methodLIZJ.getParameterTypes().length == arrayList2.size() + 1) {
                arrayList2.add(0, obj);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZJ, obj, arrayList2.toArray());
            }
            return WandTrick.callMethodDirect(clsLIZ, methodLIZJ, obj, arrayList.toArray(), arrayList2.toArray(), C638602Uj.LJFF(methodLIZJ.getReturnType()), methodLIZJ.getReturnType());
        } catch (InvocationTargetException e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.PatchClassLayoutChangeHelper", "invokePrivateSuperMethod", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            throw e.getCause();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.reparo.co.PatchClassLayoutChangeHelper", "invokePrivateSuperMethod", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when cls: ");
            sb.append(strAppend);
            sb.append(".");
            sb.append(strAppend2);
            sb.append("(");
            sb.append(objAppend);
            C2331391G7q.LIZLLL(StringBuilderCache.release(sb), e2);
            return null;
        }
    }
}
