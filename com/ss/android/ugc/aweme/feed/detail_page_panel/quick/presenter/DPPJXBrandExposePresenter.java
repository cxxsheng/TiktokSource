package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter;

import X.C03MP;
import X.C1080250e6m;
import X.C1225190hsY;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DPPJXBrandExposePresenter extends C1225190hsY {

    /* renamed from: t, reason: collision with root package name */
    public boolean f9858t;
    public final Map<String, Boolean> s = new LinkedHashMap();
    public long u = -1;
    public String v = "";

    public final void LJJJLL() {
        boolean z;
        Collection collectionValues = ((LinkedHashMap) this.s).values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            z = true;
        } else {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        if (this.f9858t != z) {
            if (z) {
                if (this.u <= 0) {
                    this.u = SystemClock.elapsedRealtime();
                }
            } else {
                if (this.u > 0) {
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("brand_type", this.v), TuplesKt.to("show_type", "midpage_label"), TuplesKt.to("scene_type", "title_panel"), TuplesKt.to("enter_from", LJJIZ().getEventType()), TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - this.u)), TuplesKt.to("item_id", LJJIZ().getAweme().getAid()));
                    mapHashMapOf.putAll(C1080250e6m.LIZIZ(LJJIZ().getAweme(), LJJIZ().getEventType()).LIZ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("douyin_select_brand_show_time", mapHashMapOf, "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXBrandExposePresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXBrandExposePresenter", "mobExposeTime", "(J)V", "0");
                }
                this.u = -1L;
            }
        }
        this.f9858t = z;
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        String str;
        LabelCandidate feedLabelCandidate;
        LabelCandidate feedLabelCandidate2;
        super.LJJJJJL(qModel);
        if (!(qModel instanceof DetailPagePanelParams)) {
            return;
        }
        DetailPagePanelParams detailPagePanelParams = (DetailPagePanelParams) qModel;
        Aweme aweme = detailPagePanelParams.getAweme();
        String str2 = null;
        if (aweme != null && (feedLabelCandidate2 = aweme.getFeedLabelCandidate()) != null) {
            str = feedLabelCandidate2.businessId;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "daily_recommend")) {
            this.v = "daily_select";
        } else {
            Aweme aweme2 = detailPagePanelParams.getAweme();
            if (aweme2 != null && (feedLabelCandidate = aweme2.getFeedLabelCandidate()) != null) {
                str2 = feedLabelCandidate.businessId;
            }
            if (Intrinsics.areEqual(str2, "weekly_recommend")) {
                this.v = "weekly_select";
            }
        }
        if (this.v.length() == 0) {
            return;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLLIIJI = detailPagePanelParams.LLIIJI();
        if (detailPagePanelViewModelLLIIJI != null) {
            detailPagePanelViewModelLLIIJI.q.observe(detailPagePanelParams.a, new C03MP(new ALambdaS492S0200000_19(detailPagePanelViewModelLLIIJI, this, 78)));
            detailPagePanelViewModelLLIIJI.b.observe(detailPagePanelParams.a, new C03MP(new ALambdaS903S0100000_19(this, 457)));
        }
        LJJJLL();
        JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
        if (jXBrandExposeServiceLJ != null) {
            String str3 = this.v;
            String eventType = LJJIZ().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            jXBrandExposeServiceLJ.LIZLLL(str3, "midpage_label", "title_panel", eventType, LJJIZ().getAweme().getAid(), C1080250e6m.LIZIZ(LJJIZ().getAweme(), LJJIZ().getEventType()));
        }
    }
}
