package com.ss.android.ugc.aweme.feed.widget.report;

import X.C039V;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class LiveReportRoomDeleteFromFeedComponent extends AbsFeedComponent {
    public static final List<String> j = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "homepage_hot", "homepage_fresh", "homepage_xlive"});

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveReportRoomDeleteFromFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveReportRoomDeleteFromFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe
    public final void OnReportLiveFeedEvent(C039V event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.feedDataContext().LJIIJ(event.LIZ, "none");
    }
}
