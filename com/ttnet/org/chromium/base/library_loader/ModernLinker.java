package com.ttnet.org.chromium.base.library_loader;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.TimeUtils;
import com.ttnet.org.chromium.base.library_loader.Linker;
import com.ttnet.org.chromium.base.metrics.RecordHistogram;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes48.dex */
public class ModernLinker extends Linker {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Natives sNativesInstance;

    public interface Natives {
        int getRelroSharingResult();

        boolean loadLibrary(String str, Linker.LibInfo libInfo, boolean z);

        boolean useRelros(long j, Linker.LibInfo libInfo);
    }

    @Override // com.ttnet.org.chromium.base.library_loader.Linker
    public boolean keepMemoryReservationUntilLoad() {
        return true;
    }

    public static Natives getModernLinkerJni() {
        Natives natives = sNativesInstance;
        if (natives != null) {
            return natives;
        }
        return new ModernLinkerJni();
    }

    private String readBackgroundStateFromCgroups() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/cgroup")));
            String strExtractBlkioCgroupFromLine = null;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        if (strExtractBlkioCgroupFromLine != null) {
                            break;
                        }
                    } else {
                        strExtractBlkioCgroupFromLine = extractBlkioCgroupFromLine(line);
                        if (!strExtractBlkioCgroupFromLine.equals("")) {
                            break;
                        }
                    }
                } finally {
                }
            }
            if (!strExtractBlkioCgroupFromLine.equals("")) {
                bufferedReader.close();
                if (strExtractBlkioCgroupFromLine.equals("/")) {
                    return "Foreground";
                }
                if (strExtractBlkioCgroupFromLine.equals("/background")) {
                    return "Background";
                }
                Log.e("ModernLinker", "blkio cgroup with unexpected name: '%s'", strExtractBlkioCgroupFromLine);
                return "Unknown";
            }
            bufferedReader.close();
            return "Unknown";
        } catch (IOException unused) {
            Log.e("ModernLinker", "IOException while reading %s", "/proc/self/cgroup");
            return "Unknown";
        }
    }

    public static void setModernLinkerNativesForTesting(Natives natives) {
        sNativesInstance = natives;
    }

    public static void reportDlopenExtTime(long j) {
        RecordHistogram.recordTimesHistogram("ChromiumAndroidLinker.ModernLinkerDlopenExtTime", j);
    }

    public static void reportIteratePhdrTime(long j) {
        RecordHistogram.recordTimesHistogram("ChromiumAndroidLinker.ModernLinkerIteratePhdrTime", j);
    }

    public static String extractBlkioCgroupFromLine(String str) {
        int iIndexOf = str.indexOf(":blkio:");
        if (iIndexOf == -1) {
            return "";
        }
        return str.substring(iIndexOf + 7);
    }

    private void loadWithoutProducingRelro(String str) {
        if (!getModernLinkerJni().loadLibrary(str, this.mLocalLibInfo, false)) {
            resetAndThrow(String.format("Unable to load library: %s", str));
        }
    }

    private void resetAndThrow(String str) {
        this.mState = 1;
        Log.e("ModernLinker", str, new Object[0]);
        throw new UnsatisfiedLinkError(str);
    }

    private void loadAndProduceSharedRelro(String str) {
        this.mLocalLibInfo.mLibFilePath = str;
        boolean z = true;
        if (!getModernLinkerJni().loadLibrary(str, this.mLocalLibInfo, true)) {
            Log.e("ModernLinker", "Unable to load with ModernLinker, using the system linker instead", new Object[0]);
            this.mLocalLibInfo.mRelroFd = -1;
        }
        if (this.mLocalLibInfo.mRelroFd == -1) {
            z = false;
        }
        RecordHistogram.recordBooleanHistogram("ChromiumAndroidLinker.RelroProvidedSuccessfully", z);
    }

    @Override // com.ttnet.org.chromium.base.library_loader.Linker
    public void atomicReplaceRelroLocked(boolean z) {
        if (this.mRemoteLibInfo.mRelroFd == -1 || this.mLocalLibInfo == null) {
            return;
        }
        getModernLinkerJni().useRelros(this.mLocalLibInfo.mLoadAddress, this.mRemoteLibInfo);
        RecordHistogram.recordBooleanHistogram("ChromiumAndroidLinker.RelroAvailableImmediately", z);
        RecordHistogram.recordEnumeratedHistogram("ChromiumAndroidLinker.RelroSharingStatus2", getModernLinkerJni().getRelroSharingResult(), 9);
    }

    @Override // com.ttnet.org.chromium.base.library_loader.Linker
    public void loadLibraryImplLocked(String str, int i) throws IOException {
        String str2;
        String str3;
        boolean z = false;
        if (!"monochrome".equals(str)) {
            Log.i("ModernLinker", "loadLibraryImplLocked: %s, relroMode=%d", str, Integer.valueOf(i));
        }
        String backgroundStateFromCgroups = readBackgroundStateFromCgroups();
        TimeUtils.UptimeMillisTimer uptimeMillisTimer = new TimeUtils.UptimeMillisTimer();
        String strMapLibraryName = System.mapLibraryName(str);
        if (i == 0) {
            this.mState = 3;
        } else {
            if (i == 1) {
                loadAndProduceSharedRelro(strMapLibraryName);
                this.mState = 2;
            } else {
                loadWithoutProducingRelro(strMapLibraryName);
                this.mState = 3;
            }
            z = true;
        }
        String backgroundStateFromCgroups2 = readBackgroundStateFromCgroups();
        if (!backgroundStateFromCgroups.equals(backgroundStateFromCgroups2)) {
            if (backgroundStateFromCgroups.equals("Unknown") || backgroundStateFromCgroups2.equals("Unknown")) {
                backgroundStateFromCgroups = "Unknown";
            } else {
                backgroundStateFromCgroups = "Mixed";
            }
        }
        if (z) {
            if (i == 1) {
                str3 = "Produce";
            } else {
                str3 = "Consume";
            }
            recordDetailedLoadTimeSince(uptimeMillisTimer, str3, backgroundStateFromCgroups);
        }
        TimeUtils.UptimeMillisTimer uptimeMillisTimer2 = new TimeUtils.UptimeMillisTimer();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
        } catch (UnsatisfiedLinkError unused) {
            resetAndThrow("Failed at System.loadLibrary()");
        }
        if (z) {
            str2 = "Second";
        } else {
            str2 = "NoSharing";
        }
        recordDetailedLoadTimeSince(uptimeMillisTimer2, str2, backgroundStateFromCgroups);
    }

    private void recordDetailedLoadTimeSince(TimeUtils.UptimeMillisTimer uptimeMillisTimer, String str, String str2) {
        long elapsedMillis = uptimeMillisTimer.getElapsedMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChromiumAndroidLinker.ModernLinkerDetailedLoadTime.");
        sb.append(str);
        RecordHistogram.recordTimesHistogram(StringBuilderCache.release(sb), elapsedMillis);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ChromiumAndroidLinker.ModernLinkerDetailedLoadTimeByBlkioCgroup.");
        sb2.append(str);
        sb2.append(".");
        sb2.append(str2);
        RecordHistogram.recordTimesHistogram(StringBuilderCache.release(sb2), elapsedMillis);
    }
}
