package com.ss.android.ugc.aweme.familiar.performance.lego;

import X.C20290614Kv;
import android.app.Activity;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FamiliarFeedViewInflate extends X2CBaseInflate {
    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "familiar_view_inflate";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final int[] layoutResId() {
        return C20290614Kv.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoInflate
    public final Class<? extends Activity> activity() {
        Class<? extends Activity> mainActivityClass = MainPageServiceImpl.LIZJ().getMainActivityClass();
        Intrinsics.checkNotNullExpressionValue(mainActivityClass, "getMainActivityClass(...)");
        return mainActivityClass;
    }
}
