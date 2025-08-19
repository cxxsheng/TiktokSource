package com.ss.android.ugc.aweme.profile.dot.collect;

import X.C19280710Ok;
import X.C19280810Ol;
import X.C415230G9u;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CollectDotKevaManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(515));

    public static String LIZJ() {
        return AccountProxyService.userService().getCurUserId();
    }

    public static Keva LIZLLL() {
        return (Keva) LIZ.getValue();
    }

    public static boolean LIZIZ(CollectionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == CollectionType.UnSupport) {
            return false;
        }
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sub_tab_show_time_");
        sb.append(type.getClientType());
        sb.append('_');
        sb.append(LIZJ());
        if (System.currentTimeMillis() - kevaLIZLLL.getLong(StringBuilderCache.release(sb), 0L) <= C19280710Ok.LIZ.LIZJ() * 3600000) {
            return false;
        }
        return true;
    }

    public static void LJ(int i) {
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collect_tab_show_time_");
        sb.append(LIZJ());
        kevaLIZLLL.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        Keva kevaLIZLLL2 = LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("collect_tab_show_time_of_business_");
        sb2.append(i);
        sb2.append('_');
        sb2.append(LIZJ());
        kevaLIZLLL2.storeLong(StringBuilderCache.release(sb2), System.currentTimeMillis());
    }

    public static boolean LIZ(int i) {
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collect_tab_show_time_of_business_");
        sb.append(i);
        sb.append('_');
        sb.append(LIZJ());
        long j = kevaLIZLLL.getLong(StringBuilderCache.release(sb), 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C19280810Ol c19280810Ol = C19280710Ok.LIZ;
        long j2 = 3600000;
        if (jCurrentTimeMillis > c19280810Ol.LIZ() * j2) {
            Keva kevaLIZLLL2 = LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("collect_tab_show_time_");
            sb2.append(LIZJ());
            long j3 = kevaLIZLLL2.getLong(StringBuilderCache.release(sb2), 0L);
            if (System.currentTimeMillis() - j3 > c19280810Ol.LIZIZ() * j2) {
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("收藏业务本身判定不能展示一级红点, 存储时间=");
            sb3.append(j3);
            C415230G9u.LIZ(StringBuilderCache.release(sb3));
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("收藏子业务[");
            sb4.append(i);
            sb4.append("]不能展示一级红点,  存储时间=");
            sb4.append(j);
            C415230G9u.LIZ(StringBuilderCache.release(sb4));
        }
        return false;
    }
}
