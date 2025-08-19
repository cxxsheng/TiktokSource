package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C962350b2c;
import X.C972830bJW;
import X.C980600bW3;
import X.C994360bsF;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class HalfPendingParamManager {
    public static final C972830bJW<HalfPendingParamManager> LIZJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(56));
    public final NearbyPageType LIZ;
    public final ConcurrentHashMap<String, C994360bsF> LIZIZ;

    public HalfPendingParamManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveUpdate(C980600bW3 updateParam) {
        C994360bsF c994360bsF;
        String str;
        Intrinsics.checkNotNullParameter(updateParam, "updateParam");
        if (updateParam.LIZJ == this.LIZ && (c994360bsF = updateParam.LIZIZ) != null && (str = c994360bsF.LIZ) != null) {
            this.LIZIZ.put(str, c994360bsF);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveUpdateMerged(C962350b2c updateParamMerged) {
        Intrinsics.checkNotNullParameter(updateParamMerged, "updateParamMerged");
        Iterator<T> it = updateParamMerged.LIZ.iterator();
        while (it.hasNext()) {
            onReceiveUpdate((C980600bW3) it.next());
        }
    }
}
