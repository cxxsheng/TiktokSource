package com.ss.android.ugc.aweme.ad.feed.detailfeed.utils;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DrawAdAwemeUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isLiveAvailable()) {
            return;
        }
        CollectionsKt__MutableCollectionsKt.removeAll(awemeList, (Function1) AFLambdaS353S0000000_1.get$arr$(60));
    }

    public static void LIZIZ(List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Iterator it = awemeList.iterator();
        while (it.hasNext()) {
            AwemeService.LJIJI().LLIIIZ((Aweme) it.next());
        }
    }
}
