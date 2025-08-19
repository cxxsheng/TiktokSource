package com.bytedance.morpheus.mira.download;

import X.C21716119s4;
import X.C2319741FkP;
import X.C2319901Fkf;
import X.C2320111Fl0;
import X.C2320141Fl3;
import X.C2320221FlB;
import X.C2320261FlF;
import X.C438870H2s;
import X.C457380Hpt;
import X.C458990HsU;
import X.InterfaceC2320341FlN;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.morpheus.mira.download.PreDownloadManager;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes47.dex */
public class PreDownloadManager {
    public static volatile PreDownloadManager INSTANCE;
    public static final String LOG_TAG;
    public InterfaceC2320341FlN mInterceptor;
    public final ConcurrentHashMap<String, Object> mInstallingPreDownloadFilePath = new ConcurrentHashMap<>(1);
    public final SharedPreferences mPreDownloadManagerSp = KevaSpAopHook.getSharedPreferences(C2319901Fkf.LIZIZ, "morpheus_pre_download", 0);

    public void setPreDownloadInterceptor(InterfaceC2320341FlN interfaceC2320341FlN) {
    }

    public void initPrePlugins() {
        C457380Hpt.LIZ.execute(new Runnable() { // from class: X.1FlC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZIZ = C2320261FlF.LIZIZ();
                final int i = C458010Hqu.LIZIZ().LIZIZ;
                if (!TextUtils.isEmpty(strLIZIZ) && i != -1) {
                    File file = new File(strLIZIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PreDownloadScanRunnable listPluginDownloadDir, dir = ");
                    sb.append(file);
                    MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
                    file.listFiles(new FileFilter() { // from class: X.1FlA
                        @Override // java.io.FileFilter
                        public final boolean accept(File file2) {
                            C21716119s4 c21716119s4 = new C21716119s4(file2.getName());
                            int iLIZIZ = C458990HsU.LIZJ().LIZIZ(c21716119s4.LIZIZ, c21716119s4.LIZ);
                            if (iLIZIZ == 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("PreDownloadScanRunnable pre plugin install minVersion valid fail >>>");
                                sb2.append(file2);
                                MiraLogger.LJ("mira/init", StringBuilderCache.release(sb2));
                                return false;
                            }
                            int iLIZ = C458990HsU.LIZJ().LIZ(c21716119s4.LIZIZ, c21716119s4.LIZ);
                            int i2 = i;
                            if (i2 >= iLIZIZ && i2 <= iLIZ) {
                                if (!file2.getName().endsWith(".apk") && !file2.getName().endsWith(".so") && !file2.getName().endsWith(".jar")) {
                                    C21714919rs.LIZ(file2);
                                    PreDownloadManager.getInstance().savePreDownloadMD5Info(c21716119s4.LIZ, c21716119s4.LIZIZ, c21716119s4.LIZJ, false);
                                    PreDownloadManager.getInstance().savePreDownloadStateInfo(c21716119s4.LIZ, c21716119s4.LIZIZ, false);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("PreDownloadScanRunnable installPluginDir deleted : ");
                                    sb3.append(file2);
                                    MiraLogger.LJ("mira/init", StringBuilderCache.release(sb3));
                                    return false;
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("PreDownloadScanRunnable installPluginDir installing : ");
                                sb4.append(file2);
                                MiraLogger.LJ("mira/init", StringBuilderCache.release(sb4));
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("PreDownloadScanRunnable current version range = [ ");
                                sb5.append(iLIZIZ);
                                sb5.append(" , ");
                                sb5.append(iLIZ);
                                sb5.append(" ] : ");
                                MiraLogger.LJ("mira/init", StringBuilderCache.release(sb5));
                                String path = file2.getPath();
                                PreDownloadManager.getInstance().protectFilePath(path);
                                C458010Hqu.LIZIZ().LIZ(file2);
                                PreDownloadManager.getInstance().savePreDownloadMD5Info(c21716119s4.LIZ, c21716119s4.LIZIZ, c21716119s4.LIZJ, false);
                                PreDownloadManager.getInstance().savePreDownloadStateInfo(c21716119s4.LIZ, c21716119s4.LIZIZ, false);
                                PreDownloadManager.getInstance().unprotectFilePath(path);
                                return false;
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("PreDownloadScanRunnable pre plugin install version valid fail >>>");
                            sb6.append(file2);
                            MiraLogger.LJ("mira/init", StringBuilderCache.release(sb6));
                            return false;
                        }
                    });
                }
            }
        });
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("morpheus-");
        sb.append("PreDownloadManager");
        LOG_TAG = StringBuilderCache.release(sb);
    }

    public static PreDownloadManager getInstance() {
        if (INSTANCE == null) {
            synchronized (PreDownloadManager.class) {
                if (INSTANCE == null) {
                    INSTANCE = new PreDownloadManager();
                }
            }
        }
        return INSTANCE;
    }

    public Map<String, C21716119s4> getPreDownloadedPluginMap() {
        HashMap map = new HashMap();
        List<C21716119s4> preDownloadedPluginList = getPreDownloadedPluginList();
        if (preDownloadedPluginList.isEmpty()) {
            return map;
        }
        for (C21716119s4 c21716119s4 : preDownloadedPluginList) {
            map.put(c21716119s4.LIZ, c21716119s4);
        }
        return map;
    }

    public List<C21716119s4> getPreDownloadedPluginList() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File(C2320261FlF.LIZIZ()).listFiles();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (name == null || name.length() == 0 || (!name.endsWith(".tp") && !name.endsWith(".temp"))) {
                arrayList.add(new C21716119s4(name));
            }
        }
        return arrayList;
    }

    public boolean tryPreDownloadPlugins() {
        synchronized (DownloadComponentManager.getDownloadEngine()) {
            String str = LOG_TAG;
            MiraLogger.LIZ(str, "tryPreDownloadPlugins");
            if (!C2319901Fkf.LIZJ.LJIIIZ()) {
                MiraLogger.LIZ(str, "tryPreDownloadPlugins preDownloadNotReady");
                return false;
            }
            Iterator it = ((CopyOnWriteArrayList) C2320111Fl0.LJ().LIZLLL).iterator();
            while (it.hasNext()) {
                C2320221FlB c2320221FlB = (C2320221FlB) it.next();
                C2320141Fl3 c2320141Fl3LIZIZ = C2320141Fl3.LIZIZ();
                String str2 = c2320221FlB.LIZ;
                int i = c2320221FlB.LIZIZ;
                Map<String, Integer> map = c2320141Fl3LIZIZ.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("_");
                sb.append(i);
                if (!((HashMap) map).containsKey(StringBuilderCache.release(sb))) {
                    MiraLogger.LIZ(LOG_TAG, "tryPreDownloadPlugins downloadPluginList isn`t empty");
                    return false;
                }
            }
            ArrayList arrayList = new ArrayList();
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) C2320111Fl0.LJ().LIZJ;
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                arrayList.add(((C2320221FlB) it2.next()).LIZ);
            }
            Iterator it3 = copyOnWriteArrayList.iterator();
            while (it3.hasNext()) {
                C2320221FlB c2320221FlB2 = (C2320221FlB) it3.next();
                if (arrayList.contains(c2320221FlB2.LIZ) && !getInstance().isDownloaded(c2320221FlB2.LIZ, c2320221FlB2.LIZIZ, c2320221FlB2.LJ)) {
                    String str3 = LOG_TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preDownload plugin : ");
                    sb2.append(c2320221FlB2.LIZ);
                    sb2.append(" : ");
                    sb2.append(c2320221FlB2.LIZIZ);
                    MiraLogger.LIZ(str3, StringBuilderCache.release(sb2));
                    getInstance().setPreDownloadHostCompatibleVersion(c2320221FlB2.LIZ, c2320221FlB2.LIZIZ, c2320221FlB2.LJIIJ, c2320221FlB2.LJIIJJI);
                    C2320141Fl3.LIZIZ().LIZ(null, c2320221FlB2, c2320221FlB2.LJIILIIL, 0, false, null);
                }
            }
            return true;
        }
    }

    private boolean checkIsProtectFilePath(String str) {
        return this.mInstallingPreDownloadFilePath.containsKey(str);
    }

    public void protectFilePath(String str) {
        this.mInstallingPreDownloadFilePath.put(str, Object.class);
    }

    public void unprotectFilePath(String str) {
        this.mInstallingPreDownloadFilePath.remove(str);
    }

    public boolean isPreDownloadPlugin(C2320221FlB c2320221FlB) {
        if (c2320221FlB.LJIIL == 3) {
            return true;
        }
        return false;
    }

    public void offlinePreDownload(String str) {
        File[] fileArrListFiles = new File(C2320261FlF.LIZIZ()).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (name.contains(str)) {
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                C21716119s4 c21716119s4 = new C21716119s4(name);
                savePreDownloadMD5Info(c21716119s4.LIZ, c21716119s4.LIZIZ, c21716119s4.LIZJ, false);
                savePreDownloadStateInfo(c21716119s4.LIZ, c21716119s4.LIZIZ, false);
            }
        }
    }

    private boolean getPreDownloadStateInfo(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRE_DOWNLOAD_DOWNLOAD_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        return this.mPreDownloadManagerSp.getBoolean(StringBuilderCache.release(sb), false);
    }

    private File getPreDownloadPluginFile(String str, int i, String str2) {
        return new File(C2320261FlF.LIZIZ(), C2320261FlF.LIZ(3, i, str, str2, false));
    }

    public boolean isDownloaded(String str, int i, String str2) {
        if (getPreDownloadStateInfo(str, i) && getPreDownloadPluginFile(str, i, str2).exists()) {
            return true;
        }
        return false;
    }

    public void savePreDownloadStateInfo(String str, int i, boolean z) {
        SharedPreferences.Editor editorEdit = this.mPreDownloadManagerSp.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRE_DOWNLOAD_DOWNLOAD_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (z) {
            editorEdit.putBoolean(strRelease, true);
        } else {
            editorEdit.remove(strRelease);
        }
        editorEdit.apply();
    }

    private void delOldPreDownloadFile(String str, int i, String str2) {
        String strLIZ = C2320261FlF.LIZ(3, i, str, str2, false);
        File[] fileArrListFiles = new File(C2320261FlF.LIZIZ()).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (name.contains(str) && !strLIZ.equals(name) && !checkIsProtectFilePath(file.getPath())) {
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                C21716119s4 c21716119s4 = new C21716119s4(name);
                savePreDownloadMD5Info(c21716119s4.LIZ, c21716119s4.LIZIZ, c21716119s4.LIZJ, false);
                savePreDownloadStateInfo(c21716119s4.LIZ, c21716119s4.LIZIZ, false);
            }
        }
    }

    public void setPreDownloadHostCompatibleVersion(String str, int i, int i2, int i3) {
        C458990HsU.LIZJ().LJIIJJI(i, i2, i3, str);
    }

    public void savePreDownloadMD5Info(String str, int i, String str2, boolean z) {
        SharedPreferences.Editor editorEdit = this.mPreDownloadManagerSp.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRE_DOWNLOAD_MD5_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (z) {
            editorEdit.putString(strRelease, str2);
        } else {
            editorEdit.remove(strRelease);
        }
        editorEdit.apply();
    }

    public void setPreDownloadSucceed(String str, int i, String str2, int i2, String str3, List<String> list, long j, File file) {
        delOldPreDownloadFile(str, i, str2);
        savePreDownloadMD5Info(str, i, str2, true);
        savePreDownloadStateInfo(str, i, true);
        C2319741FkP.LIZ().getClass();
        C2319741FkP.LIZJ.LIZJ(11002, str, i, j, C438870H2s.LIZ(C2319901Fkf.LIZIZ), null, System.currentTimeMillis(), i2, str3, list);
    }
}
