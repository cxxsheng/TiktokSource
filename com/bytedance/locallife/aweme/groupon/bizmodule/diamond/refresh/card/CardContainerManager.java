package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.card;

import X.C972830bJW;
import X.InterfaceC989700bkj;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CardContainerManager {
    public static final C972830bJW<CardContainerManager> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(43));
    public final ConcurrentHashMap<Integer, InterfaceC989700bkj> LIZ;

    public CardContainerManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = new ConcurrentHashMap<>();
    }

    public final void LIZ(InterfaceC989700bkj helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ.put(Integer.valueOf(helper.getSceneId()), helper);
    }

    public final void LIZIZ(int i, int i2, String data, String logId) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(logId, "logId");
        InterfaceC989700bkj interfaceC989700bkj = this.LIZ.get(Integer.valueOf(i));
        if (interfaceC989700bkj != null) {
            interfaceC989700bkj.LIZIZ(i2, data, logId);
        }
    }
}
