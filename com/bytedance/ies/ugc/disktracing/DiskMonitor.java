package com.bytedance.ies.ugc.disktracing;

import X.C1296170jj2;
import android.content.Context;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class DiskMonitor {
    public final long LIZ;
    public final Context LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;

    private native void addWatch(long j, String str, int i);

    private native long createFileMonitor(String str, int i, long j, boolean z, List<String> list, List<String> list2, List<String> list3, List<String> list4);

    private native String[] getAccessEventContent(long j, String str, String str2, String str3, String str4, String str5);

    private native ArrayList<DiskAccessKey> getAccessKeys(long j);

    private native long getDirectorySize(String str);

    private native ArrayList<DiskExpiredKey> getExpiredFileResult(long j, int i);

    private native int getFileMonitorFd(long j);

    private native boolean isFileMonitorPausing(long j);

    private native boolean isFileMonitorRunning(long j);

    private native void setFileMonitorPasue(long j, boolean z);

    private native void startOptWatching(long j);

    private native void startWatching(long j);

    private native void stopWatching(long j);

    private native void traverseDirectoryAndAddToDB(String str, int i, long j);

    private native void trimDB(long j);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("disktracing");
    }

    public final long LIZLLL(String str) {
        return getDirectorySize(str);
    }

    public final void LJ(boolean z) {
        setFileMonitorPasue(this.LIZ, z);
    }

    public final ArrayList<DiskAccessKey> LIZJ(Context context) {
        DiskMonitorDB.LIZ(context).getClass();
        return getAccessKeys(DiskMonitorDB.LIZIZ);
    }

    public final void LJII(Context context) {
        DiskMonitorDB.LIZ(context).getClass();
        trimDB(DiskMonitorDB.LIZIZ);
    }

    public final void LJFF(boolean z) {
        if (!DiskMonitorDB.LIZ(this.LIZIZ).LIZIZ()) {
            return;
        }
        if (z) {
            startOptWatching(this.LIZ);
        } else {
            startWatching(this.LIZ);
        }
    }

    public final String[] LIZIZ(Context context) {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()).getParentFile().getAbsolutePath();
        String absolutePath2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()).getAbsolutePath();
        String absolutePath3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context.getApplicationContext()).getAbsolutePath();
        String absolutePath4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context.getApplicationContext()).getParentFile().getAbsolutePath();
        String absolutePath5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context.getApplicationContext()).getAbsolutePath();
        DiskMonitorDB.LIZ(context).getClass();
        return getAccessEventContent(DiskMonitorDB.LIZIZ, absolutePath, absolutePath2, absolutePath3, absolutePath4, absolutePath5);
    }

    public final void LIZ(String str, int i) {
        addWatch(this.LIZ, str, i);
    }

    public final void LJI(int i, Context context, String str) {
        DiskMonitorDB.LIZ(context).getClass();
        traverseDirectoryAndAddToDB(str, i, DiskMonitorDB.LIZIZ);
    }

    public DiskMonitor(Context context, String str, int i, C1296170jj2 c1296170jj2) {
        List<String> list = c1296170jj2.LIZIZ;
        this.LIZJ = list;
        List<String> list2 = c1296170jj2.LIZLLL;
        this.LJ = list2;
        List<String> list3 = c1296170jj2.LIZJ;
        this.LIZLLL = list3;
        List<String> list4 = c1296170jj2.LJ;
        this.LJFF = list4;
        DiskMonitorDB.LIZ(context).getClass();
        this.LIZ = createFileMonitor(str, i, DiskMonitorDB.LIZIZ, c1296170jj2.LJI, list, list3, list2, list4);
        this.LIZIZ = context;
    }
}
