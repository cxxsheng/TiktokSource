package com.bytedance.ies.ugc.aweme.hangout.utils;

import X.C2038007rr;
import Y.AObjectS118S0300000_4;
import Y.AObjectS66S0200000_4;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HangoutComponentExtension extends DetailFeedComponentExtension<FeedParam> {
    public long clickTimeStamp = System.currentTimeMillis();
    public long fakeCoverLoadTime = -1;
    public long firstFrameTimeStamp;
    public boolean reported;

    public final long getFakeCoverLoadTime() {
        return this.fakeCoverLoadTime;
    }

    public final long getFirstFrameTimeStamp() {
        return this.firstFrameTimeStamp;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<FeedParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<FeedParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        detailFeedComponentGroup.addComponent(new HangoutLifecycleComponent(this, detailFeedComponentGroup.getDetailFeedContext()));
        return detailFeedComponentGroup;
    }

    public final void setFakeCoverLoadTime(long j) {
        this.fakeCoverLoadTime = j;
    }

    public final void setFirstFrameTimeStamp(long j) {
        this.firstFrameTimeStamp = j;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    public final void mobRenderFirstFrame(int i) {
        if (this.reported) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.firstFrameTimeStamp = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - this.clickTimeStamp;
        String str = getFeedParam().extra.get("is_first_click");
        if (str == null) {
            str = "0";
        }
        String str2 = getFeedParam().extra.get("from_still_time");
        if (str2 == null) {
            str2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String str3 = getFeedParam().extra.get("is_occupied");
        if (str3 == null) {
            str3 = "0";
        }
        String enterFrom = getFeedParam().getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        String awemeType = getFeedParam().getAwemeType();
        long j2 = this.fakeCoverLoadTime;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        eventMapBuilderNewBuilder.appendParam("is_first_click", str);
        eventMapBuilderNewBuilder.appendParam("from_still_duration", str2);
        eventMapBuilderNewBuilder.appendParam("has_fake_cover", "0");
        eventMapBuilderNewBuilder.appendParam("click_to_first_frame_time", j);
        eventMapBuilderNewBuilder.appendParam("fake_cover_load_time", j2);
        eventMapBuilderNewBuilder.appendParam("report_status", i);
        eventMapBuilderNewBuilder.appendParam("is_occupied", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_click_to_first_frame_monitor", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobHangoutEnterVideoDetailOnFirstFrame", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJILjava/lang/String;)V", "0");
        this.reported = true;
    }

    public final class HangoutLifecycleComponent extends AbsDetailFeedComponent<FeedParam> {
        public final /* synthetic */ HangoutComponentExtension b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HangoutLifecycleComponent(HangoutComponentExtension hangoutComponentExtension, IDetailFeedContext<FeedParam> context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.b = hangoutComponentExtension;
        }

        @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
        public final void afterOnViewCreated(View view, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.afterOnViewCreated(view, bundle);
            Fragment fragmentP = this.b.getFeedContext().getFragmentP();
            if (fragmentP == null) {
                return;
            }
            QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(fragmentP).get(QPlayVM.class);
            qPlayVM.c.observe(fragmentP, new AObjectS66S0200000_4(qPlayVM, this.b, 1));
        }

        @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
        public final void beforeOnViewCreated(View view, Bundle bundle) {
            LifecycleOwner viewLifecycleOwner;
            Intrinsics.checkNotNullParameter(view, "view");
            C2038007rr c2038007rr = (C2038007rr) LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this.b.getDetailFeedContext(), 48)).getValue();
            Fragment fragmentP = this.b.getFeedContext().getFragmentP();
            if (fragmentP != null && (viewLifecycleOwner = fragmentP.getViewLifecycleOwner()) != null) {
                c2038007rr.a.observe(viewLifecycleOwner, new AObjectS118S0300000_4(this.b, c2038007rr, 1));
            }
        }
    }
}
