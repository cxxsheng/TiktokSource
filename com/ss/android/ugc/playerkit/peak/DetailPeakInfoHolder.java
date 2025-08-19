package com.ss.android.ugc.playerkit.peak;

import X.C1296010jim;
import X.C1296020jin;
import X.C1296050jiq;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public class DetailPeakInfoHolder {
    public final CopyOnWriteArrayList<C1296020jin> LIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<C1296020jin> LIZIZ = new CopyOnWriteArrayList<>();
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<C1296020jin>> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<C1296020jin>> LIZLLL = new ConcurrentHashMap<>();

    public static DetailPeakInfoHolder getInstance() {
        return C1296050jiq.LIZ;
    }

    public final boolean LIZ() {
        Iterator<C1296020jin> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInValleyPeriod() {
        Iterator<C1296020jin> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ()) {
                return true;
            }
        }
        return false;
    }

    public final boolean LIZIZ(String str) {
        CopyOnWriteArrayList<C1296020jin> copyOnWriteArrayList;
        if (PlayerSettingCenter.INSTANCE.getEnableFeedDisasterRecovery() && (copyOnWriteArrayList = this.LIZLLL.get(str)) != null) {
            Iterator<C1296020jin> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (it.next().LIZ()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String LIZJ(String str) {
        List<C1296010jim> list;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            this.LIZ.clear();
            this.LIZIZ.clear();
            list = (List) new Gson().fromJson(str, new TypeToken<List<C1296010jim>>() { // from class: X.0jio
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.pea.det12", "upeai", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (list == null) {
            return stringBuffer.toString();
        }
        for (C1296010jim c1296010jim : list) {
            if (c1296010jim != null) {
                if (TextUtils.equals(c1296010jim.LIZJ, "shaving_peaks")) {
                    this.LIZ.add(c1296010jim.LIZ());
                }
                if (TextUtils.equals(c1296010jim.LIZJ, "filling_valleys")) {
                    this.LIZIZ.add(c1296010jim.LIZ());
                }
                if (!TextUtils.isEmpty(c1296010jim.LIZJ)) {
                    if (stringBuffer.length() == 0) {
                        stringBuffer.append(c1296010jim.LIZJ);
                    } else if (stringBuffer.indexOf(c1296010jim.LIZJ) == -1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(c1296010jim.LIZJ);
                        stringBuffer.append(StringBuilderCache.release(sb));
                    }
                }
            }
        }
        try {
            if (this.LIZ.size() != 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<C1296020jin> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    C1296020jin next = it.next();
                    if (next != null) {
                        arrayList.add(Integer.valueOf(next.LIZ));
                        arrayList.add(Integer.valueOf(next.LIZIZ));
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.pla3.pea.det12", "uttplapeaper13", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return stringBuffer.toString();
    }

    public final void LIZLLL(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        try {
            CopyOnWriteArrayList<C1296020jin> copyOnWriteArrayList = this.LIZJ.get(str2);
            CopyOnWriteArrayList<C1296020jin> copyOnWriteArrayList2 = this.LIZLLL.get(str2);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                this.LIZJ.put(str2, copyOnWriteArrayList);
            }
            if (copyOnWriteArrayList2 == null) {
                copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                this.LIZLLL.put(str2, copyOnWriteArrayList2);
            }
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList2.clear();
            List<C1296010jim> list = (List) new Gson().fromJson(str, new TypeToken<List<C1296010jim>>() { // from class: X.0jip
            }.getType());
            if (list == null) {
                return;
            }
            for (C1296010jim c1296010jim : list) {
                if (c1296010jim != null) {
                    if (TextUtils.equals(c1296010jim.LIZJ, "shaving_peaks")) {
                        copyOnWriteArrayList.add(c1296010jim.LIZ());
                    }
                    if (TextUtils.equals(c1296010jim.LIZJ, "filling_valleys")) {
                        copyOnWriteArrayList2.add(c1296010jim.LIZ());
                    }
                    if (!TextUtils.isEmpty(c1296010jim.LIZJ)) {
                        if (sb.length() == 0) {
                            sb.append(c1296010jim.LIZJ);
                        } else if (sb.indexOf(c1296010jim.LIZJ) == -1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            sb.append(c1296010jim.LIZJ);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.pea.det12", "updatePeakInfoWithScene", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
