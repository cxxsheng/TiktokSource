package com.ss.android.ugc.aweme.feed.panel.video_intercept;

import X.C1970907h2;
import X.C2001707m0;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class InterceptVideoPlayImpl implements IInterceptVideoPlay {
    public static InterceptVideoPlayImpl LIZLLL() {
        return new InterceptVideoPlayImpl();
    }

    public static IInterceptVideoPlay LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInterceptVideoPlay.class, false);
        if (serviceFromMap != null) {
            return (IInterceptVideoPlay) serviceFromMap;
        }
        return new InterceptVideoPlayImpl();
    }

    @Override // com.ss.android.ugc.aweme.feed.IInterceptVideoPlay
    public final boolean LIZ(FragmentActivity fragmentActivity, String str) {
        if (fragmentActivity == null) {
            CrashlyticsWrapper.log("InterceptVideoPlay", "[setInterceptLiveData] activity is null");
            return false;
        }
        return C1970907h2.LIZ(fragmentActivity).Yk1(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.IInterceptVideoPlay
    public final void LIZIZ(boolean z, String eventType, String owner, FragmentActivity fragmentActivity, boolean z2, boolean z3, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (fragmentActivity == null) {
            CrashlyticsWrapper.log("InterceptVideoPlay", "[setInterceptLiveData] activity is null");
            return;
        }
        C2001707m0 c2001707m0LIZ = C1970907h2.LIZ(fragmentActivity);
        c2001707m0LIZ.getClass();
        if (c2001707m0LIZ.a.length() == 0 && owner.length() > 0) {
            c2001707m0LIZ.a = owner;
        }
        if (!Intrinsics.areEqual(c2001707m0LIZ.a, owner)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("there is already a owner=");
            sb.append(c2001707m0LIZ.a);
            sb.append("!, try to set owner=");
            sb.append(owner);
            ALog.i("InterceptVideoPlay", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("set live data owner=");
        sb2.append(owner);
        sb2.append(", interceptorIsShowing=");
        sb2.append(z);
        sb2.append(", eventType=");
        sb2.append(eventType);
        ALog.i("InterceptVideoPlay", StringBuilderCache.release(sb2));
        c2001707m0LIZ.g.postValue(new Pair<>(eventType, Boolean.valueOf(z)));
        c2001707m0LIZ.c = z2;
        c2001707m0LIZ.d = z3;
        c2001707m0LIZ.e = str;
        if (z) {
            return;
        }
        c2001707m0LIZ.a = "";
    }
}
