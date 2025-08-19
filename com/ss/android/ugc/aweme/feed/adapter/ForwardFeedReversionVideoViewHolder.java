package com.ss.android.ugc.aweme.feed.adapter;

import X.C09EF;
import X.C1653400t1D;
import X.C16EO;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ForwardFeedReversionVideoViewHolder extends FullFeedVideoViewHolder {
    public final ViewStub k4;
    public View l4;
    public Aweme m4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.m4;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() {
        super.unBind();
        VideoPinchViewContainer videoPinchViewContainer = this.D;
        if (videoPinchViewContainer != null) {
            videoPinchViewContainer.setBackgroundResource(0);
            videoPinchViewContainer.setRadius(0.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean isIMScene() {
        Aweme aweme;
        String operatorClzName;
        FeedParam feedParamLJ;
        if (SettingsManager.getInstance().getIntValue("forward_post_play_fix_vh_in_im", 1) == 1 && C09EF.LIZIZ(this.eventType) && (aweme = this.m4) != null && aweme.isForwardAweme()) {
            BaseFeedPageParams baseFeedPageParams = this.U;
            if (baseFeedPageParams != null && (feedParamLJ = baseFeedPageParams.LJ()) != null) {
                operatorClzName = feedParamLJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r0.isDelete() != false) goto L10;
     */
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bindView() {
        /*
            r2 = this;
            super.bindView()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.mAweme
            if (r0 == 0) goto L37
            boolean r0 = r0.isForwardAweme()
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.mAweme
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getForwardItem()
            if (r0 == 0) goto L24
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.mAweme
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getForwardItem()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isDelete()
            if (r0 == 0) goto L45
        L24:
            android.view.View r1 = r2.l4
            if (r1 == 0) goto L38
            r0 = 0
            r1.setVisibility(r0)
        L2c:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r2.H0
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.i5
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.postValue(r0)
        L37:
            return
        L38:
            android.view.ViewStub r0 = r2.k4
            if (r0 == 0) goto L43
            android.view.View r0 = r0.inflate()
        L40:
            r2.l4 = r0
            goto L2c
        L43:
            r0 = 0
            goto L40
        L45:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r2.H0
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.i5
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
        L50:
            android.view.View r1 = r2.l4
            if (r1 == 0) goto L37
            r0 = 8
            r1.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder.bindView():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForwardFeedReversionVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.k4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.y_i_res_0x7f0aa504);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bind(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            r7.m4 = r8
            java.lang.String r0 = r7.eventType
            boolean r0 = X.C09EF.LIZIZ(r0)
            r1 = 1
            r5 = 0
            if (r0 == 0) goto Lf2
            if (r8 == 0) goto Lf2
            boolean r0 = r8.isForwardAweme()
            if (r0 != r1) goto Lf2
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r7.U
            if (r0 == 0) goto Lef
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto Lef
            java.lang.String r1 = r0.getOperatorClzName()
        L22:
            java.lang.String r0 = "ExtDetailChatOperator"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lf2
            if (r8 == 0) goto Lec
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r8.getForwardItem()
        L30:
            java.lang.String r0 = r7.eventType
            boolean r0 = X.C09EF.LIZIZ(r0)
            java.lang.String r3 = "ForwardFeedReversionVideoViewHolder"
            r2 = 4
            if (r0 == 0) goto L76
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "im_video_play: forward vh bind: "
            r6.append(r0)
            if (r8 == 0) goto Le9
            java.lang.String r0 = r8.getAid()
        L4a:
            r6.append(r0)
            java.lang.String r1 = ", "
            r6.append(r1)
            if (r4 == 0) goto Le6
            java.lang.String r0 = r4.getAid()
        L58:
            r6.append(r0)
            r6.append(r1)
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r7.U
            if (r0 == 0) goto Le4
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto Le4
            java.lang.String r0 = r0.getOperatorClzName()
        L6c:
            r6.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r3, r0)
        L76:
            if (r4 == 0) goto L84
            java.lang.String r0 = r4.getAid()
            if (r0 == 0) goto L84
            int r0 = r0.length()
            if (r0 != 0) goto L9d
        L84:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "im_video_play: forward vh bind aweme err: "
            r1.append(r0)
            if (r8 == 0) goto L93
            java.lang.String r5 = r8.getAid()
        L93:
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r3, r0)
        L9d:
            super.bind(r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.mAweme
            if (r0 == 0) goto Le3
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto Le3
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.getOriginCover()
            if (r2 == 0) goto Le3
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.H2
            com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView r0 = r0.mBaseFeedPlayerView
            if (r0 == 0) goto Lb9
            r0.getVideoView()
        Lb9:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.mAweme
            boolean r0 = X.C21629519e6.LJIJI(r0)
            if (r0 == 0) goto Le3
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.mAweme
            boolean r0 = X.C21629519e6.LJIL(r0)
            if (r0 != 0) goto Le3
            X.1ISK r1 = X.C1ISK.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.mAweme
            boolean r0 = r1.LJIILJJIL(r0)
            if (r0 != 0) goto Le3
            X.08hE r0 = X.C2227308hI.LIZ(r2)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            X.0tfc r0 = new X.0tfc
            r0.<init>()
            r1.loadBitmap(r0)
        Le3:
            return
        Le4:
            r0 = r5
            goto L6c
        Le6:
            r0 = r5
            goto L58
        Le9:
            r0 = r5
            goto L4a
        Lec:
            r4 = r5
            goto L30
        Lef:
            r1 = r5
            goto L22
        Lf2:
            r4 = r8
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.FullFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.isForwardAweme() && this.mAweme.getForwardItem() != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", LJIILJJIL());
            Aweme forwardItem = this.mAweme.getForwardItem();
            Intrinsics.checkNotNull(forwardItem);
            eventMapBuilder.appendParam("repost_from_user_id", forwardItem.getAuthorUid());
            Aweme forwardItem2 = this.mAweme.getForwardItem();
            Intrinsics.checkNotNull(forwardItem2);
            eventMapBuilder.appendParam("repost_from_group_id", forwardItem2.getAid());
            eventMapBuilder.appendParam("author_id", this.mAweme.getAuthorUid());
            eventMapBuilder.appendParam("group_id", this.mAweme.getAid());
            eventMapBuilder.appendParam("enter_from", LJIILJJIL());
            eventMapBuilder.appendParam("log_pb", C16EO.LJJIIZ(this.U.LIZLLL(), this.mAweme));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("repost_bubble_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder", "com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder", "tryShowForwardGuide", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme, int i) {
        this.m4 = aweme;
        super.bind(aweme, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForwardFeedReversionVideoViewHolder(VideoViewHolderProducerParams params, C1653400t1D provider) {
        super(params, provider);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.k4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.y_i_res_0x7f0aa504);
    }
}
