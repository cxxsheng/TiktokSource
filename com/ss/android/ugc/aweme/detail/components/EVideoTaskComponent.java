package com.ss.android.ugc.aweme.detail.components;

import X.C1680020ti9;
import X.InterfaceC1659530tB6;
import Y.AObjectS141S0100000_1;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EVideoTaskComponent extends AbsFeedComponent {
    public final Set<String> j;
    public final AObjectS141S0100000_1 k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "EVideoTaskComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EVideoTaskComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new LinkedHashSet();
        this.k = new AObjectS141S0100000_1(this, 17);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        Fragment fragment = getFragment();
        Intrinsics.checkNotNull(fragment);
        C1680020ti9 c1680020ti9 = ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).f10002m;
        Fragment fragment2 = getFragment();
        Intrinsics.checkNotNull(fragment2);
        c1680020ti9.observe(fragment2, this.k);
    }
}
