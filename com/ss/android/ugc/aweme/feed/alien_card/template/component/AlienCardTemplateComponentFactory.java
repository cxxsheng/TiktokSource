package com.ss.android.ugc.aweme.feed.alien_card.template.component;

import X.C1675600tb1;
import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardOnlyMainActivityOpt;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateDownGradeSetting;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AlienCardTemplateComponentFactory implements IBaseListFragmentComponentFactory {
    public static AlienCardTemplateComponentFactory LJJIIJ() {
        return new AlienCardTemplateComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AlienCardTemplateComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (AlienCardTemplateDownGradeSetting.LIZ()) {
            return false;
        }
        if (!((Boolean) AlienCardOnlyMainActivityOpt.LIZ.getValue()).booleanValue()) {
            return true;
        }
        Set<String> set = C1675600tb1.LIZ;
        String eventType = feedParam.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (!C1675600tb1.LIZ.contains(eventType)) {
            return false;
        }
        return true;
    }
}
