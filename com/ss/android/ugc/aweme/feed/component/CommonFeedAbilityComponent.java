package com.ss.android.ugc.aweme.feed.component;

import X.C788130Up6;
import X.InterfaceC1659530tB6;
import X.InterfaceC1678570tfo;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonFeedAbilityComponent extends AbsFeedComponent implements InterfaceC1678570tfo {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CommonFeedAbilityComponent";
    }

    @Override // X.InterfaceC1682730tmW
    public final Aweme getCurrentItem() {
        return this.a.feedDataContext().getCurrentItem();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonFeedAbilityComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fragment fragment = getFragment();
        if (fragment != null && fragment.isAdded()) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC1678570tfo.class, this, fragment);
        }
    }

    @Override // X.InterfaceC1682730tmW
    public final int q11(Aweme aweme) {
        String aid;
        IFeedDataContext iFeedDataContextFeedDataContext = this.a.feedDataContext();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        return iFeedDataContextFeedDataContext.getAwemePosition(aid);
    }
}
