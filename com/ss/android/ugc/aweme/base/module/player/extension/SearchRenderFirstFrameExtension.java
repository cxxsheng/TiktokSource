package com.ss.android.ugc.aweme.base.module.player.extension;

import android.os.Bundle;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class SearchRenderFirstFrameExtension extends DetailFeedComponentExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<FeedParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<FeedParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        final IDetailFeedContext<PARAM> detailFeedContext = detailFeedComponentGroup.getDetailFeedContext();
        detailFeedComponentGroup.addComponent(new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.0M3h
            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityDestroy() {
                EventBusWrapper.unregister(this);
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityCreate(Bundle bundle) {
                super.onActivityCreate(bundle);
                EventBusWrapper.register(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }

            @Subscribe
            public final void onPlayerControllerRenderFirstFrameEvent(C1681590tkg event) {
                String aid;
                Intrinsics.checkNotNullParameter(event, "event");
                Aweme aweme = event.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                long jLIZIZ = C431801fN.LIZIZ(2, aid);
                if (jLIZIZ <= 0) {
                    return;
                }
                HashMap map = new HashMap();
                map.put("duration", String.valueOf(System.currentTimeMillis() - jLIZIZ));
                C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.CLICK_TO_INNER_PLAY_SUCCESS, map);
            }
        });
        return detailFeedComponentGroup;
    }
}
