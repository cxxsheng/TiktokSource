package com.bytedance.ies.ugc.aweme.hangout.detail.component;

import X.C14MB;
import X.InterfaceC1659530tB6;
import X.InterfaceC1667310tNe;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HangoutInnerSearchComponent extends AbsFeedComponent {
    public final Lazy j;
    public final FeedScene k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HangoutInnerSearchComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        InterfaceC1667310tNe interfaceC1667310tNe = (InterfaceC1667310tNe) this.j.getValue();
        if (interfaceC1667310tNe != null) {
            interfaceC1667310tNe.Lk(this.k, this.a.feedDataContext().getItem(i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutInnerSearchComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(23));
        this.k = new C14MB(FeedScene.ID.HOMEPAGE_HANGOUT).LIZ();
    }
}
