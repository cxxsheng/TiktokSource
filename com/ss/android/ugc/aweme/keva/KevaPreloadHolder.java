package com.ss.android.ugc.aweme.keva;

import X.C709802j7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.keva.KevaPreloadHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public class KevaPreloadHolder {
    public static long coastTime;
    public static volatile boolean fetchEnable;
    public static final LinkedHashSet<RepoInfo> repoPreloadSet = new LinkedHashSet<>();
    public static final AtomicInteger cas = new AtomicInteger(0);
    public static boolean isFirstVideo = true;

    public static void unlock() {
        cas.set(0);
    }

    public static class RepoInfo {
        public int mode;
        public String name;

        public int hashCode() {
            return Objects.hash(this.name);
        }

        public static String toKevaString(RepoInfo repoInfo) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(repoInfo.mode);
            sb.append("#");
            sb.append(repoInfo.name);
            return StringBuilderCache.release(sb);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                return Objects.equals(this.name, ((RepoInfo) obj).name);
            }
            return false;
        }

        public static RepoInfo fromKevaString(String str) {
            if (str.length() >= 3 && str.charAt(1) == '#') {
                return new RepoInfo(str.substring(2), str.charAt(0) - '0');
            }
            return null;
        }

        public RepoInfo(String str, int i) {
            this.name = str;
            this.mode = i;
        }
    }

    public static void lock() {
        while (!cas.compareAndSet(0, 1)) {
        }
    }

    public static int getAbValue() {
        if (!C709802j7.LIZIZ()) {
            return 0;
        }
        return Keva.getRepo("keva_preload_names_").getInt("keva_repo_preload_ab", 0);
    }

    public static boolean isRepoPreloadEnable() {
        if (fetchEnable) {
            return false;
        }
        int abValue = getAbValue();
        if (abValue != 1 && abValue != 3) {
            return false;
        }
        return true;
    }

    public static void onFirstFeedFirstFrame() {
        if (!fetchEnable || !isFirstVideo) {
            return;
        }
        isFirstVideo = false;
        ThreadUtils.LIZJ(30000L, new Runnable() { // from class: X.0iFp
            @Override // java.lang.Runnable
            public final void run() {
                KevaPreloadHolder.stopFetchAndSaveFetchInfo();
            }
        });
    }

    public static void stopFetchAndSaveFetchInfo() {
        fetchEnable = false;
        String[] preloadRepoArray = getPreloadRepoArray();
        Keva repo = Keva.getRepo("keva_preload_names_");
        repo.storeStringArray("keva_repo_preload_names_array", preloadRepoArray);
        repo.storeLong("keva_repo_preload_last_fetch", AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    public static void updateAbSettings() {
        Keva.getRepo("keva_preload_names_").storeInt("keva_repo_preload_ab", ABManager.getInstance().getIntValue(true, "keva_preload_ab", 31744, 0));
    }

    public static String[] getPreloadRepoArray() {
        lock();
        LinkedHashSet<RepoInfo> linkedHashSet = repoPreloadSet;
        String[] strArr = new String[linkedHashSet.size()];
        try {
            Iterator<RepoInfo> it = linkedHashSet.iterator();
            int i = 0;
            while (it.hasNext()) {
                strArr[i] = RepoInfo.toKevaString(it.next());
                i++;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kev.kev9", "gprerep5ar", "java/lang/Exception", ProfileManager.VERSION);
            strArr = new String[0];
        }
        unlock();
        return strArr;
    }

    public static List<RepoInfo> getPreloadRepoInfos() {
        String[] stringArray = Keva.getRepo("keva_preload_names_").getStringArray("keva_repo_preload_names_array", new String[0]);
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            RepoInfo repoInfoFromKevaString = RepoInfo.fromKevaString(str);
            if (repoInfoFromKevaString != null) {
                arrayList.add(repoInfoFromKevaString);
            }
        }
        return arrayList;
    }

    public static void initFetchable() {
        boolean z;
        if (getAbValue() > 0 && Keva.getRepo("keva_preload_names_").getLong("keva_repo_preload_last_fetch", 0L) != AppContextManager.INSTANCE.getUpdateVersionCode()) {
            z = true;
        } else {
            z = false;
        }
        fetchEnable = z;
    }

    public static boolean tryPutPreloadMap(String str, int i) {
        boolean zAdd = false;
        if (!fetchEnable) {
            return false;
        }
        if (i > -1 && i <= 9 && str != null && str.length() != 0) {
            lock();
            try {
                zAdd = repoPreloadSet.add(new RepoInfo(str, i));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kev.kev9", "trpuprema", "java/lang/Exception", ProfileManager.VERSION);
            }
            unlock();
        }
        return zAdd;
    }
}
