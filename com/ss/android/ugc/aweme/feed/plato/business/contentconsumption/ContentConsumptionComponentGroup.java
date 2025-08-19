package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption;

import X.C551790Ldm;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.duetsing.DuetSingComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.component.MeteorComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component.PaidLiveComponent;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import com.ss.android.ugc.aweme.feed.service.FeedComponentServiceImpl;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "直接使用IBaseListFragmentComponentFactory")
/* loaded from: classes40.dex */
public final class ContentConsumptionComponentGroup extends FeedComponentGroup {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ContentConsumptionComponentGroup";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentConsumptionComponentGroup(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LJJZ(new MeteorComponent(context));
        AbsFeedComponent absFeedComponentLJIIL = FeedComponentServiceImpl.LIZ().LJIIL(context);
        if (absFeedComponentLJIIL != null) {
            LJJZ(absFeedComponentLJIIL);
        }
        LJJZ(new PaidLiveComponent(context));
        if (C551790Ldm.LIZ(context.getFeedParamP())) {
            LJJZ(new DuetSingComponent(context));
        }
    }
}
