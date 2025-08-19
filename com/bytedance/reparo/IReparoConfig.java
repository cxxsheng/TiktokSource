package com.bytedance.reparo;

import X.InterfaceC459770Htk;
import android.app.Application;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public abstract class IReparoConfig {
    public boolean autoFailThenSyncMode() {
        return false;
    }

    public boolean autoFetchPatch() {
        return false;
    }

    public abstract boolean enable();

    public abstract String executePatchRequest(int i, String str, byte[] bArr, String str2);

    public abstract String getAppId();

    public abstract Application getApplication();

    public abstract String getChannel();

    public abstract String getDeviceId();

    public abstract String getUpdateVersionCode();

    public abstract boolean isMainProcess();

    public InterfaceC459770Htk getAbiHelper(final Application application) {
        return new InterfaceC459770Htk(application) { // from class: X.0IH5
            public final Application LIZ;
            public String LIZIZ;
            public int LIZJ = -1;

            @Override // X.InterfaceC459770Htk
            public final int LIZ() throws IOException {
                int i;
                int i2 = -1;
                if (this.LIZJ == -1) {
                    try {
                        ZipFile zipFile = new ZipFile(new File(this.LIZ.getApplicationInfo().sourceDir));
                        Set<String> setLIZIZ = LIZIZ(zipFile);
                        zipFile.close();
                        HashSet hashSet = (HashSet) setLIZIZ;
                        if (!hashSet.contains("armeabi") && !hashSet.contains("armeabi-v7a") && !hashSet.contains("x86")) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        if (hashSet.contains("arm64-v8a") || hashSet.contains("x86_64")) {
                            i2 = i | 2;
                        } else {
                            i2 = i;
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.reparo.co.par3.AbiHelperImpl", "parseHostApkAbiBits", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C2331381G7p.LIZIZ("AbiHelper", "parse host abi failed. ", e);
                    }
                    this.LIZJ = i2;
                }
                return this.LIZJ;
            }

            @Override // X.InterfaceC459770Htk
            public final String getHostAbi() throws IOException {
                String[] strArr;
                HashSet hashSet;
                int i;
                if (this.LIZIZ == null) {
                    String str = "unknown_host_abi";
                    try {
                        ZipFile zipFile = new ZipFile(new File(this.LIZ.getApplicationInfo().sourceDir));
                        Set<String> setLIZIZ = LIZIZ(zipFile);
                        zipFile.close();
                        strArr = Build.SUPPORTED_ABIS;
                        hashSet = (HashSet) setLIZIZ;
                        i = 0;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.reparo.co.par3.AbiHelperImpl", "parseHostAbi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C2331381G7p.LIZIZ("AbiHelper", "parse host abi failed. ", e);
                    }
                    if (hashSet.isEmpty()) {
                        str = strArr[0];
                    } else {
                        int length = strArr.length;
                        while (true) {
                            if (i < length) {
                                String str2 = strArr[i];
                                if (hashSet.contains(str2)) {
                                    str = str2;
                                    break;
                                }
                                i++;
                            }
                        }
                        this.LIZIZ = str;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parse host abi : ");
                        sb.append(this.LIZIZ);
                        C2331381G7p.LIZJ("AbiHelper", StringBuilderCache.release(sb));
                    }
                    this.LIZIZ = str;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parse host abi : ");
                    sb2.append(this.LIZIZ);
                    C2331381G7p.LIZJ("AbiHelper", StringBuilderCache.release(sb2));
                }
                return this.LIZIZ;
            }

            {
                this.LIZ = application;
            }

            public static Set<String> LIZIZ(ZipFile zipFile) {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                HashSet hashSet = new HashSet();
                while (enumerationEntries.hasMoreElements()) {
                    String name = enumerationEntries.nextElement().getName();
                    if (name.endsWith(".so")) {
                        hashSet.add(name.split("/")[1]);
                    }
                }
                return hashSet;
            }
        };
    }
}
