package com.ss.android.ugc.aweme.playlet.videodetail.extensions;

import X.InterfaceC21575019Ov;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.api.IPaymentUIService;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInnerUseAnniexCardExperment;
import com.ss.android.ugc.aweme.payment.service.PaymentUIService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletDetailFeedUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public boolean asyncBind() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public boolean interceptOnBack(InterfaceC21575019Ov resumeAfterInterception) {
        Intrinsics.checkNotNullParameter(resumeAfterInterception, "resumeAfterInterception");
        Lazy lazy = PlayletInnerUseAnniexCardExperment.LIZ;
        String eventType = getFeedParam().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (PlayletInnerUseAnniexCardExperment.LIZIZ(eventType)) {
            IPaymentUIService iPaymentUIServiceLJIILL = PaymentUIService.LJIILL();
            if (iPaymentUIServiceLJIILL != null && iPaymentUIServiceLJIILL.LJIIIZ(getActivity())) {
                return true;
            }
            return false;
        }
        return super.interceptOnBack(resumeAfterInterception);
    }
}
