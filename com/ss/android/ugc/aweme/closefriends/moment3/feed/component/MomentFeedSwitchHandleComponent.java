package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C1402880mV9;
import X.C849803Dp;
import X.C983003m5;
import X.InterfaceC1400690mRc;
import X.InterfaceC1659530tB6;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentFeedSwitchHandleComponent extends MomentBaseFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedSwitchHandleComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedSwitchHandleComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        C983003m5<InterfaceC1400690mRc> c983003m5Mb0;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        if (c1402880mV9LJJLI != null && (c983003m5Mb0 = c1402880mV9LJJLI.mb0()) != null) {
            c983003m5Mb0.observe(lifecycleOwner, new C849803Dp(new ALambdaS885S0100000_1(this, 77)));
        }
    }
}
