package com.ss.android.ugc.aweme.follow.preload;

import X.C779010UaO;
import android.app.Activity;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedLegoInflate extends X2CBaseInflate {
    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "follow_feed_view_inflate";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final int[] layoutResId() {
        return C779010UaO.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoInflate
    public final Class<? extends Activity> activity() {
        Class<? extends Activity> mainActivityClass = MainPageServiceImpl.LIZJ().getMainActivityClass();
        Intrinsics.checkNotNullExpressionValue(mainActivityClass, "getMainActivityClass(...)");
        return mainActivityClass;
    }
}
