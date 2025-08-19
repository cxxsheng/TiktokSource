package com.bytedance.ies.abmock;

import X.C01Y8;
import X.C02EJ;
import X.C02EL;
import X.C02F1;
import X.C598202Ev;
import X.C598602Ez;
import X.C609202Jb;
import X.C610102Jk;
import X.C610602Jp;
import X.C611102Ju;
import X.C615702Lo;
import X.InterfaceC610702Jq;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl;
import com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* loaded from: classes.dex */
public class SettingsManager {
    public static volatile SettingsManager sInstance;
    public C609202Jb<InterfaceC610702Jq> mSettingsValueProviderLazy = new C609202Jb<InterfaceC610702Jq>() { // from class: X.02Jd
        @Override // X.C609202Jb
        public final InterfaceC610702Jq LIZIZ() {
            return ABMockInitConfigImpl.LJIIIIZZ().LIZLLL();
        }
    };
    public List<ConfigurationCallbacks> mConfigurationCallbacks = new ArrayList();

    public void emptyMethod(Class cls) {
    }

    public boolean getBooleanValue(Class cls) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingBooleanValue(this, cls);
    }

    public boolean getBooleanValue(String str, boolean z) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getBooleanValue(this, str, z);
    }

    public double getDoubleValue(Class cls) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingDoubleValue(this, cls);
    }

    public double getDoubleValue(String str, double d) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getDoubleValue(this, str, d);
    }

    public float getFloatValue(Class cls) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingFloatValue(this, cls);
    }

    public float getFloatValue(String str, float f) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getFloatValue(this, str, f);
    }

    public int getIntValue(Class cls) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingIntValue(this, cls);
    }

    public int getIntValue(String str, int i) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getIntValue(this, str, i);
    }

    public long getLongValue(Class cls) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingLongValue(this, cls);
    }

    public long getLongValue(String str, long j) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getLongValue(this, str, j);
    }

    public String getStringValue(Class cls) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingStringValue(this, cls);
    }

    public String getStringValue(String str, String str2) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getStringValue(this, str, str2);
    }

    public Object getValue(Class cls) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingValue(this, cls);
    }

    public Object getValue(String str, Class cls) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getValue(this, str, cls);
    }

    public Object getValueSafely(Class cls) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingValueSafely(this, cls);
    }

    public Object getValueSafely(String str, Class cls, Object obj) {
        return com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getValueSafely(this, str, cls, obj);
    }

    public void clearCache() {
        C02EL.LJFF().LIZ();
    }

    public InterfaceC610702Jq getSettingsValueProvider() {
        return this.mSettingsValueProviderLazy.LIZ();
    }

    private Object[] collectConfigurationCallbacks() {
        Object[] array;
        synchronized (this.mConfigurationCallbacks) {
            if (this.mConfigurationCallbacks.size() > 0) {
                array = this.mConfigurationCallbacks.toArray();
            } else {
                array = null;
            }
        }
        return array;
    }

    public static SettingsManager getInstance() {
        if (sInstance == null) {
            synchronized (SettingsManager.class) {
                if (sInstance == null) {
                    sInstance = new SettingsManager();
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyCallback$0() {
        Object[] objArrCollectConfigurationCallbacks = collectConfigurationCallbacks();
        if (objArrCollectConfigurationCallbacks != null) {
            for (Object obj : objArrCollectConfigurationCallbacks) {
                ((ConfigurationCallbacks) obj).onChanged();
            }
        }
    }

    public void notifyCallback() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SettingsManager_notifyCallback");
        transmitHandler.post(new Runnable() { // from class: X.02Jv
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$notifyCallback$0();
            }
        });
    }

    public void init(InterfaceC610702Jq interfaceC610702Jq) {
        this.mSettingsValueProviderLazy.LIZJ(interfaceC610702Jq);
    }

    public boolean com_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___(Class cls) {
        return ConfigCenter.getInstance().getBooleanValue(cls);
    }

    public double com_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___(Class cls) {
        return ConfigCenter.getInstance().getDoubleValue(cls);
    }

    public float com_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___(Class cls) {
        return ConfigCenter.getInstance().getFloatValue(cls);
    }

    public int com_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___(Class cls) {
        return ConfigCenter.getInstance().getIntValue(cls);
    }

    public long com_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___(Class cls) {
        return ConfigCenter.getInstance().getLongValue(cls);
    }

    public String com_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___(Class cls) {
        return ConfigCenter.getInstance().getStringValue(cls);
    }

    public <T> T com_bytedance_ies_abmock_SettingsManager__getValue$___twin___(Class cls) {
        return (T) ConfigCenter.getInstance().getValue(cls);
    }

    public void registerConfigurationCallbacks(ConfigurationCallbacks configurationCallbacks) {
        synchronized (this.mConfigurationCallbacks) {
            this.mConfigurationCallbacks.add(configurationCallbacks);
        }
    }

    public void unregisterConfigurationCallbacks(ConfigurationCallbacks configurationCallbacks) {
        synchronized (this.mConfigurationCallbacks) {
            this.mConfigurationCallbacks.remove(configurationCallbacks);
        }
    }

    public Class getFieldClass(Class cls) {
        for (Field field : cls.getDeclaredFields()) {
            if (field.getAnnotation(Group.class) != null) {
                return field.getType();
            }
        }
        return null;
    }

    private <T> T getMockValue(String str) {
        T t2;
        if (C610102Jk.LIZIZ().LIZJ() && C610102Jk.LIZIZ().LIZ().enable() && (t2 = (T) C610102Jk.LIZIZ().LIZ().get(str)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" use mock data!!");
            C611102Ju.LIZ(StringBuilderCache.release(sb));
            return t2;
        }
        return null;
    }

    public boolean isCommonUseType(Object obj) {
        if ((obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double)) {
            return true;
        }
        return false;
    }

    public boolean saveSettingsValue(JsonObject jsonObject) {
        C02EJ.LIZ().LIZIZ(jsonObject);
        try {
            getInstance().getSettingsValueProvider().LJIIIIZZ("abmock_saved3", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SaveSettingsValue", "saveSuccessful", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th);
        }
        clearCache();
        notifyCallback();
        return true;
    }

    public <T> T com_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___(Class cls) {
        String strValue;
        try {
            T t2 = (T) getValue(cls);
            if (t2 == null) {
                SettingsKey settingsKey = (SettingsKey) cls.getAnnotation(SettingsKey.class);
                if (settingsKey != null) {
                    strValue = settingsKey.value();
                } else {
                    strValue = null;
                }
                if (!this.mSettingsValueProviderLazy.LIZ().contains(strValue)) {
                    return (T) getCustomTypeDefaultValue(cls);
                }
                return t2;
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SettingsManager", "com_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return (T) getCustomTypeDefaultValue(cls);
        }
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.abm.SettingsManager", "getCustomTypeDefaultValue", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return null;
    }

    public <T> T com_bytedance_ies_abmock_SettingsManager__getValue$___twin___(String str, Class cls) {
        return (T) invokeGetValue(str, cls);
    }

    private <T> T invokeGetValue(String str, Class cls) {
        T t2 = (T) getMockValue(str);
        if (t2 != null) {
            return t2;
        }
        if (cls == String[].class) {
            return (T) ConfigCenter.getInstance().getValue(str, false);
        }
        return (T) ConfigCenter.getInstance().getValue(str, false, cls);
    }

    private <T> T getDebugValue(Class cls, String str) {
        Field field;
        try {
            getSettingsValueProvider().LJII();
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    field = declaredFields[i];
                    if (((Group) field.getAnnotation(Group.class)) != null) {
                        break;
                    }
                    i++;
                } else {
                    field = null;
                    break;
                }
            }
            return (T) C615702Lo.LIZ().fromJson((JsonElement) null, (Class) field.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SettingsManager", "getDebugValue", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public boolean com_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___(String str, boolean z) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(false, false, str, 0, Boolean.class, Boolean.valueOf(z));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Boolean) pairLIZ.getSecond()).booleanValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), str, z, false);
    }

    public double com_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___(String str, double d) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(false, false, str, 0, Double.class, Double.valueOf(d));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Double) pairLIZ.getSecond()).doubleValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), str, d, false);
    }

    public float com_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___(String str, float f) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(false, false, str, 0, Float.class, Float.valueOf(f));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Float) pairLIZ.getSecond()).floatValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), str, f, false);
    }

    public int com_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___(String str, int i) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(false, false, str, 0, Integer.class, Integer.valueOf(i));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Integer) pairLIZ.getSecond()).intValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), str, i, false);
    }

    public long com_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___(String str, long j) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(false, false, str, 0, Long.class, Long.valueOf(j));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Long) pairLIZ.getSecond()).longValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), str, j, false);
    }

    public String com_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___(String str, String str2) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(false, false, str, 0, String.class, str2);
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return (String) pairLIZ.getSecond();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), str, str2, false);
    }

    public static boolean com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingBooleanValue(SettingsManager settingsManager, Class cls) {
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___(cls);
        }
        Map<Object, Boolean> map = C610602Jp.LIZ;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Boolean) ((ConcurrentHashMap) map).get(cls)).booleanValue();
        }
        Map<Object, Boolean> map2 = C01Y8.LIZ;
        if (((ConcurrentHashMap) map2).containsKey(cls)) {
            return ((Boolean) ((ConcurrentHashMap) map2).get(cls)).booleanValue();
        }
        boolean zCom_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___(cls);
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) map).put(cls, Boolean.valueOf(zCom_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___));
        }
        return zCom_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___;
    }

    public static double com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingDoubleValue(SettingsManager settingsManager, Class cls) {
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___(cls);
        }
        Map<Object, Double> map = C610602Jp.LJ;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Double) ((ConcurrentHashMap) map).get(cls)).doubleValue();
        }
        Map<Object, Double> map2 = C01Y8.LJ;
        if (((ConcurrentHashMap) map2).containsKey(cls)) {
            return ((Double) ((ConcurrentHashMap) map2).get(cls)).doubleValue();
        }
        double dCom_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___(cls);
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) map).put(cls, Double.valueOf(dCom_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___));
        }
        return dCom_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___;
    }

    public static float com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingFloatValue(SettingsManager settingsManager, Class cls) {
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___(cls);
        }
        Map<Object, Float> map = C610602Jp.LIZLLL;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Float) ((ConcurrentHashMap) map).get(cls)).floatValue();
        }
        Map<Object, Float> map2 = C01Y8.LIZLLL;
        if (((ConcurrentHashMap) map2).containsKey(cls)) {
            return ((Float) ((ConcurrentHashMap) map2).get(cls)).floatValue();
        }
        float fCom_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___(cls);
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) map).put(cls, Float.valueOf(fCom_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___));
        }
        return fCom_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___;
    }

    public static int com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingIntValue(SettingsManager settingsManager, Class cls) {
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___(cls);
        }
        Map<Object, Integer> map = C610602Jp.LIZIZ;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Integer) ((ConcurrentHashMap) map).get(cls)).intValue();
        }
        Map<Object, Integer> map2 = C01Y8.LIZIZ;
        if (((ConcurrentHashMap) map2).containsKey(cls)) {
            return ((Integer) ((ConcurrentHashMap) map2).get(cls)).intValue();
        }
        int iCom_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___(cls);
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) map).put(cls, Integer.valueOf(iCom_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___));
        }
        return iCom_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___;
    }

    public static long com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingLongValue(SettingsManager settingsManager, Class cls) {
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___(cls);
        }
        Map<Object, Long> map = C610602Jp.LIZJ;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Long) ((ConcurrentHashMap) map).get(cls)).longValue();
        }
        Map<Object, Long> map2 = C01Y8.LIZJ;
        if (((ConcurrentHashMap) map2).containsKey(cls)) {
            return ((Long) ((ConcurrentHashMap) map2).get(cls)).longValue();
        }
        long jCom_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___(cls);
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) map).put(cls, Long.valueOf(jCom_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___));
        }
        return jCom_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___;
    }

    public static String com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingStringValue(SettingsManager settingsManager, Class cls) {
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___(cls);
        }
        Map<Object, String> map = C610602Jp.LJFF;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return (String) ((ConcurrentHashMap) map).get(cls);
        }
        Map<Object, String> map2 = C01Y8.LJFF;
        if (((ConcurrentHashMap) map2).containsKey(cls)) {
            return (String) ((ConcurrentHashMap) map2).get(cls);
        }
        String strCom_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___(cls);
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) map).put(cls, strCom_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___);
        }
        return strCom_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___;
    }

    public static Object com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingValue(SettingsManager settingsManager, Class cls) {
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getValue$___twin___(cls);
        }
        Map<Object, Object> map = C610602Jp.LJI;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            Object obj = ((ConcurrentHashMap) map).get(cls);
            if (obj == C610602Jp.LJII) {
                return null;
            }
            return obj;
        }
        Map<Object, Object> map2 = C01Y8.LJI;
        if (((ConcurrentHashMap) map2).containsKey(cls)) {
            Object obj2 = ((ConcurrentHashMap) map2).get(cls);
            if (obj2 == C01Y8.LJII) {
                return null;
            }
            return obj2;
        }
        Object objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getValue$___twin___(cls);
        if (C610602Jp.LIZ()) {
            if (objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___ == null) {
                ((ConcurrentHashMap) map).put(cls, C610602Jp.LJII);
            } else {
                ((ConcurrentHashMap) map).put(cls, objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___);
                return objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___;
            }
        }
        return objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___;
    }

    public static Object com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getSettingValueSafely(SettingsManager settingsManager, Class cls) {
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___(cls);
        }
        Map<Object, Object> map = C610602Jp.LJI;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            Object obj = ((ConcurrentHashMap) map).get(cls);
            if (obj == C610602Jp.LJII) {
                return null;
            }
            return obj;
        }
        Map<Object, Object> map2 = C01Y8.LJI;
        if (((ConcurrentHashMap) map2).containsKey(cls)) {
            Object obj2 = ((ConcurrentHashMap) map2).get(cls);
            if (obj2 == C01Y8.LJII) {
                return null;
            }
            return obj2;
        }
        Object objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___(cls);
        if (C610602Jp.LIZ()) {
            if (objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___ == null) {
                ((ConcurrentHashMap) map).put(cls, C610602Jp.LJII);
            } else {
                ((ConcurrentHashMap) map).put(cls, objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___);
                return objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___;
            }
        }
        return objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___;
    }

    private Object getValueFromKeva(Class cls, String str) throws SecurityException {
        Field[] declaredFields = cls.getDeclaredFields();
        int length = declaredFields.length;
        int i = 0;
        Field field = null;
        while (true) {
            if (i < length) {
                Field field2 = declaredFields[i];
                Group group = (Group) field2.getAnnotation(Group.class);
                if (group != null) {
                    if (group.isDefault()) {
                        field = field2;
                        break;
                    }
                    field = field2;
                }
                i++;
            } else if (field == null) {
                return null;
            }
        }
        field.setAccessible(true);
        String name = field.getType().getName();
        if (!name.equals("double")) {
            if (!name.equals("int")) {
                if (!name.equals("long")) {
                    if (!name.equals("boolean")) {
                        if (!name.equals("float")) {
                            if (!name.equals("[Ljava.lang.String;")) {
                                if (!name.equals("java.lang.String")) {
                                    return getSettingsValueProvider().LJIILL(field.getType(), str);
                                }
                                return getSettingsValueProvider().LJIILJJIL(str, (String) field.get(null));
                            }
                            return getSettingsValueProvider().LJIILIIL(str);
                        }
                        return Float.valueOf(getSettingsValueProvider().LJIJ(((Float) field.get(null)).floatValue(), str));
                    }
                    return Boolean.valueOf(getSettingsValueProvider().LJIJJ(str, ((Boolean) field.get(null)).booleanValue()));
                }
                return Long.valueOf(getSettingsValueProvider().LJIIZILJ(((Long) field.get(null)).longValue(), str));
            }
            return Integer.valueOf(getSettingsValueProvider().LJIJI(((Integer) field.get(null)).intValue(), str));
        }
        return Double.valueOf(getSettingsValueProvider().LJIILLIIL(((Double) field.get(null)).doubleValue(), str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T com_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___(String str, Class cls, Object obj) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(false, false, str, 0, cls, obj);
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return (T) pairLIZ.getSecond();
        }
        try {
            T t2 = (T) getValue(str, cls);
            if (t2 == null) {
                if (!this.mSettingsValueProviderLazy.LIZ().contains(str)) {
                    return obj;
                }
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SettingsManager", "com_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            return obj;
        }
    }

    public static boolean com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getBooleanValue(SettingsManager settingsManager, String str, boolean z) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SettingsManager", "com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getBooleanValue", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___(str, z);
        }
        if (C598202Ev.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___(str, z);
        }
        Map<Object, Boolean> map = C610602Jp.LIZ;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            return ((Boolean) ((ConcurrentHashMap) map).get(str)).booleanValue();
        }
        Map<Object, Boolean> map2 = C01Y8.LIZ;
        if (((ConcurrentHashMap) map2).containsKey(str)) {
            return ((Boolean) ((ConcurrentHashMap) map2).get(str)).booleanValue();
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            z = LaunchABKevaOpt.LIZIZ(str, z);
        } else {
            z = settingsManager.com_bytedance_ies_abmock_SettingsManager__getBooleanValue$___twin___(str, z);
        }
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) C610602Jp.LIZ).put(str, Boolean.valueOf(z));
        }
        return z;
    }

    public static double com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getDoubleValue(SettingsManager settingsManager, String str, double d) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SettingsManager", "com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getDoubleValue", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___(str, d);
        }
        if (C598202Ev.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___(str, d);
        }
        Map<Object, Double> map = C610602Jp.LJ;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            return ((Double) ((ConcurrentHashMap) map).get(str)).doubleValue();
        }
        Map<Object, Double> map2 = C01Y8.LJ;
        if (((ConcurrentHashMap) map2).containsKey(str)) {
            return ((Double) ((ConcurrentHashMap) map2).get(str)).doubleValue();
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            d = LaunchABKevaOpt.LIZJ(str, d);
        } else {
            d = settingsManager.com_bytedance_ies_abmock_SettingsManager__getDoubleValue$___twin___(str, d);
        }
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) C610602Jp.LJ).put(str, Double.valueOf(d));
        }
        return d;
    }

    public static float com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getFloatValue(SettingsManager settingsManager, String str, float f) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SettingsManager", "com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getFloatValue", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___(str, f);
        }
        if (C598202Ev.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___(str, f);
        }
        Map<Object, Float> map = C610602Jp.LIZLLL;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            return ((Float) ((ConcurrentHashMap) map).get(str)).floatValue();
        }
        Map<Object, Float> map2 = C01Y8.LIZLLL;
        if (((ConcurrentHashMap) map2).containsKey(str)) {
            return ((Float) ((ConcurrentHashMap) map2).get(str)).floatValue();
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            f = LaunchABKevaOpt.LIZLLL(str, f);
        } else {
            f = settingsManager.com_bytedance_ies_abmock_SettingsManager__getFloatValue$___twin___(str, f);
        }
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) C610602Jp.LIZLLL).put(str, Float.valueOf(f));
        }
        return f;
    }

    public static int com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getIntValue(SettingsManager settingsManager, String str, int i) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SettingsManager", "com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getIntValue", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___(str, i);
        }
        if (C598202Ev.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___(str, i);
        }
        Map<Object, Integer> map = C610602Jp.LIZIZ;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            return ((Integer) ((ConcurrentHashMap) map).get(str)).intValue();
        }
        Map<Object, Integer> map2 = C01Y8.LIZIZ;
        if (((ConcurrentHashMap) map2).containsKey(str)) {
            return ((Integer) ((ConcurrentHashMap) map2).get(str)).intValue();
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            i = LaunchABKevaOpt.LJ(i, str);
        } else {
            i = settingsManager.com_bytedance_ies_abmock_SettingsManager__getIntValue$___twin___(str, i);
        }
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) C610602Jp.LIZIZ).put(str, Integer.valueOf(i));
        }
        return i;
    }

    public static long com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getLongValue(SettingsManager settingsManager, String str, long j) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SettingsManager", "com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getLongValue", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___(str, j);
        }
        if (C598202Ev.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___(str, j);
        }
        Map<Object, Long> map = C610602Jp.LIZJ;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            return ((Long) ((ConcurrentHashMap) map).get(str)).longValue();
        }
        Map<Object, Long> map2 = C01Y8.LIZJ;
        if (((ConcurrentHashMap) map2).containsKey(str)) {
            return ((Long) ((ConcurrentHashMap) map2).get(str)).longValue();
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            j = LaunchABKevaOpt.LJFF(j, str);
        } else {
            j = settingsManager.com_bytedance_ies_abmock_SettingsManager__getLongValue$___twin___(str, j);
        }
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) C610602Jp.LIZJ).put(str, Long.valueOf(j));
        }
        return j;
    }

    public static String com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getStringValue(SettingsManager settingsManager, String str, String str2) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SettingsManager", "com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getStringValue", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___(str, str2);
        }
        if (C598202Ev.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___(str, str2);
        }
        Map<Object, String> map = C610602Jp.LJFF;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            return (String) ((ConcurrentHashMap) map).get(str);
        }
        Map<Object, String> map2 = C01Y8.LJFF;
        if (((ConcurrentHashMap) map2).containsKey(str)) {
            return (String) ((ConcurrentHashMap) map2).get(str);
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            str2 = LaunchABKevaOpt.LJI(str, str2);
        } else {
            str2 = settingsManager.com_bytedance_ies_abmock_SettingsManager__getStringValue$___twin___(str, str2);
        }
        if (C610602Jp.LIZ()) {
            ((ConcurrentHashMap) C610602Jp.LJFF).put(str, str2);
        }
        return str2;
    }

    public static Object com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getValue(SettingsManager settingsManager, String str, Class cls) {
        Object objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___;
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getValue$___twin___(str, cls);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C610602Jp.LJI;
        if (concurrentHashMap.containsKey(str)) {
            Object obj = concurrentHashMap.get(str);
            if (obj == C610602Jp.LJII) {
                return null;
            }
            return obj;
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) C01Y8.LJI;
        if (concurrentHashMap2.containsKey(str)) {
            Object obj2 = concurrentHashMap2.get(str);
            if (obj2 == C01Y8.LJII) {
                return null;
            }
            return obj2;
        }
        if (cls != String[].class && LaunchABKevaOpt.LJIIIIZZ(str)) {
            objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___ = LaunchABKevaOpt.LJII(str, cls, null);
        } else {
            objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getValue$___twin___(str, cls);
        }
        if (C610602Jp.LIZ()) {
            if (objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___ == null) {
                concurrentHashMap.put(str, C610602Jp.LJII);
            } else {
                concurrentHashMap.put(str, objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___);
                return objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___;
            }
        }
        return objCom_bytedance_ies_abmock_SettingsManager__getValue$___twin___;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T transformValue(Class cls, String str, Object obj) throws Throwable {
        int i = 0;
        if (obj == 0) {
            if (C02EL.LJFF().LJIILL(str)) {
                return null;
            }
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            while (i < length) {
                Field field = declaredFields[i];
                if (field.getAnnotation(Group.class) != null) {
                    field.setAccessible(true);
                    return (T) field.get(obj);
                }
                i++;
            }
        } else {
            if (isCommonUseType(obj)) {
                return obj;
            }
            Field[] declaredFields2 = cls.getDeclaredFields();
            int length2 = declaredFields2.length;
            while (i < length2) {
                Field field2 = declaredFields2[i];
                if (field2.getAnnotation(Group.class) != null) {
                    return (T) GsonProtectorUtils.fromJson(C615702Lo.LIZ(), GsonProtectorUtils.toJson(C615702Lo.LIZ(), obj), (Class) field2.getType());
                }
                i++;
            }
        }
        throw new Throwable();
    }

    public static Object com_bytedance_ies_abmock_SettingsManager_com_ss_android_ugc_aweme_video_experiment_SettingCacheUtil_getValueSafely(SettingsManager settingsManager, String str, Class cls, Object obj) {
        Object objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___;
        if (!C610602Jp.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___(str, cls, obj);
        }
        if (C598202Ev.LIZ()) {
            return settingsManager.com_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___(str, cls, obj);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C610602Jp.LJI;
        if (concurrentHashMap.containsKey(str)) {
            Object obj2 = concurrentHashMap.get(str);
            if (obj2 == C610602Jp.LJII) {
                return null;
            }
            return obj2;
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) C01Y8.LJI;
        if (concurrentHashMap2.containsKey(str)) {
            Object obj3 = concurrentHashMap2.get(str);
            if (obj3 == C01Y8.LJII) {
                return null;
            }
            return obj3;
        }
        if (cls != String[].class && LaunchABKevaOpt.LJIIIIZZ(str)) {
            objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___ = LaunchABKevaOpt.LJII(str, cls, obj);
        } else {
            objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___ = settingsManager.com_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___(str, cls, obj);
        }
        if (C610602Jp.LIZ()) {
            if (objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___ == null) {
                concurrentHashMap.put(str, C610602Jp.LJII);
            } else {
                concurrentHashMap.put(str, objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___);
                return objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___;
            }
        }
        return objCom_bytedance_ies_abmock_SettingsManager__getValueSafely$___twin___;
    }
}
