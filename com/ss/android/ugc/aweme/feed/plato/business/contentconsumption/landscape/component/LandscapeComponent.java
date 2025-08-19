package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.C1688920twV;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.longvideoplus.settings.LongVideoAutoPlayNextSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeComponent extends LandscapeBaseComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final boolean LJLLI() {
        return ((C1688920twV) LongVideoAutoPlayNextSetting.LIZIZ.getValue()).LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
