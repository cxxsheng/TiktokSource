package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.aliencard;

import X.C1674180tYj;
import X.C1674200tYl;
import X.C1674280tYt;
import android.content.Context;
import com.bytedance.ies.hunter.base.IHunterView;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTrackAddParamConfig;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class AlienCardViewHolder extends BulletVideoViewHolder {
    public static final /* synthetic */ int v4 = 0;
    public C1674280tYt s4;
    public final Lazy t4;
    public volatile boolean u4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder
    public final BulletHolderContainerView LJLL() {
        Context context = this.I;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1674280tYt c1674280tYt = new C1674280tYt(context);
        this.s4 = c1674280tYt;
        return c1674280tYt;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, X.InterfaceC1653530t1Q
    public final String getLoadType() {
        IHunterView.LoadType hunterLoadType;
        String type;
        C1674280tYt c1674280tYt = this.s4;
        if (c1674280tYt == null || (hunterLoadType = c1674280tYt.getHunterLoadType()) == null || (type = hunterLoadType.getType()) == null) {
            return "unknown";
        }
        return type;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
        C1674180tYj.LIZIZ(this.mAweme, "un_select");
        super.onViewHolderUnSelected();
        this.u4 = false;
        Aweme aweme = this.mAweme;
        C1674180tYj.LIZLLL(aweme, "un_select");
        FpsMonitorFactory.Companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("feed_card_template");
        if (fpsMonitorLIZ != null) {
            fpsMonitorLIZ.stop();
        }
        C1674180tYj.LJI(aweme, "feed_card_template_show_perf");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        super.unBind();
        VerticalViewPager verticalViewPagerLJFF = this.o4.LIZLLL.feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            Object value = this.t4.getValue();
            if (verticalViewPagerLJFF.C4.contains(value)) {
                verticalViewPagerLJFF.C4.remove(value);
            }
        }
        this.u4 = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlienCardViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.t4 = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 271));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        Object value;
        String aid;
        C1674180tYj.LIZIZ(aweme, "bind");
        if (AlienCardTrackAddParamConfig.LIZ().LIZ()) {
            AlienCardTemplateManager.LIZ.getClass();
            if (aweme != null && (aid = aweme.getAid()) != null) {
                Map<String, Integer> map = AlienCardTemplateManager.LJIIJ;
                Integer num = (Integer) ((LinkedHashMap) map).get(aid);
                int iIntValue = 1;
                if (num != null) {
                    iIntValue = 1 + num.intValue();
                }
                map.put(aid, Integer.valueOf(iIntValue));
            }
        }
        super.bind(aweme);
        VerticalViewPager verticalViewPagerLJFF = this.o4.LIZLLL.feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null && (value = this.t4.getValue()) != null) {
            verticalViewPagerLJFF.C4.add(value);
        }
        C1674180tYj.LIZLLL(aweme, "bind");
        C1674180tYj.LJI(aweme, "feed_card_template_bind_perf");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) throws JSONException {
        String aid;
        int iIntValue;
        String str;
        ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
        Aweme aweme = this.mAweme;
        C1674180tYj.LIZIZ(aweme, "select");
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("feed_card_template");
        if ((aweme instanceof Aweme) && aweme != null) {
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo == null || (str = feedEventCardInfo.businessId) == null) {
                str = "";
            }
            fpsMonitorCreate.putExtra("alien_card_business_id", str);
        }
        fpsMonitorCreate.start();
        if (AlienCardTrackAddParamConfig.LIZ().LIZ()) {
            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
            Aweme aweme2 = this.mAweme;
            alienCardTemplateManager.getClass();
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                Map<String, Integer> map = AlienCardTemplateManager.LJIIIZ;
                Integer num = (Integer) ((LinkedHashMap) map).get(aid);
                if (num != null) {
                    iIntValue = num.intValue() + 1;
                } else {
                    iIntValue = 1;
                }
                map.put(aid, Integer.valueOf(iIntValue));
            }
        }
        if (!this.u4) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cellVisibleTime", System.currentTimeMillis());
            LJLLI("cellVisible", jSONObject);
            this.u4 = true;
        }
        super.onViewHolderSelected(i);
        C1674180tYj.LIZLLL(this.mAweme, "select");
    }

    public final void LJLLI(String name, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1674280tYt c1674280tYt = this.s4;
        if (c1674280tYt != null) {
            c1674280tYt.LJIILIIL(c1674280tYt.LJIILJJIL(name, jSONObject));
        }
    }
}
