package com.ss.android.ugc.aweme.continueplay;

import X.C1690660tzJ;
import X.C1693360u3f;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ContinuePlayComponent extends AbsFeedComponent {
    public Aweme j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ContinuePlayComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        C1693360u3f.LIZ(LJJZ());
    }

    public final String LJJZ() {
        String eventType;
        FeedParam paramP = this.a.getParamP();
        if (paramP != null) {
            eventType = paramP.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "personal_homepage")) {
            FeedParam paramP2 = this.a.getParamP();
            if (paramP2 == null) {
                return null;
            }
            return paramP2.getTabName();
        }
        return eventType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinuePlayComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        RevisitSceneStrategy revisitSceneStrategy = RevisitSceneStrategy.LIZ;
        Aweme currentAweme = getCurrentAweme();
        String strLJJZ = LJJZ();
        revisitSceneStrategy.getClass();
        RevisitSceneStrategy.LIZJ(currentAweme, strLJJZ);
        String str = C1693360u3f.LIZ;
        C1693360u3f.LIZ = "";
        String strLJJZ2 = LJJZ();
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            aid = currentAweme2.getAid();
        } else {
            aid = null;
        }
        C1693360u3f.LJIIIIZZ(strLJJZ2, aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        String tabName;
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        String str = C1693360u3f.LIZ;
        FeedParam paramP = this.a.getParamP();
        if (paramP == null || (tabName = paramP.getTabName()) == null) {
            tabName = "";
        }
        C1693360u3f.LIZ = tabName;
        String strLJJZ = LJJZ();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (!C1693360u3f.LJII(strLJJZ, aid)) {
            C1693360u3f.LJIIIZ(LJJZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1693360u3f.LIZ(LJJZ());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        Aweme aweme = this.j;
        if (aweme != null) {
            RevisitSceneStrategy revisitSceneStrategy = RevisitSceneStrategy.LIZ;
            String strLJJZ = LJJZ();
            revisitSceneStrategy.getClass();
            RevisitSceneStrategy.LIZJ(aweme, strLJJZ);
        }
        this.j = getCurrentAweme();
        String str = C1693360u3f.LIZ;
        C1693360u3f.LJIIIZ(LJJZ());
    }
}
