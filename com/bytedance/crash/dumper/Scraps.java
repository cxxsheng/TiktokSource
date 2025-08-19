package com.bytedance.crash.dumper;

import X.C0H0M;
import X.C0HKA;
import X.C0HTF;
import X.C1264620iu9;
import X.C1264990iuk;
import android.content.Context;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class Scraps implements Serializable {
    public static final long serialVersionUID = 1;
    public int mBatteryLevel;
    public boolean mIsMiniApp;
    public int mMiniAppId;
    public String mMiniAppVersion;
    public long mSdcardFreeSize;
    public long mSdcardTotalSize;
    public long mStorageFreeSize;
    public long mStorageTotalSize;

    private void dumpBattery() {
        if (C0H0M.LIZIZ == null) {
            synchronized (C0H0M.class) {
                if (C0H0M.LIZIZ == null) {
                    C0H0M.LIZIZ = new C0H0M();
                }
            }
        }
        this.mBatteryLevel = C0H0M.LIZIZ.LIZ;
    }

    private void dumpMiniApp() {
        if (C1264620iu9.LIZ) {
            this.mIsMiniApp = true;
            this.mMiniAppId = C1264620iu9.LIZIZ;
            this.mMiniAppVersion = C1264620iu9.LIZJ;
            return;
        }
        this.mIsMiniApp = false;
    }

    private void dumpStorage() {
        long jLIZJ;
        String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState;
        long jLIZ;
        StatFs statFs;
        long blockSizeLong;
        Context contextLJ = C1264990iuk.LJ();
        long j = 0;
        if (contextLJ != null) {
            try {
                jLIZJ = C0HTF.LIZJ(new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLJ).getPath()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Storage", "gtotsi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            jLIZJ = 0;
        }
        this.mStorageTotalSize = jLIZJ;
        this.mStorageFreeSize = C0HTF.LJFF();
        try {
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.dumper.Storage", "getSdcardStorage", "java/lang/Throwable", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = null;
        }
        if (TextUtils.equals(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState, "mounted")) {
            try {
                statFs = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
                jLIZ = C0HTF.LIZ(statFs);
            } catch (Throwable th3) {
                th = th3;
                jLIZ = 0;
            }
            try {
                blockSizeLong = statFs.getBlockSizeLong() * C0HTF.LIZIZ(statFs);
                j = jLIZ;
            } catch (Throwable th4) {
                th = th4;
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Storage", "getSdcardStorage", "java/lang/Throwable", ProfileManager.VERSION);
                Pair pair = new Pair(Long.valueOf(j), Long.valueOf(jLIZ));
                this.mSdcardTotalSize = ((Long) pair.first).longValue();
                this.mSdcardFreeSize = ((Long) pair.second).longValue();
            }
        } else {
            blockSizeLong = 0;
        }
        jLIZ = j;
        j = blockSizeLong;
        Pair pair2 = new Pair(Long.valueOf(j), Long.valueOf(jLIZ));
        this.mSdcardTotalSize = ((Long) pair2.first).longValue();
        this.mSdcardFreeSize = ((Long) pair2.second).longValue();
    }

    public static void pushTo(JSONObject jSONObject) {
        pushTo(jSONObject, null);
    }

    public static void dump(File file) {
        Scraps scraps = new Scraps();
        scraps.dumpMiniApp();
        scraps.dumpStorage();
        scraps.dumpBattery();
        C0HKA.LIZIZ(new File(file, "scraps.inf"), scraps);
    }

    private void loadBattery(JSONObject jSONObject) {
        try {
            jSONObject.put("battery", this.mBatteryLevel);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Scraps", "loadBattery", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void loadMiniApp(JSONObject jSONObject) {
        try {
            if (this.mIsMiniApp) {
                jSONObject.put("is_mp", 1);
                jSONObject.put("miniapp_id", this.mMiniAppId);
                jSONObject.put("miniapp_version", this.mMiniAppVersion);
                return;
            }
            jSONObject.put("miniapp_id", 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Scraps", "loadMiniApp", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private void loadStorage(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("sdcard_total", this.mSdcardTotalSize / 52428800);
            jSONObject2.put("sdcard_free", this.mSdcardFreeSize / 52428800);
            jSONObject2.put("inner_free", C0HTF.LJ(this.mStorageFreeSize));
            jSONObject2.put("inner_total", C0HTF.LJ(this.mStorageTotalSize));
            jSONObject2.put("inner_free_realUnit", this.mStorageFreeSize / 52428800);
            jSONObject2.put("inner_total_realUnit", this.mStorageTotalSize / 52428800);
            jSONObject2.put("unit", 52428800);
            jSONObject.put("storage", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Scraps", "loadStorage", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void pushTo(JSONObject jSONObject, File file) {
        Scraps scraps;
        if (file == null || (scraps = (Scraps) C0HKA.LIZ(new File(file, "scraps.inf"))) == null) {
            scraps = new Scraps();
            scraps.dumpMiniApp();
            scraps.dumpStorage();
            scraps.dumpBattery();
        }
        scraps.loadMiniApp(jSONObject);
        scraps.loadStorage(jSONObject);
        scraps.loadBattery(jSONObject);
    }
}
