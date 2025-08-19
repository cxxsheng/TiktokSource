package com.bytedance.ies.ugc.aweme.horizon.viewholder;

import X.C20279914Gs;
import X.C20280014Gt;
import X.C928720aAN;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.model.ScreenChangedEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class FeedShareHorizonSlidesViewHolder extends HorizonSlidesViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final C20279914Gs LJJLIIIJILLIZJL() {
        return new C20280014Gt();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        super.unBind();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.viewholder.HorizonSlidesViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        C928720aAN.LIZ(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareHorizonSlidesViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.viewholder.HorizonSlidesViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        super.bind(aweme);
        C928720aAN.LIZ(this);
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onScreenSizeChanged(ScreenChangedEvent screenChangedEvent) {
        doAdaptation();
        if (screenChangedEvent != null && screenChangedEvent.getDismissRightWhenLandScape()) {
            C928720aAN.LIZ(this);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.viewholder.HorizonSlidesViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        super.bind(aweme, i);
        C928720aAN.LIZ(this);
        EventBusWrapper.register(this);
    }
}
