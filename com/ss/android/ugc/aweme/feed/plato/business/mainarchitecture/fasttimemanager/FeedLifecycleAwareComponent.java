package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.fasttimemanager;

import X.C1316900kGT;
import X.C1690660tzJ;
import X.C1975207hj;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedLifecycleAwareComponent extends AbsFeedComponent {
    public static final C1316900kGT j = new C1316900kGT();

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedLifecycleAwareComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        C1316900kGT c1316900kGT = j;
        c1316900kGT.LIZ = false;
        c1316900kGT.LIZIZ = false;
        c1316900kGT.LIZJ = false;
        c1316900kGT.LIZLLL = "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLifecycleAwareComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        j.LIZJ = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C1316900kGT c1316900kGT = j;
        c1316900kGT.LIZJ = true;
        String eventType = getEventType();
        Intrinsics.checkNotNullParameter(eventType, "<set-?>");
        c1316900kGT.LIZLLL = eventType;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        boolean zLIZ;
        boolean zLIZ2;
        super.onPageSelected(i);
        C1316900kGT c1316900kGT = j;
        if (getCurrentAweme() == null) {
            zLIZ = true;
        } else {
            zLIZ = C1975207hj.LIZ(getCurrentAweme());
        }
        c1316900kGT.LIZ = zLIZ;
        Aweme item = this.a.feedDataContext().getItem(i + 1);
        if (item == null) {
            zLIZ2 = false;
        } else {
            zLIZ2 = C1975207hj.LIZ(item);
        }
        c1316900kGT.LIZIZ = zLIZ2;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1316900kGT c1316900kGT = j;
        String eventType = getEventType();
        c1316900kGT.getClass();
        Intrinsics.checkNotNullParameter(eventType, "<set-?>");
        c1316900kGT.LIZLLL = eventType;
    }
}
