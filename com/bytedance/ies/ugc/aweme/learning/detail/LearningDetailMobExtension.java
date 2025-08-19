package com.bytedance.ies.ugc.aweme.learning.detail;

import X.C03B7;
import X.C1AI0;
import X.C8398039t;
import X.C928940aAj;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LearningDetailMobExtension extends DetailFeedMobExtension<DetailFeedParam> implements AnalysisStayTimeFragmentComponent.IEvent {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStart() {
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStop() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void sendEvent(long j) {
        StayTimeEvent stayTimeEvent = new StayTimeEvent();
        stayTimeEvent.LJJJJZ = String.valueOf(j);
        stayTimeEvent.LIZJ = "homepage_learn";
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        stayTimeEvent.LJ("learn_page", "learn_feed", c8398039t);
        stayTimeEvent.LJ("is_inner_play", ProfileManager.VERSION, c8398039t);
        C1AI0 c1ai0 = C1AI0.LIZIZ;
        String str = c1ai0.getRouteParams().c;
        if (str == null) {
            str = c1ai0.getRouteParams().f;
        }
        stayTimeEvent.LJFF("previous_enter_method", str);
        String str2 = c1ai0.getRouteParams().b;
        if (str2 == null) {
            str2 = c1ai0.getRouteParams().e;
        }
        stayTimeEvent.LJFF("previous_enter_from", str2);
        stayTimeEvent.LJFF("from_group_id", c1ai0.getRouteParams().d);
        stayTimeEvent.post();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        String str;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        trackParams.LIZJ(0, "is_cached", false, "default");
        trackParams.LIZJ(Integer.valueOf(getFeedContext().feedDataContext().getCurrentPosition()), "inner_rank", false, "default");
        HashMap<String, String> map = getFeedParam().logExtra;
        if (map != null) {
            str = map.get("outer_type");
        } else {
            str = null;
        }
        trackParams.LIZJ(str, "outer_type", false, "default");
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        C1AI0 c1ai0 = C1AI0.LIZIZ;
        if (loaderUtil.isNotNullOrEmpty(c1ai0.getRouteParams().c)) {
            trackParams.LIZJ(c1ai0.getRouteParams().c, "previous_enter_method", false, "default");
        }
        if (loaderUtil.isNotNullOrEmpty(c1ai0.getRouteParams().b)) {
            trackParams.LIZJ(c1ai0.getRouteParams().b, "previous_enter_from", false, "default");
        }
        if (loaderUtil.isNotNullOrEmpty(c1ai0.getRouteParams().d)) {
            trackParams.LIZJ(c1ai0.getRouteParams().d, "from_group_id", false, "default");
        }
        C928940aAj.LIZ(aweme, new ALambdaS950S0100000_13(trackParams, 10));
    }
}
