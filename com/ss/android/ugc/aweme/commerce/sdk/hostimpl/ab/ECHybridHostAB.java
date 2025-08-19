package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab;

import X.AnonymousClass0000;
import X.C01HF;
import X.C01HG;
import X.C01LX;
import X.C01P9;
import X.C01PA;
import X.C01ZB;
import X.C02EJ;
import X.C02EM;
import X.C0NFM;
import X.C2059907vO;
import X.C2060007vP;
import X.C2061407vd;
import X.C354401Jb;
import X.C584300Mp7;
import X.C592460N5l;
import X.C592470N5m;
import X.C594550NDm;
import X.C595510NHe;
import X.C595520NHf;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.commerce.sdk.opt.OptSetting;
import com.ss.android.ugc.aweme.commerce.sdk.opt.OptSettingKeva;
import com.ss.android.ugc.aweme.commerce.sdk.setting.MallGraySetting;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.NAMallPrefetchSetting;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS111S1000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridHostAB implements IHybridHostABService {
    public static final ECHybridHostAB LIZ = new ECHybridHostAB();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECHybridHostAB$naImagePreloadConfig$2) new Function0<C584300Mp7>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECHybridHostAB$naImagePreloadConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C584300Mp7 invoke() {
            NAMallPrefetchSetting.LIZ.getClass();
            C0NFM c0nfmLIZ = NAMallPrefetchSetting.LIZ();
            return new C584300Mp7(c0nfmLIZ.LJ(), c0nfmLIZ.LJFF(), c0nfmLIZ.LJIIIIZZ(), c0nfmLIZ.LJII(), c0nfmLIZ.LIZ(), c0nfmLIZ.LIZLLL(), c0nfmLIZ.LIZIZ(), c0nfmLIZ.LIZJ());
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ECHybridHostAB$naLogDenyMap$2) new Function0<Map<String, List<? extends String>>>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECHybridHostAB$naLogDenyMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, List<? extends String>> invoke() {
            C01PA.LIZ.getClass();
            C01P9 c01p9 = (C01P9) SettingsManager.getInstance().getValueSafely("mall_alog_deny_config", C01P9.class, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (c01p9 != null) {
                List<String> listLIZIZ = c01p9.LIZIZ();
                if (listLIZIZ != null) {
                    linkedHashMap.put("jsb", listLIZIZ);
                }
                List<String> listLIZ = c01p9.LIZ();
                if (listLIZ != null) {
                    linkedHashMap.put("event", listLIZ);
                }
            }
            return linkedHashMap;
        }
    });

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final Map<String, List<String>> LJFF() {
        return (Map) LIZJ.getValue();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final int LJIIIIZZ() {
        return ABManager.getInstance().getIntValue(true, "mall_rv_pre_bind_count", 31744, 0);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final Map<String, Object> LJIIJ() {
        C592470N5m.LIZ.getClass();
        return C592470N5m.LIZ();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final C584300Mp7 LJIIJJI() {
        return (C584300Mp7) LIZIZ.getValue();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final int LJIILIIL() {
        return SettingsManager.getInstance().getIntValue("ec_lynxcard_enable_monitor", 0);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final int LJIILLIIL() {
        return ABManager.getInstance().getIntValue(true, "mall_rv_pre_bind", 31744, 0);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean LJIIZILJ() {
        return ABManager.getInstance().getBooleanValue(true, "ec_mall_fragment_exit_release_player", 31744, false);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean LIZ() {
        MallGraySetting.LIZ.getClass();
        C2061407vd c2061407vd = (C2061407vd) MallGraySetting.LIZIZ.getValue();
        if (c2061407vd == null) {
            c2061407vd = new C2061407vd(null);
        }
        return Intrinsics.areEqual(c2061407vd.LIZ(), Boolean.TRUE);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean LIZJ() {
        Map mapLIZLLL = C594550NDm.LIZLLL();
        if (mapLIZLLL != null) {
            return Intrinsics.areEqual(mapLIZLLL.get("pre_render_on_jsb"), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean LIZLLL() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        if (settingsManager != null) {
            return settingsManager.getBooleanValue("ec_mall_enable_app_state_config", false);
        }
        if (!C01ZB.LIZJ) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final Long LJ() {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "mall_lynx_event_valid", 31744, -1L));
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final long LJI() {
        ABManager aBManager = ABManager.getInstance();
        C2059907vO c2059907vO = C2060007vP.LIZ;
        C2059907vO c2059907vO2 = (C2059907vO) aBManager.getValueSafely(true, "mall_feed_stop_fling_opt", 31744, C2059907vO.class, c2059907vO);
        if (c2059907vO2 != null) {
            c2059907vO = c2059907vO2;
        }
        return c2059907vO.LIZIZ();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean LJII() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        if (settingsManager != null) {
            return settingsManager.getBooleanValue("ec_mall_optimize_lynx_card_load", false);
        }
        if (!C01ZB.LIZJ) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final Boolean LJIIIZ() {
        boolean zBooleanValue;
        C592460N5l.LIZ.getClass();
        Boolean boolLJIIJ = C592460N5l.LIZ().LJIIJ();
        if (boolLJIIJ != null) {
            zBooleanValue = boolLJIIJ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean LJIIL() {
        C595510NHe.LIZ.getClass();
        if (SettingsManager.getInstance().getIntValue("mall_enable_write_alog", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean LJIILJJIL() {
        C595520NHf.LIZ.getClass();
        if (ABManager.getInstance().getIntValue(true, "ec_mall_video_card_impl", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean LJIILL() {
        ABManager aBManager = ABManager.getInstance();
        C2059907vO c2059907vO = C2060007vP.LIZ;
        C2059907vO c2059907vO2 = (C2059907vO) aBManager.getValueSafely(true, "mall_feed_stop_fling_opt", 31744, C2059907vO.class, c2059907vO);
        if (c2059907vO2 != null) {
            c2059907vO = c2059907vO2;
        }
        if (c2059907vO.LIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean disableHotSalePrice() {
        C01LX c01lx = C354401Jb.LIZ;
        C01LX c01lx2 = C354401Jb.LIZ;
        if (c01lx2 == null) {
            c01lx2 = new C01LX(null);
        }
        Boolean boolLIZ = c01lx2.LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final boolean LIZIZ() {
        Object objCreateFailure;
        C01HF c01hf = C01HG.LIZ;
        if (c01hf == null) {
            Object obj = null;
            try {
                objCreateFailure = (C01HF) SettingsManager.getInstance().getValueSafely("ecom_marketing_sdk_config", C01HF.class, null);
                if (objCreateFailure == null) {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ab.ecm62", "str3", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            c01hf = (C01HF) obj;
            C01HG.LIZ = c01hf;
        }
        if (c01hf == null || c01hf.LIZ() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService
    public final <T> T getValue(String key, T defaultValue) {
        Object valueByKey;
        T t2;
        Object valueByKey2;
        Object objFromJson;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        OptSetting optSetting = OptSetting.LIZ;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains(key)) {
                copyOnWriteArraySet.add(key);
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ(key)) {
                    try {
                        if (defaultValue instanceof Integer) {
                            valueByKey2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), key, ((Number) defaultValue).intValue(), false));
                        } else if (defaultValue instanceof Boolean) {
                            valueByKey2 = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), key, ((Boolean) defaultValue).booleanValue(), false));
                        } else if (defaultValue instanceof Float) {
                            valueByKey2 = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), key, ((Number) defaultValue).floatValue(), false));
                        } else if (defaultValue instanceof Double) {
                            valueByKey2 = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), key, ((Number) defaultValue).doubleValue(), false));
                        } else if (defaultValue instanceof String) {
                            valueByKey2 = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), key, (String) defaultValue, false);
                        } else if (defaultValue instanceof Long) {
                            valueByKey2 = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), key, ((Number) defaultValue).longValue(), false));
                        } else if (Intrinsics.areEqual(defaultValue.getClass(), String[].class)) {
                            valueByKey2 = ConfigCenter.getInstance().getValue(key, false);
                        } else {
                            valueByKey2 = ConfigCenter.getInstance().getValue(key, false, true, JsonElement.class);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ab.ech9", "gva", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        valueByKey2 = null;
                    }
                } else if (OptSettingKeva.LIZIZ(key)) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey(key)) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14(key, 3));
                    }
                    valueByKey2 = C02EM.LJ.LJ(key);
                } else {
                    valueByKey2 = defaultValue;
                }
            } else {
                valueByKey2 = ConfigCenter.getInstance().getValueByKey(key, false);
            }
            if (!(valueByKey2 instanceof JsonElement)) {
                if (!(valueByKey2 instanceof Object)) {
                    if (valueByKey2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("OptSettings-zyh: ");
                        sb.append(key);
                        sb.append(" type is not match, cur: ");
                        sb.append(valueByKey2.getClass());
                        sb.append(", defaultValue: ");
                        sb.append(defaultValue.getClass());
                        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                        try {
                            objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey2), (Class) defaultValue.getClass());
                            Intrinsics.checkNotNull(objFromJson);
                            valueByKey2 = objFromJson;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.ab.ech9", "gva", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("OptSettings-zyh exception: ");
                            sb2.append(key);
                            sb2.append(" type is not match, cur: ");
                            sb2.append(valueByKey2.getClass());
                            sb2.append(", defaultValue: ");
                            sb2.append(defaultValue.getClass());
                            sb2.append(", and trans fail");
                            EnsureManager.ensureNotReachHere(e2, StringBuilderCache.release(sb2));
                        }
                    }
                    valueByKey2 = defaultValue;
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey2), (Class) defaultValue.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    valueByKey2 = objFromJson;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hos1.ab.ech9", "gva", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            t2 = (T) OptSettingManager.getHostSettings(key, valueByKey2, defaultValue);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains(key)) {
                copyOnWriteArraySet2.add(key);
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ(key)) {
                    try {
                        if (defaultValue instanceof Integer) {
                            valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), key, ((Number) defaultValue).intValue(), false));
                        } else if (defaultValue instanceof Boolean) {
                            valueByKey = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), key, ((Boolean) defaultValue).booleanValue(), false));
                        } else if (defaultValue instanceof Float) {
                            valueByKey = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), key, ((Number) defaultValue).floatValue(), false));
                        } else if (defaultValue instanceof Double) {
                            valueByKey = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), key, ((Number) defaultValue).doubleValue(), false));
                        } else if (defaultValue instanceof String) {
                            valueByKey = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), key, (String) defaultValue, false);
                        } else if (defaultValue instanceof Long) {
                            valueByKey = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), key, ((Number) defaultValue).longValue(), false));
                        } else if (Intrinsics.areEqual(defaultValue.getClass(), String[].class)) {
                            valueByKey = ConfigCenter.getInstance().getValue(key, false);
                        } else {
                            valueByKey = ConfigCenter.getInstance().getValue(key, false, true, JsonElement.class);
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.hos1.ab.ech9", "gva", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        valueByKey = null;
                    }
                } else if (OptSettingKeva.LIZIZ(key)) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey(key)) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14(key, 3));
                    }
                    valueByKey = C02EM.LJ.LJ(key);
                } else {
                    valueByKey = defaultValue;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey(key, false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (valueByKey instanceof Object) {
                    t2 = (T) valueByKey;
                } else if (valueByKey != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OptSettings-zyh: ");
                    sb3.append(key);
                    sb3.append(" type is not match, cur: ");
                    sb3.append(valueByKey.getClass());
                    sb3.append(", defaultValue: ");
                    sb3.append(defaultValue.getClass());
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
                    try {
                        t2 = (T) new Gson().fromJson(new Gson().toJson(valueByKey), (Class) defaultValue.getClass());
                        Intrinsics.checkNotNull(t2);
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.hos1.ab.ech9", "gva", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("OptSettings-zyh exception: ");
                        sb4.append(key);
                        sb4.append(" type is not match, cur: ");
                        sb4.append(valueByKey.getClass());
                        sb4.append(", defaultValue: ");
                        sb4.append(defaultValue.getClass());
                        sb4.append(", and trans fail");
                        EnsureManager.ensureNotReachHere(e5, StringBuilderCache.release(sb4));
                    }
                } else {
                    t2 = defaultValue;
                }
            } else {
                try {
                    t2 = (T) new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) defaultValue.getClass());
                    Intrinsics.checkNotNull(t2);
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.hos1.ab.ech9", "gva", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (t2 == null) {
            return null;
        }
        return t2;
    }
}
