package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C21625219dP;
import X.C21625319dQ;
import X.C21625419dR;
import X.C21641219fz;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AnchorServiceImpl implements IAnchorService {
    public static final Lazy<AtomicBoolean> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(607));
    public static volatile AnchorServiceImpl LIZIZ;

    public static AnchorServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (AnchorServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AnchorServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final void LIZIZ() {
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("54237442", (Map<String, ? extends Object>) null, ActivityStack.getTopActivity(), (Map<String, ? extends Object>) null);
        LIZ.getValue().set(true);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final boolean LIZJ(QModel qModel) {
        if (C21625219dP.LIZ(qModel) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final boolean LIZLLL(QModel qModel) {
        if (!LIZJ(qModel) || !C21625319dQ.LIZJ(qModel, QUIModuleBusinessScene.FEED, false)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final void LJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LIZ.getValue().compareAndSet(true, false)) {
            return;
        }
        RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("54237442");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeNotifiedRouteOutCertId on ");
        sb.append(scene);
        C21641219fz.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final boolean LIZ(VideoItemParams videoItemParams, QUIModuleBusinessScene businessScene) {
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        if (C21625419dR.LIZ(videoItemParams, businessScene) == 0) {
            return true;
        }
        return false;
    }
}
