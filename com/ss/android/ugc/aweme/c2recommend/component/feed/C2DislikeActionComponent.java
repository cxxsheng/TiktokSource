package com.ss.android.ugc.aweme.c2recommend.component.feed;

import X.C039R;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class C2DislikeActionComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "C2DislikeActionComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2DislikeActionComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommonDislikeEvent(C039R c039r) {
        String aid;
        if (c039r == null) {
            return;
        }
        String aid2 = c039r.LIZ.getAid();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid, aid2)) {
            this.a.feedViewPagerContext().moveViewPagerToNext(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
    }
}
