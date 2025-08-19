package com.ss.android.ugc.aweme.c2page.impl.component;

import X.C2205631BDy;
import X.InterfaceC1659530tB6;
import X.InterfaceC972503kO;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class C2DetailFeedListenerComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "C2DetailFeedListenerComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        FragmentActivity activity;
        super.onPause();
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && activity.isFinishing()) {
            Set<InterfaceC972503kO> setKeySet = C2205631BDy.LIZ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                ((InterfaceC972503kO) it.next()).LJIIJ(getCurrentAweme());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2DetailFeedListenerComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
