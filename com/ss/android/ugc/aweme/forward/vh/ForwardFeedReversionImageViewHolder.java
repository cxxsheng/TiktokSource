package com.ss.android.ugc.aweme.forward.vh;

import X.C16EO;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.FullFeedImageViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ForwardFeedReversionImageViewHolder extends FullFeedImageViewHolder {

    /* renamed from: X, reason: collision with root package name */
    public final ViewStub f10254X;

    /* renamed from: Y, reason: collision with root package name */
    public View f10255Y;
    public Aweme Z;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.Z;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder
    public final Aweme LJIILIIL() {
        Aweme aweme = this.A;
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        return aweme;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r0.isDelete() != false) goto L10;
     */
    @Override // com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindView() {
        /*
            r2 = this;
            super.bindView()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.A
            if (r0 == 0) goto L33
            boolean r0 = r0.isForwardAweme()
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.A
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getForwardItem()
            if (r0 == 0) goto L24
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.A
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getForwardItem()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isDelete()
            if (r0 == 0) goto L41
        L24:
            android.view.View r0 = r2.f10255Y
            r1 = 0
            if (r0 == 0) goto L34
            r0.setVisibility(r1)
        L2c:
            com.ss.android.ugc.aweme.feed.ui.LongPressLayout r0 = r2.u
            if (r0 == 0) goto L33
            r0.setEnabled(r1)
        L33:
            return
        L34:
            android.view.ViewStub r0 = r2.f10254X
            if (r0 == 0) goto L3f
            android.view.View r0 = r0.inflate()
        L3c:
            r2.f10255Y = r0
            goto L2c
        L3f:
            r0 = 0
            goto L3c
        L41:
            com.ss.android.ugc.aweme.feed.ui.LongPressLayout r1 = r2.u
            if (r1 == 0) goto L49
            r0 = 1
            r1.setEnabled(r0)
        L49:
            android.view.View r1 = r2.f10255Y
            if (r1 == 0) goto L33
            r0 = 8
            r1.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.forward.vh.ForwardFeedReversionImageViewHolder.bindView():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForwardFeedReversionImageViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.f10254X = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.y_i_res_0x7f0aa504);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = this;
            r5.Z = r6
            java.lang.String r0 = r5.C
            boolean r0 = X.C09EF.LIZIZ(r0)
            r3 = 0
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r5.f9772J
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto L9d
            java.lang.String r1 = r0.getOperatorClzName()
        L19:
            java.lang.String r0 = "ExtDetailChatOperator"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La0
            if (r6 == 0) goto L9b
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r6.getForwardItem()
        L27:
            java.lang.String r0 = r5.C
            boolean r0 = X.C09EF.LIZIZ(r0)
            if (r0 == 0) goto L6a
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "im_video_play: forward vh bind: "
            r4.append(r0)
            if (r6 == 0) goto L99
            java.lang.String r0 = r6.getAid()
        L3e:
            r4.append(r0)
            java.lang.String r1 = ", "
            r4.append(r1)
            if (r2 == 0) goto L97
            java.lang.String r0 = r2.getAid()
        L4c:
            r4.append(r0)
            r4.append(r1)
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r5.f9772J
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto L95
            java.lang.String r0 = r0.getOperatorClzName()
        L60:
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
        L6a:
            if (r2 == 0) goto L78
            java.lang.String r0 = r2.getAid()
            if (r0 == 0) goto L78
            int r0 = r0.length()
            if (r0 != 0) goto L91
        L78:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "im_video_play: forward vh bind aweme err: "
            r1.append(r0)
            if (r6 == 0) goto L87
            java.lang.String r3 = r6.getAid()
        L87:
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
        L91:
            super.bind(r2)
            return
        L95:
            r0 = r3
            goto L60
        L97:
            r0 = r3
            goto L4c
        L99:
            r0 = r3
            goto L3e
        L9b:
            r2 = r3
            goto L27
        L9d:
            r1 = r3
            goto L19
        La0:
            r2 = r6
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.forward.vh.ForwardFeedReversionImageViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        Aweme aweme = this.A;
        if (aweme != null && aweme.isForwardAweme() && this.A.getForwardItem() != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", this.C);
            Aweme forwardItem = this.A.getForwardItem();
            Intrinsics.checkNotNull(forwardItem);
            eventMapBuilder.appendParam("repost_from_user_id", forwardItem.getAuthorUid());
            Aweme forwardItem2 = this.A.getForwardItem();
            Intrinsics.checkNotNull(forwardItem2);
            eventMapBuilder.appendParam("repost_from_group_id", forwardItem2.getAid());
            eventMapBuilder.appendParam("author_id", this.A.getAuthorUid());
            eventMapBuilder.appendParam("group_id", this.A.getAid());
            eventMapBuilder.appendParam("enter_from", this.C);
            eventMapBuilder.appendParam("log_pb", C16EO.LJJIIZ(this.f9772J.LIZLLL(), this.A));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("repost_bubble_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.forward.vh.ForwardFeedReversionImageViewHolder", "com.ss.android.ugc.aweme.forward.vh.ForwardFeedReversionImageViewHolder", "tryShowForwardGuide", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        this.Z = aweme;
        super.bind(aweme, i);
    }
}
