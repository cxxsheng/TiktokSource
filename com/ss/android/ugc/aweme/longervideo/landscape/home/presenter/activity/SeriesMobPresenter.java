package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C1697090u9g;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesMobPresenter extends LandscapeActivityBasePresenter {
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        if (MobExp.LIZ()) {
            C1697090u9g.LJJII(V().g1);
        } else {
            MobTracker.INSTANCE.removeMobContext(V().g1);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        IEntertainApiMobService iEntertainApiMobService;
        if (MobExp.LIZ()) {
            String eventType = V().g1;
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_landscape_status", ProfileManager.VERSION));
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                iEntertainApiMobService.LJIL(eventType, new EnterData("", null, null, null, null, null, null, null, mapHashMapOf, null));
                return;
            }
            return;
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        String str = V().g1;
        ALambdaS917S0100000_33 aLambdaS917S0100000_33 = new ALambdaS917S0100000_33(this, 347);
        mobTracker.getClass();
        MobTracker.LJIIIZ(str, aLambdaS917S0100000_33);
    }
}
