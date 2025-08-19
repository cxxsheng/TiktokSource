package com.ss.android.ugc.aweme.live.feedpage;

import X.C917840Zsp;
import X.C917850Zsq;
import X.C931360aEd;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePreviewPredictComponent extends AutoNextBaseComponent {
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11034m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LivePreviewPredictComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePreviewPredictComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        int i2;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && currentAweme.isLive()) {
            this.f11034m++;
        }
        if (!C917850Zsq.LIZIZ(this.a.getFeedParamP().getEventType())) {
            return;
        }
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        int checkPosition = C917850Zsq.LIZ.getCheckPosition() + 1;
        if (!Intrinsics.areEqual(this.k, "DOWN") && i != 0) {
            i2 = i - checkPosition;
        } else {
            i2 = i + checkPosition;
        }
        if (i2 <= listV3.size() - 1 && i2 >= 0) {
            Aweme aweme = listV3.get(i2);
            if (aweme.isLive()) {
                C917840Zsp.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(aweme), new JSONObject().putOpt("predict_type", 2).putOpt("enter_from_merge", this.a.getFeedParamP().getEventType()).putOpt("predict_count", Integer.valueOf(this.f11034m)).putOpt("consumed_live_preview_count", Integer.valueOf(this.f11034m)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.l++;
        if (!C917850Zsq.LIZ(this.a.getFeedParamP().getEventType())) {
            return;
        }
        C917840Zsp.LIZJ(list, new JSONObject().putOpt("predict_type", 1).putOpt("has_more", C931360aEd.LJFF(Boolean.valueOf(z))).putOpt("enter_from_merge", this.a.getFeedParamP().getEventType()).putOpt("predict_count", Integer.valueOf(this.l)).putOpt("consumed_live_preview_count", Integer.valueOf(this.f11034m)));
    }
}
