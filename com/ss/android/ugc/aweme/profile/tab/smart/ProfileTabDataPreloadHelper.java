package com.ss.android.ugc.aweme.profile.tab.smart;

import X.InterfaceC19386410mB;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.preload.PreloadScene;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileTabDataPreloadHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(590));
    public static final Map<String, Set<PreloadType>> LIZIZ = new LinkedHashMap();

    public static User LIZIZ() {
        return AccountProxyService.userService().getCurUser();
    }

    public static void LIZJ(PreloadType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Set set = (Set) ((LinkedHashMap) LIZIZ).get(LIZIZ().getUid());
        if (set != null) {
            set.add(type);
        }
    }

    public static FeedItemList LIZ(PreloadType type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, LIZIZ().getUid())) {
            LIZJ(type);
            Lazy lazy = LIZ;
            FeedItemList feedItemListLJIIIZ = ((InterfaceC19386410mB) lazy.getValue()).LJIIIZ(str, type, 60000L, 15000L);
            ((InterfaceC19386410mB) lazy.getValue()).LIZLLL(PreloadScene.PROFILE, type);
            return feedItemListLJIIIZ;
        }
        return null;
    }
}
