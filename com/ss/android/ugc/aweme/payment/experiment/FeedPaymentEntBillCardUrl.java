package com.ss.android.ugc.aweme.payment.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_payment_ent_bill_card_url")
/* loaded from: classes.dex */
public final class FeedPaymentEntBillCardUrl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedPaymentEntBillCardUrl$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.payment.experiment.FeedPaymentEntBillCardUrl$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("feed_payment_ent_bill_card_url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fentertainment%2Flynx%2Fbusiness_trading_bill_douyin%2Fpages%2Fblock_bill%2Ftemplate.js");
        }
    });
}
