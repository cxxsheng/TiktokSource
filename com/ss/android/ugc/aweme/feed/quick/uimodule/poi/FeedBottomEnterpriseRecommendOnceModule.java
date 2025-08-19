package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C0AXQ;
import X.C10W6;
import X.C16DV;
import X.C20232513zM;
import X.C21577819Px;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.enterprise.store.Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendOncePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FeedBottomEnterpriseRecommendOnceModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomEnterpriseRecommendOnceModule";
    }

    public FeedBottomEnterpriseRecommendOnceModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomEnterpriseRecommendOncePresenter();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        C16DV.LIZ.getClass();
        String eventType2 = null;
        boolean zLJIL = C10W6.LJIL(aweme.getAuthor());
        FeedParam feedParamLJJ = params.LJJ();
        if (feedParamLJJ != null) {
            eventType2 = feedParamLJJ.getEventType();
        }
        if (zLJIL && TextUtils.equals("homepage_familiar", eventType2) && C20232513zM.LIZ(Scene.MARKETING_TOOLS_PUBLISH, C0AXQ.class) != null) {
            return 0;
        }
        return 8;
    }
}
