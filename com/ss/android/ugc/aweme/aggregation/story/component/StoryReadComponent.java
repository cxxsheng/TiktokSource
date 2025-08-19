package com.ss.android.ugc.aweme.aggregation.story.component;

import X.C21629419e5;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.service.IColorRingService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class StoryReadComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "StoryReadComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryReadComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(118));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(119));
    }

    @Subscribe
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C21629519e6.LJJJZ(event.LIZ) && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZIZ() && (aweme = event.LIZ) != null && (aid = aweme.getAid()) != null) {
            ((IColorRingService) this.k.getValue()).LJII(aid);
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 2 && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZIZ()) {
            Object obj = event.LIZIZ;
            if ((obj instanceof String) && (str = (String) obj) != null) {
                ((IColorRingService) this.k.getValue()).LJII(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (currentItem != null && !TextUtils.isEmpty(currentItem.getAid()) && C21629519e6.LJJJZ(currentItem) && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZIZ()) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageSelected story aid: ");
            String aid = currentItem.getAid();
            if (aid == null) {
                aid = "null";
            }
            sb.append(aid);
            log.d("StoryReadComponent", StringBuilderCache.release(sb));
            IColorRingService iColorRingService = (IColorRingService) this.k.getValue();
            String authorUid = currentItem.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            String aid2 = currentItem.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            iColorRingService.LJIIIZ(authorUid, aid2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZIZ()) {
            EventBusWrapper.register(this);
        }
    }
}
