package com.ss.android.ugc.aweme.playlet.lynx_payment;

import android.view.View;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.SimpleUIModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playlet.feed.bottom.VideoPlayletBottomModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SeriesPaymentUiModule extends SimpleUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SeriesPaymentUiModule";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.SimpleUIModule
    public final List<QUIModule> LJIIZILJ() {
        return CollectionsKt__CollectionsKt.mutableListOf(NunkiKt.LJ(new VideoPlayletBottomModule(0), "VideoPlayletBottomModule"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesPaymentUiModule(View quickRoot, String eventType, FeedPlayerModule playerModule, FeedCoverModule coverModule) {
        super(quickRoot, eventType, playerModule, coverModule);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(playerModule, "playerModule");
        Intrinsics.checkNotNullParameter(coverModule, "coverModule");
    }
}
