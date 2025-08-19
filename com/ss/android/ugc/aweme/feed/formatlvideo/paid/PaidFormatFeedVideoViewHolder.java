package com.ss.android.ugc.aweme.feed.formatlvideo.paid;

import X.C1318760kJT;
import X.C2378209Dl;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.SimpleUIModule;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.modules.PaidFormatBackgroundModule;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.modules.PaidLongVideoFeedRootModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PaidFormatFeedVideoViewHolder extends DynamicVideoViewHolder {
    public Aweme o4;
    public int p4;
    public int q4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 39;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.o4;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJIL() {
        super.LJJIJIL();
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.al1("feed_internal_event", this, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderDataChanged() {
        C2378209Dl c2378209Dl = C2378209Dl.LIZ;
        Aweme aweme = this.mAweme;
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        c2378209Dl.onVideoCardShowEvent(aweme);
        super.onViewHolderDataChanged();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        VideoControl videoControl;
        super.unBind();
        Aweme aweme = this.mAweme;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null) {
            videoControl.showProgressBar = this.p4;
            videoControl.draftProgressBar = this.q4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidFormatFeedVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031 A[PHI: r5
      0x0031: PHI (r5v1 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r5v0 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r5v0 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r5v5 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:3:0x0009, B:13:0x0029, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033 A[PHI: r5
      0x0033: PHI (r5v3 com.ss.android.ugc.aweme.feed.model.Aweme) = (r5v1 com.ss.android.ugc.aweme.feed.model.Aweme), (r5v0 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:16:0x0031, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = this;
            r4.o4 = r5
            java.lang.String r0 = r4.eventType
            boolean r0 = X.C09EF.LIZIZ(r0)
            r3 = 0
            if (r0 == 0) goto L31
            if (r5 == 0) goto L66
            boolean r1 = r5.isForwardAweme()
            r0 = 1
            if (r1 != r0) goto L33
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r4.U
            r2 = 0
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto L6c
            java.lang.String r1 = r0.getOperatorClzName()
        L23:
            java.lang.String r0 = "ExtDetailChatOperator"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L31
            if (r5 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r5.getForwardItem()
        L31:
            if (r5 == 0) goto L66
        L33:
            java.lang.String r0 = "paid_format_backup_aweme"
            java.lang.Object r2 = r5.getOtherParam(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            if (r2 != 0) goto L47
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r5.m838clone()
            r2.update(r5)
            r5.putOtherParams(r0, r2)
        L47:
            com.ss.ugc.aweme.LVideoBriefStruct r1 = r5.lvideoBrief
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r2.lvideoBrief
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L54
            r5.update(r2)
        L54:
            com.ss.android.ugc.aweme.feed.model.VideoControl r1 = r5.getVideoControl()
            if (r1 == 0) goto L66
            int r0 = r1.showProgressBar
            r4.p4 = r0
            int r0 = r1.draftProgressBar
            r4.q4 = r0
            r1.showProgressBar = r3
            r1.draftProgressBar = r3
        L66:
            super.bind(r5)
            return
        L6a:
            r5 = r2
            goto L66
        L6c:
            r1 = r2
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.formatlvideo.paid.PaidFormatFeedVideoViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        this.o4 = aweme;
        super.bind(aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder
    public final QUIModule LJLJL(final FeedPlayerModule playerModule, final FeedCoverModule coverModule) {
        Intrinsics.checkNotNullParameter(playerModule, "playerModule");
        Intrinsics.checkNotNullParameter(coverModule, "coverModule");
        final View view = this.F;
        final String str = this.eventType;
        return new SimpleUIModule(playerModule, coverModule, this, view, str) { // from class: com.ss.android.ugc.aweme.feed.formatlvideo.paid.PaidFormatFeedVideoViewHolder$getRootUiModule$1
            public final /* synthetic */ PaidFormatFeedVideoViewHolder f;

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final String moduleName() {
                return "PaidFormatFeedVideoViewHolder$getRootUiModule$1";
            }

            @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.SimpleUIModule
            public final List<QUIModule> LJIIZILJ() {
                return CollectionsKt__CollectionsKt.arrayListOf(new PaidFormatBackgroundModule(this.f), new PaidLongVideoFeedRootModule(this.f));
            }

            {
                Intrinsics.checkNotNull(view);
                Intrinsics.checkNotNull(str);
            }
        };
    }
}
