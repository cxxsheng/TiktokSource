package com.ss.android.ugc.aweme.closefriends.moment3.cache;

import X.C03XK;
import X.C813402zp;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class SocialAwemeCacheTasksManager {
    public static volatile boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(150));
    public static final Lazy LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(149));
        LIZJ = lazy;
        AccountProxyService.userService().addUserChangeListener((C03XK) lazy.getValue());
    }

    public static void LIZ(boolean z) {
        if (!AccountProxyService.userService().isLogin()) {
            Iterator it = ((List) LIZIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((ISocialAwemeCacheTask) it.next()).LIZIZ();
            }
            LIZ = false;
            return;
        }
        if (z || !LIZ) {
            StringBuilder sb = new StringBuilder("SocialAwemeCacheTasksManager initTask call, tasks = ");
            List list = (List) LIZIZ.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().getClass().getName());
            }
            sb.append(arrayList);
            C813402zp.LIZ(sb.toString());
            for (ISocialAwemeCacheTask iSocialAwemeCacheTask : (List) LIZIZ.getValue()) {
                iSocialAwemeCacheTask.LIZIZ();
                iSocialAwemeCacheTask.LIZ();
            }
            LIZ = true;
        }
    }
}
