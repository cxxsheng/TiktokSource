package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.component;

import X.C2135308Ia;
import X.C2135408Ib;
import X.C21629419e5;
import X.InterfaceC1659530tB6;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.helper.MeteorVideoPlayStrategyHelper;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MeteorComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MeteorComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeteorComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
        if (c21629419e5 instanceof C2135408Ib) {
            this.a.feedPlayerContext().LJJIJL(getCurrentAweme(), true, null);
        } else {
            if (!(c21629419e5 instanceof C2135308Ia)) {
                return;
            }
            this.a.feedPlayerContext().LJJIJIL(((C2135308Ia) c21629419e5).LJJIJIL, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isMeteor()) {
            if (this.a.feedPlayerContext().LJIJJLI(aweme)) {
                DmtToast.makeNeutralToast(this.a.getContextP(), R.string.__res_0x7f111b08).show();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.a.getFeedParamP().getEventType());
                eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_pause_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.component.MeteorComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.component.MeteorComponent", "disableSingleClickOnce", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", "0");
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        String aid;
        String aid2;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        String aid3;
        MeteorVideoPlayStrategyHelper.LIZ.getClass();
        if (MeteorVideoPlayStrategyHelper.LIZIZ(i, aweme)) {
            return true;
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid2 = currentAweme.getAid();
        } else {
            aid2 = null;
        }
        if (!Intrinsics.areEqual(aid, aid2)) {
            return false;
        }
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class);
        } else {
            contentConsumptionViewHolderDelegate = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---lin--->  disableVideoPlayForMeteor   ");
        if (aweme != null) {
            aid3 = aweme.getAid();
        } else {
            aid3 = null;
        }
        sb.append(aid3);
        sb.append("        ");
        StringBuilderCache.release(sb);
        if (contentConsumptionViewHolderDelegate != null) {
            contentConsumptionViewHolderDelegate.disableVideoPlayForMeteor();
        }
        this.a.feedPlayerContext().LJJIJIL(null, true);
        return false;
    }
}
