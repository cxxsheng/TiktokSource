package com.ss.android.ugc.aweme.im.marktimeshare;

import X.C1328480kZ9;
import X.C1399580mPp;
import X.C1399590mPq;
import X.InterfaceC1659530tB6;
import X.InterfaceC20106713f4;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareVideoSupportMarkTimeReceiverSwitch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ShareMarkTimeVideoFeedComponent extends AbsFeedComponent {
    public boolean j;
    public int k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10642m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ShareMarkTimeVideoFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        int i = this.k + 1;
        this.k = i;
        if (i > 0) {
            this.a.getFeedParamP().setShareWithTime(-1);
        }
    }

    public final boolean LJJZ() {
        if (IMShareVideoSupportMarkTimeReceiverSwitch.LIZ() && Intrinsics.areEqual(getEventType(), "chat") && this.a.getFeedParamP().getShareWithTime() > 0 && !this.j) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        this.a.feedPlayerContext().removeObserverForever((C1399580mPp) this.n.getValue());
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C1399590mPq) this.f10642m.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMarkTimeVideoFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = -1;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(feedContext, 332));
        this.f10642m = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, feedContext, 38));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, feedContext, 37));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC20106713f4.class, (C1399590mPq) this.f10642m.getValue());
        }
        this.a.feedPlayerContext().observerForever((C1399580mPp) this.n.getValue());
    }
}
