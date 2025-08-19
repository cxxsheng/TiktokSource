package com.ss.android.ugc.aweme.specact.interactVideo;

import X.C1139920ff1;
import X.C1139970ff6;
import X.C1140990fgk;
import X.InterfaceC1140980fgj;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FeedRedPacketManager {
    public static long LIZIZ;
    public static final FeedRedPacketManager LIZ = new FeedRedPacketManager();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.specact.interactVideo.FeedRedPacketManager$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("universal_activity_keva");
        }
    });
    public static Map<String, C1139970ff6> LIZLLL = new LinkedHashMap();
    public static final Map<String, C1140990fgk> LJ = new LinkedHashMap();
    public static final List<SoftReference<InterfaceC1140980fgj>> LJFF = new ArrayList();

    public static boolean LIZ(List list, List list2) {
        ArrayList arrayList = (ArrayList) list2;
        if (list.size() != arrayList.size()) {
            return false;
        }
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            String activityId = (String) it.next();
            if (!arrayList.contains(activityId)) {
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1139920ff1.LIZ("Universal_activity"));
                sb.append(File.separator);
                sb.append(activityId);
                FileUtils.LJIIIZ(StringBuilderCache.release(sb));
                z = false;
            }
        }
        return z;
    }
}
