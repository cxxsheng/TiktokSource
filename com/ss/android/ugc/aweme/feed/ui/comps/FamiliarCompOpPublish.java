package com.ss.android.ugc.aweme.feed.ui.comps;

import X.InterfaceC1657860t8P;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarCompOpPublish extends FamiliarAbsComp {
    public Aweme o;
    public InterfaceC1657860t8P p;

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpPublish";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpPublish(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0228  */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, kotlin.Unit] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoPublishEvent(X.C21629419e5 r13) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpPublish.onVideoPublishEvent(X.19e5):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Fragment fragment = getFragment();
        if (fragment != null) {
            this.p = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, "homepage_familiar");
        }
    }
}
