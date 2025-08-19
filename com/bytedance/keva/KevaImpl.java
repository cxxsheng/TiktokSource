package com.bytedance.keva;

import X.C1259950imc;
import X.C997103oM;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.keva.ext.KevaMultiProcessCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.experiment.KevaEraseOptExperiment;
import com.ss.android.ugc.aweme.lancet.LaunchKevaGetRepoLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public abstract class KevaImpl extends Keva implements Keva.ClearMemory {
    public static final Executor sExecutor;
    public static final KevaMonitor sMonitor;
    public static final ConcurrentHashMap<String, HashMap<String, Keva>> sPathRepoMap;
    public static final String sPortedSpRepoName;
    public static final HashMap<String, Keva> sRepoMap;
    public static final File sSharedPrefsDir;
    public volatile long mHandle;
    public final boolean mIsMultiProcess;
    public final int mMode;
    public final String mName;
    public String mSpecifiedPath;
    public volatile HashMap<String, KevaValueWrapper> mValueMap = new HashMap<>();
    public final List<Keva.OnChangeListener> mChangeListeners = new ArrayList();
    public List<KevaValueWrapper> mDuplicatedOldWrappers = new ArrayList();
    public int mBigValueAccessIndex = 0;
    public int mLastClearAccessIndex = -1;

    public static class KevaValueWrapper {
        public int accessIndex;
        public volatile boolean loaded;
        public volatile long offset;
        public volatile int type;
        public volatile Object value;
    }

    public interface PrivateConstants {
    }

    public static native void checkReportException(long j);

    public static native void clear(long j);

    public static native boolean delete(String str);

    private void doLoadRepo(boolean z) {
        com_bytedance_keva_KevaImpl_com_ss_android_ugc_aweme_lancet_LaunchKevaGetRepoLancet_doLoadRepo(this, z);
    }

    private native void dump(long j);

    private native void erase(long j, String str, long j2);

    private native void eraseUnusedChunk(long j, long j2);

    public static void forceInitImpl() {
    }

    public static Keva getRepoImpl(String str, String str2, int i, boolean z) {
        return com_bytedance_keva_KevaImpl_com_ss_android_ugc_aweme_lancet_KevaImplLancet_getRepoImpl(str, str2, i, z);
    }

    public static native void initialize(String str);

    private native long loadRepo(String str, int i, boolean z);

    private native long loadRepoWithPath(String str, String str2, int i);

    private native int protectPortingInterProcess(String str, boolean z, int i);

    private native long storeBoolean(long j, String str, long j2, boolean z);

    private native long storeBytes(long j, String str, long j2, byte[] bArr, int i);

    private native long storeDouble(long j, String str, long j2, double d);

    private native long storeFloat(long j, String str, long j2, float f);

    private native long storeInt(long j, String str, long j2, int i);

    private native long storeLong(long j, String str, long j2, long j3);

    private native long storeString(long j, String str, long j2, String str2);

    private native long storeStringArray(long j, String str, long j2, String[] strArr, int i);

    public native boolean contains(long j, String str, long j2);

    @Override // com.bytedance.keva.Keva
    public void erase(String str) {
        com_bytedance_keva_KevaImpl_com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_erase(this, str);
    }

    public native boolean fetchBoolean(long j, String str, long j2, boolean z);

    public abstract boolean fetchBoolean(String str, boolean z);

    public native byte[] fetchBytes(long j, String str, long j2, byte[] bArr, int i);

    public abstract byte[] fetchBytes(String str, byte[] bArr, int i, boolean z);

    public native double fetchDouble(long j, String str, long j2, double d);

    public abstract double fetchDouble(String str, double d);

    public native float fetchFloat(long j, String str, long j2, float f);

    public abstract float fetchFloat(String str, float f);

    public native int fetchInt(long j, String str, long j2, int i);

    public abstract int fetchInt(String str, int i);

    public native long fetchLong(long j, String str, long j2, long j3);

    public abstract long fetchLong(String str, long j);

    public native String fetchString(long j, String str, long j2, String str2);

    public abstract String fetchString(String str, String str2, boolean z);

    public native String[] fetchStringArray(long j, String str, long j2, String[] strArr, int i);

    public abstract String[] fetchStringArray(String str, String[] strArr, boolean z);

    public native void rebuildValueMap(long j);

    public static Keva getPortedSpRepo() {
        return PortedSpRepoHolder.sInstance;
    }

    @Override // com.bytedance.keva.Keva
    public String name() {
        return this.mName;
    }

    public void dumpNative() {
        synchronized (this) {
            dump(this.mHandle);
        }
    }

    public static class PortedSpRepoHolder {
        public static final KevaImpl sInstance;
        public static final Map<String, ?> sPortedSpMap;

        static {
            KevaMultiProcessImpl kevaMultiProcessImpl = new KevaMultiProcessImpl(KevaImpl.sPortedSpRepoName, null, 1);
            sInstance = kevaMultiProcessImpl;
            kevaMultiProcessImpl.init(true);
            sPortedSpMap = kevaMultiProcessImpl.buildNewMap(new HashMap());
        }
    }

    @Override // com.bytedance.keva.Keva
    public void clear() {
        synchronized (this) {
            try {
                this.mValueMap.clear();
                clear(this.mHandle);
            } finally {
            }
        }
    }

    private void cleanUpAfterLoadRepo() {
        if (this.mHandle == 0) {
            KevaMonitor kevaMonitor = sMonitor;
            String str = this.mName;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("free space is ");
            sb.append(Environment.getDataDirectory().getFreeSpace());
            kevaMonitor.reportWarning(1, str, null, null, StringBuilderCache.release(sb));
            return;
        }
        try {
            Iterator<KevaValueWrapper> it = this.mDuplicatedOldWrappers.iterator();
            while (it.hasNext()) {
                eraseUnusedChunk(this.mHandle, it.next().offset);
            }
            this.mDuplicatedOldWrappers = null;
            checkReportException(this.mHandle);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "cleanUpAfterLoadRepo", "java/lang/Throwable", ProfileManager.VERSION);
            sMonitor.reportThrowable(1, this.mName, null, null, th);
        }
    }

    static {
        KevaBuilder kevaBuilder = KevaBuilder.getInstance();
        KevaBuilder.clearInstance();
        sRepoMap = new HashMap<>();
        sPathRepoMap = new ConcurrentHashMap<>();
        Executor executor = kevaBuilder.mExecutor;
        if (executor != null) {
            sExecutor = executor;
        } else {
            int iMax = Math.max(Runtime.getRuntime().availableProcessors() * 2, 6);
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(iMax, iMax, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
            sExecutor = transmitThreadPoolExecutor;
        }
        String str = kevaBuilder.mPortedRepoName;
        if (str == null) {
            str = "keva_porting_sp";
        }
        sPortedSpRepoName = str;
        Context context = kevaBuilder.mContext;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = new File(context.getApplicationInfo().dataDir, "files");
        }
        if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdirs();
        }
        File file = kevaBuilder.mWorkDir;
        if (file == null) {
            file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "keva");
        }
        sSharedPrefsDir = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getParent(), "shared_prefs");
        KevaMonitor kevaMonitor = kevaBuilder.mMonitor;
        if (kevaMonitor == null) {
            kevaMonitor = new KevaMonitor();
        }
        sMonitor = kevaMonitor;
        kevaMonitor.logDebug("Keva version: 1.6.11.SHARED.CXXAPI");
        if (!file.exists() && !file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fail to create work dir ");
            sb.append(file.getPath());
            kevaMonitor.reportThrowable(1, null, null, null, new IllegalStateException(StringBuilderCache.release(sb)));
        }
        try {
            kevaMonitor.loadLibrary("keva");
            initialize(file.getAbsolutePath());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            KevaMonitor kevaMonitor2 = sMonitor;
            kevaMonitor2.logDebug("fail to load so and init");
            kevaMonitor2.reportThrowable(1, null, null, null, th);
        }
    }

    @Override // com.bytedance.keva.Keva
    public void dump() {
        synchronized (this) {
            KevaMonitor kevaMonitor = sMonitor;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start dumping keva ");
            sb.append(this.mName);
            sb.append(", size=");
            sb.append(this.mValueMap.size());
            kevaMonitor.logDebug(StringBuilderCache.release(sb));
            for (Map.Entry<String, KevaValueWrapper> entry : this.mValueMap.entrySet()) {
                KevaValueWrapper value = entry.getValue();
                String key = entry.getKey();
                KevaMonitor kevaMonitor2 = sMonitor;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key: ");
                sb2.append(key);
                sb2.append(", value: ");
                sb2.append(value.value);
                sb2.append(", offset: ");
                sb2.append(value.offset);
                sb2.append(", loaded: ");
                sb2.append(value.loaded);
                kevaMonitor2.logDebug(StringBuilderCache.release(sb2));
            }
            KevaMonitor kevaMonitor3 = sMonitor;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("finish dumping keva ");
            sb3.append(this.mName);
            sb3.append(", size=");
            sb3.append(this.mValueMap.size());
            kevaMonitor3.logDebug(StringBuilderCache.release(sb3));
        }
    }

    @Override // com.bytedance.keva.Keva
    public void unRegisterChangeListener(Keva.OnChangeListener onChangeListener) {
        synchronized (this) {
            this.mChangeListeners.remove(onChangeListener);
        }
    }

    public static boolean existSharedPrefs(String str) {
        File file = sSharedPrefsDir;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".xml");
        return new File(file, StringBuilderCache.release(sb)).exists();
    }

    public static boolean isRepoPorted(String str) {
        if (PortedSpRepoHolder.sPortedSpMap.get(str) != null) {
            return true;
        }
        return getPortedSpRepo().getBoolean(str, false);
    }

    private KevaValueWrapper obtainWrapperLocked(String str) {
        KevaValueWrapper kevaValueWrapper = this.mValueMap.get(str);
        if (kevaValueWrapper == null) {
            KevaValueWrapper kevaValueWrapper2 = new KevaValueWrapper();
            this.mValueMap.put(str, kevaValueWrapper2);
            return kevaValueWrapper2;
        }
        return kevaValueWrapper;
    }

    public void init(boolean z) {
        synchronized (this) {
            if (this.mHandle != 0) {
                return;
            }
            doLoadRepo(z);
        }
    }

    @Override // com.bytedance.keva.Keva
    public void registerChangeListener(Keva.OnChangeListener onChangeListener) {
        synchronized (this) {
            if (!this.mChangeListeners.contains(onChangeListener)) {
                this.mChangeListeners.add(onChangeListener);
            }
        }
    }

    public void checkMode(int i) {
        if (this.mHandle != 0 && this.mMode != i) {
            KevaMonitor kevaMonitor = sMonitor;
            String str = this.mName;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mode is different: ");
            sb.append(this.mMode);
            sb.append(" != ");
            sb.append(i);
            kevaMonitor.reportThrowable(1, str, null, null, new IllegalStateException(StringBuilderCache.release(sb)));
        }
    }

    public void com_bytedance_keva_KevaImpl__doLoadRepo$___twin___(boolean z) {
        try {
            String str = this.mSpecifiedPath;
            if (str == null) {
                this.mHandle = loadRepo(this.mName, this.mMode, z);
            } else {
                this.mHandle = loadRepoWithPath(this.mName, str, this.mMode);
            }
            cleanUpAfterLoadRepo();
            if (!z) {
                sMonitor.onLoadRepo(this.mName, this.mMode);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "com_bytedance_keva_KevaImpl__doLoadRepo$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            sMonitor.reportThrowable(1, this.mName, null, null, th);
        }
    }

    public static void clearOnLowMemory(int i) {
        ArrayList arrayList = new ArrayList();
        HashMap<String, Keva> map = sRepoMap;
        synchronized (map) {
            arrayList.addAll(map.values());
        }
        for (HashMap<String, Keva> map2 : sPathRepoMap.values()) {
            synchronized (map2) {
                arrayList.addAll(map2.values());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj = (Keva) it.next();
            if (obj instanceof Keva.ClearMemory) {
                ((Keva.ClearMemory) obj).clearMemory(i);
            }
        }
    }

    @Override // com.bytedance.keva.Keva.ClearMemory
    public void clearMemory(int i) {
        int i2;
        if (this.mIsMultiProcess) {
            return;
        }
        synchronized (this) {
            if (i == 0) {
                i2 = UserPublishActiveness.INVALID_VALUE;
            } else {
                i2 = this.mLastClearAccessIndex;
            }
            for (KevaValueWrapper kevaValueWrapper : this.mValueMap.values()) {
                if (kevaValueWrapper != null && kevaValueWrapper.loaded && kevaValueWrapper.accessIndex <= i2 && (kevaValueWrapper.type == 6 || (kevaValueWrapper.type & 7) == 7)) {
                    kevaValueWrapper.value = null;
                    kevaValueWrapper.loaded = false;
                }
            }
            this.mLastClearAccessIndex = this.mBigValueAccessIndex;
        }
    }

    public void com_bytedance_keva_KevaImpl__erase$___twin___(String str) {
        KevaValueWrapper kevaValueWrapperObtainWrapperLocked;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                kevaValueWrapperObtainWrapperLocked = obtainWrapperLocked(str2);
                erase(this.mHandle, str2, kevaValueWrapperObtainWrapperLocked.offset);
                kevaValueWrapperObtainWrapperLocked.value = null;
                kevaValueWrapperObtainWrapperLocked.offset = 0L;
            } finally {
            }
            if (!this.mIsMultiProcess) {
                kevaValueWrapperObtainWrapperLocked.loaded = true;
            }
        }
    }

    @Override // com.bytedance.keva.Keva
    public Map<String, Object> buildNewMap(Map<String, Object> map) {
        HashMap map2;
        if (map == KevaConstants.FLAG_CURRENT_KEY_MAP) {
            synchronized (this) {
                map2 = (HashMap) this.mValueMap.clone();
            }
            return map2;
        }
        synchronized (this) {
            for (Map.Entry<String, KevaValueWrapper> entry : this.mValueMap.entrySet()) {
                KevaValueWrapper value = entry.getValue();
                if (value.offset != 0) {
                    String key = entry.getKey();
                    try {
                        if (!value.loaded) {
                            int i = value.type;
                            if (i != 6) {
                                if (i != 7) {
                                    if (i != 23 && i != 39) {
                                        if (i != 55) {
                                            if (!this.mIsMultiProcess || value.type > 5) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("keva has not implemented type ");
                                                sb.append(value.type);
                                                throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                                            }
                                        } else {
                                            value.value = fetchStringArray(this.mHandle, key, value.offset, null, 3);
                                        }
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("keva has not implemented type ");
                                        sb2.append(value.type);
                                        throw new UnsupportedOperationException(StringBuilderCache.release(sb2));
                                    }
                                } else {
                                    value.value = fetchBytes(this.mHandle, key, value.offset, null, 0);
                                }
                            } else {
                                value.value = fetchString(this.mHandle, key, value.offset, null);
                            }
                            if (!this.mIsMultiProcess) {
                                value.loaded = true;
                            }
                        }
                        if (!this.mIsMultiProcess && (value.type == 6 || (value.type & 7) != 0)) {
                            int i2 = this.mBigValueAccessIndex + 1;
                            this.mBigValueAccessIndex = i2;
                            value.accessIndex = i2;
                        }
                        map.put(key, value.value);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "buildNewMap", "java/lang/Throwable", ProfileManager.VERSION);
                        sMonitor.reportThrowable(2, this.mName, key, Long.valueOf(value.offset), th);
                    }
                }
            }
        }
        return map;
    }

    public void doPortingFromSp(Context context) {
        boolean z;
        KevaImpl kevaImpl = this;
        synchronized (kevaImpl) {
            if (kevaImpl.mHandle != 0) {
                return;
            }
            boolean z2 = kevaImpl instanceof KevaMultiProcessImpl;
            int iProtectPortingInterProcess = -1;
            if (z2) {
                iProtectPortingInterProcess = kevaImpl.protectPortingInterProcess(kevaImpl.mName, true, -1);
                if (isRepoPorted(kevaImpl.mName)) {
                    kevaImpl.doLoadRepo(false);
                    kevaImpl.protectPortingInterProcess(kevaImpl.mName, false, iProtectPortingInterProcess);
                    return;
                }
            }
            if (!z2 && delete(kevaImpl.mName)) {
                z = true;
            } else {
                z = false;
            }
            KevaMonitor kevaMonitor = sMonitor;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("poring load empty repo >> ");
            sb.append(kevaImpl.mName);
            kevaMonitor.logDebug(StringBuilderCache.release(sb));
            kevaImpl.doLoadRepo(false);
            if (kevaImpl.mHandle == 0) {
                return;
            }
            if (!z) {
                kevaImpl.clear();
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(kevaImpl.mName, 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("poring get sp >> ");
            sb2.append(kevaImpl.mName);
            kevaMonitor.logDebug(StringBuilderCache.release(sb2));
            Map<String, ?> all = sharedPreferences.getAll();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("poring get all value >> ");
            sb3.append(kevaImpl.mName);
            kevaMonitor.logDebug(StringBuilderCache.release(sb3));
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    if ("".equals(key)) {
                        key = null;
                    }
                    KevaMonitor kevaMonitor2 = sMonitor;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("poring process key: ");
                    sb4.append(key);
                    sb4.append(", value: ");
                    sb4.append(value);
                    sb4.append(" >> ");
                    sb4.append(kevaImpl.mName);
                    kevaMonitor2.logDebug(StringBuilderCache.release(sb4));
                    KevaValueWrapper kevaValueWrapper = new KevaValueWrapper();
                    kevaImpl.mValueMap.put(key, kevaValueWrapper);
                    try {
                        if (value instanceof Boolean) {
                            try {
                                kevaValueWrapper.offset = kevaImpl.storeBoolean(kevaImpl.mHandle, key, kevaValueWrapper.offset, ((Boolean) value).booleanValue());
                                kevaValueWrapper.value = value;
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "doPortingFromSp", "java/lang/Throwable", ProfileManager.VERSION);
                                sMonitor.reportThrowable(3, kevaImpl.mName, key, value, th);
                            }
                        } else if (value instanceof Integer) {
                            kevaValueWrapper.offset = kevaImpl.storeInt(kevaImpl.mHandle, key, kevaValueWrapper.offset, ((Integer) value).intValue());
                            kevaValueWrapper.value = value;
                        } else if (value instanceof Long) {
                            long j = kevaImpl.mHandle;
                            key = key;
                            kevaImpl = kevaImpl;
                            kevaValueWrapper.offset = kevaImpl.storeLong(j, key, kevaValueWrapper.offset, ((Long) value).longValue());
                            kevaValueWrapper.value = value;
                        } else if (value instanceof Float) {
                            kevaValueWrapper.offset = kevaImpl.storeFloat(kevaImpl.mHandle, key, kevaValueWrapper.offset, ((Float) value).floatValue());
                            kevaValueWrapper.value = value;
                        } else if (value instanceof String) {
                            kevaValueWrapper.offset = kevaImpl.storeString(kevaImpl.mHandle, key, kevaValueWrapper.offset, (String) value);
                            kevaValueWrapper.value = value;
                        } else if (value instanceof Set) {
                            Set set = (Set) value;
                            String[] strArr = new String[set.size()];
                            set.toArray(strArr);
                            kevaValueWrapper.offset = kevaImpl.storeStringArray(kevaImpl.mHandle, key, kevaValueWrapper.offset, strArr, 3);
                            kevaValueWrapper.value = strArr;
                        } else {
                            String str = kevaImpl.mName;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("do not support type: ");
                            sb5.append(value.getClass());
                            kevaMonitor2.reportThrowable(1, str, key, value, new IllegalStateException(StringBuilderCache.release(sb5)));
                        }
                        if (!kevaImpl.mIsMultiProcess) {
                            try {
                                kevaValueWrapper.loaded = true;
                            } catch (Throwable th2) {
                                th = th2;
                                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "doPortingFromSp", "java/lang/Throwable", ProfileManager.VERSION);
                                sMonitor.reportThrowable(3, kevaImpl.mName, key, value, th);
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
            getPortedSpRepo().storeBoolean(kevaImpl.mName, true);
            if (z2) {
                kevaImpl.protectPortingInterProcess(kevaImpl.mName, false, iProtectPortingInterProcess);
            }
            KevaMonitor kevaMonitor3 = sMonitor;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("poring set ported repo >> ");
            sb6.append(kevaImpl.mName);
            kevaMonitor3.logDebug(StringBuilderCache.release(sb6));
        }
    }

    public static Keva getRepo(String str, int i) {
        return getRepoImpl(str, null, i, false);
    }

    public static Keva getRepoSync(String str, int i) {
        return getRepoImpl(str, null, i, true);
    }

    @Override // com.bytedance.keva.Keva
    public void storeBytes(String str, byte[] bArr) {
        storeBytes(str, bArr, 0, false);
    }

    @Override // com.bytedance.keva.Keva
    public void storeBytesJustDisk(String str, byte[] bArr) {
        storeBytes(str, bArr, 0, true);
    }

    @Override // com.bytedance.keva.Keva
    public void storeString(String str, String str2) {
        storeString(str, str2, false);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringArray(String str, String[] strArr) {
        storeStringArray(str, strArr, false);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringArrayJustDisk(String str, String[] strArr) {
        storeStringArray(str, strArr, true);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringJustDisk(String str, String str2) {
        storeString(str, str2, true);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringSet(String str, Set<String> set) {
        storeStringSet(str, set, false);
    }

    @Override // com.bytedance.keva.Keva
    public void storeStringSetJustDisk(String str, Set<String> set) {
        storeStringSet(str, set, true);
    }

    private void notifyChangeListeners(Keva keva, String str) {
        if (this.mChangeListeners.size() == 0) {
            return;
        }
        Iterator<Keva.OnChangeListener> it = this.mChangeListeners.iterator();
        while (it.hasNext()) {
            it.next().onChanged(keva, str);
        }
    }

    public static void com_bytedance_keva_KevaImpl_com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_erase(KevaImpl kevaImpl, String str) {
        if (((Number) KevaEraseOptExperiment.LIZ.getValue()).intValue() > 0 && (((kevaImpl instanceof KevaPrivateImpl) || (kevaImpl instanceof KevaMultiProcessCache)) && !kevaImpl.contains(str))) {
            return;
        }
        kevaImpl.com_bytedance_keva_KevaImpl__erase$___twin___(str);
    }

    public static void com_bytedance_keva_KevaImpl_com_ss_android_ugc_aweme_lancet_LaunchKevaGetRepoLancet_doLoadRepo(KevaImpl kevaImpl, boolean z) {
        if (LaunchKevaGetRepoLancet.sLoaded == -1 && "ab_repo_cold_boot".equals(kevaImpl.mName)) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LIZLLL("read_cold_boot_repo_duration", true);
            kevaImpl.com_bytedance_keva_KevaImpl__doLoadRepo$___twin___(z);
            c1259950imc.LJI("read_cold_boot_repo_duration", true);
            LaunchKevaGetRepoLancet.sLoaded = 1;
            return;
        }
        kevaImpl.com_bytedance_keva_KevaImpl__doLoadRepo$___twin___(z);
    }

    @Override // com.bytedance.keva.Keva
    public boolean getBoolean(String str, boolean z) {
        boolean zFetchBoolean;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                zFetchBoolean = fetchBoolean(str2, z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "gboo", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, null, th);
                return z;
            }
        }
        return zFetchBoolean;
    }

    @Override // com.bytedance.keva.Keva
    public byte[] getBytes(String str, byte[] bArr) {
        byte[] bArrFetchBytes;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                bArrFetchBytes = fetchBytes(str2, bArr, 0, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "gbyt1", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, bArr, th);
                return bArr;
            }
        }
        return bArrFetchBytes;
    }

    @Override // com.bytedance.keva.Keva
    public byte[] getBytesJustDisk(String str, byte[] bArr) {
        byte[] bArrFetchBytes;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                bArrFetchBytes = fetchBytes(str2, bArr, 0, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "getBytesJustDisk", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, bArr, th);
                return bArr;
            }
        }
        return bArrFetchBytes;
    }

    @Override // com.bytedance.keva.Keva
    public double getDouble(String str, double d) {
        double dFetchDouble;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                dFetchDouble = fetchDouble(str2, d);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "gdou1", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, Double.valueOf(d), th);
                return d;
            }
        }
        return dFetchDouble;
    }

    @Override // com.bytedance.keva.Keva
    public float getFloat(String str, float f) {
        float fFetchFloat;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                fFetchFloat = fetchFloat(str2, f);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "gfl", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, Float.valueOf(f), th);
                return f;
            }
        }
        return fFetchFloat;
    }

    @Override // com.bytedance.keva.Keva
    public int getInt(String str, int i) {
        int iFetchInt;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                iFetchInt = fetchInt(str2, i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, Integer.valueOf(i), th);
                return i;
            }
        }
        return iFetchInt;
    }

    @Override // com.bytedance.keva.Keva
    public long getLong(String str, long j) {
        long jFetchLong;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                jFetchLong = fetchLong(str2, j);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "glon", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, Long.valueOf(j), th);
                return j;
            }
        }
        return jFetchLong;
    }

    @Override // com.bytedance.keva.Keva
    public String getString(String str, String str2) {
        String strFetchString;
        String str3 = str;
        if ("".equals(str3)) {
            str3 = null;
        }
        synchronized (this) {
            try {
                strFetchString = fetchString(str3, str2, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str3, str2, th);
                return str2;
            }
        }
        return strFetchString;
    }

    @Override // com.bytedance.keva.Keva
    public String[] getStringArray(String str, String[] strArr) {
        String[] strArrFetchStringArray;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                strArrFetchStringArray = fetchStringArray(str2, strArr, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "getStringArray", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, strArr, th);
                return strArr;
            }
        }
        return strArrFetchStringArray;
    }

    @Override // com.bytedance.keva.Keva
    public String[] getStringArrayJustDisk(String str, String[] strArr) {
        String[] strArrFetchStringArray;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                strArrFetchStringArray = fetchStringArray(str2, strArr, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "getStringArrayJustDisk", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, strArr, th);
                return strArr;
            }
        }
        return strArrFetchStringArray;
    }

    @Override // com.bytedance.keva.Keva
    public String getStringJustDisk(String str, String str2) {
        String strFetchString;
        String str3 = str;
        if ("".equals(str3)) {
            str3 = null;
        }
        synchronized (this) {
            try {
                strFetchString = fetchString(str3, str2, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "getStringJustDisk", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str3, str2, th);
                return str2;
            }
        }
        return strFetchString;
    }

    @Override // com.bytedance.keva.Keva
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> setFetchStringSet;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                setFetchStringSet = fetchStringSet(str2, set, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "getStringSet", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, set, th);
                return set;
            }
        }
        return setFetchStringSet;
    }

    @Override // com.bytedance.keva.Keva
    public Set<String> getStringSetJustDisk(String str, Set<String> set) {
        Set<String> setFetchStringSet;
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            try {
                setFetchStringSet = fetchStringSet(str2, set, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "getStringSetJustDisk", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(2, this.mName, str2, set, th);
                return set;
            }
        }
        return setFetchStringSet;
    }

    @Override // com.bytedance.keva.Keva
    public void storeBoolean(String str, boolean z) {
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            KevaValueWrapper kevaValueWrapperObtainWrapperLocked = obtainWrapperLocked(str2);
            if (!this.mIsMultiProcess && kevaValueWrapperObtainWrapperLocked.loaded && kevaValueWrapperObtainWrapperLocked.value != null && kevaValueWrapperObtainWrapperLocked.value.equals(Boolean.valueOf(z))) {
                return;
            }
            try {
                kevaValueWrapperObtainWrapperLocked.offset = storeBoolean(this.mHandle, str2, kevaValueWrapperObtainWrapperLocked.offset, z);
                kevaValueWrapperObtainWrapperLocked.value = Boolean.valueOf(z);
                if (!this.mIsMultiProcess) {
                    kevaValueWrapperObtainWrapperLocked.loaded = true;
                }
                notifyChangeListeners(this, str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "storeBoolean", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(3, this.mName, str2, Boolean.valueOf(z), th);
            }
        }
    }

    @Override // com.bytedance.keva.Keva
    public void storeDouble(String str, double d) {
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            KevaValueWrapper kevaValueWrapperObtainWrapperLocked = obtainWrapperLocked(str2);
            if (!this.mIsMultiProcess && kevaValueWrapperObtainWrapperLocked.loaded && kevaValueWrapperObtainWrapperLocked.value != null && kevaValueWrapperObtainWrapperLocked.value.equals(Double.valueOf(d))) {
                return;
            }
            try {
                kevaValueWrapperObtainWrapperLocked.offset = storeDouble(this.mHandle, str2, kevaValueWrapperObtainWrapperLocked.offset, d);
                kevaValueWrapperObtainWrapperLocked.value = Double.valueOf(d);
                if (!this.mIsMultiProcess) {
                    kevaValueWrapperObtainWrapperLocked.loaded = true;
                }
                notifyChangeListeners(this, str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "storeDouble", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(3, this.mName, str2, Double.valueOf(d), th);
            }
        }
    }

    @Override // com.bytedance.keva.Keva
    public void storeFloat(String str, float f) {
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            KevaValueWrapper kevaValueWrapperObtainWrapperLocked = obtainWrapperLocked(str2);
            if (!this.mIsMultiProcess && kevaValueWrapperObtainWrapperLocked.loaded && kevaValueWrapperObtainWrapperLocked.value != null && kevaValueWrapperObtainWrapperLocked.value.equals(Float.valueOf(f))) {
                return;
            }
            try {
                kevaValueWrapperObtainWrapperLocked.offset = storeFloat(this.mHandle, str2, kevaValueWrapperObtainWrapperLocked.offset, f);
                kevaValueWrapperObtainWrapperLocked.value = Float.valueOf(f);
                if (!this.mIsMultiProcess) {
                    kevaValueWrapperObtainWrapperLocked.loaded = true;
                }
                notifyChangeListeners(this, str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "storeFloat", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(3, this.mName, str2, Float.valueOf(f), th);
            }
        }
    }

    @Override // com.bytedance.keva.Keva
    public void storeInt(String str, int i) {
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            KevaValueWrapper kevaValueWrapperObtainWrapperLocked = obtainWrapperLocked(str2);
            if (!this.mIsMultiProcess && kevaValueWrapperObtainWrapperLocked.loaded && kevaValueWrapperObtainWrapperLocked.value != null && kevaValueWrapperObtainWrapperLocked.value.equals(Integer.valueOf(i))) {
                return;
            }
            try {
                kevaValueWrapperObtainWrapperLocked.offset = storeInt(this.mHandle, str2, kevaValueWrapperObtainWrapperLocked.offset, i);
                kevaValueWrapperObtainWrapperLocked.value = Integer.valueOf(i);
                if (!this.mIsMultiProcess) {
                    kevaValueWrapperObtainWrapperLocked.loaded = true;
                }
                notifyChangeListeners(this, str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "storeInt", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(3, this.mName, str2, Integer.valueOf(i), th);
            }
        }
    }

    @Override // com.bytedance.keva.Keva
    public void storeLong(String str, long j) {
        String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            KevaValueWrapper kevaValueWrapperObtainWrapperLocked = obtainWrapperLocked(str2);
            if (!this.mIsMultiProcess && kevaValueWrapperObtainWrapperLocked.loaded && kevaValueWrapperObtainWrapperLocked.value != null && kevaValueWrapperObtainWrapperLocked.value.equals(Long.valueOf(j))) {
                return;
            }
            try {
                kevaValueWrapperObtainWrapperLocked.offset = storeLong(this.mHandle, str2, kevaValueWrapperObtainWrapperLocked.offset, j);
                kevaValueWrapperObtainWrapperLocked.value = Long.valueOf(j);
                if (!this.mIsMultiProcess) {
                    kevaValueWrapperObtainWrapperLocked.loaded = true;
                }
                notifyChangeListeners(this, str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "storeLong", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(3, this.mName, str2, Long.valueOf(j), th);
            }
        }
    }

    public static Keva getRepoFromSp(Context context, String str, int i) {
        return getRepoFromSpImpl(context, str, i, false);
    }

    public static Keva getRepoFromSpSync(Context context, String str, int i) {
        return getRepoFromSpImpl(context, str, i, true);
    }

    private void reportBigValue(final String str, final Object obj, final int i) {
        if (i > 10000) {
            sExecutor.execute(new Runnable() { // from class: com.bytedance.keva.KevaImpl.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    KevaMonitor kevaMonitor = KevaImpl.sMonitor;
                    String str2 = KevaImpl.this.mName;
                    String str3 = str;
                    Object obj2 = obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("value too big, size=");
                    sb.append(i);
                    kevaMonitor.reportWarning(3, str2, str3, obj2, StringBuilderCache.release(sb));
                }
            });
        }
    }

    public void addMapBoolWhenLoading(String str, boolean z, long j) {
        addMapObjectWhenLoading(str, Boolean.valueOf(z), j, 2);
    }

    public void addMapDoubleWhenLoading(String str, double d, long j) {
        addMapObjectWhenLoading(str, Double.valueOf(d), j, 5);
    }

    public void addMapFloatWhenLoading(String str, float f, long j) {
        addMapObjectWhenLoading(str, Float.valueOf(f), j, 4);
    }

    public void addMapIntWhenLoading(String str, int i, long j) {
        addMapObjectWhenLoading(str, Integer.valueOf(i), j, 1);
    }

    public void addMapLongWhenLoading(String str, long j, long j2) {
        addMapObjectWhenLoading(str, Long.valueOf(j), j2, 3);
    }

    private Set<String> fetchStringSet(String str, Set<String> set, boolean z) {
        String[] strArr;
        if (set != null) {
            strArr = (String[]) set.toArray(new String[0]);
        } else {
            strArr = null;
        }
        String[] strArrFetchStringArray = fetchStringArray(str, strArr, z);
        if (strArrFetchStringArray == null) {
            return null;
        }
        return new HashSet(Arrays.asList(strArrFetchStringArray));
    }

    private void storeStringSet(String str, Set<String> set, boolean z) {
        String[] strArr;
        if (set != null) {
            strArr = new String[set.size()];
            set.toArray(strArr);
        } else {
            strArr = null;
        }
        storeStringArray(str, strArr, z);
    }

    public KevaImpl(String str, String str2, int i) {
        this.mName = str;
        this.mMode = i;
        this.mSpecifiedPath = str2;
        this.mIsMultiProcess = (i & 1) != 0;
    }

    public static KevaImpl getEmptyRepoImpl(String str, String str2, int i) {
        if (i < 0 || i >= 2) {
            KevaMonitor kevaMonitor = sMonitor;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mode is not valid: ");
            sb.append(i);
            kevaMonitor.reportThrowable(1, str, null, null, new IllegalArgumentException(StringBuilderCache.release(sb)));
        }
        if ((i & 1) == 0) {
            return new KevaPrivateImpl(str, str2, i);
        }
        return new KevaMultiProcessImpl(str, str2, i);
    }

    public static Keva getRepoSyncWithPath(String str, String str2, int i) {
        if (str2 != null && !"".equals(str2) && !str2.startsWith("/") && str2.endsWith("/")) {
            return getRepoImpl(str, str2, i, true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path is wrong: ");
        sb.append(str2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void addMapOffsetWhenLoading(String str, long j, int i) {
        List<KevaValueWrapper> list;
        if ("".equals(str)) {
            str = null;
        }
        KevaValueWrapper kevaValueWrapper = new KevaValueWrapper();
        kevaValueWrapper.offset = j;
        kevaValueWrapper.type = i;
        KevaValueWrapper kevaValueWrapperPut = this.mValueMap.put(str, kevaValueWrapper);
        if (kevaValueWrapperPut != null && (list = this.mDuplicatedOldWrappers) != null) {
            list.add(kevaValueWrapperPut);
        }
    }

    private void storeString(String str, final String str2, boolean z) {
        final int length;
        final String str3 = str;
        if ("".equals(str3)) {
            str3 = null;
        }
        synchronized (this) {
            KevaValueWrapper kevaValueWrapperObtainWrapperLocked = obtainWrapperLocked(str3);
            if (!this.mIsMultiProcess && kevaValueWrapperObtainWrapperLocked.loaded && kevaValueWrapperObtainWrapperLocked.value != null && kevaValueWrapperObtainWrapperLocked.value.equals(str2)) {
                return;
            }
            try {
                kevaValueWrapperObtainWrapperLocked.offset = storeString(this.mHandle, str3, kevaValueWrapperObtainWrapperLocked.offset, str2);
                kevaValueWrapperObtainWrapperLocked.type = 6;
                if (z) {
                    kevaValueWrapperObtainWrapperLocked.value = null;
                    kevaValueWrapperObtainWrapperLocked.loaded = false;
                } else {
                    kevaValueWrapperObtainWrapperLocked.value = str2;
                    if (!this.mIsMultiProcess) {
                        kevaValueWrapperObtainWrapperLocked.loaded = true;
                    }
                }
                notifyChangeListeners(this, str3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "storeString", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(3, this.mName, str3, str2, th);
            }
            if (str2 != null && (length = str2.length()) > 10000) {
                sExecutor.execute(new Runnable() { // from class: com.bytedance.keva.KevaImpl.4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        KevaMonitor kevaMonitor = KevaImpl.sMonitor;
                        String str4 = KevaImpl.this.mName;
                        String str5 = str3;
                        String str6 = str2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("value too big, size=");
                        sb.append(length);
                        kevaMonitor.reportWarning(3, str4, str5, str6, StringBuilderCache.release(sb));
                    }
                });
            }
        }
    }

    private void storeStringArray(String str, String[] strArr, boolean z) {
        final String string;
        final int length;
        final String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            KevaValueWrapper kevaValueWrapperObtainWrapperLocked = obtainWrapperLocked(str2);
            try {
                kevaValueWrapperObtainWrapperLocked.offset = storeStringArray(this.mHandle, str2, kevaValueWrapperObtainWrapperLocked.offset, strArr, 3);
                kevaValueWrapperObtainWrapperLocked.type = 55;
                if (z) {
                    kevaValueWrapperObtainWrapperLocked.value = null;
                    kevaValueWrapperObtainWrapperLocked.loaded = false;
                } else {
                    kevaValueWrapperObtainWrapperLocked.value = strArr;
                    if (!this.mIsMultiProcess) {
                        kevaValueWrapperObtainWrapperLocked.loaded = true;
                    }
                }
                notifyChangeListeners(this, str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "storeStringArray", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(3, this.mName, str2, null, th);
            }
        }
        if (strArr != null && (length = (string = Arrays.toString(strArr)).length()) > 10000) {
            sExecutor.execute(new Runnable() { // from class: com.bytedance.keva.KevaImpl.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    KevaMonitor kevaMonitor = KevaImpl.sMonitor;
                    String str3 = KevaImpl.this.mName;
                    String str4 = str2;
                    String str5 = string;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("value too big, size=");
                    sb.append(length);
                    kevaMonitor.reportWarning(3, str3, str4, str5, StringBuilderCache.release(sb));
                }
            });
        }
    }

    private void addMapObjectWhenLoading(String str, Object obj, long j, int i) {
        List<KevaValueWrapper> list;
        if ("".equals(str)) {
            str = null;
        }
        KevaValueWrapper kevaValueWrapper = new KevaValueWrapper();
        kevaValueWrapper.value = obj;
        kevaValueWrapper.offset = j;
        kevaValueWrapper.type = i;
        if (!this.mIsMultiProcess) {
            kevaValueWrapper.loaded = true;
        }
        KevaValueWrapper kevaValueWrapperPut = this.mValueMap.put(str, kevaValueWrapper);
        if (kevaValueWrapperPut != null && (list = this.mDuplicatedOldWrappers) != null) {
            list.add(kevaValueWrapperPut);
        }
    }

    public static Keva com_bytedance_keva_KevaImpl__getRepoImpl$___twin___(final String str, final String str2, final int i, boolean z) {
        HashMap<String, Keva> map;
        Keva kevaFuture;
        boolean z2;
        if (str2 == null) {
            map = sRepoMap;
        } else {
            ConcurrentHashMap<String, HashMap<String, Keva>> concurrentHashMap = sPathRepoMap;
            concurrentHashMap.putIfAbsent(str2, new HashMap<>());
            map = concurrentHashMap.get(str2);
        }
        synchronized (map) {
            kevaFuture = map.get(str);
            if (kevaFuture == null) {
                z2 = true;
                if (!z) {
                    kevaFuture = new KevaFuture(str, i, new Callable<KevaImpl>() { // from class: com.bytedance.keva.KevaImpl.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // java.util.concurrent.Callable
                        public KevaImpl call() {
                            KevaImpl emptyRepoImpl = KevaImpl.getEmptyRepoImpl(str, str2, i);
                            emptyRepoImpl.init(false);
                            return emptyRepoImpl;
                        }
                    });
                } else {
                    kevaFuture = getEmptyRepoImpl(str, str2, i);
                }
                map.put(str, kevaFuture);
            } else {
                z2 = false;
            }
        }
        if (z2) {
            if (!(kevaFuture instanceof KevaFuture)) {
                ((KevaImpl) kevaFuture).init(false);
            }
            return kevaFuture;
        }
        if (!(kevaFuture instanceof KevaFuture)) {
            ((KevaImpl) kevaFuture).checkMode(i);
            return kevaFuture;
        }
        ((KevaFuture) kevaFuture).checkMode(i);
        return kevaFuture;
    }

    public static Keva com_bytedance_keva_KevaImpl_com_ss_android_ugc_aweme_lancet_KevaImplLancet_getRepoImpl(String str, String str2, int i, boolean z) {
        if ("ttlive_sdk_shared_pref_cache_v2".equals(str)) {
            try {
                Application application = ApplicationHolder.getApplication();
                if (application != null && !ToolUtils.isMainProcess(application)) {
                    Throwable th = new Throwable();
                    ALog.e("KevaImplLancet", "open ttlive_sdk_shared_pref_cache_v2 in sub process", th);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("mode", i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("stack", Log.getStackTraceString(th));
                    ApmAgent.monitorEvent("live_sp_used_in_subprocess", jSONObject, new JSONObject(), jSONObject2);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.kev.KevaImpl", "com_bytedance_keva_KevaImpl_com_ss_android_ugc_aweme_lancet_KevaImplLancet_getRepoImpl", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return com_bytedance_keva_KevaImpl__getRepoImpl$___twin___(str, str2, i, z);
    }

    private void storeBytes(String str, byte[] bArr, int i, boolean z) {
        final int length;
        final String str2 = str;
        if ("".equals(str2)) {
            str2 = null;
        }
        synchronized (this) {
            KevaValueWrapper kevaValueWrapperObtainWrapperLocked = obtainWrapperLocked(str2);
            try {
                kevaValueWrapperObtainWrapperLocked.offset = storeBytes(this.mHandle, str2, kevaValueWrapperObtainWrapperLocked.offset, bArr, i);
                kevaValueWrapperObtainWrapperLocked.type = (i << 4) | 7;
                if (z) {
                    kevaValueWrapperObtainWrapperLocked.value = null;
                    kevaValueWrapperObtainWrapperLocked.loaded = false;
                } else {
                    kevaValueWrapperObtainWrapperLocked.value = bArr;
                    if (!this.mIsMultiProcess) {
                        kevaValueWrapperObtainWrapperLocked.loaded = true;
                    }
                }
                notifyChangeListeners(this, str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.kev.KevaImpl", "storeBytes", "java/lang/Throwable", ProfileManager.VERSION);
                sMonitor.reportThrowable(3, this.mName, str2, bArr, th);
            }
        }
        if (bArr != null && (length = bArr.length) > 10000) {
            sExecutor.execute(new Runnable() { // from class: com.bytedance.keva.KevaImpl.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    KevaMonitor kevaMonitor = KevaImpl.sMonitor;
                    String str3 = KevaImpl.this.mName;
                    String str4 = str2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("value too big, size=");
                    sb.append(length);
                    kevaMonitor.reportWarning(3, str3, str4, null, StringBuilderCache.release(sb));
                }
            });
        }
    }

    public static Keva getRepoFromSpImpl(final Context context, final String str, final int i, boolean z) {
        Keva kevaFuture;
        if (isRepoPorted(str)) {
            return getRepo(str, i);
        }
        boolean z2 = true;
        if (!existSharedPrefs(str)) {
            getPortedSpRepo().storeBoolean(str, true);
            return getRepo(str, i);
        }
        KevaMonitor kevaMonitor = sMonitor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do poring from sp: ");
        sb.append(str);
        kevaMonitor.logDebug(StringBuilderCache.release(sb));
        HashMap<String, Keva> map = sRepoMap;
        synchronized (map) {
            kevaFuture = map.get(str);
            if (kevaFuture == null) {
                if (!z) {
                    kevaFuture = new KevaFuture(str, i, new Callable<KevaImpl>() { // from class: com.bytedance.keva.KevaImpl.2
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // java.util.concurrent.Callable
                        public KevaImpl call() {
                            KevaImpl emptyRepoImpl = KevaImpl.getEmptyRepoImpl(str, null, i);
                            emptyRepoImpl.doPortingFromSp(context);
                            return emptyRepoImpl;
                        }
                    });
                } else {
                    kevaFuture = getEmptyRepoImpl(str, null, i);
                }
                map.put(str, kevaFuture);
            } else {
                z2 = false;
            }
        }
        if (z2) {
            if (kevaFuture instanceof KevaImpl) {
                try {
                    ((KevaImpl) kevaFuture).doPortingFromSp(context);
                    return kevaFuture;
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.kev.KevaImpl", "getRepoFromSpImpl", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    sMonitor.reportThrowable(1, str, null, null, e);
                }
            }
            return kevaFuture;
        }
        if (kevaFuture instanceof KevaImpl) {
            ((KevaImpl) kevaFuture).checkMode(i);
            return kevaFuture;
        }
        ((KevaFuture) kevaFuture).checkMode(i);
        return kevaFuture;
    }

    public static void passWarning(int i, String str, String str2, Object obj, String str3) {
        sMonitor.reportWarning(i, str, str2, obj, str3);
    }
}
