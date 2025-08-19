package com.ss.android.ugc.aweme.im.sdk.feed.vh;

import X.C1746010vQa;
import X.C1746050vQe;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class IMMsgFeedViewHolder extends BaseFeedViewHolder {
    public final VideoViewHolderProducerParams h;
    public Aweme i;
    public final Context j;
    public C1746010vQa k;

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 6000;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 14;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.j;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        C1746010vQa c1746010vQa = this.k;
        if (c1746010vQa != null) {
            c1746010vQa.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        C1746010vQa c1746010vQa = this.k;
        if (c1746010vQa != null) {
            c1746010vQa.LIZJ();
        }
        this.k = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        C1746010vQa c1746010vQa = this.k;
        if (c1746010vQa != null) {
            c1746010vQa.LIZLLL();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
        EventBusWrapper.register(this);
        C1746010vQa c1746010vQa = this.k;
        if (c1746010vQa != null) {
            c1746010vQa.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        AbsIMStoryTypeViewHolder absIMStoryTypeViewHolder;
        EventBusWrapper.unregister(this);
        C1746010vQa c1746010vQa = this.k;
        if (c1746010vQa != null && (absIMStoryTypeViewHolder = c1746010vQa.LIZ) != null) {
            absIMStoryTypeViewHolder.LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onImTopShareClick() {
        AbsIMStoryTypeViewHolder absIMStoryTypeViewHolder;
        Integer numValueOf;
        C1746010vQa c1746010vQa = this.k;
        if (c1746010vQa != null && (absIMStoryTypeViewHolder = c1746010vQa.LIZ) != null) {
            Message message = absIMStoryTypeViewHolder.c;
            if (message != null) {
                numValueOf = Integer.valueOf(message.getMsgType());
            } else {
                numValueOf = null;
            }
            String str = C1848800y6N.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJI(numValueOf, "msg_type");
            C1866710yZG.LJFF("click_detail_page_share_icon", c1849320y7D.builder());
            absIMStoryTypeViewHolder.LJIJ(false);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean canShowShareIcon(Aweme aweme) {
        C1746010vQa c1746010vQa = this.k;
        if (c1746010vQa != null) {
            return c1746010vQa.LIZ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        AbsIMStoryTypeViewHolder absIMStoryTypeViewHolder;
        EventBusWrapper.register(this);
        C1746010vQa c1746010vQa = this.k;
        if (c1746010vQa != null && (absIMStoryTypeViewHolder = c1746010vQa.LIZ) != null) {
            absIMStoryTypeViewHolder.LJIILJJIL();
        }
    }

    public IMMsgFeedViewHolder(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = params;
        this.j = params.LIZ.getContext();
        this.k = new C1746010vQa();
    }

    @Subscribe
    public final void onSaveMedia(C1746050vQe saveIMMediaEventBus) {
        String aid;
        C1746010vQa c1746010vQa;
        AbsIMStoryTypeViewHolder absIMStoryTypeViewHolder;
        Intrinsics.checkNotNullParameter(saveIMMediaEventBus, "saveIMMediaEventBus");
        String str = saveIMMediaEventBus.LIZ;
        Aweme aweme = this.i;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && (c1746010vQa = this.k) != null && (absIMStoryTypeViewHolder = c1746010vQa.LIZ) != null) {
            absIMStoryTypeViewHolder.LJIILLIIL();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d3  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r20) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.feed.vh.IMMsgFeedViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
