package com.ss.android.ugc.aweme.follow.util;

import X.C10W6;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FollowFeedActiveManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FollowFeedActiveManager$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.follow.util.FollowFeedActiveManager$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("follow_feed_cache");
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FollowFeedActiveManager$activeDaysTime$2) new Function0<CopyOnWriteArrayList<Long>>() { // from class: com.ss.android.ugc.aweme.follow.util.FollowFeedActiveManager$activeDaysTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ CopyOnWriteArrayList<Long> invoke() {
            String uid;
            User userLIZJ = C10W6.LIZJ();
            if (userLIZJ != null && (uid = userLIZJ.getUid()) != null) {
                Keva keva = (Keva) FollowFeedActiveManager.LIZ.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uid);
                sb.append("_active_days");
                String[] stringArray = keva.getStringArray(StringBuilderCache.release(sb), new String[0]);
                if (stringArray != null) {
                    CopyOnWriteArrayList<Long> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    for (String str : stringArray) {
                        Intrinsics.checkNotNull(str);
                        copyOnWriteArrayList.add(Long.valueOf(Long.parseLong(str)));
                    }
                    return copyOnWriteArrayList;
                }
            }
            return null;
        }
    });

    public static void LIZ(List list) {
        String uid;
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ != null && (uid = userLIZJ.getUid()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            if (strArr != null) {
                Keva keva = (Keva) LIZ.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uid);
                sb.append("_active_days");
                keva.storeStringArray(StringBuilderCache.release(sb), strArr);
            }
        }
    }
}
