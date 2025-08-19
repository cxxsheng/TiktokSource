package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.screenrecoder;

import X.C2272281Dq3;
import X.InterfaceC1659530tB6;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedScreenRecordComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedScreenRecordComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        boolean z;
        Room roomLIZ;
        Room roomLIZ2;
        PaidLiveData paidLiveData;
        Aweme currentAweme = getCurrentAweme();
        if (C2272281Dq3.LIZIZ.LJIIIZ(currentAweme) || (currentAweme != null && (((roomLIZ = AwemeUtilsKt.LIZ(currentAweme)) != null && (paidLiveData = roomLIZ.paidLiveData) != null && paidLiveData.paidType == 1) || ((roomLIZ2 = AwemeUtilsKt.LIZ(currentAweme)) != null && roomLIZ2.isPaidSubscribeRoom())))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if ((LJJLIIJ().getWindow().getAttributes().flags & 8192) == 8192) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(LJJLIIJ().getWindow(), 8192);
            }
        } else {
            if ((LJJLIIJ().getWindow().getAttributes().flags & 8192) == 8192) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(LJJLIIJ().getWindow(), 8192);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedScreenRecordComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
