package com.bytedance.crash.general;

import X.AbstractC1288080jVz;
import X.C0HKA;
import X.C1265410ivQ;
import X.C1288110jW2;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class RomInfo implements Serializable {
    public static final long serialVersionUID = 1;
    public boolean mIsHarmonyOs;
    public String mKernelVersion;
    public int mOsApiLevel;
    public String mOsVersion;
    public String mRandomDeviceId;
    public String mRomIncremental;
    public String mRomVersion;

    public String getRandomDeviceId() {
        return this.mRandomDeviceId;
    }

    public void putTo(JSONObject jSONObject) {
        C1265410ivQ.LJIIIZ(jSONObject, "os", "Android");
        C1265410ivQ.LJIIIZ(jSONObject, "os_version", this.mOsVersion);
        C1265410ivQ.LJIIIZ(jSONObject, "os_api", Integer.valueOf(this.mOsApiLevel));
        C1265410ivQ.LJIIIZ(jSONObject, "is_hm_os", Boolean.valueOf(this.mIsHarmonyOs));
        C1265410ivQ.LJIIIZ(jSONObject, "kernel_version", this.mKernelVersion);
        C1265410ivQ.LJIIIZ(jSONObject, "rom", this.mRomIncremental);
        C1265410ivQ.LJIIIZ(jSONObject, "rom_version", this.mRomVersion);
    }

    public static RomInfo get(File file) {
        RomInfo romInfo;
        boolean z;
        String property;
        File file2 = new File(file, "rom.inf");
        if (C1288110jW2.LIZ == null) {
            synchronized (AbstractC1288080jVz.class) {
                if (C1288110jW2.LIZ == null) {
                    C1288110jW2.LIZ = C1288110jW2.LIZ();
                }
            }
        }
        String strLIZ = C1288110jW2.LIZ.LIZ();
        try {
            romInfo = (RomInfo) C0HKA.LIZ(file2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.gen.RomInfo", "g", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (romInfo == null || !strLIZ.equals(String.valueOf(romInfo.mRomVersion))) {
            romInfo = new RomInfo();
            romInfo.mRomVersion = strLIZ;
            String strRelease = Build.VERSION.RELEASE;
            if (!strRelease.contains(".")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(".0");
                strRelease = StringBuilderCache.release(sb);
            }
            romInfo.mOsVersion = strRelease;
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("ohos.utils.system.SystemCapability");
                z = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.gen.RomInfoHelper", "findClassByName", "java/lang/Throwable", ProfileManager.VERSION);
                z = false;
            }
            romInfo.mIsHarmonyOs = z;
            try {
                property = System.getProperty("os.version");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.gen.RomInfoHelper", "getKernelVersion", "java/lang/Throwable", ProfileManager.VERSION);
                property = "unknown";
            }
            romInfo.mKernelVersion = property;
            String str = Build.VERSION.INCREMENTAL;
            if (str == null) {
                str = "unknown";
            }
            romInfo.mRomIncremental = str;
            romInfo.mOsApiLevel = Build.VERSION.SDK_INT;
            romInfo.mRandomDeviceId = C1288110jW2.LIZIZ();
            C0HKA.LIZIZ(file2, romInfo);
        }
        return romInfo;
    }
}
