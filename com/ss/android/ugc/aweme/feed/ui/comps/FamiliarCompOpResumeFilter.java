package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C1025020cfh;
import X.C850803Dz;
import X.InterfaceC1657860t8P;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarCompOpResumeFilter extends FamiliarAbsComp {
    public InterfaceC1657860t8P o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpResumeFilter";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpResumeFilter(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        C1025020cfh c1025020cfhLJL;
        QArchLiveData<Boolean> qArchLiveData;
        super.onCreate(bundle);
        Fragment fragment = getFragment();
        if (fragment != null && (c1025020cfhLJL = LJL()) != null && (qArchLiveData = c1025020cfhLJL.a) != null) {
            qArchLiveData.observe(fragment, new C850803Dz(new ALambdaS907S0100000_23(this, 399)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Fragment fragment = getFragment();
        if (fragment != null) {
            this.o = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, "homepage_familiar");
        }
    }
}
