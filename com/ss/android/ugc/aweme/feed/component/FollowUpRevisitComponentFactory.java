package com.ss.android.ugc.aweme.feed.component;

import X.C1092630eQk;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FollowUpRevisitComponentFactory implements IBaseListFragmentComponentFactory {
    public static FollowUpRevisitComponentFactory LJJIIJ() {
        return new FollowUpRevisitComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.component.FollowUpRevisitComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FollowUpRevisitComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_mediumvideo")) {
            return C1092630eQk.LIZ;
        }
        if (!FollowUpPlaybackSequenceExperiment.LIZIZ()) {
            return false;
        }
        String eventType = feedParam.getEventType();
        String tabName = feedParam.getTabName();
        if ((Intrinsics.areEqual(eventType, "personal_homepage") && Intrinsics.areEqual(tabName, "collection")) || (Intrinsics.areEqual(eventType, "douyinselect_homepage_my_tab") && (Intrinsics.areEqual(tabName, "preview_card_collection") || Intrinsics.areEqual(tabName, "collection_second_page")))) {
            z = true;
        } else {
            z = false;
        }
        boolean zAreEqual = Intrinsics.areEqual(eventType, "watch_later_play");
        if (!z && !zAreEqual) {
            return false;
        }
        return true;
    }
}
