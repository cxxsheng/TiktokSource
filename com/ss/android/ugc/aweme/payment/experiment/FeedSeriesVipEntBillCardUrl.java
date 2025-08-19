package com.ss.android.ugc.aweme.payment.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_series_vip_ent_bill_card_url")
/* loaded from: classes.dex */
public final class FeedSeriesVipEntBillCardUrl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedSeriesVipEntBillCardUrl$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.payment.experiment.FeedSeriesVipEntBillCardUrl$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("feed_series_vip_ent_bill_card_url", "sslocal://webcast_lynxview/?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fent_playlet_member_douyin%2Fpages%2Fmember_block_bill%2Ftemplate.js");
        }
    });
}
