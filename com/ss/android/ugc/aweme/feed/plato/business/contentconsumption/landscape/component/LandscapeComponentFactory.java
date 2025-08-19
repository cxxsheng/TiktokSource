package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LandscapeComponentFactory implements IBaseListFragmentComponentFactory {
    public static LandscapeComponentFactory LJJIIJ() {
        return new LandscapeComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LandscapeComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "compilation_play") && !Intrinsics.areEqual(feedParam.getEventType(), "playlet") && !Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") && !Intrinsics.areEqual(feedParam.getEventType(), "personal_homepage") && !Intrinsics.areEqual(feedParam.getEventType(), "others_homepage") && !Intrinsics.areEqual(feedParam.getEventType(), "related_video_page") && !Intrinsics.areEqual(feedParam.getEventType(), "homepage_mediumvideo") && !Intrinsics.areEqual(feedParam.getEventType(), "chat") && !Intrinsics.areEqual(feedParam.getEventType(), "general_search") && !Intrinsics.areEqual(feedParam.getEventType(), "search_result") && !Intrinsics.areEqual(feedParam.getEventType(), "theater_detaillist")) {
            return true;
        }
        return false;
    }
}
