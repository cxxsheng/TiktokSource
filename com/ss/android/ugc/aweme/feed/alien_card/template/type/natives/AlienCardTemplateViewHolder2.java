package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives;

import X.C1675190taM;
import X.C1675200taN;
import X.C1675600tb1;
import X.C1690660tzJ;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Set;

/* loaded from: classes28.dex */
public final class AlienCardTemplateViewHolder2 extends DynamicSimplePlayerViewHolder {
    public Long c;

    public AlienCardTemplateViewHolder2() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean enableVideoPlay() {
        Set<String> set = C1675600tb1.LIZ;
        if (this.a == null) {
            return false;
        }
        return true;
    }

    public final Long LIZLLL() {
        Long l = this.c;
        if (l == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        this.c = null;
        C1675190taM.LJIILIIL(this.a, null, jCurrentTimeMillis, null);
        return Long.valueOf(jCurrentTimeMillis);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        Long lLIZLLL = LIZLLL();
        C1675200taN.LJFF = false;
        C1675200taN.LIZLLL = 0L;
        C1675200taN.LJ = 0L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnSelected: ");
        String aid = null;
        sb.append((String) null);
        sb.append(", aid:");
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(", duration:");
        sb.append(lLIZLLL);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LIZJ(String str) {
        CrashlyticsWrapper.log(4, "AlienCardTemplateViewHolder", str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        super.handleResumeP(c1690660tzJ);
        this.c = Long.valueOf(System.currentTimeMillis());
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        this.c = Long.valueOf(System.currentTimeMillis());
        C1675200taN.LIZJ = 0L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1675200taN.LIZLLL = jCurrentTimeMillis;
        C1675200taN.LJ = jCurrentTimeMillis;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        Long lLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP: ");
        String aid = null;
        sb.append((String) null);
        sb.append(", aid:");
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(", duration:");
        sb.append(lLIZLLL);
        LIZJ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        String aid;
        String str;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo;
        super.bind(aweme);
        AlienCardTemplateManager.LIZ.getClass();
        AlienCardTemplateManager.LJJIIZ(50, aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind: ");
        String imprId = null;
        sb.append((String) null);
        sb.append(", aid:");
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
        LIZJ(StringBuilderCache.release(sb));
    }
}
