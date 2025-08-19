package com.ss.android.ugc.aweme.payment.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_series_long_video_vip_ent_bill_card_url")
/* loaded from: classes.dex */
public final class FeedSeriesLongVideoVipEntBillCardUrl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedSeriesLongVideoVipEntBillCardUrl$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.payment.experiment.FeedSeriesLongVideoVipEntBillCardUrl$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("feed_series_long_video_vip_ent_bill_card_url", "https://lf-normal-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/entertainment/lynx/biz_member_douyin/pages/block/template.js");
        }
    });
}
