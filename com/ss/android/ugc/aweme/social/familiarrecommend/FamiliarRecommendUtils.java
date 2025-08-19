package com.ss.android.ugc.aweme.social.familiarrecommend;

import X.C2253641D2p;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FamiliarRecommendUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(542));

    public static void LIZ(User user, List list) {
        Integer num;
        if (user != null && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), user.getUid()) && ((num = aweme.userRecommendStatus) == null || num.intValue() != 2)) {
                    aweme.userRecommendStatus = 2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("server bad bad , client need mock self uid = ");
                    sb.append(user.getUid());
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                } else {
                    C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                    if (!c2253641D2p.LJIJ(aweme, user.getUid())) {
                        c2253641D2p.LJJJJZI(aweme, user);
                    }
                }
            }
        }
    }
}
