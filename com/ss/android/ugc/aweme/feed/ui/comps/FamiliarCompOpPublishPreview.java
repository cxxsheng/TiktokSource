package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C03I7;
import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishPreviewEvent;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class FamiliarCompOpPublishPreview extends FamiliarAbsComp {
    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpPublishPreview";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpPublishPreview(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onPublishPreviewEvent(PublishPreviewEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.getAweme();
        if (aweme == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive PublishPreviewEvent aweme: ");
        sb.append(aweme.getAid());
        C03I7.LIZ(StringBuilderCache.release(sb));
    }
}
