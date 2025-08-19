package com.bytedance.ies.abmock;

import X.AnonymousClass0000;
import X.C01SL;
import X.C02EK;
import X.C02EL;
import X.C02EM;
import X.C02F1;
import X.C2405081Iyl;
import X.C610102Jk;
import X.C615702Lo;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ConfigKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.lancet.DefaultSettingLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class ConfigCenter {
    public static volatile ConfigCenter sInstance;
    public static final Float DEFAULT_FLOAT = Float.valueOf(0.74347335f);
    public static final Double DEFAULT_DOUBLE = Double.valueOf(0.7434733377752801d);
    public static final Integer DEFAULT_INTEGER = 2690237;
    public static final Long DEFAULT_LONG = 992354881878L;
    public static final Boolean DEFAULT_BOOLEAN = Boolean.FALSE;

    public void emptyMethod(Class cls) {
    }

    public int getIntValue(String str, int i, boolean z) {
        return com_bytedance_ies_abmock_ConfigCenter_com_ss_android_ugc_aweme_lancet_DefaultSettingLancet_getIntValue(this, str, i, z);
    }

    public static ConfigCenter getInstance() {
        if (sInstance == null) {
            synchronized (ConfigCenter.class) {
                if (sInstance == null) {
                    sInstance = new ConfigCenter();
                }
            }
        }
        return sInstance;
    }

    public Object getValueByKey(String str) {
        return getValueByKey(str, true);
    }

    public static Class getConfigType(Class cls) {
        return getTargetField(cls).getType();
    }

    public static boolean isClientExpValue(String str) {
        Map<String, Object> map;
        if (ExperimentManager.LJ && (map = C2405081Iyl.LIZ) != null && !((HashMap) map).isEmpty()) {
            return ((HashMap) map).containsKey(str);
        }
        return false;
    }

    private boolean isClientExperiment(Class cls) {
        ABKey aBKey = (ABKey) cls.getAnnotation(ABKey.class);
        if (aBKey != null) {
            return aBKey.clientExperiment();
        }
        return false;
    }

    private boolean needCache(Class cls) {
        if (cls.getAnnotation(SettingsKey.class) != null || cls.getAnnotation(NoCache.class) != null) {
            return false;
        }
        return true;
    }

    public boolean getBooleanValue(Class cls) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(this, getKey(cls), ((Boolean) getDefaultValue(cls)).booleanValue(), needCache(cls));
    }

    public double getDoubleValue(Class cls) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(this, getKey(cls), ((Double) getDefaultValue(cls)).doubleValue(), needCache(cls));
    }

    public float getFloatValue(Class cls) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(this, getKey(cls), ((Float) getDefaultValue(cls)).floatValue(), needCache(cls));
    }

    public int getIntValue(Class cls) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(this, getKey(cls), ((Integer) getDefaultValue(cls)).intValue(), needCache(cls));
    }

    public long getLongValue(Class cls) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(this, getKey(cls), ((Long) getDefaultValue(cls)).longValue(), needCache(cls));
    }

    public Object getNoMockValue(Class cls) throws SecurityException {
        String key = getKey(cls);
        Object defaultValue = getDefaultValue(cls);
        boolean zNeedCache = needCache(cls);
        return C02EL.LJFF().LJIIIIZZ(getConfigType(cls), defaultValue, key, zNeedCache, isAB(cls));
    }

    public String getStringValue(Class cls) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(this, getKey(cls), (String) getDefaultValue(cls), needCache(cls));
    }

    private <T> T getDefaultValue(Class cls) throws SecurityException {
        Field targetField = getTargetField(cls);
        try {
            if (Modifier.isStatic(targetField.getModifiers())) {
                return (T) targetField.get(null);
            }
            return (T) targetField.get(cls.newInstance());
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.abm.ConfigCenter", "gdefva", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.abm.ConfigCenter", "gdefva", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new RuntimeException(e2);
        }
    }

    private boolean isAB(Class cls) {
        if (cls.getAnnotation(ConfigKey.class) != null || cls.getAnnotation(ABKey.class) != null) {
            return true;
        }
        if (cls.getAnnotation(SettingsKey.class) != null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can not find @ConfigKey or @ABKey or @SettingsKey in ");
        sb.append(cls.getName());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public Object getDebugValue(Class cls) throws SecurityException {
        String key = getKey(cls);
        return C02EL.LJFF().LIZJ(key, getDefaultValue(cls), needCache(cls), getConfigType(cls), isAB(cls), isClientExperiment(cls), ABManager.getInstance().getABCaches().get(key));
    }

    public <T> T getValue(Class cls) {
        String key = getKey(cls);
        boolean zNeedCache = needCache(cls);
        Class configType = getConfigType(cls);
        if (configType == String[].class) {
            return (T) getValue(key, zNeedCache);
        }
        return (T) getValue(key, zNeedCache, configType);
    }

    public <T> T getValueSafely(Class cls) {
        String strValue;
        try {
            T t2 = (T) getValue(cls);
            if (t2 == null) {
                ConfigKey configKey = (ConfigKey) cls.getAnnotation(ConfigKey.class);
                if (configKey != null) {
                    strValue = configKey.value();
                } else {
                    strValue = null;
                }
                if (!C02EL.LJFF().LJIILL(strValue)) {
                    return (T) getCustomTypeDefaultValue(cls);
                }
                return t2;
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ConfigCenter", "gvasaf1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return (T) getCustomTypeDefaultValue(cls);
        }
    }

    private String getKey(Class cls) {
        ConfigKey configKey = (ConfigKey) cls.getAnnotation(ConfigKey.class);
        if (configKey != null) {
            return configKey.value();
        }
        ABKey aBKey = (ABKey) cls.getAnnotation(ABKey.class);
        if (aBKey != null) {
            return aBKey.value();
        }
        SettingsKey settingsKey = (SettingsKey) cls.getAnnotation(SettingsKey.class);
        if (settingsKey != null) {
            return settingsKey.value();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can not find @ConfigKey or @ABKey or @SettingsKey in ");
        sb.append(cls.getName());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static Field getTargetField(Class cls) throws SecurityException {
        Field field = null;
        Field field2 = null;
        Field field3 = null;
        for (Field field4 : cls.getDeclaredFields()) {
            Group group = (Group) field4.getAnnotation(Group.class);
            if (group != null) {
                if (group.isDefault()) {
                    field2 = field4;
                }
                for (int i : group.defaultIn()) {
                    if (Objects.equals(Integer.valueOf(i), Integer.valueOf(C02F1.LIZJ()))) {
                        field = field4;
                    }
                }
                field3 = field4;
            }
        }
        if (field == null) {
            if (field2 != null) {
                field = field2;
            } else {
                field = field3;
                if (field == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Can not find @Group in ");
                    sb.append(cls.getName());
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
        }
        field.setAccessible(true);
        return field;
    }

    private <T> T getCustomTypeDefaultValue(Class cls) throws SecurityException {
        Field[] declaredFields = cls.getDeclaredFields();
        if (declaredFields != null) {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            Field field = null;
            Field field2 = null;
            for (Field field3 : declaredFields) {
                Group group = (Group) field3.getAnnotation(Group.class);
                if (group != null) {
                    arrayList.add(field3);
                    if (group.isDefault()) {
                        field2 = field3;
                    }
                    for (int i : group.defaultIn()) {
                        if (Objects.equals(Integer.valueOf(i), Integer.valueOf(C02F1.LIZJ()))) {
                            field = field3;
                        }
                    }
                }
            }
            if (field == null) {
                field = field2;
            }
            if (field == null && arrayList.size() == 1) {
                field = (Field) arrayList.get(0);
            }
            if (field != null) {
                field.setAccessible(true);
                if ((field.getModifiers() & 8) == 8) {
                    z = true;
                }
                if (z) {
                    try {
                        return (T) field.get(null);
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.abm.ConfigCenter", "getCustomTypeDefaultValue", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getValue(String str, boolean z) {
        return (T) C02EL.LJFF().LJIIJJI(str, z);
    }

    public void init(C02EK c02ek, Application application) {
        C02EL.LJFF().LJIILJJIL(c02ek, C610102Jk.LIZIZ().LIZ());
        if (C610102Jk.LIZIZ().LIZJ()) {
            C610102Jk.LIZIZ().LIZ().init(application);
        }
    }

    public Object getValueByKey(String str, boolean z) {
        boolean zHas;
        if (isClientExpValue(str)) {
            Object obj = ((HashMap) C2405081Iyl.LIZ).get(str);
            C610102Jk c610102JkLIZIZ = C610102Jk.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isClientExpValue, value = ");
            sb.append(obj);
            c610102JkLIZIZ.LIZLLL(str, StringBuilderCache.release(sb));
            return obj;
        }
        C02EM c02em = C02EM.LJ;
        JsonObject jsonObjectLIZLLL = c02em.LIZLLL();
        if (jsonObjectLIZLLL != null) {
            zHas = jsonObjectLIZLLL.has(str);
        } else {
            zHas = false;
        }
        if (zHas) {
            JsonElement jsonElementLJ = c02em.LJ(str);
            if (z) {
                if (jsonElementLJ instanceof JsonPrimitive) {
                    JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementLJ;
                    if (jsonPrimitive.isString()) {
                        String asString = jsonPrimitive.getAsString();
                        C610102Jk c610102JkLIZIZ2 = C610102Jk.LIZIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("UnregisteredConfigCenterRepo, returnStringForObject = true, value = ");
                        sb2.append(asString);
                        c610102JkLIZIZ2.LIZLLL(str, StringBuilderCache.release(sb2));
                        return asString;
                    }
                }
                String json = GsonProtectorUtils.toJson(C615702Lo.LIZ(), (Object) jsonElementLJ);
                C610102Jk c610102JkLIZIZ3 = C610102Jk.LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("UnregisteredConfigCenterRepo, returnStringForObject = true, value = ");
                sb3.append(json);
                c610102JkLIZIZ3.LIZLLL(str, StringBuilderCache.release(sb3));
                return json;
            }
            C610102Jk c610102JkLIZIZ4 = C610102Jk.LIZIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("UnregisteredConfigCenterRepo, returnStringForObject = false, value = ");
            sb4.append(jsonElementLJ);
            c610102JkLIZIZ4.LIZLLL(str, StringBuilderCache.release(sb4));
            return jsonElementLJ;
        }
        Map<String, ConfigItem> map = AnonymousClass0000.LIZ;
        if (map != null) {
            HashMap map2 = (HashMap) map;
            if (!map2.isEmpty()) {
                C610102Jk.LIZIZ().LIZLLL(str, "start to get registered key");
                ConfigItem configItem = (ConfigItem) map2.get(str);
                if (configItem != null) {
                    try {
                        switch (C01SL.LIZ[configItem.type.ordinal()]) {
                            case 1:
                                int iIntValue = DEFAULT_INTEGER.intValue();
                                Object obj2 = configItem.defaultValue;
                                if (obj2 != null) {
                                    iIntValue = ((Integer) obj2).intValue();
                                }
                                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(getInstance(), str, iIntValue, false));
                            case 2:
                                boolean zBooleanValue = DEFAULT_BOOLEAN.booleanValue();
                                Object obj3 = configItem.defaultValue;
                                if (obj3 != null) {
                                    zBooleanValue = ((Boolean) obj3).booleanValue();
                                }
                                return Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(getInstance(), str, zBooleanValue, false));
                            case 3:
                                long jLongValue = DEFAULT_LONG.longValue();
                                Object obj4 = configItem.defaultValue;
                                if (obj4 != null) {
                                    jLongValue = ((Long) obj4).longValue();
                                }
                                return Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(getInstance(), str, jLongValue, false));
                            case 4:
                                double dDoubleValue = DEFAULT_DOUBLE.doubleValue();
                                Object obj5 = configItem.defaultValue;
                                if (obj5 != null) {
                                    dDoubleValue = ((Double) obj5).doubleValue();
                                }
                                return Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(getInstance(), str, dDoubleValue, false));
                            case 5:
                                float fFloatValue = DEFAULT_FLOAT.floatValue();
                                Object obj6 = configItem.defaultValue;
                                if (obj6 != null) {
                                    fFloatValue = ((Float) obj6).floatValue();
                                }
                                return Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(getInstance(), str, fFloatValue, false));
                            case 6:
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(getInstance(), str, (String) configItem.defaultValue, false);
                            case 7:
                                Object value = getInstance().getValue(str, false);
                                if (z) {
                                    return C615702Lo.LIZ().toJson(value);
                                }
                                return value;
                            case 8:
                                Object value2 = getInstance().getValue(str, false, true, JsonElement.class);
                                if (z) {
                                    return C615702Lo.LIZ().toJson(value2);
                                }
                                return value2;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.abm.ConfigCenter", "gvabk", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        C610102Jk c610102JkLIZIZ5 = C610102Jk.LIZIZ();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("get registered key failed, e = ");
                        sb5.append(th.getMessage());
                        c610102JkLIZIZ5.LIZLLL(str, StringBuilderCache.release(sb5));
                    }
                }
                C610102Jk.LIZIZ().LIZLLL(str, "not find key, return null");
                return null;
            }
        }
        C610102Jk.LIZIZ().LIZLLL(str, "configMap is empty, value = null");
        return null;
    }

    public <T> T getValue(String str, boolean z, Class cls) {
        return (T) getValue(str, z, false, cls);
    }

    public int com_bytedance_ies_abmock_ConfigCenter__getIntValue$___twin___(String str, int i, boolean z) {
        return C02EL.LJFF().LJI(str, i, z);
    }

    public boolean getBooleanValue(String str, boolean z, boolean z2) {
        return C02EL.LJFF().LIZIZ(str, z, z2);
    }

    public double getDoubleValue(String str, double d, boolean z) {
        return C02EL.LJFF().LIZLLL(str, d, z);
    }

    public float getFloatValue(String str, float f, boolean z) {
        return C02EL.LJFF().LJ(str, f, z);
    }

    public long getLongValue(String str, long j, boolean z) {
        return C02EL.LJFF().LJII(str, j, z);
    }

    public String getStringValue(String str, String str2, boolean z) {
        return C02EL.LJFF().LJIIL(str, str2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getValueSafely(String str, boolean z, Object obj) {
        try {
            T t2 = (T) getValue(str, z);
            if (t2 == null) {
                if (!C02EL.LJFF().LJIILL(str)) {
                    return obj;
                }
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ConfigCenter", "gvasaf1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return obj;
        }
    }

    public static int com_bytedance_ies_abmock_ConfigCenter_com_ss_android_ugc_aweme_lancet_DefaultSettingLancet_getIntValue(ConfigCenter configCenter, String str, int i, boolean z) {
        if (DefaultSettingLancet.isNeedUseDefaultCacheValue(str)) {
            return DefaultSettingLancet.mIntSettingOptCache.get(str).intValue();
        }
        return configCenter.com_bytedance_ies_abmock_ConfigCenter__getIntValue$___twin___(str, i, z);
    }

    public <T> T getValue(String str, boolean z, boolean z2, Class cls) {
        return (T) C02EL.LJFF().LJIILIIL(str, z, z2, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getValueSafely(String str, boolean z, Class cls, Object obj) {
        try {
            T t2 = (T) getValue(str, z, cls);
            if (t2 == null) {
                if (!C02EL.LJFF().LJIILL(str)) {
                    return obj;
                }
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ConfigCenter", "gvasaf1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return obj;
        }
    }
}
