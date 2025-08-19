package com.bytedance.locallife.aweme.groupon.bizmodule.search;

import X.C987930bhs;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final /* synthetic */ class NearbyC2Search$onTriggerFeedStyleAnim$3 extends FunctionReferenceImpl implements Function1<NearbyFeedStyleAnimEvent, Boolean> {
    public NearbyC2Search$onTriggerFeedStyleAnim$3(Object obj) {
        super(1, obj, C987930bhs.class, "isAnimHide", "isAnimHide(Lcom/ss/android/ugc/aweme/container/common/feedstyle/NearbyFeedStyleAnimEvent;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(NearbyFeedStyleAnimEvent p0) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        if (p0.LIZIZ == NearbyFeedStyleAnimEvent.Action.HIDE) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
