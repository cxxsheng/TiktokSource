package com.bytedance.keva.ext.fast;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public class KevaMultiProcessFastImpl extends Keva {
    public static final Object LOCK = new Object();
    public static volatile KevaMultiProcessFastAIDL sAIDL;
    public final List<Keva.OnChangeListener> mChangeListeners = new ArrayList();
    public final boolean sFromSp;
    public final String sRepoName;
    public final boolean sSync;

    @Override // com.bytedance.keva.Keva
    public String name() {
        return this.sRepoName;
    }

    @Override // com.bytedance.keva.Keva
    public void clear() {
        clearSafely(1);
    }

    @Override // com.bytedance.keva.Keva
    public int count() {
        return countSafely(1);
    }

    @Override // com.bytedance.keva.Keva
    public void dump() {
        dumpSafely(1);
    }

    @Override // com.bytedance.keva.Keva
    public Map<String, ?> getAll() {
        return getAllSafely(1);
    }

    private Keva getBackup() {
        if (this.sFromSp) {
            return Keva.getRepoFromSpSync(KevaMultiProcessFast.getContext(), this.sRepoName, 0);
        }
        return Keva.getRepoSync(this.sRepoName, 0);
    }

    public static KevaMultiProcessFastAIDL checkAIDL() {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDL;
        synchronized (LOCK) {
            if (sAIDL == null) {
                try {
                    Bundle extras = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(KevaMultiProcessFast.getContext().getContentResolver(), KevaMultiProcessFast.CALL_URI, null, null, null, null).getExtras();
                    extras.setClassLoader(StubParcelable.class.getClassLoader());
                    sAIDL = KevaMultiProcessFastAIDL.Stub.asInterface(((StubParcelable) extras.getParcelable("keva_fast_binder")).binder);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "checkAIDL", "java/lang/Exception", ProfileManager.VERSION);
                }
                kevaMultiProcessFastAIDL = sAIDL;
            } else {
                kevaMultiProcessFastAIDL = sAIDL;
            }
        }
        return kevaMultiProcessFastAIDL;
    }

    @Override // com.bytedance.keva.Keva
    public Map<String, Object> buildNewMap(Map<String, Object> map) {
        return buildNewMapSafely(map, 1);
    }

    @Override // com.bytedance.keva.Keva
    public boolean contains(String str) {
        return containsSafely(str, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void erase(String str) {
        eraseSafely(str, 1);
    }

    public static void resetAIDL(KevaMultiProcessFastAIDL kevaMultiProcessFastAIDL) {
        synchronized (LOCK) {
            sAIDL = null;
        }
    }

    @Override // com.bytedance.keva.Keva
    public void unRegisterChangeListener(Keva.OnChangeListener onChangeListener) {
        synchronized (this.mChangeListeners) {
            this.mChangeListeners.remove(onChangeListener);
        }
    }

    @Override // com.bytedance.keva.Keva
    public void registerChangeListener(Keva.OnChangeListener onChangeListener) {
        synchronized (this.mChangeListeners) {
            if (!this.mChangeListeners.contains(onChangeListener)) {
                this.mChangeListeners.add(onChangeListener);
            }
        }
    }

    private void notifyDataChange(String str) {
        if (this.mChangeListeners.isEmpty()) {
            return;
        }
        synchronized (this.mChangeListeners) {
            Iterator<Keva.OnChangeListener> it = this.mChangeListeners.iterator();
            while (it.hasNext()) {
                it.next().onChanged(this, str);
            }
        }
    }

    private void clearSafely(int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.clear(this.sRepoName, this.sFromSp, this.sSync);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "clearSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<clearSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().clear();
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                clearSafely(i + 1);
            }
        }
    }

    private int countSafely(int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.count(this.sRepoName, this.sFromSp, this.sSync);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "countSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<countSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().count();
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return countSafely(i + 1);
        }
    }

    private void dumpSafely(int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.dump(this.sRepoName, this.sFromSp, this.sSync);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "dumpSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<dumpSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().dump();
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                dumpSafely(i + 1);
            }
        }
    }

    private Map<String, ?> getAllSafely(int i) {
        boolean z;
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            ValueWrapper[] all = kevaMultiProcessFastAIDLCheckAIDL.getAll(this.sRepoName, this.sFromSp, this.sSync);
            if (all != null && all.length > 0) {
                HashMap map = new HashMap();
                for (ValueWrapper valueWrapper : all) {
                    int i2 = valueWrapper.valueType;
                    if (i2 == 55) {
                        map.put(valueWrapper.key, valueWrapper.sArrayValue);
                    } else {
                        switch (i2) {
                            case 1:
                                map.put(valueWrapper.key, Integer.valueOf((int) valueWrapper.numValue));
                                break;
                            case 2:
                                String str = valueWrapper.key;
                                if (valueWrapper.numValue == 1.0d) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                map.put(str, Boolean.valueOf(z));
                                break;
                            case 3:
                                map.put(valueWrapper.key, Long.valueOf((long) valueWrapper.numValue));
                                break;
                            case 4:
                                map.put(valueWrapper.key, Float.valueOf((float) valueWrapper.numValue));
                                break;
                            case 5:
                                map.put(valueWrapper.key, Double.valueOf(valueWrapper.numValue));
                                break;
                            case 6:
                                map.put(valueWrapper.key, valueWrapper.sValue);
                                break;
                            case 7:
                                map.put(valueWrapper.key, valueWrapper.bArrayValue);
                                break;
                        }
                    }
                }
                return map;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "getAllSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getAllSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getAll();
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getAllSafely(i + 1);
        }
    }

    @Override // com.bytedance.keva.Keva
    public boolean getBoolean(String str, boolean z) {
        return getBooleanSafely(str, z, 1);
    }

    @Override // com.bytedance.keva.Keva
    public byte[] getBytes(String str, byte[] bArr) {
        return getBytesSafely(str, bArr, 1);
    }

    @Override // com.bytedance.keva.Keva
    public byte[] getBytesJustDisk(String str, byte[] bArr) {
        return getBytesJustDiskSafely(str, bArr, 1);
    }

    @Override // com.bytedance.keva.Keva
    public double getDouble(String str, double d) {
        return getDoubleSafely(str, d, 1);
    }

    @Override // com.bytedance.keva.Keva
    public float getFloat(String str, float f) {
        return getFloatSafely(str, f, 1);
    }

    @Override // com.bytedance.keva.Keva
    public int getInt(String str, int i) {
        return getIntSafely(str, i, 1);
    }

    @Override // com.bytedance.keva.Keva
    public long getLong(String str, long j) {
        return getLongSafely(str, j, 1);
    }

    @Override // com.bytedance.keva.Keva
    public String getString(String str, String str2) {
        return getStringSafely(str, str2, 1);
    }

    @Override // com.bytedance.keva.Keva
    public String[] getStringArray(String str, String[] strArr) {
        return getStringArraySafely(str, strArr, 1);
    }

    @Override // com.bytedance.keva.Keva
    public String[] getStringArrayJustDisk(String str, String[] strArr) {
        return getStringArrayJustDiskSafely(str, strArr, 1);
    }

    @Override // com.bytedance.keva.Keva
    public String getStringJustDisk(String str, String str2) {
        return getStringJustDiskSafely(str, str2, 1);
    }

    @Override // com.bytedance.keva.Keva
    public Set<String> getStringSet(String str, Set<String> set) {
        return getStringSetSafely(str, set, 1);
    }

    @Override // com.bytedance.keva.Keva
    public Set<String> getStringSetJustDisk(String str, Set<String> set) {
        return getStringSetJustDiskSafely(str, set, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeBoolean(String str, boolean z) {
        storeBooleanSafely(str, z, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeBytes(String str, byte[] bArr) {
        storeBytesSafely(str, bArr, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeBytesJustDisk(String str, byte[] bArr) {
        storeBytesJustDiskSafely(str, bArr, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeDouble(String str, double d) {
        storeDoubleSafely(str, d, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeFloat(String str, float f) {
        storeFloatSafely(str, f, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeInt(String str, int i) {
        storeIntSafely(str, i, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeLong(String str, long j) {
        storeLongSafely(str, j, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeString(String str, String str2) {
        storeStringSafely(str, str2, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringArray(String str, String[] strArr) {
        storeStringArraySafely(str, strArr, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringArrayJustDisk(String str, String[] strArr) {
        storeStringArrayJustDiskSafely(str, strArr, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringJustDisk(String str, String str2) {
        storeStringJustDiskSafely(str, str2, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringSet(String str, Set<String> set) {
        storeStringSetSafely(str, set, 1);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringSetJustDisk(String str, Set<String> set) {
        storeStringSetJustDiskSafely(str, set, 1);
    }

    private boolean containsSafely(String str, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.contains(this.sRepoName, this.sFromSp, this.sSync, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "containsSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<containsSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().contains(str);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return containsSafely(str, i + 1);
        }
    }

    private void eraseSafely(String str, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.erase(this.sRepoName, this.sFromSp, this.sSync, str);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "eraseSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<eraseSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().erase(str);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                eraseSafely(str, i + 1);
            }
        }
    }

    private Map<String, Object> buildNewMapSafely(Map<String, Object> map, int i) {
        boolean z;
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            ValueWrapper[] valueWrapperArrBuildNewMap = kevaMultiProcessFastAIDLCheckAIDL.buildNewMap(this.sRepoName, this.sFromSp, this.sSync);
            if (valueWrapperArrBuildNewMap != null && valueWrapperArrBuildNewMap.length > 0) {
                for (ValueWrapper valueWrapper : valueWrapperArrBuildNewMap) {
                    int i2 = valueWrapper.valueType;
                    if (i2 != 2) {
                        if (i2 != 55) {
                            if (i2 != 5) {
                                if (i2 != 6) {
                                    if (i2 == 7) {
                                        map.put(valueWrapper.key, valueWrapper.bArrayValue);
                                    }
                                } else {
                                    map.put(valueWrapper.key, valueWrapper.sValue);
                                }
                            } else {
                                map.put(valueWrapper.key, Double.valueOf(valueWrapper.numValue));
                            }
                        } else {
                            map.put(valueWrapper.key, valueWrapper.sArrayValue);
                        }
                    } else {
                        String str = valueWrapper.key;
                        if (valueWrapper.numValue == 1.0d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        map.put(str, Boolean.valueOf(z));
                    }
                }
                return map;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "buildNewMapSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<buildNewMapSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().buildNewMap(map);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return buildNewMapSafely(map, i + 1);
        }
    }

    private void init(String str, boolean z, boolean z2) {
        initSafely(str, z, z2, 1);
    }

    public KevaMultiProcessFastImpl(String str, boolean z, boolean z2) {
        this.sRepoName = str;
        this.sFromSp = z;
        this.sSync = z2;
        init(str, z, z2);
    }

    private boolean getBooleanSafely(String str, boolean z, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getBoolean(this.sRepoName, this.sFromSp, this.sSync, str, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "gboosaf1", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getBooleanSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getBoolean(str, z);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getBooleanSafely(str, z, i + 1);
        }
    }

    private byte[] getBytesJustDiskSafely(String str, byte[] bArr, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getBytesJustDisk(this.sRepoName, this.sFromSp, this.sSync, str, bArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "getBytesJustDiskSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getBytesJustDiskSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getBytesJustDisk(str, bArr);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getBytesJustDiskSafely(str, bArr, i + 1);
        }
    }

    private byte[] getBytesSafely(String str, byte[] bArr, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getBytes(this.sRepoName, this.sFromSp, this.sSync, str, bArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "getBytesSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getBytesSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getBytes(str, bArr);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getBytesSafely(str, bArr, i + 1);
        }
    }

    private double getDoubleSafely(String str, double d, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getDouble(this.sRepoName, this.sFromSp, this.sSync, str, d);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "getDoubleSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getDoubleSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getDouble(str, d);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getDoubleSafely(str, d, i + 1);
        }
    }

    private float getFloatSafely(String str, float f, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getFloat(this.sRepoName, this.sFromSp, this.sSync, str, f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "gflsaf1", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getFloatSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getFloat(str, f);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getFloatSafely(str, f, i + 1);
        }
    }

    private int getIntSafely(String str, int i, int i2) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getInt(this.sRepoName, this.sFromSp, this.sSync, str, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "gint3saf1", "java/lang/Exception", ProfileManager.VERSION);
            if (i2 >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getIntSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getInt(str, i);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getIntSafely(str, i, i2 + 1);
        }
    }

    private long getLongSafely(String str, long j, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getLong(this.sRepoName, this.sFromSp, this.sSync, str, j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "glonsaf1", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getLongSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getLong(str, j);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getLongSafely(str, j, i + 1);
        }
    }

    private String[] getStringArrayJustDiskSafely(String str, String[] strArr, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getStringArrayJustDisk(this.sRepoName, this.sFromSp, this.sSync, str, strArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "getStringArrayJustDiskSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getStringArrayJustDiskSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getStringArrayJustDisk(str, strArr);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getStringArrayJustDiskSafely(str, strArr, i + 1);
        }
    }

    private String[] getStringArraySafely(String str, String[] strArr, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getStringArray(this.sRepoName, this.sFromSp, this.sSync, str, strArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "getStringArraySafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getStringArraySafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getStringArray(str, strArr);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getStringArraySafely(str, strArr, i + 1);
        }
    }

    private String getStringJustDiskSafely(String str, String str2, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getStringJustDisk(this.sRepoName, this.sFromSp, this.sSync, str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "getStringJustDiskSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getStringJustDiskSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getStringJustDisk(str, str2);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getStringJustDiskSafely(str, str2, i + 1);
        }
    }

    private String getStringSafely(String str, String str2, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return kevaMultiProcessFastAIDLCheckAIDL.getString(this.sRepoName, this.sFromSp, this.sSync, str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "gstrsaf1", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getStringSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getString(str, str2);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getStringSafely(str, str2, i + 1);
        }
    }

    private Set<String> getStringSetJustDiskSafely(String str, Set<String> set, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return new HashSet(kevaMultiProcessFastAIDLCheckAIDL.getStringSetJustDisk(this.sRepoName, this.sFromSp, this.sSync, str, new ArrayList(set)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "getStringSetJustDiskSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getStringSetJustDiskSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getStringSetJustDisk(str, set);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getStringSetJustDiskSafely(str, set, i + 1);
        }
    }

    private Set<String> getStringSetSafely(String str, Set<String> set, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            return new HashSet(kevaMultiProcessFastAIDLCheckAIDL.getStringSet(this.sRepoName, this.sFromSp, this.sSync, str, new ArrayList(set)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "getStringSetSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<getStringSetSafely>重试次数超限%s", this.sRepoName), e);
                return getBackup().getStringSet(str, set);
            }
            resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
            return getStringSetSafely(str, set, i + 1);
        }
    }

    private void storeBooleanSafely(String str, boolean z, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeBoolean(this.sRepoName, this.sFromSp, this.sSync, str, z);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeBooleanSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeBooleanSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeBoolean(str, z);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeBooleanSafely(str, z, i + 1);
            }
        }
    }

    private void storeBytesJustDiskSafely(String str, byte[] bArr, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeBytesJustDisk(this.sRepoName, this.sFromSp, this.sSync, str, bArr);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeBytesJustDiskSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeBytesJustDiskSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeBytesJustDisk(str, bArr);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeBytesJustDiskSafely(str, bArr, i + 1);
            }
        }
    }

    private void storeBytesSafely(String str, byte[] bArr, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeBytes(this.sRepoName, this.sFromSp, this.sSync, str, bArr);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeBytesSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeBytesSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeBytes(str, bArr);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeBytesSafely(str, bArr, i + 1);
            }
        }
    }

    private void storeDoubleSafely(String str, double d, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeDouble(this.sRepoName, this.sFromSp, this.sSync, str, d);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeDoubleSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeDoubleSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeDouble(str, d);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeDoubleSafely(str, d, i + 1);
            }
        }
    }

    private void storeFloatSafely(String str, float f, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeFloat(this.sRepoName, this.sFromSp, this.sSync, str, f);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeFloatSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeFloatSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeFloat(str, f);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeFloatSafely(str, f, i + 1);
            }
        }
    }

    private void storeIntSafely(String str, int i, int i2) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeInt(this.sRepoName, this.sFromSp, this.sSync, str, i);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeIntSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i2 >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeIntSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeInt(str, i);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeIntSafely(str, i, i2 + 1);
            }
        }
    }

    private void storeLongSafely(String str, long j, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeLong(this.sRepoName, this.sFromSp, this.sSync, str, j);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeLongSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeLongSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeLong(str, j);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeLongSafely(str, j, i + 1);
            }
        }
    }

    private void storeStringArrayJustDiskSafely(String str, String[] strArr, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeStringArrayJustDisk(this.sRepoName, this.sFromSp, this.sSync, str, strArr);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeStringArrayJustDiskSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeStringArrayJustDiskSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeStringArrayJustDisk(str, strArr);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeStringArrayJustDiskSafely(str, strArr, i + 1);
            }
        }
    }

    private void storeStringArraySafely(String str, String[] strArr, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeStringArray(this.sRepoName, this.sFromSp, this.sSync, str, strArr);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeStringArraySafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeStringArraySafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeStringArray(str, strArr);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeStringArraySafely(str, strArr, i + 1);
            }
        }
    }

    private void storeStringJustDiskSafely(String str, String str2, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeStringJustDisk(this.sRepoName, this.sFromSp, this.sSync, str, str2);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeStringJustDiskSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeStringJustDiskSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeStringJustDisk(str, str2);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeStringJustDiskSafely(str, str2, i + 1);
            }
        }
    }

    private void storeStringSafely(String str, String str2, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeString(this.sRepoName, this.sFromSp, this.sSync, str, str2);
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeStringSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeStringSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeString(str, str2);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeStringSafely(str, str2, i + 1);
            }
        }
    }

    private void storeStringSetJustDiskSafely(String str, Set<String> set, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeStringSetJustDisk(this.sRepoName, this.sFromSp, this.sSync, str, new ArrayList(set));
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeStringSetJustDiskSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeStringSetJustDiskSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeStringSetJustDisk(str, set);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeStringSetJustDiskSafely(str, set, i + 1);
            }
        }
    }

    private void storeStringSetSafely(String str, Set<String> set, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.storeStringSet(this.sRepoName, this.sFromSp, this.sSync, str, new ArrayList(set));
            notifyDataChange(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "storeStringSetSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<storeStringSetSafely>重试次数超限%s", this.sRepoName), e);
                getBackup().storeStringSet(str, set);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                storeStringSetSafely(str, set, i + 1);
            }
        }
    }

    private void initSafely(String str, boolean z, boolean z2, int i) {
        KevaMultiProcessFastAIDL kevaMultiProcessFastAIDLCheckAIDL = checkAIDL();
        try {
            kevaMultiProcessFastAIDLCheckAIDL.init(str, z, z2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ext2.fast.KevaMultiProcessFastImpl", "initSafely", "java/lang/Exception", ProfileManager.VERSION);
            if (i >= 6) {
                KevaMultiProcessFast.getMonitor().monitor("keva_fast", String.format("<initSafely>重试次数超限%s", str), e);
            } else {
                resetAIDL(kevaMultiProcessFastAIDLCheckAIDL);
                initSafely(str, z, z2, i + 1);
            }
        }
    }
}
