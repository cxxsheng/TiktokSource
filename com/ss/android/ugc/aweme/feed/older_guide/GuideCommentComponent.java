package com.ss.android.ugc.aweme.feed.older_guide;

import X.C1072830duo;
import X.C1077540e2P;
import X.InterfaceC1659530tB6;
import Y.AObjectS162S0100000_24;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GuideCommentComponent extends AbsFeedComponent {
    public C1077540e2P j;
    public long k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "GuideCommentComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideCommentComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            new C1072830duo();
        } else {
            ViewModelProviders.of(activity).get(C1072830duo.class);
        }
        this.j = (C1077540e2P) ViewModelProviders.of(fragment).get(C1077540e2P.class);
        DialogShowingManager.Companion.getInstance(LJJLIIJ());
        ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).g.observe(fragment, new AObjectS162S0100000_24(this, 63));
    }
}
