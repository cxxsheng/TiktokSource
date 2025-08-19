package com.bytedance.dataplatform.config;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentEntity;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ExperimentEntityUtiil {
    public static final ExperimentEntityUtiil LIZ = new ExperimentEntityUtiil();

    @JvmStatic
    public static final Set<ExperimentEntity> getExperimentEntityList(String str) {
        Object objValueOf;
        HashSet hashSet;
        Object obj;
        if (ExperimentManager.LJIIIIZZ) {
            objValueOf = ExperimentEntityUtiilKt.getLockObject();
        } else {
            objValueOf = Boolean.valueOf(ExperimentEntityUtiilKt.isCollecting());
        }
        synchronized (objValueOf) {
            ExperimentEntityUtiilKt.setCollecting(true);
            hashSet = new HashSet();
            try {
                Class clazz = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
                Intrinsics.checkExpressionValueIsNotNull(clazz, "clazz");
                Field[] fields = clazz.getFields();
                int length = fields.length;
                int i = 0;
                while (true) {
                    Object obj2 = null;
                    if (i >= length) {
                        break;
                    }
                    Field field = fields[i];
                    try {
                        Intrinsics.checkExpressionValueIsNotNull(field, "field");
                        if (Modifier.isStatic(field.getModifiers())) {
                            try {
                                obj2 = field.get(null);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.dataplatform.con1.ExperimentEntityUtiil", "getExperimentEntityList", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            ExperimentEntityUtiil experimentEntityUtiil = LIZ;
                            SettingPanel settingPanel = (SettingPanel) field.getAnnotation(SettingPanel.class);
                            experimentEntityUtiil.getClass();
                            ExperimentEntity experimentEntityLIZ = LIZ(obj2, settingPanel);
                            if (experimentEntityLIZ != null) {
                                hashSet.add(experimentEntityLIZ);
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.dataplatform.con1.ExperimentEntityUtiil", "getExperimentEntityList", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    i++;
                }
                for (Method method : clazz.getMethods()) {
                    try {
                        SettingPanel settingPanel2 = (SettingPanel) method.getAnnotation(SettingPanel.class);
                        if (settingPanel2 != null) {
                            try {
                                obj = clazz.getField("INSTANCE").get(clazz);
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.dataplatform.con1.ExperimentEntityUtiil", "getExperimentEntityList", "java/lang/Throwable", ProfileManager.VERSION);
                                obj = null;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                            String lastKey = ExperimentEntityUtiilKt.getLastKey();
                            Type lastType = ExperimentEntityUtiilKt.getLastType();
                            Object lastDefault = ExperimentEntityUtiilKt.getLastDefault();
                            String strValue = settingPanel2.value();
                            String[] strArrOption = settingPanel2.option();
                            hashSet.add(new ExperimentEntity(lastKey, lastType, lastDefault, strValue, (String[]) Arrays.copyOf(strArrOption, strArrOption.length)));
                        }
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.dataplatform.con1.ExperimentEntityUtiil", "getExperimentEntityList", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.b.dataplatform.con1.ExperimentEntityUtiil", "getExperimentEntityList", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ExperimentEntityUtiilKt.setCollecting(false);
        }
        return hashSet;
    }

    public static ExperimentEntity LIZ(Object obj, SettingPanel settingPanel) {
        if (obj instanceof ExperimentKey) {
            if (settingPanel == null) {
                return null;
            }
            ExperimentKey experimentKey = (ExperimentKey) obj;
            String str = experimentKey.LIZLLL;
            Type type = experimentKey.LJ;
            T t2 = experimentKey.LJFF;
            String strValue = settingPanel.value();
            String[] strArrOption = settingPanel.option();
            return new ExperimentEntity(str, type, t2, strValue, (String[]) Arrays.copyOf(strArrOption, strArrOption.length));
        }
        if (obj == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.dataplatform.con1.ExperimentEntityUtiil", "gesetk", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        Class<?> cls = obj.getClass();
        Field fieldDescription = cls.getDeclaredField(MiPushMessage.KEY_DESC);
        Intrinsics.checkExpressionValueIsNotNull(fieldDescription, "fieldDescription");
        fieldDescription.setAccessible(true);
        Object obj2 = fieldDescription.get(obj);
        if (obj2 != null) {
            String str2 = (String) obj2;
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            Field fieldName = cls.getDeclaredField("name");
            Intrinsics.checkExpressionValueIsNotNull(fieldName, "fieldName");
            fieldName.setAccessible(true);
            Object obj3 = fieldName.get(obj);
            if (obj3 != null) {
                String str3 = (String) obj3;
                Field fieldDefaultValue = cls.getDeclaredField("defaultValue");
                Intrinsics.checkExpressionValueIsNotNull(fieldDefaultValue, "fieldDefaultValue");
                fieldDefaultValue.setAccessible(true);
                Object obj4 = fieldDefaultValue.get(obj);
                Field fieldOption = cls.getDeclaredField("option");
                Intrinsics.checkExpressionValueIsNotNull(fieldOption, "fieldOption");
                fieldOption.setAccessible(true);
                Object obj5 = fieldOption.get(obj);
                if (!(obj5 instanceof String[])) {
                    obj5 = null;
                }
                String[] strArr = (String[]) obj5;
                if (strArr == null) {
                    strArr = new String[0];
                }
                Field fieldType = cls.getDeclaredField("type");
                Intrinsics.checkExpressionValueIsNotNull(fieldType, "fieldType");
                fieldType.setAccessible(true);
                Object obj6 = fieldType.get(obj);
                if (obj6 != null) {
                    return new ExperimentEntity(str3, (Type) obj6, obj4, str2, (String[]) Arrays.copyOf(strArr, strArr.length));
                }
                throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.Type");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }
}
