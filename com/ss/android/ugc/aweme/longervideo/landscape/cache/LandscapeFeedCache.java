package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import X.C090C;
import X.C097Y;
import X.C2341908zm;
import X.C2342708zu;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;

/* loaded from: classes45.dex */
public final class LandscapeFeedCache {
    public static final Keva LIZ = ConstantsKt.LIZ();
    public static volatile boolean LIZIZ = true;
    public static final CopyOnWriteArrayList<LandscapeFeedItem> LIZJ = new CopyOnWriteArrayList<>();

    public static void LIZIZ() {
        C097Y.LIZ(C090C.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), CoroutineStart.DEFAULT, new LandscapeFeedCache$clearDiskAsync$1(null));
    }

    public static void LIZ() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva = LIZ;
            keva.storeString("cache_list", "");
            keva.storeStringArray("cache_keys", new String[0]);
            keva.storeInt("cache_count", 0);
            keva.storeLong("cache_time_stamp", 0L);
            LIZJ.clear();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearDisk cost ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilderCache.release(sb);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.ca.lan13", "cledis3", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "LandscapeFeedCache clearDisk error");
        }
    }

    public static List LIZJ(long j) {
        List list = GsonUtil.toList(LIZ.getString("cache_list", ""), LandscapeFeedItem[].class);
        Intrinsics.checkNotNull(list);
        CopyOnWriteArrayList<LandscapeFeedItem> copyOnWriteArrayList = LIZJ;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(list);
        C2341908zm.LIZ(new C2342708zu(list.size(), System.currentTimeMillis() - j, false));
        return list;
    }
}
