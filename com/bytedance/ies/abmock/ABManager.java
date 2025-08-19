package com.bytedance.ies.abmock;

import X.C01GA;
import X.C01Y8;
import X.C02EL;
import X.C02F1;
import X.C334701Bm;
import X.C598202Ev;
import X.C598602Ez;
import X.C609202Jb;
import X.C610102Jk;
import X.C610502Jo;
import X.C610802Jr;
import X.C610902Js;
import X.C611102Ju;
import X.C611602Jz;
import X.C615702Lo;
import X.InterfaceC611002Jt;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl;
import com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* loaded from: classes.dex */
public class ABManager {
    public static volatile ABManager sInstance;
    public JsonObject mABObject;
    public C609202Jb<InterfaceC611002Jt> mABValueProviderLazy = new C609202Jb<InterfaceC611002Jt>() { // from class: X.02Jc
        @Override // X.C609202Jb
        public final InterfaceC611002Jt LIZIZ() {
            return ABMockInitConfigImpl.LJIIIIZZ().LJI();
        }
    };
    public Map<String, Object> mABCaches = new ConcurrentHashMap();

    private String getABKey(Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_abhook_AbTestLancet_getABKey(this, cls);
    }

    public void emptyMethod(Class cls) {
    }

    public boolean getBooleanValue(Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABBooleanValue(this, cls);
    }

    public boolean getBooleanValue(boolean z, String str, int i, boolean z2) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getBooleanValue(this, z, str, i, z2);
    }

    public double getDoubleValue(Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABDoubleValue(this, cls);
    }

    public double getDoubleValue(boolean z, String str, int i, double d) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getDoubleValue(this, z, str, i, d);
    }

    public float getFloatValue(Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABFloatValue(this, cls);
    }

    public float getFloatValue(boolean z, String str, int i, float f) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getFloatValue(this, z, str, i, f);
    }

    public int getIntValue(Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABIntValue(this, cls);
    }

    public int getIntValue(boolean z, String str, int i, int i2) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getIntValue(this, z, str, i, i2);
    }

    public long getLongValue(Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABLongValue(this, cls);
    }

    public long getLongValue(boolean z, String str, int i, long j) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getLongValue(this, z, str, i, j);
    }

    public String getStringValue(Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABStringValue(this, cls);
    }

    public String getStringValue(boolean z, String str, int i, String str2) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getStringValue(this, z, str, i, str2);
    }

    public Object getValue(Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABValue(this, cls);
    }

    public Object getValue(boolean z, String str, int i) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue(this, z, str, i);
    }

    public Object getValue(boolean z, String str, int i, Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getValue(this, z, str, i, cls);
    }

    public Object getValueSafely(Class cls) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABValueSafely(this, cls);
    }

    public Object getValueSafely(boolean z, String str, int i, Class cls, Object obj) {
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getValueSafely(this, z, str, i, cls, obj);
    }

    public Map<String, Object> getABCaches() {
        return this.mABCaches;
    }

    public JsonObject getDebugJsonObject() {
        return this.mABObject;
    }

    public InterfaceC611002Jt getABValueProvider() {
        return this.mABValueProviderLazy.LIZ();
    }

    public static ABManager getInstance() {
        if (sInstance == null) {
            synchronized (ABManager.class) {
                if (sInstance == null) {
                    sInstance = new ABManager();
                }
            }
        }
        return sInstance;
    }

    public void init(InterfaceC611002Jt interfaceC611002Jt) {
        this.mABValueProviderLazy.LIZJ(interfaceC611002Jt);
    }

    public void removeCacheForKey(String str) {
        if (str != null) {
            this.mABCaches.remove(str);
        }
    }

    private boolean isNeedCache(Class cls) {
        if (cls.getAnnotation(NoCache.class) == null) {
            return true;
        }
        return false;
    }

    public double com_bytedance_ies_abmock_ABManager__getDoubleValue$___twin___(Class cls) {
        return ConfigCenter.getInstance().getDoubleValue(cls);
    }

    public float com_bytedance_ies_abmock_ABManager__getFloatValue$___twin___(Class cls) {
        return ConfigCenter.getInstance().getFloatValue(cls);
    }

    public long com_bytedance_ies_abmock_ABManager__getLongValue$___twin___(Class cls) {
        return ConfigCenter.getInstance().getLongValue(cls);
    }

    public boolean saveABValue(JsonObject jsonObject) {
        this.mABObject = jsonObject;
        C02EL.LJFF().LIZ();
        C610802Jr.LIZ(jsonObject);
        return true;
    }

    private boolean isClientExperiment(Class cls) {
        ABKey aBKey = (ABKey) cls.getAnnotation(ABKey.class);
        if (aBKey != null) {
            return aBKey.clientExperiment();
        }
        return false;
    }

    public String com_bytedance_ies_abmock_ABManager__getABKey$___twin___(Class cls) {
        ABKey aBKey = (ABKey) cls.getAnnotation(ABKey.class);
        if (aBKey != null) {
            return aBKey.value();
        }
        return null;
    }

    private Object getValueOfClientExperiment(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.abmock.ClientExpManager").getDeclaredMethod(str, new Class[0]), null, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "getValueOfClientExperiment", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public <T> T com_bytedance_ies_abmock_ABManager__getValue$___twin___(Class cls) {
        return (T) ConfigCenter.getInstance().getValue(cls);
    }

    private <T> T getCustomTypeDefaultValue(Class cls) throws SecurityException {
        Field[] declaredFields = cls.getDeclaredFields();
        if (declaredFields != null) {
            Field field = null;
            Field field2 = null;
            Field field3 = null;
            for (Field field4 : declaredFields) {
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
                }
            }
            if (field == null) {
                return null;
            }
            field.setAccessible(true);
            try {
                return (T) field.get(null);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.abm.ABManager", "getCustomTypeDefaultValue", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                throw new RuntimeException(e.getMessage());
            }
        }
        throw new RuntimeException("GetCustomTypeDefaultValue method, get defaultField failed");
    }

    public boolean com_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___(Class cls) {
        if (isClientExperiment(cls)) {
            try {
                return ((Boolean) getValueForClientExp(getABKey(cls), isNeedCache(cls))).booleanValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "com_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return ConfigCenter.getInstance().getBooleanValue(cls);
    }

    public int com_bytedance_ies_abmock_ABManager__getIntValue$___twin___(Class cls) {
        if (isClientExperiment(cls)) {
            try {
                return ((Integer) getValueForClientExp(getABKey(cls), isNeedCache(cls))).intValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "com_bytedance_ies_abmock_ABManager__getIntValue$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                return 0;
            }
        }
        return ConfigCenter.getInstance().getIntValue(cls);
    }

    public String com_bytedance_ies_abmock_ABManager__getStringValue$___twin___(Class cls) {
        if (isClientExperiment(cls)) {
            try {
                return (String) getValueForClientExp(getABKey(cls), isNeedCache(cls));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "com_bytedance_ies_abmock_ABManager__getStringValue$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
        return ConfigCenter.getInstance().getStringValue(cls);
    }

    public <T> T com_bytedance_ies_abmock_ABManager__getValueSafely$___twin___(Class cls) {
        try {
            T t2 = (T) getValue(cls);
            if (t2 == null) {
                if (!C02EL.LJFF().LJIILL(getABKey(cls))) {
                    return (T) getCustomTypeDefaultValue(cls);
                }
                return t2;
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "com_bytedance_ies_abmock_ABManager__getValueSafely$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return (T) getCustomTypeDefaultValue(cls);
        }
    }

    private Object getValueFromMockOrCache(boolean z, String str) {
        return getValueFromMockOrCache(z, str, false);
    }

    public static String com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_abhook_AbTestLancet_getABKey(ABManager aBManager, Class cls) {
        AppContextManager.INSTANCE.getApplicationContext();
        return aBManager.com_bytedance_ies_abmock_ABManager__getABKey$___twin___(cls);
    }

    public <T> T getValueForClientExp(String str, boolean z) {
        T t2 = (T) getValueFromMockOrCache(z, str, true);
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) getValueOfClientExperiment(str);
        if (t3 != null) {
            saveInCache(str, z, t3);
        }
        return t3;
    }

    public static boolean com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABBooleanValue(ABManager aBManager, Class cls) {
        if (C01Y8.LIZLLL(cls)) {
            return ((Boolean) C01Y8.LIZIZ(cls)).booleanValue();
        }
        if (cls == C01GA.class) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___(cls);
        }
        if (!C01Y8.LIZ()) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___(cls);
        }
        Map<Object, Boolean> map = C01Y8.LIZ;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Boolean) ((ConcurrentHashMap) map).get(cls)).booleanValue();
        }
        boolean zCom_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___ = aBManager.com_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___(cls);
        if (C01Y8.LIZ() && C01Y8.LJFF(cls)) {
            ((ConcurrentHashMap) map).put(cls, Boolean.valueOf(zCom_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___));
        }
        return zCom_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___;
    }

    public static double com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABDoubleValue(ABManager aBManager, Class cls) {
        if (C01Y8.LIZLLL(cls)) {
            return ((Double) C01Y8.LIZIZ(cls)).doubleValue();
        }
        if (!C01Y8.LIZ()) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getDoubleValue$___twin___(cls);
        }
        Map<Object, Double> map = C01Y8.LJ;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Double) ((ConcurrentHashMap) map).get(cls)).doubleValue();
        }
        double dCom_bytedance_ies_abmock_ABManager__getDoubleValue$___twin___ = aBManager.com_bytedance_ies_abmock_ABManager__getDoubleValue$___twin___(cls);
        if (C01Y8.LIZ() && C01Y8.LJFF(cls)) {
            ((ConcurrentHashMap) map).put(cls, Double.valueOf(dCom_bytedance_ies_abmock_ABManager__getDoubleValue$___twin___));
        }
        return dCom_bytedance_ies_abmock_ABManager__getDoubleValue$___twin___;
    }

    public static float com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABFloatValue(ABManager aBManager, Class cls) {
        if (C01Y8.LIZLLL(cls)) {
            return ((Float) C01Y8.LIZIZ(cls)).floatValue();
        }
        if (!C01Y8.LIZ()) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getFloatValue$___twin___(cls);
        }
        Map<Object, Float> map = C01Y8.LIZLLL;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Float) ((ConcurrentHashMap) map).get(cls)).floatValue();
        }
        float fCom_bytedance_ies_abmock_ABManager__getFloatValue$___twin___ = aBManager.com_bytedance_ies_abmock_ABManager__getFloatValue$___twin___(cls);
        if (C01Y8.LIZ() && C01Y8.LJFF(cls)) {
            ((ConcurrentHashMap) map).put(cls, Float.valueOf(fCom_bytedance_ies_abmock_ABManager__getFloatValue$___twin___));
        }
        return fCom_bytedance_ies_abmock_ABManager__getFloatValue$___twin___;
    }

    public static int com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABIntValue(ABManager aBManager, Class cls) {
        if (C01Y8.LIZLLL(cls)) {
            return ((Integer) C01Y8.LIZIZ(cls)).intValue();
        }
        if (cls == C334701Bm.class) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getIntValue$___twin___(cls);
        }
        if (!C01Y8.LIZ()) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getIntValue$___twin___(cls);
        }
        Map<Object, Integer> map = C01Y8.LIZIZ;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Integer) ((ConcurrentHashMap) map).get(cls)).intValue();
        }
        int iCom_bytedance_ies_abmock_ABManager__getIntValue$___twin___ = aBManager.com_bytedance_ies_abmock_ABManager__getIntValue$___twin___(cls);
        if (C01Y8.LIZ() && C01Y8.LJFF(cls)) {
            ((ConcurrentHashMap) map).put(cls, Integer.valueOf(iCom_bytedance_ies_abmock_ABManager__getIntValue$___twin___));
        }
        return iCom_bytedance_ies_abmock_ABManager__getIntValue$___twin___;
    }

    public static long com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABLongValue(ABManager aBManager, Class cls) {
        if (C01Y8.LIZLLL(cls)) {
            return ((Long) C01Y8.LIZIZ(cls)).longValue();
        }
        if (!C01Y8.LIZ()) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getLongValue$___twin___(cls);
        }
        Map<Object, Long> map = C01Y8.LIZJ;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return ((Long) ((ConcurrentHashMap) map).get(cls)).longValue();
        }
        long jCom_bytedance_ies_abmock_ABManager__getLongValue$___twin___ = aBManager.com_bytedance_ies_abmock_ABManager__getLongValue$___twin___(cls);
        if (C01Y8.LIZ() && C01Y8.LJFF(cls)) {
            ((ConcurrentHashMap) map).put(cls, Long.valueOf(jCom_bytedance_ies_abmock_ABManager__getLongValue$___twin___));
        }
        return jCom_bytedance_ies_abmock_ABManager__getLongValue$___twin___;
    }

    public static String com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABStringValue(ABManager aBManager, Class cls) {
        if (C01Y8.LIZLLL(cls)) {
            return (String) C01Y8.LIZIZ(cls);
        }
        if (!C01Y8.LIZ()) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getStringValue$___twin___(cls);
        }
        Map<Object, String> map = C01Y8.LJFF;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            return (String) ((ConcurrentHashMap) map).get(cls);
        }
        String strCom_bytedance_ies_abmock_ABManager__getStringValue$___twin___ = aBManager.com_bytedance_ies_abmock_ABManager__getStringValue$___twin___(cls);
        if (C01Y8.LIZ() && C01Y8.LJFF(cls)) {
            ((ConcurrentHashMap) map).put(cls, strCom_bytedance_ies_abmock_ABManager__getStringValue$___twin___);
        }
        return strCom_bytedance_ies_abmock_ABManager__getStringValue$___twin___;
    }

    public static Object com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABValue(ABManager aBManager, Class cls) {
        if (C01Y8.LIZLLL(cls)) {
            return C01Y8.LIZIZ(cls);
        }
        if (!C01Y8.LIZ()) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getValue$___twin___(cls);
        }
        Map<Object, Object> map = C01Y8.LJI;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            Object obj = ((ConcurrentHashMap) map).get(cls);
            if (obj == C01Y8.LJII) {
                return null;
            }
            return obj;
        }
        Object objCom_bytedance_ies_abmock_ABManager__getValue$___twin___ = aBManager.com_bytedance_ies_abmock_ABManager__getValue$___twin___(cls);
        if (C01Y8.LIZ() && C01Y8.LJFF(cls)) {
            if (objCom_bytedance_ies_abmock_ABManager__getValue$___twin___ == null) {
                ((ConcurrentHashMap) map).put(cls, C01Y8.LJII);
            } else {
                ((ConcurrentHashMap) map).put(cls, objCom_bytedance_ies_abmock_ABManager__getValue$___twin___);
                return objCom_bytedance_ies_abmock_ABManager__getValue$___twin___;
            }
        }
        return objCom_bytedance_ies_abmock_ABManager__getValue$___twin___;
    }

    public static Object com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getABValueSafely(ABManager aBManager, Class cls) {
        if (C01Y8.LIZLLL(cls)) {
            return C01Y8.LIZIZ(cls);
        }
        if (!C01Y8.LIZ()) {
            return aBManager.com_bytedance_ies_abmock_ABManager__getValueSafely$___twin___(cls);
        }
        Map<Object, Object> map = C01Y8.LJI;
        if (((ConcurrentHashMap) map).containsKey(cls)) {
            Object obj = ((ConcurrentHashMap) map).get(cls);
            if (obj == C01Y8.LJII) {
                return null;
            }
            return obj;
        }
        Object objCom_bytedance_ies_abmock_ABManager__getValueSafely$___twin___ = aBManager.com_bytedance_ies_abmock_ABManager__getValueSafely$___twin___(cls);
        if (C01Y8.LIZ() && C01Y8.LJFF(cls)) {
            if (objCom_bytedance_ies_abmock_ABManager__getValueSafely$___twin___ == null) {
                ((ConcurrentHashMap) map).put(cls, C01Y8.LJII);
            } else {
                ((ConcurrentHashMap) map).put(cls, objCom_bytedance_ies_abmock_ABManager__getValueSafely$___twin___);
                return objCom_bytedance_ies_abmock_ABManager__getValueSafely$___twin___;
            }
        }
        return objCom_bytedance_ies_abmock_ABManager__getValueSafely$___twin___;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object getValueFromKeva(java.lang.Class r9, java.lang.String r10) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.abmock.ABManager.getValueFromKeva(java.lang.Class, java.lang.String):java.lang.Object");
    }

    private void saveInCache(String str, boolean z, Object obj) {
        if (z && obj != null) {
            this.mABCaches.put(str, obj);
        }
    }

    public <T> T getClientExpInner(boolean z, String str, T t2) {
        T t3 = (T) getValueFromMockOrCache(z, str, true);
        if (t3 != null) {
            return t3;
        }
        saveInCache(str, z, t2);
        return t2;
    }

    public <T> T com_bytedance_ies_abmock_ABManager__getValue$___twin___(boolean z, String str, int i) {
        return (T) ConfigCenter.getInstance().getValue(str, z);
    }

    public boolean getBooleanValue(boolean z, String str, boolean z2) {
        try {
            return ((Boolean) getClientExpInner(z, str, Boolean.valueOf(z2))).booleanValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "gboova", "java/lang/Throwable", ProfileManager.VERSION);
            return z2;
        }
    }

    public int getIntValue(boolean z, String str, int i) {
        try {
            return ((Integer) getClientExpInner(z, str, Integer.valueOf(i))).intValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "gint3va", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }

    public String getStringValue(boolean z, String str, String str2) {
        try {
            return (String) getClientExpInner(z, str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "gstrva", "java/lang/Throwable", ProfileManager.VERSION);
            return str2;
        }
    }

    public Object getValue(Class cls, String str, boolean z) {
        String name = cls.getName();
        Object valueFromMockOrCache = getValueFromMockOrCache(z, str);
        if (valueFromMockOrCache != null) {
            return valueFromMockOrCache;
        }
        if (isClientExperiment(cls)) {
            Object valueOfClientExperiment = getValueOfClientExperiment(str);
            if (valueOfClientExperiment != null) {
                saveInCache(str, z, valueOfClientExperiment);
            }
            return valueOfClientExperiment;
        }
        return getDebugValue(cls, name, str, z);
    }

    private Object getValueFromMockOrCache(boolean z, String str, boolean z2) {
        Object obj;
        Object obj2;
        Object obj3;
        if (z2) {
            C610502Jo c610502Jo = C610102Jk.LIZIZ().LIZJ;
            if (c610502Jo != null && c610502Jo.LIZJ() != null && c610502Jo.LIZJ().enable() && c610502Jo.LJ() && (obj3 = c610502Jo.LIZJ().get(str)) != null) {
                return obj3;
            }
        } else if (C610102Jk.LIZIZ().LIZ().enable() && C610102Jk.LIZIZ().LIZJ() && (obj = C610102Jk.LIZIZ().LIZ().get(str)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" use mock data!!");
            C611102Ju.LIZ(StringBuilderCache.release(sb));
            return obj;
        }
        if (z && (obj2 = this.mABCaches.get(str)) != null) {
            return obj2;
        }
        return null;
    }

    public <T> T com_bytedance_ies_abmock_ABManager__getValue$___twin___(boolean z, String str, int i, Class cls) {
        return (T) ConfigCenter.getInstance().getValue(str, z, cls);
    }

    public boolean com_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___(boolean z, String str, int i, boolean z2) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(true, z, str, i, Boolean.class, Boolean.valueOf(z2));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Boolean) pairLIZ.getSecond()).booleanValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), str, z2, z);
    }

    public double com_bytedance_ies_abmock_ABManager__getDoubleValue$___twin___(boolean z, String str, int i, double d) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(true, z, str, i, Double.class, Double.valueOf(d));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Double) pairLIZ.getSecond()).doubleValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), str, d, z);
    }

    public float com_bytedance_ies_abmock_ABManager__getFloatValue$___twin___(boolean z, String str, int i, float f) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(true, z, str, i, Float.class, Float.valueOf(f));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Float) pairLIZ.getSecond()).floatValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), str, f, z);
    }

    public int com_bytedance_ies_abmock_ABManager__getIntValue$___twin___(boolean z, String str, int i, int i2) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(true, z, str, i, Integer.class, Integer.valueOf(i2));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Integer) pairLIZ.getSecond()).intValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), str, i2, z);
    }

    public long com_bytedance_ies_abmock_ABManager__getLongValue$___twin___(boolean z, String str, int i, long j) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(true, z, str, i, Long.class, Long.valueOf(j));
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return ((Long) pairLIZ.getSecond()).longValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), str, j, z);
    }

    public String com_bytedance_ies_abmock_ABManager__getStringValue$___twin___(boolean z, String str, int i, String str2) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(true, z, str, i, String.class, str2);
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return (String) pairLIZ.getSecond();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), str, str2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getValueSafely(boolean z, String str, int i, Object obj) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(true, z, str, i, String[].class, obj);
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return (T) pairLIZ.getSecond();
        }
        try {
            T t2 = (T) getValue(z, str, i);
            if (t2 == null) {
                if (!C02EL.LJFF().LJIILL(str)) {
                    return obj;
                }
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "gvasaf1", "java/lang/Throwable", ProfileManager.VERSION);
            return obj;
        }
    }

    public static Object com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue(ABManager aBManager, boolean z, String str, int i) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    return mapLIZIZ.get(str);
                }
            }
        }
        return aBManager.com_bytedance_ies_abmock_ABManager__getValue$___twin___(z, str, i);
    }

    private <T> T getDebugValue(Class cls, String str, String str2, boolean z) {
        Field field;
        try {
            this.mABValueProviderLazy.LIZ().LJII();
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
            T t2 = (T) C615702Lo.LIZ().fromJson((JsonElement) null, (Class) field.getType());
            saveInCache(str2, z, t2);
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "getDebugValue", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T com_bytedance_ies_abmock_ABManager__getValueSafely$___twin___(boolean z, String str, int i, Class cls, Object obj) {
        Pair<Boolean, Object> pairLIZ = C598602Ez.LIZ(true, z, str, i, cls, obj);
        if (pairLIZ != null && pairLIZ.getFirst().booleanValue()) {
            return (T) pairLIZ.getSecond();
        }
        try {
            T t2 = (T) getValue(z, str, i, cls);
            if (t2 == null) {
                if (!C02EL.LJFF().LJIILL(str)) {
                    return obj;
                }
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ABManager", "com_bytedance_ies_abmock_ABManager__getValueSafely$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            return obj;
        }
    }

    public static boolean com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue(ABManager aBManager, boolean z, String str, int i, boolean z2) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Boolean) {
                        return ((Boolean) obj).booleanValue();
                    }
                }
            }
        }
        return aBManager.com_bytedance_ies_abmock_ABManager__getBooleanValue$___twin___(z, str, i, z2);
    }

    public static double com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue(ABManager aBManager, boolean z, String str, int i, double d) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Double) {
                        return ((Double) obj).doubleValue();
                    }
                }
            }
        }
        return aBManager.com_bytedance_ies_abmock_ABManager__getDoubleValue$___twin___(z, str, i, d);
    }

    public static float com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue(ABManager aBManager, boolean z, String str, int i, float f) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Float) {
                        return ((Float) obj).floatValue();
                    }
                }
            }
        }
        return aBManager.com_bytedance_ies_abmock_ABManager__getFloatValue$___twin___(z, str, i, f);
    }

    public static int com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue(ABManager aBManager, boolean z, String str, int i, int i2) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Integer) {
                        return ((Integer) obj).intValue();
                    }
                }
            }
        }
        return aBManager.com_bytedance_ies_abmock_ABManager__getIntValue$___twin___(z, str, i, i2);
    }

    public static long com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue(ABManager aBManager, boolean z, String str, int i, long j) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Long) {
                        return ((Long) obj).longValue();
                    }
                }
            }
        }
        return aBManager.com_bytedance_ies_abmock_ABManager__getLongValue$___twin___(z, str, i, j);
    }

    public static String com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue(ABManager aBManager, boolean z, String str, int i, String str2) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        Object obj;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str3 : listLIZ) {
                if (getInstance().getBooleanValue(true, str3, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str3)) != null && mapLIZIZ.containsKey(str) && ((obj = mapLIZIZ.get(str)) == null || (obj instanceof String))) {
                    return (String) obj;
                }
            }
        }
        return aBManager.com_bytedance_ies_abmock_ABManager__getStringValue$___twin___(z, str, i, str2);
    }

    public static boolean com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getBooleanValue(ABManager aBManager, boolean z, String str, int i, boolean z2) {
        boolean zCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue;
        if (C01Y8.LJ(str)) {
            return ((Boolean) C01Y8.LIZJ(str)).booleanValue();
        }
        if (!z) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue(aBManager, z, str, i, z2);
        }
        if (!TextUtils.equals("player_setting_enable_ab_cache", str) && !TextUtils.equals("not_mate_can_see_story_publish", str) && !TextUtils.equals("new_fans_count_remind", str)) {
            if (!C01Y8.LIZ()) {
                return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue(aBManager, z, str, i, z2);
            }
            if (C598202Ev.LIZ()) {
                return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue(aBManager, z, str, i, z2);
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C01Y8.LIZ;
            if (concurrentHashMap.containsKey(str)) {
                return ((Boolean) concurrentHashMap.get(str)).booleanValue();
            }
            if (LaunchABKevaOpt.LJIIIIZZ(str)) {
                zCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue = LaunchABKevaOpt.LIZIZ(str, z2);
            } else {
                zCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue = com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue(aBManager, z, str, i, z2);
            }
            if (C01Y8.LIZ()) {
                concurrentHashMap.put(str, Boolean.valueOf(zCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue));
            }
            return zCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue;
        }
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getBooleanValue(aBManager, z, str, i, z2);
    }

    public static double com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getDoubleValue(ABManager aBManager, boolean z, String str, int i, double d) {
        double dCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue;
        if (C01Y8.LJ(str)) {
            return ((Double) C01Y8.LIZJ(str)).doubleValue();
        }
        if (!z) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue(aBManager, z, str, i, d);
        }
        if (!C01Y8.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue(aBManager, z, str, i, d);
        }
        if (C598202Ev.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue(aBManager, z, str, i, d);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C01Y8.LJ;
        if (concurrentHashMap.containsKey(str)) {
            return ((Double) concurrentHashMap.get(str)).doubleValue();
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            dCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue = LaunchABKevaOpt.LIZJ(str, d);
        } else {
            dCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue = com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue(aBManager, z, str, i, d);
        }
        if (C01Y8.LIZ()) {
            concurrentHashMap.put(str, Double.valueOf(dCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue));
        }
        return dCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getDoubleValue;
    }

    public static float com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getFloatValue(ABManager aBManager, boolean z, String str, int i, float f) {
        float fCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue;
        if (C01Y8.LJ(str)) {
            return ((Float) C01Y8.LIZJ(str)).floatValue();
        }
        if (!z) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue(aBManager, z, str, i, f);
        }
        if (!C01Y8.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue(aBManager, z, str, i, f);
        }
        if (C598202Ev.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue(aBManager, z, str, i, f);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C01Y8.LIZLLL;
        if (concurrentHashMap.containsKey(str)) {
            return ((Float) concurrentHashMap.get(str)).floatValue();
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            fCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue = LaunchABKevaOpt.LIZLLL(str, f);
        } else {
            fCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue = com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue(aBManager, z, str, i, f);
        }
        if (C01Y8.LIZ()) {
            concurrentHashMap.put(str, Float.valueOf(fCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue));
        }
        return fCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getFloatValue;
    }

    public static int com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getIntValue(ABManager aBManager, boolean z, String str, int i, int i2) {
        int iCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue;
        if (C01Y8.LJ(str)) {
            return ((Integer) C01Y8.LIZJ(str)).intValue();
        }
        if (!z) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue(aBManager, z, str, i, i2);
        }
        if (!TextUtils.equals("player_setting_enable_setting_cache", str) && !TextUtils.equals("account_bind_red_dot_optimize", str)) {
            if (!C01Y8.LIZ()) {
                return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue(aBManager, z, str, i, i2);
            }
            if (C598202Ev.LIZ()) {
                return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue(aBManager, z, str, i, i2);
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C01Y8.LIZIZ;
            if (concurrentHashMap.containsKey(str)) {
                return ((Integer) concurrentHashMap.get(str)).intValue();
            }
            if (LaunchABKevaOpt.LJIIIIZZ(str)) {
                iCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue = LaunchABKevaOpt.LJ(i2, str);
            } else {
                iCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue = com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue(aBManager, z, str, i, i2);
            }
            if (C01Y8.LIZ()) {
                concurrentHashMap.put(str, Integer.valueOf(iCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue));
            }
            return iCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue;
        }
        return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getIntValue(aBManager, z, str, i, i2);
    }

    public static long com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getLongValue(ABManager aBManager, boolean z, String str, int i, long j) {
        long jCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue;
        if (C01Y8.LJ(str)) {
            return ((Long) C01Y8.LIZJ(str)).longValue();
        }
        if (!z) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue(aBManager, z, str, i, j);
        }
        if (!C01Y8.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue(aBManager, z, str, i, j);
        }
        if (C598202Ev.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue(aBManager, z, str, i, j);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C01Y8.LIZJ;
        if (concurrentHashMap.containsKey(str)) {
            return ((Long) concurrentHashMap.get(str)).longValue();
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            jCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue = LaunchABKevaOpt.LJFF(j, str);
        } else {
            jCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue = com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue(aBManager, z, str, i, j);
        }
        if (C01Y8.LIZ()) {
            concurrentHashMap.put(str, Long.valueOf(jCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue));
        }
        return jCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getLongValue;
    }

    public static String com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getStringValue(ABManager aBManager, boolean z, String str, int i, String str2) {
        String strCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue;
        if (C01Y8.LJ(str)) {
            return (String) C01Y8.LIZJ(str);
        }
        if (!z) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue(aBManager, z, str, i, str2);
        }
        if (!C01Y8.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue(aBManager, z, str, i, str2);
        }
        if (C598202Ev.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue(aBManager, z, str, i, str2);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C01Y8.LJFF;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            strCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue = LaunchABKevaOpt.LJI(str, str2);
        } else {
            strCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue = com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue(aBManager, z, str, i, str2);
        }
        if (C01Y8.LIZ()) {
            concurrentHashMap.put(str, strCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue);
        }
        return strCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getStringValue;
    }

    public static Object com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getValue(ABManager aBManager, boolean z, String str, int i, Class cls) {
        Object objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue;
        if (C01Y8.LJ(str)) {
            return C01Y8.LIZJ(str);
        }
        if (!z) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue(aBManager, z, str, i, cls);
        }
        if (!C01Y8.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue(aBManager, z, str, i, cls);
        }
        if (C598202Ev.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue(aBManager, z, str, i, cls);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C01Y8.LJI;
        if (concurrentHashMap.containsKey(str)) {
            Object obj = concurrentHashMap.get(str);
            if (obj == C01Y8.LJII) {
                return null;
            }
            return obj;
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue = LaunchABKevaOpt.LJII(str, cls, null);
        } else {
            objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue = com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue(aBManager, z, str, i, cls);
        }
        if (C01Y8.LIZ()) {
            if (objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue == null) {
                concurrentHashMap.put(str, C01Y8.LJII);
            } else {
                concurrentHashMap.put(str, objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue);
                return objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue;
            }
        }
        return objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue;
    }

    public static Object com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValue(ABManager aBManager, boolean z, String str, int i, Class cls) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        Object obj;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str) && ((obj = mapLIZIZ.get(str)) == null || obj.getClass() == cls)) {
                    return obj;
                }
            }
        }
        return aBManager.com_bytedance_ies_abmock_ABManager__getValue$___twin___(z, str, i, cls);
    }

    public static Object com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely(ABManager aBManager, boolean z, String str, int i, Class cls, Object obj) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        Object obj2;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str) && ((obj2 = mapLIZIZ.get(str)) == null || obj2.getClass() == cls)) {
                    return obj2;
                }
            }
        }
        return aBManager.com_bytedance_ies_abmock_ABManager__getValueSafely$___twin___(z, str, i, cls, obj);
    }

    public static Object com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_video_experiment_ABCacheUtil_getValueSafely(ABManager aBManager, boolean z, String str, int i, Class cls, Object obj) {
        Object objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely;
        if (C01Y8.LJ(str)) {
            return C01Y8.LIZJ(str);
        }
        if (!z) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely(aBManager, z, str, i, cls, obj);
        }
        if (!C01Y8.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely(aBManager, z, str, i, cls, obj);
        }
        if (C598202Ev.LIZ()) {
            return com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely(aBManager, z, str, i, cls, obj);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C01Y8.LJI;
        if (concurrentHashMap.containsKey(str)) {
            Object obj2 = concurrentHashMap.get(str);
            if (obj2 == C01Y8.LJII) {
                return null;
            }
            return obj2;
        }
        if (LaunchABKevaOpt.LJIIIIZZ(str)) {
            objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely = LaunchABKevaOpt.LJII(str, cls, obj);
        } else {
            objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely = com_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely(aBManager, z, str, i, cls, obj);
        }
        if (C01Y8.LIZ()) {
            if (objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely == null) {
                concurrentHashMap.put(str, C01Y8.LJII);
            } else {
                concurrentHashMap.put(str, objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely);
                return objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely;
            }
        }
        return objCom_bytedance_ies_abmock_ABManager_com_ss_android_ugc_aweme_lancet_ABReverseLancet_getValueSafely;
    }
}
