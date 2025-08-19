package com.bytedance.ies.abmock.datacenter.storage;

import X.C02F2;
import X.C1259150ilK;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.keva.ext.KevaMultiProcessCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* loaded from: classes.dex */
public class ConfigCenterRepoV1 extends C02F2 {
    public Keva configRepo;

    @Override // X.C02F2
    public void erase(String str) {
        com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1_com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_erase2(this, str);
    }

    @Override // X.C02F2
    public Object getValue(String str, Class cls) {
        return com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1_com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_getValue(this, str, cls);
    }

    @Override // X.C02F2
    public void storeStringValue(String str, String str2) {
        com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1_com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_storeStringValue(this, str, str2);
    }

    @Override // X.C02F2
    public Keva getKeva() {
        return this.configRepo;
    }

    @Override // X.C02F2
    public void load() {
        this.configRepo.name();
    }

    public ConfigCenterRepoV1() {
        System.nanoTime();
        this.configRepo = KevaMultiProcessCache.getRepoSync("config_center_repo");
    }

    @Override // X.C02F2
    public Map<String, Object> buildNewMap(Map<String, Object> map) {
        return this.configRepo.buildNewMap(map);
    }

    public void com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1__erase$___twin___(String str) {
        this.configRepo.erase(str);
    }

    @Override // X.C02F2
    public boolean contains(String str) {
        return this.configRepo.contains(str);
    }

    @Override // X.C02F2
    public String[] getStringArrayValue(String str) {
        return this.configRepo.getStringArray(str, null);
    }

    public static void com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1_com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_erase2(ConfigCenterRepoV1 configCenterRepoV1, String str) {
        C1259150ilK.LIZ(str, true);
        configCenterRepoV1.com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1__erase$___twin___(str);
    }

    public void com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1__storeStringValue$___twin___(String str, String str2) {
        this.configRepo.storeString(str, str2);
    }

    @Override // X.C02F2
    public boolean getBooleanValue(String str, boolean z) {
        return this.configRepo.getBoolean(str, z);
    }

    @Override // X.C02F2
    public double getDoubleValue(String str, double d) {
        return this.configRepo.getDouble(str, d);
    }

    @Override // X.C02F2
    public float getFloatValue(String str, float f) {
        return this.configRepo.getFloat(str, f);
    }

    @Override // X.C02F2
    public int getIntValue(String str, int i) {
        return this.configRepo.getInt(str, i);
    }

    @Override // X.C02F2
    public long getLongValue(String str, long j) {
        return this.configRepo.getLong(str, j);
    }

    @Override // X.C02F2
    public void storeBooleanValue(String str, boolean z) {
        this.configRepo.storeBoolean(str, z);
    }

    @Override // X.C02F2
    public void storeDoubleValue(String str, double d) {
        this.configRepo.storeDouble(str, d);
    }

    @Override // X.C02F2
    public void storeFloatValue(String str, float f) {
        this.configRepo.storeFloat(str, f);
    }

    @Override // X.C02F2
    public void storeIntValue(String str, int i) {
        this.configRepo.storeInt(str, i);
    }

    @Override // X.C02F2
    public void storeLongValue(String str, long j) {
        this.configRepo.storeLong(str, j);
    }

    @Override // X.C02F2
    public void storeStringArrayValue(String str, String[] strArr) {
        this.configRepo.storeStringArray(str, strArr);
    }

    @Override // X.C02F2
    public String getStringValue(String str, String str2) {
        return this.configRepo.getString(str, str2);
    }

    public Object com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1__getValue$___twin___(String str, Class cls) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(getGson(), this.configRepo.getString(str, null), cls);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.ConfigCenterRepoV1", "com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1__getValue$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere("throwable" + th + "  , key = " + str);
            return null;
        }
    }

    public static void com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1_com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_storeStringValue(ConfigCenterRepoV1 configCenterRepoV1, String str, String str2) {
        C1259150ilK.LIZ(str, false);
        configCenterRepoV1.com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1__storeStringValue$___twin___(str, str2);
    }

    @Override // X.C02F2
    public String getStringValue(String str, String str2, boolean z) {
        return getStringValue(str, str2);
    }

    @Override // X.C02F2
    public Object getValue(String str, Class cls, boolean z) {
        return getValue(str, cls);
    }

    public static Object com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1_com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_getValue(ConfigCenterRepoV1 configCenterRepoV1, String str, Class cls) {
        C1259150ilK.LJI(cls, str);
        Object objLJ = C1259150ilK.LJ(str, cls);
        if (objLJ != null) {
            return objLJ;
        }
        return configCenterRepoV1.com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV1__getValue$___twin___(str, cls);
    }
}
