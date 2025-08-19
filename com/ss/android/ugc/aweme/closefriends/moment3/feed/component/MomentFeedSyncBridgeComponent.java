package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C03H6;
import X.C852203En;
import X.C983003m5;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentFeedSyncBridgeComponent extends MomentBaseFeedComponent {
    public final Lazy o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedSyncBridgeComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedSyncBridgeComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 171));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        C983003m5 c983003m5LIZIZ;
        C983003m5 c983003m5Qa;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C03H6 c03h6 = (C03H6) this.o.getValue();
        if (c03h6 != null && (c983003m5Qa = c03h6.qa()) != null) {
            c983003m5Qa.observe(lifecycleOwner, new C852203En(new ALambdaS885S0100000_1(this, 78)));
        }
        C03H6 c03h62 = (C03H6) this.o.getValue();
        if (c03h62 != null && (c983003m5LIZIZ = c03h62.LIZIZ()) != null) {
            c983003m5LIZIZ.observe(lifecycleOwner, new C852203En(new ALambdaS885S0100000_1(this, 79)));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}
