package com.ss.android.ugc.aweme.feedliveshare.ui;

import X.C20279914Gs;
import X.C20280014Gt;
import X.C928730aAO;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareEmptyAweme;
import com.ss.android.ugc.aweme.feedliveshare.api.model.ScreenChangedEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class FeedShareReversionVideoViewHolder extends ForwardFeedReversionVideoViewHolder {
    public View n4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final C20279914Gs LJJLIIIJILLIZJL() {
        return new C20280014Gt();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        super.unBind();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.FullFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        C928730aAO.LIZIZ(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareReversionVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        super.bind(aweme);
        C928730aAO.LIZIZ(this);
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onScreenSizeChanged(ScreenChangedEvent screenChangedEvent) {
        doAdaptation();
        if (screenChangedEvent != null && screenChangedEvent.getDismissRightWhenLandScape()) {
            C928730aAO.LIZIZ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.FullFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void isCleanMode(View view, boolean z) {
        super.isCleanMode(view, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        ViewParent parent;
        TextView textView;
        super.bind(aweme, i);
        ViewParent parent2 = null;
        if (aweme instanceof FeedShareEmptyAweme) {
            if (this.n4 == null) {
                this.n4 = LayoutInflater.from(this.I).inflate(R.layout.__res_0x7f0d2212, (ViewGroup) null);
            }
            View view = this.n4;
            if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tgf)) != null) {
                textView.setText(((FeedShareEmptyAweme) aweme).getDefaultText());
            }
            View view2 = this.n4;
            if (view2 != null) {
                parent = view2.getParent();
            } else {
                parent = null;
            }
            if (!Intrinsics.areEqual(parent, this.C)) {
                View view3 = this.n4;
                if (view3 != null && view3.getParent() != null) {
                    View view4 = this.n4;
                    if (view4 != null) {
                        parent2 = view4.getParent();
                    }
                    ViewGroup viewGroup = (ViewGroup) parent2;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.n4);
                    }
                }
                this.C.addView(this.n4);
            }
        } else {
            GifImageSpanUtilsKt.tryCatch(new ALambdaS864S0100000_33(this, 456), AFLambdaS353S0000000_1.get$arr$(280));
        }
        C928730aAO.LIZIZ(this);
        EventBusWrapper.register(this);
    }
}
