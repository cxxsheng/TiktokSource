package com.ss.android.ugc.aweme.feed.special;

import X.C556160Lkp;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SpecialFollowChangeListenerComponent extends AbsFeedComponent {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SpecialFollowChangeListenerComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C556160Lkp.LIZ.LJJJJIZL((Observer) this.j.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialFollowChangeListenerComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 251));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C556160Lkp.LIZ.LJJI((Observer) this.j.getValue());
    }
}
