package com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.components;

import X.C1028230cks;
import X.C538901we;
import X.C539001wf;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECSeekBarComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ECSeekBarComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final boolean disableExpandSeekbarArea() {
        Fragment fragment;
        FragmentActivity activity;
        C539001wf c539001wfLIZ;
        if (!C1028230cks.LIZ(getCurrentAweme()) || (fragment = getFragment()) == null || (activity = fragment.getActivity()) == null || (c539001wfLIZ = C538901we.LIZ(activity)) == null) {
            return false;
        }
        return c539001wfLIZ.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSeekBarComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
