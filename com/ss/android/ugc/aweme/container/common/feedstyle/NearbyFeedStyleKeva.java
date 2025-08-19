package com.ss.android.ugc.aweme.container.common.feedstyle;

import X.C1002590c5W;
import X.C972830bJW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedStyleKeva {
    public static final C972830bJW<NearbyFeedStyleKeva> LIZJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(195));
    public final Keva LIZ;
    public final Lazy LIZIZ;

    public final NearbyFeedStyle LIZ() {
        try {
            return NearbyFeedStyle.values()[this.LIZ.getInt(LIZIZ(), Integer.MIN_VALUE)];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.com.fee41.nea104", "gfesty", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final String LIZIZ() {
        String curSecUserId;
        StringBuilder sb = StringBuilderCache.get();
        IAccountUserService iAccountUserService = (IAccountUserService) this.LIZIZ.getValue();
        if (iAccountUserService == null || (curSecUserId = iAccountUserService.getCurSecUserId()) == null) {
            curSecUserId = "";
        }
        sb.append(curSecUserId);
        sb.append("_feed_style");
        return StringBuilderCache.release(sb);
    }

    public NearbyFeedStyleKeva(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = C1002590c5W.LIZJ(pageType, "nearby_container");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(436));
    }

    public final void LIZJ(NearbyFeedStyle nearbyFeedStyle) {
        if (nearbyFeedStyle == null) {
            return;
        }
        this.LIZ.storeInt(LIZIZ(), nearbyFeedStyle.ordinal());
    }
}
