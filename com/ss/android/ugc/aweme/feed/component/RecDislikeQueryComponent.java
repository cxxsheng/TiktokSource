package com.ss.android.ugc.aweme.feed.component;

import X.C1023270ccs;
import X.C1671410tUG;
import X.C2372109Bc;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeExpirationLinkedList;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class RecDislikeQueryComponent extends AbsFeedComponent {
    public static final FixSizeExpirationLinkedList<C1023270ccs> j = new FixSizeExpirationLinkedList<>(10, 7200000);

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RecDislikeQueryComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecDislikeQueryComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleDislikeEvent(C2372109Bc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZIZ;
        if (aweme != null && Intrinsics.areEqual(event.LIZ, "homepage_hot") && aweme.getAid() != null) {
            FixSizeExpirationLinkedList<C1023270ccs> fixSizeExpirationLinkedList = j;
            String aid = aweme.getAid();
            Intrinsics.checkNotNull(aid);
            fixSizeExpirationLinkedList.add((FixSizeExpirationLinkedList<C1023270ccs>) new C1023270ccs(aid, C1671410tUG.LJFF(aweme)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
    }
}
