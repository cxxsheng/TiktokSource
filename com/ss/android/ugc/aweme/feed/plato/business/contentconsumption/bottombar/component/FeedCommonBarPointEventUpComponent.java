package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.component;

import X.C1320800kMl;
import X.C1690660tzJ;
import X.C1700060uET;
import X.InterfaceC1659530tB6;
import Y.AObserverS235S0100000_1;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.ALambdaS158S1100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedCommonBarPointEventUpComponent extends AbsFeedComponent {
    public long j;
    public long k;
    public C1700060uET l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedCommonBarPointEventUpComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        String value;
        QLiveData<String> qLiveData;
        C1700060uET c1700060uET = this.l;
        if (c1700060uET != null && (qLiveData = c1700060uET.a) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(value)) {
            this.j = SystemClock.elapsedRealtime();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCommonBarPointEventUpComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        String str;
        int i;
        VideoControl videoControl;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C1700060uET c1700060uET = this.l;
        if (c1700060uET != null && (qLiveData = c1700060uET.a) != null) {
            String value = qLiveData.getValue();
            boolean z = true;
            if (value != null && value.length() != 0) {
                if (FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(value)) {
                    long j = this.k;
                    if (j > 0) {
                        this.j = j;
                    }
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j2 = this.j;
                long j3 = jElapsedRealtime - j2;
                if (j2 != 0 && j3 > 0) {
                    String eventType = getEventType();
                    if (value == null) {
                        str = "";
                    } else {
                        str = value;
                    }
                    C1320800kMl.LIZIZ(j3, eventType, str, new ALambdaS158S1100000_33(this, value, 2));
                    if (j3 < 2000) {
                        if (value == null) {
                            value = "";
                        }
                        Aweme currentAweme = getCurrentAweme();
                        if (currentAweme != null && (videoControl = currentAweme.getVideoControl()) != null) {
                            i = videoControl.showProgressBar;
                        } else {
                            i = 0;
                        }
                        if (!LongerVideoSizeUtils.isHorizontal(getCurrentAweme()) && !LongerVideoSizeUtils.LIZ(getCurrentAweme())) {
                            z = false;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("from_page", value);
                        eventMapBuilderNewBuilder.appendParam("progress_bar_status", i);
                        eventMapBuilderNewBuilder.appendParam("is_landscape", Boolean.valueOf(z));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("false_touch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.util.BottomBarRelatedBuriedPointUtil", "com.ss.android.ugc.aweme.util.BottomBarRelatedBuriedPointUtil", "falseTouchEvent", "(Ljava/lang/String;IZ)V", "0");
                    }
                }
                this.j = 0L;
                this.k = 0L;
                C1700060uET c1700060uET2 = this.l;
                if (c1700060uET2 != null && (qLiveData3 = c1700060uET2.a) != null) {
                    qLiveData3.setValue("");
                }
                C1700060uET c1700060uET3 = this.l;
                if (c1700060uET3 != null && (qLiveData2 = c1700060uET3.b) != null) {
                    qLiveData2.setValue("");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1700060uET c1700060uET;
        FragmentActivity activity;
        C1700060uET c1700060uET2;
        QLiveData<String> qLiveData;
        FragmentActivity activity2;
        Fragment fragment = getFragment();
        if (fragment != null && (activity2 = fragment.getActivity()) != null) {
            c1700060uET = (C1700060uET) ViewModelProviders.of(activity2).get(C1700060uET.class);
        } else {
            c1700060uET = null;
        }
        this.l = c1700060uET;
        Fragment fragment2 = getFragment();
        if (fragment2 != null && (activity = fragment2.getActivity()) != null && (c1700060uET2 = this.l) != null && (qLiveData = c1700060uET2.a) != null) {
            qLiveData.observe(activity, new AObserverS235S0100000_1(this, 15));
        }
    }
}
