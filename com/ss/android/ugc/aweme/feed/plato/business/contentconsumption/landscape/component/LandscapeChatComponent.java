package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.C09EG;
import X.C1688800twJ;
import X.C1688920twV;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longvideoplus.settings.LongVideoAutoPlayNextSetting;
import com.ss.android.ugc.playerkit.session.SessionManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeChatComponent extends LandscapeBaseComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeChatComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final boolean LJLLI() {
        return ((C1688920twV) LongVideoAutoPlayNextSetting.LIZIZ.getValue()).LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeChatComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1688800twJ c1688800twJ = new C1688800twJ(defaultPara);
        String str = SessionManager.LJJIIZ.LJI().sourceId;
        if (str == null) {
            str = "";
        }
        c1688800twJ.LIZIZ("source_id", str);
        return c1688800twJ.LIZLLL(defaultPara.LIZIZ);
    }
}
