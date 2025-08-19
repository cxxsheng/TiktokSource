package com.ss.android.ugc.aweme.feed.component;

import X.C03I4;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class FeedPlayerControlMethodComponent extends AbsFeedComponent {
    public final String j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedPlayerControlMethodComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayerControlMethodComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "FeedPlayerControlMethodComponent";
    }

    @Subscribe
    public final void onReceiveFeedPlayerControlEvent(C03I4 event) {
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveFeedPlayerControlEvent: target aid=");
        sb.append(event.LIZIZ);
        sb.append(", current aid=");
        Aweme currentAweme = getCurrentAweme();
        String aid3 = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", operation=");
        sb.append(event.LIZ);
        ALog.i(str, StringBuilderCache.release(sb));
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            aid2 = currentAweme2.getAid();
        } else {
            aid2 = null;
        }
        if (!TextUtils.isEmpty(aid2)) {
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null) {
                aid3 = currentAweme3.getAid();
            }
            if (TextUtils.equals(aid3, event.LIZIZ)) {
                String str2 = event.LIZ;
                if (Intrinsics.areEqual(str2, "play")) {
                    this.a.feedPlayerContext().LJJIL(getCurrentAweme());
                } else {
                    if (!Intrinsics.areEqual(str2, "pause")) {
                        return;
                    }
                    this.a.feedPlayerContext().LJJIJIL(getCurrentAweme(), false);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
    }
}
