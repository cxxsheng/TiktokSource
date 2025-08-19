package com.bytedance.locallife.aweme.groupon.bizmodule.diamond;

import X.C346501Ga;
import X.C978600bSp;
import X.C987770bhc;
import X.C990340bll;
import X.InterfaceC987220bgj;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DiamondPositionComponent {
    public static final Companion LIZLLL = new Companion();
    public final NearbyPageType LIZ;
    public final ConcurrentHashMap<C346501Ga, C978600bSp> LIZIZ;
    public final CopyOnWriteArraySet<InterfaceC987220bgj> LIZJ;

    public static final class Companion {
        public final String buildAnchorName(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(id);
            sb.append("-item-view");
            return StringBuilderCache.release(sb);
        }
    }

    public DiamondPositionComponent(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new CopyOnWriteArraySet<>();
    }

    public static C978600bSp LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String strBuildAnchorName = LIZLLL.buildAnchorName(id);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(id);
        sb.append("-item-icon");
        return new C978600bSp(strBuildAnchorName, StringBuilderCache.release(sb), 15, 8, 8);
    }

    public final void LIZJ(C987770bhc paramWrapper) {
        Intrinsics.checkNotNullParameter(paramWrapper, "paramWrapper");
        this.LIZIZ.put(new C346501Ga(paramWrapper.LIZ, paramWrapper.LIZIZ), new C978600bSp(paramWrapper.LIZJ, paramWrapper.LIZLLL, paramWrapper.LJ, paramWrapper.LJFF, paramWrapper.LJI));
    }

    public final C978600bSp LIZ(int i, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        RefactorConfig refactorConfig = C990340bll.LIZ;
        if (C990340bll.LIZJ(this.LIZ)) {
            return LIZIZ(id);
        }
        return this.LIZIZ.get(new C346501Ga(i, id));
    }
}
