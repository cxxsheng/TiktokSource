package com.ss.android.ugc.aweme.bigcard.component;

import X.C786302vS;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676850td2;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecUserBigCardServerDistributeComponentFactory implements IRecUserBigCardComponentFactory {
    public static RecUserBigCardServerDistributeComponentFactory LIZJ() {
        return new RecUserBigCardServerDistributeComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.component.IRecUserBigCardComponentFactory
    public final InterfaceC1676850td2 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RecUserBigCardServerDistributeComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.component.IRecUserBigCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!C786302vS.LIZ()) {
            return false;
        }
        AlienCardTemplateManager.LIZ.getClass();
        if ((!AlienCardTemplateManager.LJIL(feedParam) || ABManager.getInstance().getIntValue(true, "recommend_card_refactor_in_recommend_tab", 31744, 1) != 1) && !Intrinsics.areEqual(feedParam.getEventType(), "homepage_familiar")) {
            return false;
        }
        return true;
    }
}
