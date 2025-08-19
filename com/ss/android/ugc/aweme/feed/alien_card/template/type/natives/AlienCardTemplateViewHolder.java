package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives;

import X.C1226190huA;
import X.C1674180tYj;
import X.C1674200tYl;
import X.C1675190taM;
import X.C1675200taN;
import X.C1675280taV;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTRootModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class AlienCardTemplateViewHolder extends DynamicVideoViewHolder {
    public final VideoViewHolderProducerParams o4;
    public QUIManager p4;
    public Long q4;
    public C1675280taV r4;

    public final Long LJLLI() {
        String eventType;
        FeedParam feedParamP;
        Long l = this.q4;
        if (l == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        this.q4 = null;
        Aweme aweme = this.mAweme;
        InterfaceC1659530tB6 interfaceC1659530tB6 = getVideoItemParams().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        } else {
            eventType = null;
        }
        C1675190taM.LJIILIIL(aweme, eventType, jCurrentTimeMillis, null);
        return Long.valueOf(jCurrentTimeMillis);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJIL() {
        Fragment fragment;
        C1675280taV c1675280taV;
        super.LJJIJIL();
        if (this.k4 != null && this.p4 == null) {
            QUIManager qUIManager = new QUIManager();
            this.r4 = new C1675280taV(qUIManager);
            LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
            if (localTestApi != null && localTestApi.isOpenAlienCardInsertTestTool() && (fragment = this.M) != null && (c1675280taV = this.r4) != null) {
                c1675280taV.LIZJ = (C1226190huA) ViewModelProviders.of(fragment).get(C1226190huA.class);
            }
            View mQuickRoot = this.F;
            Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
            FrameLayout frameLayout = this.k4;
            Intrinsics.checkNotNull(frameLayout);
            C1675280taV c1675280taV2 = this.r4;
            Intrinsics.checkNotNull(c1675280taV2);
            ACTRootModule aCTRootModule = new ACTRootModule(mQuickRoot, frameLayout, c1675280taV2);
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init((QUIModule) aCTRootModule, mContext, true);
            this.p4 = qUIManager;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        String aid;
        FeedEventCardInfo feedEventCardInfo;
        super.LJLIL();
        QUIManager qUIManager = this.p4;
        if (qUIManager != null) {
            qUIManager.unbind(ACTRootModule.class);
        }
        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
        Aweme aweme = this.mAweme;
        alienCardTemplateManager.getClass();
        AlienCardTemplateManager.LJJIIZ(150, aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBind: ");
        sb.append(this.eventType);
        sb.append(", aid:");
        Aweme aweme2 = this.mAweme;
        String str = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", businessId:");
        Aweme aweme3 = this.mAweme;
        if (aweme3 != null && (feedEventCardInfo = aweme3.feedEventCardInfo) != null) {
            str = feedEventCardInfo.businessId;
        }
        sb.append(str);
        LJLL(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        String aid;
        ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
        C1674180tYj.LIZIZ(this.mAweme, "un_select");
        super.onViewHolderUnSelected();
        Long lLJLLI = LJLLI();
        C1675200taN.LJFF = false;
        C1675200taN.LIZLLL = 0L;
        C1675200taN.LJ = 0L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnSelected: ");
        sb.append(this.eventType);
        sb.append(", aid:");
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", duration:");
        sb.append(lLJLLI);
        LJLL(StringBuilderCache.release(sb));
        Aweme aweme2 = this.mAweme;
        C1674180tYj.LIZLLL(aweme2, "un_select");
        FpsMonitorFactory.Companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("feed_card_template");
        if (fpsMonitorLIZ != null) {
            fpsMonitorLIZ.stop();
        }
        C1674180tYj.LJI(aweme2, "feed_card_template_show_perf");
    }

    public final void LJLL(String str) {
        CrashlyticsWrapper.log(4, "AlienCardTemplateViewHolder", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlienCardTemplateViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.o4 = params;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        String aid;
        super.handlePauseP(c1690660tzJ);
        Long lLJLLI = LJLLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP: ");
        sb.append(this.eventType);
        sb.append(", aid:");
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", duration:");
        sb.append(lLJLLI);
        LJLL(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        String aid;
        super.handleResumeP(c1690660tzJ);
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.q4 = lValueOf;
        C1675200taN.LIZLLL(this.o4.LIZLLL, lValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP: ");
        sb.append(this.eventType);
        sb.append(", aid:");
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        LJLL(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        String aid;
        String str;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo;
        C1674180tYj.LIZIZ(aweme, "bind");
        super.bind(aweme);
        AlienCardTemplateManager.LIZ.getClass();
        AlienCardTemplateManager.LJJIIZ(50, aweme);
        QUIManager qUIManager = this.p4;
        if (qUIManager != null) {
            qUIManager.bind(ACTRootModule.class, this.H2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind: ");
        sb.append(this.eventType);
        sb.append(", aid:");
        String imprId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", businessId:");
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
            str = feedEventCardInfo.businessId;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", logId:");
        if (aweme != null && (logPbBean = aweme.logPb) != null) {
            imprId = logPbBean.getImprId();
        }
        sb.append(imprId);
        LJLL(StringBuilderCache.release(sb));
        C1674180tYj.LIZLLL(aweme, "bind");
        C1674180tYj.LJI(aweme, "feed_card_template_bind_perf");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String eventType;
        Long lValueOf;
        FeedParam feedParamP;
        String str;
        ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
        Aweme aweme = this.mAweme;
        C1674180tYj.LIZIZ(aweme, "select");
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("feed_card_template");
        String aid = null;
        if ((aweme instanceof Aweme) && aweme != null) {
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo == null || (str = feedEventCardInfo.businessId) == null) {
                str = "";
            }
            fpsMonitorCreate.putExtra("alien_card_business_id", str);
        }
        fpsMonitorCreate.start();
        super.onViewHolderSelected(i);
        this.q4 = Long.valueOf(System.currentTimeMillis());
        C1675200taN.LIZJ = 0L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1675200taN.LIZLLL = jCurrentTimeMillis;
        C1675200taN.LJ = jCurrentTimeMillis;
        InterfaceC1659530tB6 interfaceC1659530tB6 = getVideoItemParams().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        } else {
            eventType = null;
        }
        String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(this.o4.LIZLLL.getFragmentP()));
        if (Intrinsics.areEqual(eventType, "homepage_hot")) {
            AlienCardTemplateManager.LIZ.getClass();
            lValueOf = Long.valueOf(AlienCardTemplateManager.LJ - 1);
        } else {
            lValueOf = null;
        }
        C1675190taM.LJIIL(this.mAweme, eventType, pageId, lValueOf, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderSelected: ");
        sb.append(this.eventType);
        sb.append(", aid:");
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        sb.append(aid);
        LJLL(StringBuilderCache.release(sb));
        C1674180tYj.LIZLLL(this.mAweme, "select");
    }
}
