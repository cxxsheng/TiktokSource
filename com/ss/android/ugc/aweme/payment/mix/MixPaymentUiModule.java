package com.ss.android.ugc.aweme.payment.mix;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.SimpleUIModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomMixModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MixPaymentUiModule extends SimpleUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MixPaymentUiModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.SimpleUIModule
    public final List<QUIModule> LJIIZILJ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new FeedBottomMixModule(R.id.b3i, this.b));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixPaymentUiModule(View quickRoot, String eventType, FeedPlayerModule playerModule, FeedCoverModule coverModule) {
        super(quickRoot, eventType, playerModule, coverModule);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(playerModule, "playerModule");
        Intrinsics.checkNotNullParameter(coverModule, "coverModule");
    }
}
